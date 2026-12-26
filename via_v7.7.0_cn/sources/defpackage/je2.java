package defpackage;

import java.util.Locale;
import kotlin.text.a;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class je2 {
    public static final je2 a = new je2();

    public static uh3 a(y61 y61Var, String str, String str2) {
        if (str2 == null || str2.length() == 0) {
            if (y61Var != null) {
                y61Var.invoke(0);
            }
        } else if (y61Var != null) {
            y61Var.invoke(2);
        }
        return uh3.a;
    }

    public static uh3 b(y61 y61Var, String str, String str2) {
        if (str2 == null || str2.length() == 0) {
            if (y61Var != null) {
                y61Var.invoke(Boolean.TRUE);
            }
        } else if (y61Var != null) {
            y61Var.invoke(Boolean.FALSE);
        }
        return uh3.a;
    }

    public static uh3 c(y61 y61Var, String str, String str2) {
        if ((str2 != null && str2.length() != 0) || str == null || str.length() == 0) {
            str = "";
        }
        y61Var.invoke(str);
        return uh3.a;
    }

    public static uh3 d(y61 y61Var, String str, String str2) {
        Integer numK;
        y61Var.invoke(Integer.valueOf((str == null || (numK = r53.k(str)) == null) ? 0 : numK.intValue()));
        return uh3.a;
    }

    public final void e(wp3 wp3Var, int i, int i2, String str) {
        if (wp3Var == null) {
            return;
        }
        if (i == 0) {
            i = -1;
        }
        wp3.a.a(wp3Var, ee2.a.c(j(i, Math.min(84, Math.max(8, i2)), str)), null, 2, null);
    }

    public final void f(wp3 wp3Var, final y61 y61Var) {
        if (y61Var == null || wp3Var == null) {
            return;
        }
        if (!wp3Var.isJavaScriptEnabled()) {
            y61Var.invoke(0);
            return;
        }
        String url = wp3Var.getUrl();
        if (sj3.a.u(url)) {
            wp3Var.a(m(url) ? ee2.a.h() : ee2.a.i(), new m71() { // from class: he2
                @Override // defpackage.m71
                public final Object invoke(Object obj, Object obj2) {
                    return je2.d(y61Var, (String) obj, (String) obj2);
                }
            });
        } else {
            y61Var.invoke(0);
        }
    }

    public final void g(wp3 wp3Var, y61 y61Var) {
        if (wp3Var == null || !wp3Var.isJavaScriptEnabled()) {
            if (y61Var != null) {
                y61Var.invoke(1);
            }
        } else {
            wp3.a.a(wp3Var, ee2.a.b(), null, 2, null);
            if (y61Var != null) {
                y61Var.invoke(0);
            }
        }
    }

    public final void h(wp3 wp3Var, final y61 y61Var) {
        if (wp3Var == null) {
            return;
        }
        if (!wp3Var.isJavaScriptEnabled()) {
            if (y61Var != null) {
                y61Var.invoke(1);
                return;
            }
            return;
        }
        if (sj3.a.u(wp3Var.getUrl())) {
            ee2 ee2Var = ee2.a;
            wp3.a.a(wp3Var, ee2Var.d("@media print{body{overflow:auto!important}body>*{display:none!important}.via-reader-body{display:block!important;position:static!important}}.via-reader-body{position:fixed;left:0;right:0;top:0;bottom:0;overflow:auto;z-index:2147483647!important;color:#000}.via-reader-body *{background-color:transparent!important}.via-reader-body>div{max-width:720px;margin:0 auto}.via-reader-header{text-align:start;margin:0 16px 32px}.via-reader-header>h1{font-size:1.4em;font-weight:700;line-height:1.8;width:100%;padding:32px 0 0;margin:0;text-indent:0!important}.via-reader-header>div{opacity:.8;font-size:.8em}.via-reader-header>div>a{color:#0269c8}.via-reader-content{font-size:1em;line-height:1.2;margin:10px 16px 0;overflow-wrap:break-word}.via-reader-content a,.via-reader-content a:active,.via-reader-content a:hover,.via-reader-content a:visited{color:#0269c8}.via-reader-content h1,.via-reader-content h2,.via-reader-content h3,.via-reader-content h4,.via-reader-content h5{margin-top:16px;margin-bottom:16px;font-weight:700;line-height:1.8}.via-reader-content h1{font-size:1.4em}.via-reader-content h2{font-size:1.2em}.via-reader-content h3{font-size:1.1em}.via-reader-content *{max-width:100%;height:auto}.via-reader-content p{font-size:1em;line-height:1.8;padding:0 0 20px}.via-reader-content .wp-caption,.via-reader-content figure{width:100%;margin:0 0 32px}.via-reader-content .wp-caption img,.via-reader-content figure img,.via-reader-content p>a:only-child>img:only-child,.via-reader-content p>img:only-child{margin-left:auto;margin-right:auto}.via-reader-content .caption,.via-reader-content .wp-caption-text,.via-reader-content figcaption{font-size:.9em;margin:0;padding-top:4px}.via-reader-content code,.via-reader-content pre{white-space:pre-wrap;margin-bottom:3px;font-family:monospace!important}.via-reader-content code{padding:2px 4px;font-size:.9em;background-color:#f9f2f4;border-radius:4px}.via-reader-content pre{padding:9px;font-size:.9em;border:1px solid #ccc;border-radius:4px}.via-reader-content blockquote{margin:0 0 20px;padding:0;padding-inline-start:16px;border:0;border-left:2px solid}.via-reader-content ol,.via-reader-content ul{margin:0 0 20px;padding:0;line-height:1.5}.via-reader-content ul{padding-inline-start:30px;list-style:disc!important}.via-reader-content ol{padding-inline-start:35px;list-style:decimal!important}.via-reader-content img.emoji,.via-reader-content img.wp-smiley{border-width:0;width:1em;margin:0 .07em;padding:0}.via-reader-content table{border-collapse:collapse;border:1px solid hsla(0,0%,50.2%,.5)}.via-reader-content td,.via-reader-content th{border:1px solid hsla(0,0%,50.2%,.5);padding:2px}"), null, 2, null);
            wp3Var.a(ee2Var.j(), new m71() { // from class: ge2
                @Override // defpackage.m71
                public final Object invoke(Object obj, Object obj2) {
                    return je2.a(y61Var, (String) obj, (String) obj2);
                }
            });
        } else if (y61Var != null) {
            y61Var.invoke(4);
        }
    }

    public final void i(wp3 wp3Var, final y61 y61Var) {
        if (wp3Var == null || y61Var == null) {
            return;
        }
        wp3Var.a(ee2.a.a(), new m71() { // from class: fe2
            @Override // defpackage.m71
            public final Object invoke(Object obj, Object obj2) {
                return je2.c(y61Var, (String) obj, (String) obj2);
            }
        });
    }

    public final String j(int i, int i2, String str) {
        String strC;
        wz wzVar = wz.a;
        int i3 = wzVar.a(i) ? -16777216 : -1;
        int iB = i == -1 ? -16777216 : wzVar.b(i, -16777216, 0.3f);
        int i4 = wzVar.a(iB) ? -16777216 : -1;
        String string = Integer.toString(i & 16777215, a.a(16));
        string.getClass();
        String strK0 = w53.k0(string, 6, '0');
        String string2 = Integer.toString(i3 & 16777215, a.a(16));
        string2.getClass();
        String strK1 = w53.k0(string2, 6, '0');
        String string3 = Integer.toString(iB & 16777215, a.a(16));
        string3.getClass();
        String strK2 = w53.k0(string3, 6, '0');
        String string4 = Integer.toString(16777215 & i4, a.a(16));
        string4.getClass();
        String strK3 = w53.k0(string4, 6, '0');
        String strValueOf = String.valueOf(i2);
        if (str == null || (strC = s53.C(str, "\n", "\\n", false, 4, null)) == null) {
            strC = "";
        }
        return ".via-reader-body,.via-reader-body>div{background-color: #" + strK0 + " !important;}.via-reader-body {color: #" + strK1 + " !important;font-size: " + strValueOf + "px !important;}@media (prefers-color-scheme: dark) {.via-reader-body,.via-reader-body>div{background-color: #" + strK2 + " !important;}.via-reader-body {color: #" + strK3 + " !important;}}" + strC;
    }

    public final String k(boolean z) {
        return ee2.a.e(String.valueOf(z));
    }

    public final void l(wp3 wp3Var, final y61 y61Var) {
        if (wp3Var == null) {
            if (y61Var != null) {
                y61Var.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        if (sj3.a.u(wp3Var.getUrl())) {
            ee2 ee2Var = ee2.a;
            wp3.a.a(wp3Var, ee2Var.f(), null, 2, null);
            wp3Var.a(ee2Var.g(), new m71() { // from class: ie2
                @Override // defpackage.m71
                public final Object invoke(Object obj, Object obj2) {
                    return je2.b(y61Var, (String) obj, (String) obj2);
                }
            });
        } else if (y61Var != null) {
            y61Var.invoke(Boolean.FALSE);
        }
    }

    public final boolean m(String str) {
        String lowerCase;
        if (str != null && str.length() != 0) {
            String strD = sj3.a.d(str);
            if (strD != null) {
                lowerCase = strD.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
            } else {
                lowerCase = null;
            }
            if (ai1.a("js", lowerCase)) {
                return false;
            }
            if ((!w53.L(str, ".baidu.com/", false, 2, null) || !w53.L(str, "/s?", false, 2, null)) && ((!w53.L(str, ".bing.com/", false, 2, null) || !w53.L(str, "/search?", false, 2, null)) && ((!w53.L(str, ".sogou.com/", false, 2, null) || !w53.L(str, "/sl?", false, 2, null)) && ((!w53.L(str, ".so.com/", false, 2, null) || !w53.L(str, "/s?", false, 2, null)) && ((!w53.L(str, ".google.com/", false, 2, null) || !w53.L(str, "/search?", false, 2, null)) && ((!w53.L(str, ".metaso.cn/", false, 2, null) || !w53.L(str, "/search/", false, 2, null)) && !w53.L(str, "://tool.lu/", false, 2, null) && !s53.u(str, ".user.js", false, 2, null))))))) {
                return false;
            }
        }
        return true;
    }
}
