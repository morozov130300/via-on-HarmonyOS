// 主页自定义 CSS（csstheme）的轻量解析：把用户 CSS 解析为「选择器 → 属性 → 值」。
// 主页文档本身由浏览器引擎执行完整 CSS；这里只供外壳读取少量需要原生配合的信息
//（body/html/#content 的背景图：壁纸与底色由外壳在 WebView 之下绘制）。

function stripImportant(value: string): string {
  return value.replace(/!important/i, '').trim()
}

export class HomeCssDecls {
  private rules: Map<string, Map<string, string>> = new Map()

  add(selector: string, prop: string, value: string): void {
    let decls = this.rules.get(selector)
    if (decls === undefined) {
      decls = new Map<string, string>()
      this.rules.set(selector, decls)
    }
    decls.set(prop, value)
  }

  // 取选择器的属性值；未声明返回 ''
  decl(selector: string, prop: string): string {
    const rule = this.rules.get(selector)
    if (rule === undefined) {
      return ''
    }
    return rule.get(prop) ?? ''
  }

  displayNone(selector: string): boolean {
    return this.decl(selector, 'display').toLowerCase().replace(/\s+/g, '') === 'none'
  }

  // 从 background / background-image 提取 url(...)
  urlValue(selectors: string[]): string {
    for (const sel of selectors) {
      const bi = this.decl(sel, 'background-image')
      const raw = bi !== '' ? bi : this.decl(sel, 'background')
      if (raw === '') {
        continue
      }
      const m = raw.match(/url\(\s*['"]?([^'")]+?)['"]?\s*\)/i)
      if (m !== null && m.length > 1) {
        const u = m[1].trim()
        if (u !== '') {
          return u
        }
      }
    }
    return ''
  }
}

// 解析 CSS 文本。以 '}' 分段、每段用 lastIndexOf('{') 找规则头：
// @media (...) { .logo { ... } 之类嵌套残段会落到正确的 .logo 头上；
// 无 '{' 的残段（如 @media 头残余）自然跳过。后出现的同名声明覆盖先前的，
// 即「追加到样式表末尾」的层叠语义。
export function parseHomeCss(css: string): HomeCssDecls {
  const out = new HomeCssDecls()
  if (css === '') {
    return out
  }
  const stripped = css.replace(/\/\*[\s\S]*?\*\//g, '')
  const parts = stripped.split('}')
  for (const part of parts) {
    const brace = part.lastIndexOf('{')
    if (brace < 0) {
      continue
    }
    const body = part.substring(brace + 1)
    const heads = part.substring(0, brace).split(',')
    for (const head of heads) {
      const sel = head.trim().toLowerCase()
      if (sel === '') {
        continue
      }
      const decls = body.split(';')
      for (const d of decls) {
        const colon = d.indexOf(':')
        if (colon <= 0) {
          continue
        }
        const prop = d.substring(0, colon).trim().toLowerCase()
        const value = stripImportant(d.substring(colon + 1))
        if (prop !== '' && value !== '') {
          out.add(sel, prop, value)
        }
      }
    }
  }
  return out
}
