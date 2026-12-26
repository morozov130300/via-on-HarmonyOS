export function syncValue(value: Object | null | undefined): string {
  if (value === undefined) {
    return 'undefined'
  }
  if (value === null || typeof value !== 'object') {
    return JSON.stringify(value)
  }
  if (value instanceof Array) {
    return `[${(value as Object[]).map((item: Object): string => syncValue(item)).join(',')}]`
  }
  const record = value as Record<string, Object>
  return `{${Object.keys(record).sort().map((key: string): string => `${JSON.stringify(key)}:${syncValue(record[key])}`).join(',')}}`
}

export class SyncFavorite {
  url: string
  title: string
  order: number

  constructor(url: string, title: string, order: number) {
    this.url = url
    this.title = title
    this.order = order
  }
}

export function parseSyncFavorites(text: string): Map<string, SyncFavorite> {
  const result = new Map<string, SyncFavorite>()
  for (const line of text.split('\n')) {
    if (line.trim() === '') {
      continue
    }
    const record = JSON.parse(line) as Record<string, Object>
    const url = record['url']
    const title = record['title']
    const order = Number(record['order'])
    if (typeof url !== 'string' || url === '' || typeof title !== 'string' ||
      (typeof record['order'] !== 'number' && (typeof record['order'] !== 'string' || !/^-?\d+$/.test(record['order'] as string))) ||
      !Number.isInteger(order) || order < -2147483648 || order > 2147483647) {
      throw new Error('Invalid favorites file')
    }
    result.set(url, new SyncFavorite(url, title, order))
  }
  return result
}

export function writeSyncFavorites(records: Map<string, SyncFavorite>): string {
  return Array.from(records.keys()).sort().map((key: string): string => {
    const item = records.get(key) as SyncFavorite
    return JSON.stringify({ title: item.title, url: item.url, order: item.order })
  }).join('\n')
}

export function mergeSyncFavorites(baseText: string, localText: string, remoteText: string): string {
  const base = parseSyncFavorites(baseText)
  const local = parseSyncFavorites(localText)
  const remote = parseSyncFavorites(remoteText)
  const result = new Map<string, SyncFavorite>()
  const keys = new Set<string>(Array.from(local.keys()).concat(Array.from(remote.keys())))
  for (const key of keys) {
    const before = base.get(key)
    let chosen = local.get(key)
    const other = remote.get(key)
    if (syncValue(chosen) === syncValue(before)) {
      chosen = other
    } else if (syncValue(other) !== syncValue(before) && other !== undefined) {
      if (chosen === undefined || before === undefined) {
        chosen = other
      } else {
        chosen = new SyncFavorite(key, other.title === before.title ? chosen.title : other.title,
          other.order === before.order ? chosen.order : other.order)
      }
    }
    if (chosen !== undefined) {
      result.set(key, chosen)
    }
  }
  return writeSyncFavorites(result)
}

export class SyncSettingRecord {
  type: string
  key: string
  data: Record<string, Object>

  constructor(type: string, key: string, data: Record<string, Object>) {
    this.type = type
    this.key = key
    this.data = data
  }
}

const COLLECTION_TYPES: string[] = ['settingsData', 'siteConf', 'script', 'filters']

export function parseSyncSettings(text: string): Map<string, SyncSettingRecord> {
  const result = new Map<string, SyncSettingRecord>()
  for (const line of text.split('\n')) {
    if (line.trim() === '') {
      continue
    }
    const wrapper = JSON.parse(line) as Record<string, Object>
    const keys = Object.keys(wrapper)
    if (keys.length !== 1) {
      throw new Error('Invalid settings file')
    }
    const type = keys[0]
    const value = wrapper[type]
    if (value === null || typeof value !== 'object' || value instanceof Array) {
      throw new Error('Invalid settings record')
    }
    let data = value as Record<string, Object>
    let key = ''
    if (type === 'settingsData') {
      key = (data['type'] === 1 || data['type'] === 2) && typeof data['content'] === 'string' ?
        `${data['type']}:${data['content']}` : line
    } else if (type === 'siteConf') {
      key = Object.keys(data)[0]
      const site = data[key]
      if (key === undefined || site === null || typeof site !== 'object' || site instanceof Array) {
        throw new Error('Invalid site settings record')
      }
      data = site as Record<string, Object>
      if (typeof data['flags'] !== 'number' || (data['enabled'] !== undefined && typeof data['enabled'] !== 'number')) {
        throw new Error('Invalid site settings flags')
      }
    } else if (type === 'script') {
      key = typeof data['scriptId'] === 'string' && data['scriptId'] !== '' ? data['scriptId'] as string :
        typeof data['url'] === 'string' ? data['url'] as string : line
    } else if (type === 'filters') {
      key = typeof data['url'] === 'string' ? data['url'] as string : line
    } else if (type !== 'meta' && type !== 'settings') {
      key = line
    }
    const item = new SyncSettingRecord(type, key, data)
    result.set(`${type}\u0000${key}`, item)
  }
  if (result.size === 0) {
    throw new Error('Empty settings file')
  }
  return result
}

export function writeSyncSettings(records: Map<string, SyncSettingRecord>): string {
  const lines: string[] = []
  for (const item of records.values()) {
    const wrapper: Record<string, Object> = {}
    if (item.type === 'siteConf') {
      const site: Record<string, Object> = {}
      site[item.key] = item.data
      wrapper[item.type] = site
    } else {
      wrapper[item.type] = item.data
    }
    lines.push(JSON.stringify(wrapper))
  }
  return `${lines.join('\n')}\n`
}

function mergeSettingFields(base: Record<string, Object>, local: Record<string, Object>,
  remote: Record<string, Object>): Record<string, Object> {
  const result: Record<string, Object> = {}
  for (const key of Object.keys(remote)) {
    result[key] = remote[key]
  }
  for (const key of Object.keys(local)) {
    const value = local[key]
    if (base[key] === undefined || syncValue(value) !== syncValue(base[key])) {
      const before = base[key]
      const other = remote[key]
      result[key] = before !== null && value !== null && other !== null &&
        typeof before === 'object' && typeof value === 'object' && typeof other === 'object' &&
        !(before instanceof Array) && !(value instanceof Array) && !(other instanceof Array) ?
        mergeSettingFields(before as Record<string, Object>, value as Record<string, Object>,
          other as Record<string, Object>) : value
    }
  }
  return result
}

function groupedBits(bits: number, groups: number[]): number {
  let result = bits
  for (const group of groups) {
    if ((bits & group) !== 0) {
      result |= group
    }
  }
  return result
}

function remapSettingIds(records: Map<string, SyncSettingRecord>, target: Map<string, SyncSettingRecord>): Map<string, SyncSettingRecord> {
  const used = new Set<number>()
  const ids = new Map<number, number>()
  const uaIds = new Map<number, number>()
  for (const item of target.values()) {
    if (item.type === 'settingsData' && Number(item.data['id']) > 0) {
      used.add(Number(item.data['id']))
    }
  }
  let next = 1
  for (const pair of records.entries()) {
    const key = pair[0]
    const item = pair[1]
    const id = Number(item.data['id'])
    if (item.type !== 'settingsData' || !(id > 0)) {
      continue
    }
    const matching = target.get(key)
    let mapped = matching === undefined ? id : Number(matching.data['id'])
    if (matching === undefined && used.has(mapped)) {
      while (used.has(next)) {
        next++
      }
      mapped = next
    }
    used.add(mapped)
    if (mapped !== id) {
      const lookup = item.data['type'] === 1 ? uaIds : ids
      lookup.set(id, mapped)
    }
  }
  const result = new Map<string, SyncSettingRecord>()
  for (const pair of records.entries()) {
    const key = pair[0]
    const item = pair[1]
    const data = JSON.parse(JSON.stringify(item.data)) as Record<string, Object>
    if (item.type === 'settingsData') {
      const lookup = data['type'] === 1 ? uaIds : ids
      data['id'] = lookup.get(Number(data['id'])) ?? data['id']
    } else if (item.type === 'settings' || item.type === 'siteConf') {
      for (const name of ['uachoice', 'duachoice', 'search2']) {
        if (typeof data[name] === 'number') {
          const lookup = name === 'search2' ? ids : uaIds
          data[name] = lookup.get(data[name] as number) ?? data[name]
        }
      }
      for (const name of ['searchtoolbarorder', 'searchtoolbardisabled']) {
        if (typeof data[name] === 'string') {
          data[name] = (data[name] as string).split(',').map((part: string): string => `${ids.get(Number(part)) ?? part}`).join(',')
        }
      }
      if (typeof data['searchshortcuts'] === 'string' && data['searchshortcuts'] !== '') {
        const shortcuts = JSON.parse(data['searchshortcuts'] as string) as Record<string, Object>
        const mapped: Record<string, Object> = {}
        for (const name of Object.keys(shortcuts)) {
          mapped[`${ids.get(Number(name)) ?? name}`] = shortcuts[name]
        }
        data['searchshortcuts'] = JSON.stringify(mapped)
      }
    }
    result.set(key, new SyncSettingRecord(item.type, item.key, data))
  }
  return result
}

export function normalizeSyncSettings(text: string): string {
  return writeSyncSettings(remapSettingIds(parseSyncSettings(text), new Map<string, SyncSettingRecord>()))
}

function selection(records: Map<string, SyncSettingRecord>, type: number, field: string): Object | undefined {
  for (const item of records.values()) {
    if (item.type === 'settingsData' && item.data['type'] === type && item.data['selected'] === true) {
      return item.data['id']
    }
  }
  return records.get('settings\u0000')?.data[field]
}

function reconcileSelection(result: Map<string, SyncSettingRecord>, base: Map<string, SyncSettingRecord>,
  local: Map<string, SyncSettingRecord>, remote: Map<string, SyncSettingRecord>, type: number, field: string): void {
  const settings = result.get('settings\u0000')
  const choice = selection(local, type, field)
  const other = selection(remote, type, field)
  const id = choice === undefined || choice === selection(base, type, field) ? other ?? choice : choice
  if (settings === undefined || id === undefined) {
    return
  }
  settings.data[field] = id
  for (const pair of result.entries()) {
    const item = pair[1]
    if (item.type !== 'settingsData' || item.data['type'] !== type) {
      continue
    }
    if (item.data['id'] === id) {
      item.data['selected'] = true
    } else if (item.data['selected'] !== undefined) {
      const data: Record<string, Object> = {}
      for (const key of Object.keys(item.data)) {
        if (key !== 'selected') {
          data[key] = item.data[key]
        }
      }
      result.set(pair[0], new SyncSettingRecord(item.type, item.key, data))
    }
  }
}

function mergeFlags(data: Record<string, Object>, local: Record<string, Object>, before: Record<string, Object>,
  remote: Record<string, Object>, full: string, shared: string, sharedMask: number): void {
  const field = typeof local[full] === 'number' ? full : shared
  if (typeof local[field] !== 'number') {
    return
  }
  const value = Number(local[field])
  let mask = before[field] === undefined ? -1 : value ^ Number(before[field])
  if (full === 'webflag') {
    mask = groupedBits(mask, [48, 393216, 100663296])
  }
  if (field === shared) {
    mask &= sharedMask
  }
  let merged = Number(remote[full] ?? value)
  if (typeof remote[shared] === 'number') {
    merged = (merged & ~sharedMask) | (Number(remote[shared]) & sharedMask)
  }
  merged = (merged & ~mask) | (value & mask)
  if (local[full] !== undefined || remote[full] !== undefined) {
    data[full] = merged
  }
  if (local[shared] !== undefined || remote[shared] !== undefined) {
    data[shared] = merged & sharedMask
  }
}

export function mergeSyncSettings(baseText: string, localText: string, remoteText: string,
  remoteBaseText: string = baseText): string {
  const remote = parseSyncSettings(remoteText)
  const local = remapSettingIds(parseSyncSettings(localText), remote)
  const base = baseText === '' ? new Map<string, SyncSettingRecord>() : remapSettingIds(parseSyncSettings(baseText), remote)
  const result = new Map<string, SyncSettingRecord>(remote)
  const remoteBase = remoteBaseText === baseText ? base : remoteBaseText === '' ?
    new Map<string, SyncSettingRecord>() : remapSettingIds(parseSyncSettings(remoteBaseText), remote)
  for (const pair of local.entries()) {
    const key = pair[0]
    const item = pair[1]
    const before = base.get(key)
    const other = remote.get(key)
    if (before !== undefined && syncValue(item.data) === syncValue(before.data)) {
      continue
    }
    let data = other === undefined ? item.data : mergeSettingFields(before?.data ?? {}, item.data, other.data)
    for (const field of item.type === 'settingsData' ? ['selected'] : item.type === 'script' ?
      ['enabled', 'userOverrides'] : item.type === 'filters' ? ['enabled'] : item.type === 'siteConf' ?
      ['textsize', 'uachoice', 'uastring', 'uafallback'] : []) {
      if (before?.data[field] !== undefined && item.data[field] === undefined) {
        const filtered: Record<string, Object> = {}
        for (const name of Object.keys(data)) {
          if (name !== field) {
            filtered[name] = data[name]
          }
        }
        data = filtered
      }
    }
    if (item.type === 'script' && other !== undefined &&
      (before?.data['code'] !== item.data['code'] || before?.data['url'] !== item.data['url'])) {
      const fields = ['code', 'url', 'lastUpdated', 'name', 'path']
      const combined: Record<string, Object> = {}
      for (const name of Object.keys(data)) {
        if (!fields.includes(name)) {
          combined[name] = data[name]
        }
      }
      for (const name of fields) {
        if (item.data[name] !== undefined) {
          combined[name] = item.data[name]
        }
      }
      data = combined
    }
    if (item.type === 'settings' && other !== undefined) {
      mergeFlags(data, item.data, before?.data ?? {}, other.data, 'webflag', 'sharedWebFlags', 25208955)
      mergeFlags(data, item.data, before?.data ?? {}, other.data, 'appflag', 'sharedAppFlags', 42082)
      mergeFlags(data, item.data, before?.data ?? {}, other.data, 'searchsuggestion', 'sharedSuggestions', 63)
    }
    if (item.type === 'siteConf' && other !== undefined) {
      let mask = before === undefined ? -1 : groupedBits((Number(item.data['flags']) ^ Number(before.data['flags'])) |
        (Number(item.data['enabled'] ?? 0) ^ Number(before.data['enabled'] ?? 0)), [192, 768, 6144, 24576, 98304])
      if (item.data['sharedSite'] === true) {
        mask &= 129231
      }
      if (item.data['sharedSite'] !== true || other.data['sharedSite'] !== true) {
        const site: Record<string, Object> = {}
        for (const name of Object.keys(data)) {
          if (name !== 'sharedSite') {
            site[name] = data[name]
          }
        }
        data = site
      }
      for (const field of ['flags', 'enabled']) {
        data[field] = (Number(other.data[field] ?? 0) & ~mask) | (Number(item.data[field] ?? 0) & mask)
      }
    }
    result.set(key, new SyncSettingRecord(item.type, item.key, data))
  }
  for (const pair of base.entries()) {
    const key = pair[0]
    const item = pair[1]
    if (COLLECTION_TYPES.includes(item.type) && !local.has(key) &&
      (syncValue(remote.get(key)?.data) === syncValue(remoteBase.get(key)?.data) || remote.get(key) === undefined)) {
      result.delete(key)
    }
  }
  reconcileSelection(result, base, local, remote, 1, 'uachoice')
  reconcileSelection(result, base, local, remote, 2, 'search2')
  return writeSyncSettings(result)
}
