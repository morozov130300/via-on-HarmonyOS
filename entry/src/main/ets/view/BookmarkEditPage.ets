import { BrowserDb } from '../common/Database'
import { EdgeStretch } from '../common/EdgeStretch'
import { UiInsets } from '../common/Immersive'
import { resolveBookmarkTarget } from '../common/ScanLauncher'
import { AppSettings } from '../common/Settings'
import { SettingsPageMotion } from '../common/SettingsEdgeBack'
import { BookmarkFolderRec } from '../common/Types'
import { AppBar, AppBarHeader } from '../components/AppBar'
import { UiaIcon } from '../components/UiaIcon'
import { showViaToastOptions } from '../components/ViaToast'
import { BookmarkEditParams, sortBookmarkFolders } from './RecordTypes'

class FolderOption {
  id: number
  title: string
  depth: number

  constructor(id: number, title: string, depth: number) {
    this.id = id
    this.title = title
    this.depth = depth
  }
}

// 先按同级排序，再从根目录展开。编辑文件夹时跳过其整棵子树。
function folderOptions(folders: BookmarkFolderRec[], mode: number, excludedId: number): FolderOption[] {
  const children = new Map<number, BookmarkFolderRec[]>()
  for (const folder of sortBookmarkFolders(folders, mode)) {
    if (folder.id === 0 || folder.id === excludedId) {
      continue
    }
    const siblings = children.get(folder.parentId)
    if (siblings === undefined) {
      children.set(folder.parentId, [folder])
    } else {
      siblings.push(folder)
    }
  }
  const options: FolderOption[] = []
  const stack: FolderOption[] = [new FolderOption(0, '', 0)]
  while (stack.length > 0) {
    const row = stack.pop()!
    options.push(row)
    const items = children.get(row.id)
    if (items !== undefined) {
      for (let i = items.length - 1; i >= 0; i--) {
        stack.push(new FolderOption(items[i].id, items[i].title, row.depth + 1))
      }
    }
  }
  return options
}

@ComponentV2
struct BookmarkEditPage {
  private readonly db: BrowserDb = BrowserDb.getInstance()
  private readonly insets: UiInsets = UiInsets.getInstance()
  private readonly edge: EdgeStretch = new EdgeStretch(this.getUIContext())
  private readonly bar: AppBar = new AppBar()
  private readonly motion: SettingsPageMotion = new SettingsPageMotion()
  private stack: NavPathStack = new NavPathStack()
  private titleInputId: string = ''
  private params: BookmarkEditParams = new BookmarkEditParams(false, -1, 0, 0, () => {})
  private foldersChanged: boolean = false
  @Local ready: boolean = false
  @Local saving: boolean = false
  @Local title: string = ''
  @Local address: string = 'https://'
  @Local parentId: number = 0
  @Local rows: FolderOption[] = []
  @Local expanded: boolean = false
  @Local titleOffset: number = 0
  @Local urlOffset: number = 0

  private bindBar(): void {
    const adding = this.params.id === -1
    this.bar.apply({
      title: this.params.folder
        ? (adding ? $r('app.string.new_folder') : $r('app.string.edit_folder'))
        : (adding ? $r('app.string.add_bookmark') : $r('app.string.edit_bookmark')),
      rightText: $r('app.string.done'),
      onRight: () => this.save(),
      onBack: () => {
        if (!this.saving) {
          this.stack.pop()
        }
      }
    })
  }

  private async load(): Promise<void> {
    try {
      const id = this.params.id
      this.parentId = this.params.parentId
      if (!this.params.folder && id !== -1) {
        const item = await this.db.getBookmark(id)
        if (item === null) {
          throw new Error('Bookmark no longer exists')
        }
        this.title = item.title
        this.address = item.url
        this.parentId = item.folderId
      }
      const folders = await this.db.listAllBookmarkFolders()
      if (this.params.folder && id !== -1) {
        const folder = folders.find((item: BookmarkFolderRec) => item.id === id)
        if (folder === undefined) {
          throw new Error('Bookmark folder no longer exists')
        }
        this.title = folder.title
        this.parentId = folder.parentId
      }
      this.setFolders(folders)
      this.ready = true
    } catch {
      showViaToastOptions(this.getUIContext(), { message: $r('app.string.operation_failed') })
    }
  }

  private setFolders(folders: BookmarkFolderRec[]): void {
    this.rows = folderOptions(folders, this.params.sortMode, this.params.folder ? this.params.id : -1)
    if (!this.rows.some((row: FolderOption) => row.id === this.parentId)) {
      this.parentId = 0
    }
  }

  private createFolder(): void {
    const child = new BookmarkEditParams(true, -1, this.parentId, this.params.sortMode, () => {
      this.foldersChanged = true
      this.params.onChange()
    })
    this.stack.pushPathByName('bookmarkEdit', child, (info: PopInfo): void => {
      this.parentId = info.result as number
    }, true)
  }

  private async refreshFolders(): Promise<void> {
    try {
      this.setFolders(await this.db.listAllBookmarkFolders())
      this.foldersChanged = false
    } catch {
      showViaToastOptions(this.getUIContext(), { message: $r('app.string.operation_failed') })
    }
  }

  private focusEmpty(isTitle: boolean): void {
    try {
      this.getUIContext().getFocusController().requestFocus(isTitle ? this.titleInputId : 'bookmark_edit_url')
    } catch {
      // 输入框无法获得焦点时仍保留空值提示。
    }
    const offset = (value: number): void => {
      if (isTitle) {
        this.titleOffset = value
      } else {
        this.urlOffset = value
      }
    }
    this.getUIContext().keyframeAnimateTo({ iterations: 1 }, [
      { duration: 100, curve: Curve.Linear, event: () => offset(-8) },
      { duration: 100, curve: Curve.Linear, event: () => offset(8) },
      { duration: 100, curve: Curve.Linear, event: () => offset(-8) },
      { duration: 100, curve: Curve.Linear, event: () => offset(8) },
      { duration: 100, curve: Curve.Linear, event: () => offset(0) }
    ])
  }

  private async save(): Promise<void> {
    if (!this.ready || this.saving) {
      return
    }
    if (this.title.length === 0) {
      this.focusEmpty(true)
      return
    }
    if (!this.params.folder && this.address.trim() === '') {
      this.focusEmpty(false)
      return
    }
    this.saving = true
    let id = this.params.id
    try {
      if (this.params.folder) {
        if (id === -1) {
          id = await this.db.addBookmarkFolder(this.title, this.parentId)
        } else {
          await this.db.updateBookmarkFolder(id, this.title, this.parentId)
        }
      } else {
        const settings = AppSettings.getInstance()
        const url = resolveBookmarkTarget(this.address, settings.engineKey, settings.activeEngineTemplate())
        if (id === -1) {
          id = await this.db.addBookmark(this.title, url, this.parentId)
        } else {
          await this.db.updateBookmarkWithFolder(id, this.title, url, this.parentId)
        }
      }
      if (id === -1) {
        throw new Error('Bookmark insert failed')
      }
    } catch {
      this.saving = false
      showViaToastOptions(this.getUIContext(), { message: $r('app.string.operation_failed') })
      return
    }
    this.params.onChange()
    this.stack.pop(id, true)
  }

  private folderTitle(id: number): ResourceStr {
    if (id === 0) {
      return $r('app.string.root_folder')
    }
    return this.rows.find((row: FolderOption) => row.id === id)?.title ?? $r('app.string.bookmark_folder_hint')
  }

  @Builder
  FolderField() {
    Row({ space: 16 }) {
      UiaIcon({ icon: $r('app.media.uia_skin_ic_folder'), iconName: 'ic_folder', iconSize: 22, syncSkin: true })
      Text(this.folderTitle(this.parentId))
        .fontSize(15)
        .fontColor($r('app.color.fg'))
        .maxLines(1)
        .textOverflow({ overflow: TextOverflow.Ellipsis })
        .layoutWeight(1)
      UiaIcon({ icon: $r('app.media.uia_skin_ic_next'), iconName: 'ic_next', iconSize: 22,
        syncSkin: true, rotateDeg: this.expanded ? 0 : 180 })
    }
    .width('100%')
    .height(46)
    .padding({ left: 12, right: 12 })
    .borderRadius(10)
    .backgroundColor($r('app.color.surface'))
    .onClick(() => {
      this.getUIContext().getFocusController().clearFocus()
      this.getUIContext().animateTo({ duration: 140, curve: Curve.EaseInOut }, () => {
        this.expanded = !this.expanded
      })
    })
  }

  @Builder
  FolderRow(row: FolderOption) {
    Row({ space: 16 }) {
      UiaIcon({ icon: row.id === -1 ? $r('app.media.uia_skin_ic_folder_add') : $r('app.media.uia_skin_ic_folder'),
        iconName: row.id === -1 ? 'ic_folder_add' : 'ic_folder', iconSize: 22, syncSkin: true })
      Text(row.id === -1 ? $r('app.string.new_folder') : (row.id === 0 ? $r('app.string.root_folder') : row.title))
        .fontSize(15)
        .fontColor($r('app.color.fg'))
        .maxLines(1)
        .textOverflow({ overflow: TextOverflow.Ellipsis })
        .layoutWeight(1)
    }
    .width('100%')
    .padding({ left: 16 * Math.min(10, row.depth + 1), right: 16, top: 14, bottom: 14 })
    .borderRadius(10)
    .backgroundColor(row.id === this.parentId ? $r('app.color.folder_row_selected') : Color.Transparent)
    .onClick(() => {
      if (row.id === -1) {
        this.createFolder()
      } else {
        this.parentId = row.id
      }
    })
  }

  build() {
    NavDestination() {
      Column() {
        AppBarHeader({ bar: this.bar })
        if (this.ready) {
          Scroll(this.edge.scroller) {
            Column({ space: 12 }) {
              TextInput({ text: this.title, placeholder: $r('app.string.bookmark_title_hint') })
                .id(this.titleInputId)
                .fontSize(15)
                .fontColor($r('app.color.fg'))
                .placeholderColor($r('app.color.fg_secondary'))
                .backgroundColor($r('app.color.surface'))
                .caretColor($r('app.color.accent'))
                .width('100%')
                .height(46)
                .translate({ x: this.titleOffset })
                .enterKeyType(this.params.folder ? EnterKeyType.Done : EnterKeyType.Next)
                .onChange((value: string) => { this.title = value })
              if (!this.params.folder) {
                TextInput({ text: this.address, placeholder: $r('app.string.bookmark_url_hint') })
                  .id('bookmark_edit_url')
                  .type(InputType.URL)
                  .fontSize(15)
                  .fontColor($r('app.color.fg'))
                  .placeholderColor($r('app.color.fg_secondary'))
                  .backgroundColor($r('app.color.surface'))
                  .caretColor($r('app.color.accent'))
                  .width('100%')
                  .height(46)
                  .translate({ x: this.urlOffset })
                  .enterKeyType(EnterKeyType.Done)
                  .onChange((value: string) => { this.address = value })
              }
              this.FolderField()
              if (this.expanded) {
                Column() {
                  ForEach(this.rows, (row: FolderOption) => {
                    this.FolderRow(row)
                  }, (row: FolderOption) => `${row.id}_${row.depth}_${row.title}`)
                  if (this.params.allowCreate) {
                    this.FolderRow(new FolderOption(-1, '', 0))
                  }
                }
                .width('100%')
                .transition(TransitionEffect.OPACITY)
              }
            }
            .enabled(!this.saving)
            .width('100%')
            .padding({ top: 12, left: 16, right: 16, bottom: this.insets.bottom + 12 })
          }
          .attributeModifier(this.edge)
          .layoutWeight(1)
          .width('100%')
          .align(Alignment.Top)
        }
      }
      .height('100%')
      .width('100%')
    }
    .backgroundColor($r('app.color.page_bg'))
    .hideTitleBar(true)
    .gestureModifier(this.motion)
    .translate({ x: this.motion.x })
    .clipShape(this.motion.clip)
    .customTransition(this.motion.transition)
    .onReady((ctx: NavDestinationContext) => {
      this.stack = ctx.pathStack
      this.titleInputId = 'bookmark_edit_title_' + ctx.navDestinationId
      this.params = ctx.pathInfo.param as BookmarkEditParams
      this.motion.attach(ctx, this.getUIContext(), () => this.saving)
      this.bindBar()
      this.load()
    })
    .onShown(() => {
      if (this.foldersChanged) {
        this.refreshFolders()
      }
    })
    .onBackPressed(() => this.saving)
    .onDisAppear(() => this.motion.detach())
  }
}

@Builder
export function BookmarkEditPageBuilder() {
  BookmarkEditPage()
}
