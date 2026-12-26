package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class f62 {
    public static int a(String str, String str2) {
        int i = 0;
        if (str == null && str2 == null) {
            return 0;
        }
        if (str == null) {
            return 1;
        }
        if (str2 == null) {
            return -1;
        }
        int length = str.length();
        int length2 = str2.length();
        if (length == 0 || length2 == 0) {
            return length - length2;
        }
        for (int i2 = 0; i < length && i2 < length2; i2++) {
            String strF = y52.f(str.charAt(i));
            Locale locale = Locale.ROOT;
            int iCompareTo = strF.toUpperCase(locale).compareTo(y52.f(str2.charAt(i2)).toUpperCase(locale));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            i++;
        }
        return length - length2;
    }
}
