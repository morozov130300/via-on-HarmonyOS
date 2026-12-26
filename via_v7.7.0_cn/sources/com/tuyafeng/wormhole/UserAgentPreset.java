package com.tuyafeng.wormhole;

import defpackage.iw0;
import defpackage.xe0;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public enum UserAgentPreset {
    DEFAULT(0, null),
    ANDROID_PHONE(-1, "Mozilla/5.0 (Linux; Android 13; Pixel 7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/148.0.0.0 Mobile Safari/537.36"),
    ANDROID_TABLET(-2, "Mozilla/5.0 (Linux; Android 8.1.0; SM-T837A) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/148.0.0.0 Safari/537.36"),
    WINDOWS_CHROME(-3, "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/148.0.0.0 Safari/537.36"),
    WINDOWS_IE(-4, "Mozilla/5.0 (Windows NT 10.0; Trident/7.0; rv:11.0) like Gecko"),
    OSX_CHROME(-5, "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/148.0.0.0 Safari/537.36"),
    IPHONE(-6, "Mozilla/5.0 (iPhone; CPU iPhone OS 18_5 like Mac OS X) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/18.5 Mobile/15E148 Safari/604.1"),
    IPAD(-7, "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/18.5 Safari/605.1.15"),
    SYMBIAN(-8, "Mozilla/5.0 (Symbian/3; Series60/5.2 NokiaN8-00/012.002; Profile/MIDP-2.1 Configuration/CLDC-1.1 ) AppleWebKit/533.4 (KHTML, like Gecko) NokiaBrowser/7.3.0 Mobile Safari/533.4 3gpp-gba");

    private final int presetId;
    private final String userAgent;
    public static final /* synthetic */ iw0 e = kotlin.enums.a.a(a());
    public static final a Companion = new a(null);

    UserAgentPreset(int i, String str) {
        this.presetId = i;
        this.userAgent = str;
    }

    public static iw0 getEntries() {
        return e;
    }

    public final int getPresetId() {
        return this.presetId;
    }

    public final String getUserAgent() {
        return this.userAgent;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public /* synthetic */ a(xe0 xe0Var) {
            this();
        }

        public final UserAgentPreset a(int i) {
            Object next;
            Iterator<E> it = UserAgentPreset.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (((UserAgentPreset) next).getPresetId() == i) {
                    return (UserAgentPreset) next;
                }
            }
            next = null;
            return (UserAgentPreset) next;
        }

        public a() {
        }
    }
}
