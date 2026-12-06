import FormExtensionAbility from "@ohos:app.form.FormExtensionAbility";
import formBindingData from "@ohos:app.form.formBindingData";
import type Want from "@ohos:app.ability.Want";
export default class SearchFormAbility extends FormExtensionAbility {
    // 原版 onUpdate：仅绑定点击 PendingIntent（mark.uia.SEARCH），无动态数据刷新；
    // 鸿蒙侧卡片为静态卡片（isDynamic: false），点击交互由卡片页面 FormLink(router) 承担
    onAddForm(want: Want): formBindingData.FormBindingData {
        return formBindingData.createFormBindingData({});
    }
}
