package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class tg1 {
    public static final tg1 a = new tg1();

    public final String a() {
        return "(function(){if(!document.__via_disable_dnd){document.__via_disable_dnd=!0;document.addEventListener(\"dragstart\",function(t){let e=t.target;for(;e&&e!==document;){if(e.getAttribute&&\"true\"===e.getAttribute(\"draggable\"))return;e=e.parentNode}t.preventDefault()},!0)}})();";
    }

    public final String b() {
        return "(function(){var e=[\"RTCPeerConnection\",\"webkitRTCPeerConnection\",\"mozRTCPeerConnection\",\"msRTCPeerConnection\",\"RTCSessionDescription\",\"webkitRTCSessionDescription\",\"mozRTCSessionDescription\",\"RTCIceCandidate\",\"webkitRTCIceCandidate\",\"mozRTCIceCandidate\"];(function t(n){var i;try{i=n.HTMLIFrameElement.prototype}catch(e){return}var o=Object.getOwnPropertyDescriptor(i,\"contentWindow\");if(!(o&&o.get&&o.get.viaWebRtcDisabled)){e.forEach(function(e){if(e in n)try{Object.defineProperty(n,e,{value:void 0,configurable:!1,writable:!1})}catch(t){try{n[e]=void 0}catch(e){}}});if(o&&o.configurable&&o.get){var r=o.get;o.get=function(){var e=r.call(this);e&&t(e);return e};o.get.viaWebRtcDisabled=!0;Object.defineProperty(i,\"contentWindow\",o)}}})(window)})();";
    }
}
