package defpackage;

import java.util.List;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class vr2 {
    public static final a c = new a(null);
    public static volatile int d = 1;
    public final int a;
    public final String b;

    public vr2(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final String c() {
        switch (this.a) {
            case -12:
                return "metaso";
            case -11:
                return "toutiao";
            case -10:
                return "duckduckgo";
            case -9:
                return "startpage";
            case -8:
                return "yahoo";
            case -7:
                return "yandex";
            case -6:
                return "sougou";
            case -5:
                return "haosou";
            case -4:
                return "shenma";
            case -3:
                return "bing";
            case -2:
                return "baidu";
            case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                return "google";
            default:
                return "unknown";
        }
    }

    public final String d(String str) {
        str.getClass();
        String strE = e(false);
        pi3 pi3Var = pi3.a;
        String strH = pi3Var.h(str, strE);
        if (strH != null && strH.length() != 0) {
            return strH;
        }
        String strE2 = e(true);
        if (ai1.a(strE2, strE)) {
            return null;
        }
        return pi3Var.h(str, strE2);
    }

    public final String e(boolean z) {
        switch (this.a) {
            case -12:
                return "https://metaso.cn/?s=nyzav&referrer_s=nyzav&q=";
            case -11:
                return "https://so.toutiao.com/search?keyword=";
            case -10:
                return "https://duckduckgo.com/?q=";
            case -9:
                return "https://startpage.com/do/search?query=";
            case -8:
                return "https://search.yahoo.com/search?p=";
            case -7:
                return z ? "https://yandex.com/search/?text=" : "https://yandex.com/search/touch/?text=";
            case -6:
                return z ? "https://www.sogou.com/web?query=" : "https://wap.sogou.com/web/sl?keyword=";
            case -5:
                return z ? "https://www.so.com/s?q=" : "https://m.so.com/s?q=";
            case -4:
                return "https://yz.m.sm.cn/s?word=";
            case -3:
                return "https://www.bing.com/search?qs=n&form=seinsb&sp=-1&q=";
            case -2:
                return (z ? "https://www.baidu.com/s?ie=utf-8&" : "https://m.baidu.com/s?") + "from=" + ((d + (-1)) % 100 < 35 ? "1015011n" : "1022282z") + "&word=";
            case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                return "https://www.google.com/search?q=";
            default:
                String str = this.b;
                if (str != null) {
                    return str;
                }
                py1.a("Required value was null.");
                return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public /* synthetic */ a(xe0 xe0Var) {
            this();
        }

        public final List a(String str, String str2, boolean z) {
            List listC = kz.c();
            boolean zV = s53.v(str, "CN", true);
            if (zV) {
                listC.add(-2);
            }
            listC.add(-1);
            if (s53.v(str2, "ru", true)) {
                listC.add(-7);
            }
            if (!zV) {
                listC.add(-2);
            }
            listC.add(-3);
            if (zV) {
                if (z) {
                    listC.add(-12);
                }
                listC.add(-6);
                listC.add(-11);
                listC.add(-4);
                listC.add(-5);
            } else {
                listC.add(-8);
                listC.add(-9);
            }
            listC.add(-10);
            return kz.a(listC);
        }

        public final int b(String str, boolean z) {
            if (s53.v(str, "CN", true)) {
                return (!z || c() <= 7000) ? -2 : -12;
            }
            return -1;
        }

        public final int c() {
            return vr2.d;
        }

        public final boolean d(long j) {
            return j > 0 || j <= -999;
        }

        public final vr2 e(long j, String str, String str2, boolean z) {
            int iB;
            if (-12 > j || j >= 0) {
                iB = (str == null || str.length() == 0) ? b(str2, z) : -999;
            } else {
                iB = (int) j;
            }
            return new vr2(iB, str, null);
        }

        public final void f(int i) {
            vr2.d = i;
        }

        public final int g(long j, int i) {
            if (j == -1) {
                return 1;
            }
            if (j == -2) {
                return 2;
            }
            if (j == -3) {
                return 3;
            }
            if (j == -5) {
                return 4;
            }
            return i;
        }

        public a() {
        }
    }

    public /* synthetic */ vr2(int i, String str, xe0 xe0Var) {
        this(i, str);
    }
}
