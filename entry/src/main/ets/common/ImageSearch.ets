import { SearchEngineDef } from './SearchEngines'
import { i18n } from '@kit.LocalizationKit'

// 图片搜索共用稳定 ID，设置页与图片菜单使用同一张表。
export const IMAGE_SEARCH_ENGINES: SearchEngineDef[] = [
  new SearchEngineDef('-100', '谷歌 Lens', 'https://lens.google.com/uploadbyurl?url=', -100),
  new SearchEngineDef('-101', '必应', 'https://www.bing.com/images/search?view=detailv2&iss=sbi&form=SBIVSP&sbisrc=UrlPaste&q=imgurl:', -101),
  new SearchEngineDef('-102', 'TinEye', 'https://tineye.com/search/?url=', -102),
  new SearchEngineDef('-103', 'Yandex', 'https://yandex.com/images/touch/search?family=yes&rpt=imageview&url=', -103),
  new SearchEngineDef('-104', '百度', 'https://graph.baidu.com/details?isfromtusoupc=1&tn=pc&carousel=0&promotion_name=pc_image_shituindex&extUiData%5bisLogoShow%5d=1&image=', -104),
  new SearchEngineDef('-105', '360 搜索', 'https://st.so.com/r?img_url=', -105),
  new SearchEngineDef('-106', 'SauceNAO', 'https://saucenao.com/search.php?db=999&url=', -106),
  new SearchEngineDef('-107', 'IQDB', 'https://iqdb.org/?url=', -107),
  new SearchEngineDef('-108', '3D IQDB', 'https://3d.iqdb.org/?url=', -108),
  new SearchEngineDef('-109', 'WhatAnime', 'https://trace.moe/?url=', -109),
  new SearchEngineDef('-110', 'Ascii2D', 'https://ascii2d.net/search/url/', -110)
]

export function availableImageSearchEngines(hidden: string[]): SearchEngineDef[] {
  // 百度和 360 搜索仅在中国区域提供。区域读取失败时保守保留引擎，避免设置页因系统信息异常变空。
  let chinaRegion = true
  try {
    const region = i18n.System.getSystemRegion().toUpperCase()
    const language = i18n.System.getSystemLanguage().toLowerCase()
    chinaRegion = region === 'CN' || (region === '' && language.startsWith('zh'))
  } catch (error) {
    chinaRegion = true
  }
  return IMAGE_SEARCH_ENGINES.filter((engine: SearchEngineDef): boolean => {
    if (engine.id === -104 || engine.id === -105) {
      if (!chinaRegion) {
        return false
      }
    }
    return !hidden.includes(engine.key)
  })
}
