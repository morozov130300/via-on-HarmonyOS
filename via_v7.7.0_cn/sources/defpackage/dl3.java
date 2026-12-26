package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlin.text.a;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class dl3 {
    public static final dl3 a = new dl3();

    public final String a(String str, String str2, int i, int i2, List list, String str3) {
        str.getClass();
        str2.getClass();
        list.getClass();
        str3.getClass();
        StringBuilder sb = new StringBuilder();
        boolean z = (i2 & 1) == 0;
        if (z) {
            sb.append("(function(){\n");
        }
        sb.append(a.e(str, str2, i));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            sb.append("\n\n");
        }
        sb.append(str3);
        if (z) {
            sb.append("\n})();");
        }
        return sb.toString();
    }

    public final String b(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder("window.");
        sb.append(str2);
        sb.append("(JSON.stringify({secret:'");
        sb.append(str);
        sb.append("', identifier:'");
        sb.append(str3);
        sb.append("', document:window.__viaDocument&&window.__viaDocument.id, name:'");
        sb.append(str4);
        sb.append("', 'arguments':");
        if (str5 == null) {
            str5 = "{}";
        }
        sb.append(str5);
        sb.append("}), '");
        sb.append(str);
        sb.append("')");
        return sb.toString();
    }

    public final String c(String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder("window.");
        sb.append(str2);
        sb.append("(JSON.stringify({secret:'");
        sb.append(str);
        sb.append("', document:window.__viaDocument&&window.__viaDocument.id, name:'");
        sb.append(str3);
        sb.append("', 'arguments':");
        if (str4 == null) {
            str4 = "{}";
        }
        sb.append(str4);
        sb.append("}), '");
        sb.append(str);
        sb.append("')");
        return sb.toString();
    }

    public final String d(String str) {
        str.getClass();
        return l53.i("\n        (function(send){\n          var sent=0;\n          function stage(value){if(sent&value)return;sent|=value;send(value);}\n          stage(1);\n          if(document.readyState==='loading')document.addEventListener('DOMContentLoaded',function end(){document.removeEventListener('DOMContentLoaded',end);stage(2);});else stage(2);\n          if(document.readyState!=='complete')window.addEventListener('load',function idle(){window.removeEventListener('load',idle);stage(4);});else stage(4);\n        })(function(stage){" + str + "});\n    ");
    }

    public final String e(String str, String str2, int i) {
        String str3;
        String str4;
        dl3 dl3Var;
        String str5;
        String str6;
        String str7;
        String str8;
        str.getClass();
        str2.getClass();
        String strN = n("GM_" + str2 + '_');
        String strN2 = n("NP_" + str2);
        String string = ((("var unsafeWindow = window;\nconst GM = {};\n" + k(strN2)) + "const " + strN + "info = function() {let cached; const obj = {}; Object.defineProperty(obj, 'VALUE', {get: function() {if (cached == undefined) {cached = JSON.parse(" + b(str2, strN2, str, "info", null) + ");} return cached;}, configurable: false, enumerable: true}); return obj;}();\n") + "const GM_info = " + strN + "info.VALUE;\n") + "GM.info = " + strN + "info.VALUE;\n";
        if (i == 0) {
            return string;
        }
        if ((10485763 & i) != 0) {
            str3 = strN + "JSONStringify";
            str4 = strN + "JSONParse";
            StringBuilder sb = new StringBuilder(string + i(str3, "v", "return JSON.stringify(v,function(k,v){if(typeof v==='bigint'){return undefined}if(v instanceof Number){return '{}';}if(v!==v){return 'NaN'}if(v===Infinity){return 'Infinity'}if(v===-Infinity){return '-Infinity'}return v});"));
            sb.append(i(str4, "v", "return JSON.parse(v,function(k,v){if(v==='{}'){return {}}if(v==='NaN'){return NaN}if(v==='Infinity'){return Infinity}if(v==='-Infinity'){return -Infinity}return v});"));
            string = sb.toString();
        } else {
            str3 = "JSON.stringify";
            str4 = "JSON.parse";
        }
        String strConcat = string;
        String str9 = str3;
        String str10 = str4;
        if ((8388609 & i) != 0) {
            String str11 = strN + "setValue";
            String strConcat2 = strConcat + i(str11, "name, value", "v = value; try {v = " + str9 + "(v);} catch(e) {};" + b(str2, strN2, str, "setValue", "{name: name, value: v}") + ';');
            if ((i & 1) == 1) {
                strConcat2 = (strConcat2 + g(str11, "setValue")).concat("var GM_setValues=function(a){if(a)for(var b in a)GM_setValue(b,a[b])};\n");
            }
            strConcat = strConcat2;
            if ((i & 8388608) == 8388608) {
                strConcat = (strConcat + h(str11, "setValue", "name, value", true)) + "GM.setValues=function(a){return new Promise(function(c,d){if(a){for(var b in a)" + str11 + "(b,a[b]);c()}else d(\"No data\")})};\n";
            }
        }
        if ((2097154 & i) != 0) {
            String str12 = strN + "getValue";
            String strConcat3 = strConcat + i(str12, "name, defaultValue", "var dv = defaultValue;try {dv = " + str9 + "(defaultValue);} catch(e) {};var v = " + b(str2, strN2, str, "getValue", "{name: name, value: dv}") + ";if(v == 'undefined') { return undefined; };try {v = " + str10 + "(v);} catch(e) {};return v;");
            if ((i & 2) == 2) {
                strConcat3 = (strConcat3 + g(str12, "getValue")).concat("var GM_getValues=function(b){var c={};if(!b)return c;if(Array.isArray(b))for(var a in b)c[a]=GM_getValue(a);else for(a in b)c[a]=GM_getValue(a,b[a]);return c};\n");
            }
            strConcat = strConcat3;
            if ((i & 2097152) == 2097152) {
                strConcat = (strConcat + h(str12, "getValue", "name, defaultValue", true)) + "GM.getValues=function(a){return new Promise(function(d,c){if(a){c={};if(!a)return d({});if(Array.isArray(a))for(var b in a)c[b]=" + str12 + "(b);else for(b in a)c[b]=" + str12 + "(b,a[b]);d(c)}else c(\"No data\")})};\n";
            }
        }
        if ((1048584 & i) != 0) {
            String str13 = strN + "deleteValue";
            String strConcat4 = strConcat + i(str13, "name", b(str2, strN2, str, "deleteValue", "{name: name}") + ';');
            if ((i & 8) == 8) {
                strConcat4 = (strConcat4 + g(str13, "deleteValue")).concat("var GM_deleteValues=function(a){if(a&&\"number\"===typeof a.length)for(var b=0,c=a.length;b<c;b++)try{GM_deleteValue(a[b])}catch(d){}};\n");
            }
            strConcat = strConcat4;
            if ((i & 1048576) == 1048576) {
                strConcat = (strConcat + h(str13, "deleteValue", "name", true)) + "GM.deleteValues=function(b){return new Promise(function(c,a){if(b&&\"number\"===typeof b.length){a=0;for(var d=b.length;a<d;a++)try{" + str13 + "(b[a])}catch(e){}c()}else a(\"No array\")})};\n";
            }
        }
        if ((4194308 & i) != 0) {
            String str14 = strN + "listValues";
            String str15 = strConcat + i(str14, "", "var s = " + b(str2, strN2, str, "listValues", null) + ";return s.split(\",\");");
            if ((i & 4) == 4) {
                str15 = str15 + g(str14, "listValues");
            }
            strConcat = str15;
            if ((i & 4194304) == 4194304) {
                strConcat = strConcat + h(str14, "listValues", "", true);
            }
        }
        if ((33554560 & i) != 0) {
            String str16 = strN + "addElement";
            String str17 = strConcat + i(str16, "parent, tag, attrs, callback", "if (typeof parent === 'string') { return " + str16 + "(undefined, parent, tag || {}, attrs); }var e = document.createElement(tag);if (attrs) {for (var k in attrs) { if (k == 'textContent') { e.textContent = attrs[k]; continue; }; try{e.setAttribute(k, attrs[k]);}catch(e){} };};if (parent == undefined) { parent = document.head || document.documentElement; }if (parent) { parent.appendChild(e); };if (callback) { callback() }return e;");
            if ((i & 128) == 128) {
                str17 = str17 + g(str16, "addElement");
            }
            if ((i & 33554432) == 33554432) {
                strConcat = str17 + h(str16, "addElement", "parent, tag, attrs, callback", true);
            } else {
                strConcat = str17;
            }
        }
        if ((16777280 & i) != 0) {
            String str18 = strN + "addStyle";
            String str19 = strConcat + i(str18, "css, callback", "if (!css) { return; };var h = document.head || document.documentElement;if (!h) { return; };var e = document.createElement('style');e.type = 'text/css';e.textContent = css;h.appendChild(e);if (callback) { callback() }return e;");
            if ((i & 64) == 64) {
                str19 = str19 + g(str18, "addStyle");
            }
            strConcat = str19;
            if ((i & 16777216) == 16777216) {
                strConcat = strConcat + h(str18, "addStyle", "css, callback", true);
            }
        }
        if ((i & 512) == 512) {
            strConcat = strConcat + "var GM_log = function(message) {" + b(str2, strN2, str, "log", "{message: message}") + "};\n";
        }
        if ((67108880 & i) != 0) {
            String str20 = strN + "getResourceURL";
            StringBuilder sb2 = new StringBuilder("var r = ");
            dl3Var = this;
            sb2.append(dl3Var.b(str2, strN2, str, "getResourceURL", "{resource: resourceName}"));
            sb2.append(";if (r === 'undefined') {return null} return r;");
            String str21 = strConcat + dl3Var.i(str20, "resourceName", sb2.toString());
            if ((i & 16) == 16) {
                str21 = str21 + dl3Var.g(str20, "getResourceURL");
            }
            strConcat = str21;
            if ((i & 67108864) == 67108864) {
                strConcat = strConcat + dl3Var.h(str20, "getResourceUrl", "resourceName", true);
            }
        } else {
            dl3Var = this;
        }
        int i2 = i & 32;
        if (i2 != 0) {
            String str22 = strN + "getResourceText";
            strConcat = strConcat + dl3Var.i(str22, "resourceName", "var r = " + dl3Var.b(str2, strN2, str, "getResourceText", "{resource: resourceName}") + ";if (r === 'undefined') {return null} return r;");
            if (i2 == 32) {
                strConcat = strConcat + dl3Var.g(str22, "getResourceText");
            }
        }
        if ((1073742848 & i) != 0) {
            String str23 = strN + "setClipboard";
            String str24 = strConcat + dl3Var.i(str23, "data, type", dl3Var.b(str2, strN2, str, "setClipboard", "{data: data, type: type}") + ';');
            if ((i & 1024) == 1024) {
                str24 = str24 + dl3Var.g(str23, "setClipboard");
            }
            strConcat = str24;
            if ((i & 1073741824) == 1073741824) {
                strConcat = strConcat + dl3Var.h(str23, "setClipboard", "data, type", false);
            }
        }
        if ((i & 2048) == 2048) {
            StringBuilder sb3 = new StringBuilder(strConcat);
            sb3.append("var GM_download = function(url, name) {if ((typeof url) == 'object') {name = url.name;url = url.url;};if (!name) { name = ''; };");
            str5 = str;
            str6 = str2;
            sb3.append(dl3Var.b(str6, strN2, str5, "download", "{url: url, name: name}"));
            sb3.append(";};\n");
            strConcat = sb3.toString();
        } else {
            str5 = str;
            str6 = str2;
        }
        if (((-2147483392) & i) != 0) {
            String strConcat5 = strConcat.concat("var generateRandomString=function(c){for(var a=\"\",b=0;b<c;b++)a+=\"ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz\".charAt(Math.floor(62*Math.random()));return a};\n");
            String str25 = strN + "xmlhttpRequest";
            String strN3 = dl3Var.n("V_" + str5 + w62.f() + '_');
            String str26 = ((strConcat5 + dl3Var.i(str25, "details", "if(window.via_gm && window!==window.top)return;var identifier = generateRandomString(8);if (details.onabort) { window[identifier+'" + strN3 + "GM_onAbortCallback'] = details.onabort;details.onabort = identifier+'" + strN3 + "GM_onAbortCallback'; }if (details.onerror) { window[identifier+'" + strN3 + "GM_onErrorCallback'] = details.onerror;details.onerror = identifier+'" + strN3 + "GM_onErrorCallback'; }if (details.onload) { window[identifier+'" + strN3 + "GM_onLoadCallback'] = details.onload;details.onload = identifier+'" + strN3 + "GM_onLoadCallback'; }if (details.onloadstart) { window[identifier+'" + strN3 + "GM_onLoadStartCallback'] = details.onloadstart;details.onloadstart = identifier+'" + strN3 + "GM_onLoadStartCallback'; }if (details.onprogress) { window[identifier+'" + strN3 + "GM_onProgressCallback'] = details.onprogress;details.onprogress = identifier+'" + strN3 + "GM_onProgressCallback'; }if (details.onreadystatechange) { window[identifier+'" + strN3 + "GM_onReadyStateChange'] = details.onreadystatechange;details.onreadystatechange = identifier+'" + strN3 + "GM_onReadyStateChange'; }if (details.ontimeout) { window[identifier+'" + strN3 + "GM_onTimeoutCallback'] = details.ontimeout;details.ontimeout = identifier+'" + strN3 + "GM_onTimeoutCallback'; }if (details.upload) {if (details.upload.onprogress) { window[identifier+'" + strN3 + "GM_uploadOnProgressCallback'] = details.upload.onprogress;details.upload.onprogress = identifier+'" + strN3 + "GM_uploadOnProgressCallback'; }}if (details.data instanceof FormData) { details.data = new URLSearchParams(details.data).toString(); }if (details.data instanceof Array) { details.data = details.data.join(','); }if (details.data instanceof URLSearchParams) { details.data = details.data.toString(); }details.v_ua = navigator.userAgent;if(!window.via_gm&&window.webkit&&window.webkit.messageHandlers.viaUserscript){window.webkit.messageHandlers.viaUserscript.postMessage({document:window.__viaDocument.id,url:location.href,request:{secret:'" + str6 + "',identifier:'" + str5 + "',name:'xmlhttpRequest',arguments:{details:JSON.stringify(details)}}});}else{" + dl3Var.b(str6, strN2, str5, "xmlhttpRequest", "{details: JSON.stringify(details)}") + ";}")) + str25 + ".UNSENT=0;" + str25 + ".OPENED=1;" + str25 + ".HEADERS_RECEIVED=2;" + str25 + ".LOADING=3;" + str25 + ".DONE=4;\n") + str25 + ".RESPONSE_TYPE_ARRAYBUFFER='arraybuffer';" + str25 + ".RESPONSE_TYPE_BLOB='blob';" + str25 + ".RESPONSE_TYPE_DOCUMENT='document';" + str25 + ".RESPONSE_TYPE_JSON='json';" + str25 + ".RESPONSE_TYPE_STREAM='stream';" + str25 + ".RESPONSE_TYPE_TEXT='text';\n";
            if ((i & 256) == 256) {
                str26 = str26 + dl3Var.g(str25, "xmlhttpRequest");
            }
            strConcat = str26;
            if ((i & Integer.MIN_VALUE) == Integer.MIN_VALUE) {
                strConcat = strConcat + dl3Var.h(str25, "xmlHttpRequest", "details", false);
            }
        }
        if ((i & 8192) == 8192) {
            strConcat = strConcat.concat("var GM_addValueChangeListener = function(name, callback) {};\n");
        }
        if ((i & 16384) == 16384) {
            strConcat = strConcat.concat("var GM_removeValueChangeListener = function(listenerId) {};\n");
        }
        if ((268468224 & i) != 0) {
            String str27 = strN + "openInTab";
            StringBuilder sb4 = new StringBuilder("if ((typeof options) != 'object') { options = { active: (!options ? false : true) }}; ");
            str7 = str;
            str8 = str2;
            sb4.append(dl3Var.b(str8, strN2, str7, "openInTab", "{url: url, options: JSON.stringify(options)}"));
            sb4.append(';');
            String str28 = strConcat + dl3Var.i(str27, "url, options", sb4.toString());
            if ((i & 32768) == 32768) {
                str28 = str28 + dl3Var.g(str27, "openInTab");
            }
            strConcat = str28;
            if ((i & 268435456) == 268435456) {
                strConcat = strConcat + dl3Var.h(str27, "openInTab", "url, options", false);
            }
        } else {
            str7 = str;
            str8 = str2;
        }
        if ((536936448 & i) != 0) {
            String str29 = strN + "registerMenuCommand";
            String str30 = strConcat + dl3Var.i(str29, "name, func, key", "if (!func) { return; };if (!window['" + str8 + "']) window['" + str8 + "'] = {};if (!window['" + str8 + "']['gm_menus']) window['" + str8 + "']['gm_menus'] = {};if (!window['" + str8 + "']['gm_menus']['" + str7 + "']) window['" + str8 + "']['gm_menus']['" + str7 + "'] = {};window['" + str8 + "']['gm_menus']['" + str7 + "'][name] = func;return name;");
            if ((i & 65536) == 65536) {
                str30 = str30 + dl3Var.g(str29, "registerMenuCommand");
            }
            if ((i & 536870912) == 536870912) {
                strConcat = str30 + dl3Var.h(str29, "registerMenuCommand", "name, func, key", false);
            } else {
                strConcat = str30;
            }
        }
        if ((537001984 & i) != 0) {
            String str31 = strN + "unregisterMenuCommand";
            StringBuilder sb5 = new StringBuilder(strConcat + dl3Var.i(str31, "name", "if (!name) { return; };if (!window['" + str8 + "']) { return; }if (!window['" + str8 + "']['gm_menus']) { return; }if (!window['" + str8 + "']['gm_menus']['" + str7 + "']) { return; }delete window['" + str8 + "']['gm_menus']['" + str7 + "'][name];"));
            sb5.append(dl3Var.g(str31, "unregisterMenuCommand"));
            strConcat = sb5.toString();
            if ((i & 536870912) == 536870912) {
                strConcat = strConcat + dl3Var.h(str31, "unregisterMenuCommand", "name", false);
            }
        }
        if ((134479872 & i) != 0) {
            if ((i & 262144) == 262144) {
                strConcat = strConcat.concat("var GM_notification = function() {};\n");
            }
            if ((i & 134217728) == 134217728) {
                return strConcat.concat("GM.notification = function() {};\n");
            }
        }
        return strConcat;
    }

    public final String f(String str) {
        str.getClass();
        String strN = n("NP_" + str);
        return "(function () {let key = 'via-fake-tampermonkey';if (window[key]) {return;};" + k(strN) + "try {window[key] = true;window.external.Tampermonkey = {getVersion: function(e) {e({version:'4.5.1', id: 'Via'});},openOptions: function(e, t) {" + c(str, strN, "openOptions", "{name: e, namespace: t}") + ";},isInstalled: function(e, t, n) {var v = " + c(str, strN, "isInstalled", "{name: e, namespace: t}") + ";if(v === 'undefined') { return; };try {v = JSON.parse(v);} catch(e) {};n(v);}}} catch (err) {}})();";
    }

    public final String g(String str, String str2) {
        return "var GM_" + str2 + " = " + str + ";\n";
    }

    public final String h(String str, String str2, String str3, boolean z) {
        if (!z) {
            return "GM." + str2 + " = " + str + ";\n";
        }
        return "GM." + str2 + " = function(" + str3 + ") { return new Promise(function(resolve, reject) { resolve(" + str + '(' + str3 + "));});};\n";
    }

    public final String i(String str, String str2, String str3) {
        if (str == null || str.length() == 0) {
            return "";
        }
        if (str2 == null) {
            str2 = "";
        }
        if (str3 == null) {
            str3 = "";
        }
        return "var " + str + " = function(" + str2 + ") { " + str3 + " };\n";
    }

    public final String j(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return "javascript:window[" + o(str) + "]['gm_menus'][" + o(str2) + "][" + o(str3) + "]();";
    }

    public final String k(String str) {
        return "if(!window." + str + ") {const nativePrompt = window.via_gm && window.via_gm.call ? window.via_gm.call.bind(window.via_gm) : window.prompt;Object.defineProperty(window, '" + str + "', {value: nativePrompt,writable: false,configurable: false,enumerable: true});}";
    }

    public final String l(String[] strArr, String str) {
        String str2;
        if (strArr == null || strArr.length == 0) {
            return null;
        }
        Iterator itA = v6.a(strArr);
        String str3 = "";
        while (itA.hasNext()) {
            String str4 = (String) itA.next();
            if (str4 != null && str4.length() != 0) {
                str3 = str3 + "window." + str4 + "(obj);";
            }
        }
        if (str3.length() == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder("javascript: (function() { var obj = ");
        if (str == null || str.length() == 0) {
            str2 = "undefined";
        } else {
            str2 = "JSON.parse(" + str + ')';
        }
        sb.append(str2);
        sb.append(";if (obj && obj.responseType) {var type = obj.responseType;if (type == 'undefined') { obj.responseType = undefined; obj.response = obj.responseText; }else if (type == 'json') { try { obj.response = JSON.parse(obj.responseText); }catch(e){} }else if (type == 'document') { try { obj.response = new DOMParser().parseFromString(obj.responseText, 'text/html'); }catch(e){} }else if (type == 'blob' || type == 'arraybuffer' || type == 'stream') {if (obj.responseDataUrl) {const [metadata, data] = obj.responseDataUrl.split(',');const mime = metadata.match(/data:([^;]+)/)[1];const decodedData = atob(data);delete obj.responseDataUrl;obj.responseText = decodedData;const bytes = new Uint8Array(decodedData.length);for (let i = 0; i < decodedData.length; i++) {bytes[i] = decodedData.charCodeAt(i);}if ('blob' == type) { obj.response = new Blob([bytes], { type: mime }); }else if ('stream' == type) { obj.response = new ReadableStream({start(controller) {controller.enqueue(bytes);}, pull(controller) {controller.close();}, cancel() {}}); }else { obj.response = bytes.buffer; }}}else { obj.response = obj.responseText; }}");
        sb.append(str3);
        sb.append("})();");
        return sb.toString();
    }

    public final String m(String str) {
        str.getClass();
        return "javascript:var es = window['" + str + "']['gm_menus'];result = {};for (var k in es) {var items = es[k];var list = [];for (var i in items) {list.push(i);}result[k] = list;}JSON.stringify(result);";
    }

    public final String n(String str) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (('A' <= cCharAt && cCharAt < '[') || (('a' <= cCharAt && cCharAt < '{') || (('0' <= cCharAt && cCharAt < ':') || cCharAt == '_'))) {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    public final String o(String str) {
        str.getClass();
        StringBuilder sb = new StringBuilder("\"");
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\"' || cCharAt == '\\') {
                sb.append('\\');
                sb.append(cCharAt);
            } else if (ai1.b(cCharAt, 32) < 0 || cCharAt == 8232 || cCharAt == 8233) {
                sb.append("\\u");
                String string = Integer.toString(cCharAt, a.a(16));
                string.getClass();
                sb.append(w53.k0(string, 4, '0'));
            } else {
                sb.append(cCharAt);
            }
        }
        sb.append('\"');
        return sb.toString();
    }
}
