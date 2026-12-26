package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class i2 {
    public static final i2 a = new i2();

    public final String a(String str, String str2) {
        str.getClass();
        str2.getClass();
        return "(function(e,t){var n=\"FRAME\"===e?{__proto__:null}:window;if(void 0!==n.__setMarkerEnabled)return;var r=0,i=!1;function o(n){if(\"LEGACY\"!==e){n.session=r;if(\"WEBKIT\"===e){n.secret=t;var i=window.__viaDocument;n.document=i.id;if(\"updateFilter\"===n.action){i.markerRevision=(i.markerRevision||0)+1;n.revision=i.markerRevision}window.webkit.messageHandlers.viaAdMarking.postMessage(n)}else report(n)}else window.via.send(t,JSON.stringify(n))}var a=!1,u=null,c=[],l=-1,s=null;const f=function(e){u=e.target;if(!0===a){i||e.target===c[l]&&\"touchstart\"!==e.type&&\"touchend\"!==e.type&&\"click\"!==e.type||m(e.target);e.cancelable&&e.preventDefault();e.stopImmediatePropagation()}};function d(e,t){var n=document.getElementById(\"__via_marker__\");if(!n){if(!e)return;(n=document.createElement(\"style\")).id=\"__via_marker__\";document.head.appendChild(n)}const r=e?e+(t?\"{display:none!important;}\":\"{outline:3px solid red!important;outline-offset:-3px!important;}\"):\"\";n.textContent!==r&&(n.textContent=r)}function m(t){if(!t||1!==t.nodeType||!document.documentElement.contains(t))return;const n=c.indexOf(t);if(n<0){c=[t];l=0}else l=n;d(s=_(t,[]).reverse().join(\">\"));\"FRAME\"===e?selectFilter(r,s):o({action:\"updateFilter\",host:location.host,filter:s})}function _(e,t=[]){if(!e||t.length>=3)return t;if(\"BODY\"===e.nodeName){t.push(\"body\");return t}const n=e.parentElement;if(\"object\"!=typeof e||null==e.getAttribute)return _(n,t);const r=e.getAttribute(\"id\");if(r&&document.getElementById(r)==e){t.push(\"#\"+p(r));return t}const i=function(e){if(!e)return null;const t=e.split(/[\\t\\n\\f\\r ]+/);var n=null,r=Infinity,i=0;for(const e of t)if(e){if(1===(i=document.getElementsByClassName(e).length))return e;if(i>0&&i<r){r=i;n=e}}return n}(e.getAttribute(\"class\"));if(i){t.push(\".\"+p(i));return t}const o=function(e,t){if(!e||!t)return null;var n,r=null,i=-1,o=0;const a=p(e);for(let e of t){if(!e||!e.value||!e.name)continue;const t=e.value.indexOf(\"?\"),u=t>5?e.value.slice(0,t):e.value;n=a+\"[\"+p(e.name)+(t>5?'^=\"':'=\"')+h(u)+'\"]';try{o=document.querySelectorAll(n).length}catch(e){if(\"SyntaxError\"!==e.name)throw e;continue}if(1===o)return n;if(o>0&&(i<0||o<i)){i=o;r=n}}return r}(e.localName,e.attributes);if(o){t.push(o);return t}t.push(p(e.localName));return _(n,t)}function p(e){var t=\"\";for(let n=0;n<e.length;n++){const r=e.charCodeAt(n);0===r?t+=\"�\":r>=48&&r<=57&&(0===n||1===n&&\"-\"===e[0])||r<32||127===r?t+=\"\\\\\"+r.toString(16)+\" \":r>=128||/[a-zA-Z0-9_-]/.test(e[n])&&\"-\"!==e?t+=e[n]:t+=\"\\\\\"+e[n]}return t}function h(e){return e.replace(/[\\0-\\x1f\\x7f\"\\\\]/g,function(e){return\"\\0\"===e?\"�\":\"\\\\\"+e.charCodeAt(0).toString(16)+\" \"})}n.__setMarkerPreview=function(e){d(s,e)};n.__clearMarker=function(){s=null;d(null);c=[];l=-1};n.__setMarkerPaused=function(e){i=e};n.__setMarkerEnabled=function(e,t,o){o&&(u=o);a!==e&&function(e){[\"touchstart\",\"touchend\",\"touchmove\",\"touchcancel\",\"click\"].forEach(function(t){e?window.addEventListener(t,f,{capture:!0,passive:!1}):window.removeEventListener(t,f,!0)})}(e);a=e;r=t||0;i=!1;!1===e?n.__clearMarker():m(u)};n.__getMarkerFilter=function(){s&&document.documentElement.contains(c[l])&&o({action:\"saveFilter\",host:location.host,filter:s})};\"FRAME\"===e&&(n.__hideMarked=function(){if(s){var e=document.createElement(\"style\");e.textContent=s+\"{display:none !important}\";document.head.appendChild(e)}});n.__markParent=function(){if(l>0)m(c[l-1]);else{var e=c[l];if(e&&e!==document.body&&e.parentElement){c.unshift(e.parentElement);m(e.parentElement)}}};n.__markChild=function(){if(l<c.length-1)m(c[l+1]);else{var e=c[l];if(e&&e.firstElementChild){c.push(e.firstElementChild);m(e.firstElementChild)}}};[\"touchstart\",\"click\"].forEach(function(e){document.addEventListener(e,f,{capture:!0,passive:!0})});if(\"FRAME\"===e)return n;\"WEBKIT\"===e&&window.addEventListener(\"pagehide\",function(){n.__setMarkerEnabled(!1)})})(" + str + ',' + str2 + ");";
    }

    public final String b() {
        return "try{window.__setMarkerEnabled(!1)}catch(a){}";
    }

    public final String c() {
        return "try{window.__setMarkerEnabled(!0)}catch(a){}";
    }

    public final String d() {
        return "try{window.__markParent()}catch(a){}";
    }

    public final String e(String str) {
        str.getClass();
        return "(function(){var e=document.getElementById(\"__via__marker_temp__\");if(e)e.appendChild(document.createTextNode(\"" + str + "{display:none !important}\"));else{(e=document.createElement(\"style\")).type=\"text/css\";e.charset=\"UTF-8\";e.id=\"__via__marker_temp__\";e.appendChild(document.createTextNode(\"" + str + "{display:none !important}\"));document.head.appendChild(e)}})();";
    }

    public final String f() {
        return "try{window.__getMarkerFilter()}catch(r){}";
    }

    public final String g() {
        return "try{window.__markChild()}catch(a){}";
    }
}
