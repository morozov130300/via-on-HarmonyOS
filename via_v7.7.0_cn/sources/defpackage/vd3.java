package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class vd3 {
    public static vd3 b;
    public final HashMap a = new HashMap();

    public static vd3 c() {
        vd3 vd3Var = b;
        if (vd3Var != null) {
            return vd3Var;
        }
        vd3 vd3Var2 = new vd3();
        b = vd3Var2;
        return vd3Var2;
    }

    public boolean a(String str) {
        String strB = b(str);
        return (strB == null || strB.isEmpty() || !this.a.containsKey(strB)) ? false : true;
    }

    public final String b(String str) {
        int iIndexOf;
        int iMin;
        if (str == null || str.length() < 3 || (iIndexOf = str.indexOf("://")) <= 0) {
            return "";
        }
        if (iIndexOf > 12 && "view-source:".equalsIgnoreCase(str.substring(0, 12))) {
            return "S";
        }
        if (iIndexOf == 4 && "file".equalsIgnoreCase(str.substring(0, iIndexOf))) {
            iMin = str.lastIndexOf(63);
            if (iMin < 0) {
                iMin = str.length();
            }
        } else {
            int i = iIndexOf + 3;
            int iIndexOf2 = str.indexOf(47, i);
            if (iIndexOf2 < 0) {
                iIndexOf2 = str.indexOf(63, i);
            }
            if (iIndexOf2 < 0) {
                iIndexOf2 = str.length();
            }
            iMin = Math.min(iIndexOf2, iIndexOf + 128);
        }
        return str.substring(iIndexOf + 3, iMin);
    }

    public int d(String str, int i) {
        Integer num;
        String strB = b(str);
        return (strB == null || strB.isEmpty() || this.a.isEmpty() || (num = (Integer) this.a.get(strB)) == null) ? i : num.intValue();
    }

    public void e(String str) {
        String strB = b(str);
        if (strB == null || strB.isEmpty() || this.a.isEmpty()) {
            return;
        }
        this.a.remove(strB);
    }

    public void f(String str, int i) {
        String strB = b(str);
        if (strB == null || strB.isEmpty()) {
            return;
        }
        this.a.put(strB, Integer.valueOf(i));
    }
}
