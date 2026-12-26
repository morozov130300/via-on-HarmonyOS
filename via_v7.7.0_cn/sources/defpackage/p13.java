package defpackage;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class p13 {
    public static final p13 a = new p13();
    public static final Set b = iw2.g("youku.com", "iqiyi.com", "mgtv.com", "qq.com", "c.gdt.qq.com");
    public static final Set c = iw2.g("v.qq.com", "youku.com", "iqiyi.com", "mgtv.com", "bilibili.com", "ximalaya.com", "film.qq.com");
    public static final Set d = iw2.g("v.qq.com", "film.qq.com");

    public final boolean a(String str) {
        return d(b, str);
    }

    public final boolean b(String str) {
        return d(d, str);
    }

    public final boolean c(String str) {
        return d(c, str);
    }

    public final boolean d(Set set, String str) {
        if (str != null && str.length() != 0) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                String str3 = str;
                for (int iW = w53.W(str3, str2, 0, true, 2, null); iW >= 0; iW = w53.S(str3, str2, iW + 1, true)) {
                    Character chV0 = a63.V0(str3, iW - 1);
                    Character chV1 = a63.V0(str3, str2.length() + iW);
                    if (((chV0 != null && chV0.charValue() == '/') || (chV0 != null && chV0.charValue() == '.')) && (chV1 == null || chV1.charValue() == '/' || chV1.charValue() == ':')) {
                        return true;
                    }
                }
                str = str3;
            }
        }
        return false;
    }
}
