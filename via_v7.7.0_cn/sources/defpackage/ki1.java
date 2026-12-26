package defpackage;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ki1 {
    public static String a(String str) {
        if (str == null || str.isEmpty()) {
            return "";
        }
        return "javascript:(function(){function updateStyle(style){var css=document.getElementById('__via_blocker_css__');if(css){css.innerText+=style;return}css=document.createElement('style');css.type='text/css';css.charset='UTF-8';css.id='__via_blocker_css__';css.appendChild(document.createTextNode(style));(document.head||document.documentElement).appendChild(css)}updateStyle(" + JSONObject.quote(str) + ")})();";
    }

    public static String b(String str) {
        return "(function(){if(!document.getElementById('via_inject_css_blocker')){var css=document.createElement('link');css.id='via_inject_css_blocker';css.type='text/css';css.rel=\"stylesheet\";css.href='https://" + str + "/via_inject_blocker.css';(document.head||document.documentElement).appendChild(css);}})();";
    }

    public static String c(String str) {
        return null;
    }

    public static String d(String str) {
        String str2;
        str.getClass();
        if (str.equals("gitee.com")) {
            str2 = "html:has(>body.mobile):not(.dark-mode-override):not(.oversea-landing){color-scheme:dark}";
        } else {
            if (!str.equals("zntx.cc")) {
                return "";
            }
            str2 = "body{background-image:none!important}.mains{box-shadow:none!important}.bt1 a,.bt2 a,.bt3 a,.bt4 a,.bt5 a{text-shadow:none!important}";
        }
        return "(function(){var parent=document.head||document.documentElement;if(!parent||location.hostname!=='" + str + "'||document.getElementById('via_force_dark'))return;var style=document.createElement('style');style.id='via_force_dark';style.media='(prefers-color-scheme: dark)';style.textContent=" + JSONObject.quote(str2) + ";parent.appendChild(style);})();";
    }
}
