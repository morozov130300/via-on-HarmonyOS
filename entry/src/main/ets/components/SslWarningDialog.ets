import { ComponentContent, UIContext } from '@kit.ArkUI'
import { digestHex } from '../common/Types'
import { SSL_ROWS, SslRow, SslWarning, sslSession } from '../common/SslWhitelist'
import { SettingCheckRow } from './SettingRows'
import { ViaStandardDialog, dialogActions } from './ViaStandardDialog'

// UTCTime 的两位年份以 1950 至 2049 为界，GeneralizedTime 使用四位年份。
function certificateTime(raw: string): string {
  if (!/^(\d{12}|\d{14})Z$/.test(raw)) {
    return raw
  }
  const time = raw.length === 13 ? (Number(raw.slice(0, 2)) < 50 ? '20' : '19') + raw : raw
  return time.slice(0, 4) + '-' + time.slice(4, 6) + '-' + time.slice(6, 8) + ' ' +
    time.slice(8, 10) + ':' + time.slice(10, 12) + ':' + time.slice(12, 14) + ' UTC'
}

@ComponentV2
struct SslWarningDialog {
  @Param @Require warning: SslWarning
  @Local private remember: boolean = false
  @Local private certificateText: ResourceStr = ''
  @Local private fingerprints: ResourceStr = ''

  private viewCertificate(): void {
    if (this.certificateText !== '') {
      this.certificateText = ''
      this.fingerprints = ''
      return
    }
    const leaf = this.warning.certificate
    try {
      const subject = leaf.getSubjectX500DistinguishedName()
      const issuer = leaf.getIssuerX500DistinguishedName()
      this.certificateText = $r('app.string.ssl_certificate_details', subject.getName('CN').join(', ') || '–',
        subject.getName('O').join(', ') || '–', subject.getName('OU').join(', ') || '–',
        issuer.getName('CN').join(', ') || '–', issuer.getName('O').join(', ') || '–',
        certificateTime(leaf.getNotBeforeTime()), certificateTime(leaf.getNotAfterTime()))
    } catch {
      this.certificateText = $r('app.string.ssl_details_unavailable')
    }
    try {
      this.fingerprints = $r('app.string.ssl_fingerprints', digestHex('SHA256', this.warning.der).toUpperCase(),
        digestHex('SHA256', leaf.getPublicKey().getEncoded().data).toUpperCase())
    } catch {
      // 公钥编码不可用时仍显示名称及有效期。
      this.fingerprints = ''
    }
  }

  build() {
    ViaStandardDialog({
      title: $r('app.string.warning'),
      actions: dialogActions((): void => sslSession.answer(this.warning, false, this.remember),
        (): void => sslSession.answer(this.warning, true, this.remember), $r('app.string.block_page_continue'))
    }) {
      Scroll() {
        Column({ space: 8 }) {
          Text($r('app.string.ssl_site_warning', this.warning.host))
            .fontSize(14)
            .fontColor($r('app.color.fg'))
            .width('100%')
          Column({ space: 4 }) {
            ForEach(SSL_ROWS, (row: SslRow) => {
              if ((this.warning.bits & row.bit) !== 0) {
                Text(row.label)
                  .fontSize(14)
                  .fontColor($r('app.color.accent'))
                  .width('100%')
              }
            }, (row: SslRow): string => String(row.bit))
          }
          .width('100%')
          .accessibilityDescription($r('app.string.ssl_view_certificate'))
          .onClick((): void => this.viewCertificate())
          if (this.certificateText !== '') {
            Text(this.certificateText)
              .fontSize(13)
              .fontColor($r('app.color.fg_secondary'))
              .width('100%')
            if (this.fingerprints !== '') {
              Text(this.fingerprints)
                .fontSize(13)
                .fontColor($r('app.color.fg_secondary'))
                .wordBreak(WordBreak.BREAK_ALL)
                .width('100%')
            }
          }
          Text($r('app.string.ssl_proceed'))
            .fontSize(14)
            .fontColor($r('app.color.fg'))
            .width('100%')
        }
        .padding({ left: 16, right: 16, top: 6, bottom: 6 })
      }
      .constraintSize({ maxHeight: '45%' })
      SettingCheckRow({
        rowLabel: $r('app.string.ssl_remember_session'), labelFontSize: 14, labelMaxLines: 3,
        isChecked: this.remember,
        onCheckRow: (checked: boolean): void => { this.remember = checked }
      })
    }
  }
}

@Builder
function sslWarningContent(warning: SslWarning): void {
  SslWarningDialog({ warning: warning })
}

// 同一弹窗可由多个标签共享，不能依赖第一个 Web 组件继续存活。
export function showSslWarning(ui: UIContext, warning: SslWarning): () => void {
  const prompt = ui.getPromptAction()
  const content = new ComponentContent<SslWarning>(ui, wrapBuilder<[SslWarning]>(sslWarningContent), warning)
  let closed = false
  const onClosed = (): void => {
    if (!closed) {
      closed = true
      sslSession.answer(warning, false, false)
      content.dispose()
    }
  }
  const opened = prompt.openCustomDialog(content, {
    isModal: true,
    autoCancel: false,
    alignment: DialogAlignment.Center,
    maskColor: 'rgba(0,0,0,0.4)',
    onDidDisappear: onClosed
  })
  opened.catch(onClosed)
  return (): void => {
    if (!closed) {
      opened.then((): Promise<void> => prompt.closeCustomDialog(content)).catch(onClosed)
    }
  }
}
