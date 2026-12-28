export class AiMarkdownRun {
  text: string = ''
  bold: boolean = false
  italic: boolean = false
  strike: boolean = false
  code: boolean = false
  url: string = ''
}

export class AiMarkdownBlock {
  kind: string = 'paragraph'
  level: number = 0
  text: string = ''
  runs: AiMarkdownRun[] = []
  rows: AiMarkdownBlock[][] = []
}

function run(text: string): AiMarkdownRun {
  const value = new AiMarkdownRun()
  value.text = text
  return value
}

function styledRun(text: string, bold: boolean, italic: boolean, strike: boolean, code: boolean): AiMarkdownRun {
  const value = run(text)
  value.bold = bold
  value.italic = italic
  value.strike = strike
  value.code = code
  return value
}

function appendRun(runs: AiMarkdownRun[], text: string, bold: boolean, italic: boolean,
  strike: boolean, code: boolean): void {
  if (text === '') {
    return
  }
  runs.push(styledRun(text, bold, italic, strike, code))
}

function findClose(text: string, marker: string, start: number): number {
  return text.indexOf(marker, start)
}

function parseInline(text: string): AiMarkdownRun[] {
  const runs: AiMarkdownRun[] = []
  let plain = ''
  let i = 0
  while (i < text.length) {
    let marker = ''
    let bold = false
    let italic = false
    let strike = false
    let code = false
    if (text.substring(i, i + 2) === '**' || text.substring(i, i + 2) === '__') {
      marker = text.substring(i, i + 2)
      bold = true
    } else if (text.substring(i, i + 2) === '~~') {
      marker = '~~'
      strike = true
    } else if (text[i] === '*' || text[i] === '_') {
      marker = text[i]
      italic = true
    } else if (text[i] === '`') {
      marker = '`'
      code = true
    } else if (text[i] === '[') {
      const close = text.indexOf(']', i + 1)
      const openUrl = close < 0 ? -1 : text.indexOf('(', close + 1)
      const closeUrl = openUrl < 0 ? -1 : text.indexOf(')', openUrl + 1)
      if (close > i + 1 && openUrl === close + 1 && closeUrl > openUrl + 1) {
        appendRun(runs, plain, false, false, false, false)
        plain = ''
        const link = run(text.substring(i + 1, close))
        const url = text.substring(openUrl + 1, closeUrl).trim()
        if (/^https?:\/\/[^\s]+$/i.test(url)) {
          link.url = url
        }
        runs.push(link)
        i = closeUrl + 1
        continue
      }
    }
    if (marker !== '') {
      const close = findClose(text, marker, i + marker.length)
      if (close > i + marker.length) {
        appendRun(runs, plain, false, false, false, false)
        plain = ''
        appendRun(runs, text.substring(i + marker.length, close), bold, italic, strike, code)
        i = close + marker.length
        continue
      }
    }
    plain += text[i]
    i++
  }
  appendRun(runs, plain, false, false, false, false)
  return runs
}

function block(kind: string, text: string, level: number): AiMarkdownBlock {
  const value = new AiMarkdownBlock()
  value.kind = kind
  value.text = text
  value.level = level
  if (kind === 'code') {
    value.runs = []
    appendRun(value.runs, text, false, false, false, true)
  } else {
    value.runs = parseInline(text)
  }
  return value
}

function orderedContent(value: AiMarkdownBlock): AiMarkdownBlock {
  const separator = value.text.indexOf(' ')
  return block('paragraph', value.text.substring(separator + 1), 0)
}

function tableCells(line: string): string[] {
  const cells = line.trim().split(/(?<!\\)\|/)
  if (cells[0] === '') {
    cells.shift()
  }
  if (cells[cells.length - 1] === '') {
    cells.pop()
  }
  return cells.map((cell: string): string => cell.trim().replace(/\\\|/g, '|'))
}

function tableRow(cells: string[], width: number): AiMarkdownBlock[] {
  const row: AiMarkdownBlock[] = []
  for (let i = 0; i < width; i++) {
    row.push(block('paragraph', cells[i] ?? '', 0))
  }
  return row
}

export function parseAiMarkdown(value: string): AiMarkdownBlock[] {
  const result: AiMarkdownBlock[] = []
  const lines = value.split('\n')
  let paragraph = ''
  let code = false
  let codeText = ''
  const flush = (): void => {
    if (paragraph !== '') {
      result.push(block('paragraph', paragraph, 0))
      paragraph = ''
    }
  }
  for (let i = 0; i < lines.length; i++) {
    const line = lines[i]
    if (line.indexOf('```') === 0) {
      flush()
      if (code) {
        result.push(block('code', codeText, 0))
        codeText = ''
      }
      code = !code
      continue
    }
    if (code) {
      codeText += (codeText === '' ? '' : '\n') + line
      continue
    }
    if (line.trim() === '') {
      flush()
      continue
    }
    if (line.includes('|') && i + 1 < lines.length && lines[i + 1].includes('|')) {
      const headers = tableCells(line)
      const separators = tableCells(lines[i + 1])
      if (headers.length > 0 && headers.length === separators.length &&
        separators.every((cell: string): boolean => /^:?-+:?$/.test(cell))) {
        flush()
        const table = block('table', '', 0)
        table.rows.push(tableRow(headers, headers.length))
        i++
        while (i + 1 < lines.length && lines[i + 1].includes('|')) {
          i++
          table.rows.push(tableRow(tableCells(lines[i]), headers.length))
        }
        result.push(table)
        continue
      }
    }
    const trimmedLine = line.trim()
    if (trimmedLine === '---' || trimmedLine === '***' || trimmedLine === '___') {
      flush()
      result.push(block('rule', '', 0))
      continue
    }
    let headingLevel = 0
    while (headingLevel < line.length && headingLevel < 6 && line[headingLevel] === '#') {
      headingLevel++
    }
    if (headingLevel > 0 && headingLevel < line.length && line[headingLevel] === ' ') {
      flush()
      result.push(block('heading', line.substring(headingLevel + 1), headingLevel))
      continue
    }
    if (line.startsWith('>')) {
      flush()
      const quote = line.startsWith('> ') ? line.substring(2) : line.substring(1)
      result.push(block('quote', quote, 0))
      continue
    }
    const listStart = line.indexOf('- ') === 0 || line.indexOf('* ') === 0 || line.indexOf('+ ') === 0
    if (listStart) {
      flush()
      result.push(block('list', line.substring(2), 0))
      continue
    }
    const orderedMarker = new RegExp('^[0-9]+[.)] ')
    if (orderedMarker.test(line)) {
      flush()
      const markerEnd = line.indexOf(' ')
      result.push(block('ordered', `${line.substring(0, markerEnd)} ${line.substring(markerEnd + 1)}`, 0))
      continue
    }
    if (paragraph === '') {
      paragraph = line
    } else {
      paragraph += '\n' + line
    }
  }
  if (code) {
    result.push(block('code', codeText, 0))
  } else {
    flush()
  }
  return result
}

@ComponentV2
export struct AiMarkdownPreview {
  @Param value: string = ''
  @Param compact: boolean = false
  @Event onOpenLink: (url: string) => void = () => {}

  @Builder
  private runs(blockValue: AiMarkdownBlock) {
    ForEach(blockValue.runs, (item: AiMarkdownRun) => {
      Span(item.text)
        .fontColor(item.url === '' ? $r('app.color.fg') : $r('app.color.accent'))
        .fontWeight(item.bold ? FontWeight.Bold : FontWeight.Regular)
        .fontStyle(item.italic ? FontStyle.Italic : FontStyle.Normal)
        .decoration({ type: item.url !== '' ? TextDecorationType.Underline :
          (item.strike ? TextDecorationType.LineThrough : TextDecorationType.None) })
        .backgroundColor(item.code ? '#18000000' : Color.Transparent)
        .onClick(item.url === '' ? undefined : (): void => {
          this.onOpenLink(item.url)
        })
    })
  }

  @Builder
  private table(table: AiMarkdownBlock) {
    Scroll() {
      Column() {
        ForEach(table.rows, (cells: AiMarkdownBlock[], index: number) => {
          Row() {
            ForEach(cells, (cell: AiMarkdownBlock) => {
              Text() {
                this.runs(cell)
              }
              .fontSize(14)
              .width(120)
              .padding(8)
              .backgroundColor(index % 2 === 0 ? $r('app.color.surface') : Color.Transparent)
              .border({ width: 1, color: $r('app.color.divider') })
              .textSelectable(this.compact ? TextSelectableMode.UNSELECTABLE : TextSelectableMode.SELECTABLE_FOCUSABLE)
            })
          }
          .alignItems(VerticalAlign.Top)
        })
      }
    }
    .scrollable(ScrollDirection.Horizontal)
    .scrollBar(BarState.Auto)
    .margin({ bottom: 8 })
  }

  build() {
    Column() {
      ForEach(parseAiMarkdown(this.value), (item: AiMarkdownBlock) => {
        if (item.kind === 'table') {
          this.table(item)
        } else if (item.kind === 'heading') {
          Text() {
            this.runs(item)
          }
            .fontSize(item.level === 1 ? 22 : item.level === 2 ? 19 : 17)
            .fontWeight(FontWeight.Bold)
            .fontColor($r('app.color.fg'))
            .width('100%')
            .textSelectable(this.compact ? TextSelectableMode.UNSELECTABLE : TextSelectableMode.SELECTABLE_FOCUSABLE)
            .margin({ top: this.compact ? 2 : 8, bottom: 4 })
        } else if (item.kind === 'quote') {
          Text() {
            Span('│ ').fontColor($r('app.color.accent'))
            this.runs(item)
          }
            .fontSize(14)
            .fontColor($r('app.color.fg'))
            .width('100%')
            .textSelectable(this.compact ? TextSelectableMode.UNSELECTABLE : TextSelectableMode.SELECTABLE_FOCUSABLE)
            .padding({ left: 8 })
            .margin({ bottom: this.compact ? 2 : 8 })
        } else if (item.kind === 'list') {
          Text() {
            Span('• ').fontColor($r('app.color.accent'))
            this.runs(item)
          }
            .fontSize(14)
            .fontColor($r('app.color.fg'))
            .width('100%')
            .textSelectable(this.compact ? TextSelectableMode.UNSELECTABLE : TextSelectableMode.SELECTABLE_FOCUSABLE)
            .margin({ bottom: 5 })
        } else if (item.kind === 'ordered') {
          Text() {
            Span(`${item.text.substring(0, item.text.indexOf(' '))} `).fontColor($r('app.color.accent'))
            this.runs(orderedContent(item))
          }
            .fontSize(14)
            .fontColor($r('app.color.fg'))
            .width('100%')
            .textSelectable(this.compact ? TextSelectableMode.UNSELECTABLE : TextSelectableMode.SELECTABLE_FOCUSABLE)
            .margin({ bottom: 5 })
        } else if (item.kind === 'rule') {
          Divider()
            .color($r('app.color.divider'))
            .strokeWidth(1)
            .margin({ top: 8, bottom: 8 })
        } else {
          Text() {
            this.runs(item)
          }
            .fontSize(14)
            .fontColor($r('app.color.fg'))
            .lineHeight(21)
            .width('100%')
            .textSelectable(this.compact ? TextSelectableMode.UNSELECTABLE : TextSelectableMode.SELECTABLE_FOCUSABLE)
            .margin({ bottom: this.compact ? 2 : 8 })
        }
      })
    }
    .alignItems(HorizontalAlign.Start)
  }
}
