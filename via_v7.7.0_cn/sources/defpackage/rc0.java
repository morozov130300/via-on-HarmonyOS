package defpackage;

import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.database.CursorWindow;
import android.os.Build;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class rc0 {
    public static void a(Cursor cursor, int i) {
        if (Build.VERSION.SDK_INT < 28 || !(cursor instanceof AbstractWindowedCursor)) {
            return;
        }
        qc0.a();
        ((AbstractWindowedCursor) cursor).setWindow(pc0.a("test", i));
    }

    public static void b(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            return;
        }
        try {
            Field declaredField = CursorWindow.class.getDeclaredField("sCursorWindowSize");
            declaredField.setAccessible(true);
            declaredField.set(null, Integer.valueOf(i));
        } catch (Exception e) {
            he3.j(e);
        }
    }

    public static String c(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        int length = str.length();
        StringBuilder sb = null;
        int i = 0;
        while (i < length) {
            int iCodePointAt = str.codePointAt(i);
            int iCharCount = Character.charCount(iCodePointAt);
            if (iCodePointAt == 95 || iCodePointAt == 37) {
                if (sb == null) {
                    sb = new StringBuilder();
                    sb.append(str.substring(0, i));
                }
                sb.append('\\');
                sb.appendCodePoint(iCodePointAt);
            } else if (sb != null) {
                sb.appendCodePoint(iCodePointAt);
            }
            i += iCharCount;
        }
        if (sb == null) {
            return null;
        }
        return sb.toString();
    }

    public static m22 d(String str, String str2, String str3) {
        String str4;
        String[] strArr;
        if (str == null || str.isEmpty()) {
            return null;
        }
        String strC = c(str);
        String str5 = strC == null ? "" : " escape '\\'";
        if (strC != null) {
            str = strC;
        }
        if (sj3.a.u(str)) {
            str4 = str3 + " like ?" + str5;
            strArr = new String[]{str.concat("%")};
        } else {
            String str6 = "%_" + str + "%";
            str4 = str3 + " like ?" + str5 + " or " + str2 + " like ?" + str5 + " or " + str2 + " like ?" + str5;
            strArr = new String[]{str6, str6, str.concat("%")};
        }
        return new m22(str4, strArr);
    }

    public static String e(int i) {
        if (i <= 0) {
            py1.a("count can smaller than 0");
            return null;
        }
        StringBuilder sb = new StringBuilder("(?");
        int i2 = i - 1;
        while (true) {
            int i3 = i2 - 1;
            if (i2 <= 0) {
                sb.append(")");
                return sb.toString();
            }
            sb.append(", ?");
            i2 = i3;
        }
    }

    public static String[] f(String str) {
        String strSubstring;
        String str2 = null;
        if (str == null || str.isEmpty()) {
            di2.a("seed can not be null");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        int iIndexOf = str.indexOf("://");
        int iIndexOf2 = iIndexOf > 0 ? str.indexOf(47, iIndexOf + 3) : -1;
        if (iIndexOf > 0 && str.charAt(str.length() - 1) == '/' && iIndexOf2 == str.length() - 1) {
            strSubstring = str.substring(0, str.length() - 1);
            arrayList.add(strSubstring);
        } else {
            strSubstring = null;
        }
        if (iIndexOf > 0) {
            int i = iIndexOf + 3;
            if (str.indexOf("xn--", i) > 0) {
                int length = iIndexOf2 >= 0 ? iIndexOf2 : str.length();
                str2 = str.substring(0, i) + yv0.g(str.substring(i, length)) + str.substring(length);
                arrayList.add(str2);
                if (strSubstring != null) {
                    arrayList.add(str2.substring(0, str2.length() - 1));
                }
            }
        }
        if (iIndexOf2 > 0 && strSubstring == null) {
            String strSubstring2 = str.substring(iIndexOf2);
            if (strSubstring2.indexOf(37) >= 0) {
                arrayList.add(str.substring(0, iIndexOf2) + yv0.h(strSubstring2));
                if (str2 != null) {
                    arrayList.add(str2.substring(0, str2.indexOf(47, iIndexOf + 3)) + yv0.h(strSubstring2));
                }
            }
        }
        String[] strArr = new String[arrayList.size()];
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            strArr[i2] = (String) arrayList.get(i2);
        }
        return strArr;
    }
}
