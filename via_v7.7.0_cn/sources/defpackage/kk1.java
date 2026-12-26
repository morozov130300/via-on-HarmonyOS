package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class kk1 {
    public final String[] a;
    public final boolean b;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends e62 {
        @Override // defpackage.e62
        public Map c() {
            HashMap map = new HashMap();
            map.put("长按", new String[]{"CHANG", "AN"});
            map.put("调试", new String[]{"TIAO", "SHI"});
            map.put("弹出", new String[]{"TAN", "CHU"});
            map.put("收藏", new String[]{"SHOU", "CANG"});
            map.put("隐藏", new String[]{"YIN", "CANG"});
            map.put("重置", new String[]{"CHONG", "ZHI"});
            return map;
        }
    }

    static {
        y52.a(new a());
    }

    public kk1(String[] strArr, boolean z) {
        this.a = strArr;
        this.b = z;
    }

    public static void a(Set set, String str, boolean z) {
        int i;
        int i2;
        if (str == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i3 = -1;
        boolean z2 = false;
        for (int i4 = 0; i4 < str.length(); i4++) {
            char cCharAt = str.charAt(i4);
            boolean zE = y52.e(cCharAt);
            if (zE || !Character.isLetterOrDigit(cCharAt)) {
                if (i3 >= 0) {
                    arrayList.add(str.substring(i3, i4).toLowerCase(Locale.ROOT));
                    i3 = -1;
                }
                if (zE) {
                    arrayList.add(String.valueOf(cCharAt));
                    z2 = true;
                }
            } else {
                if (i3 >= 0 && Character.isUpperCase(cCharAt)) {
                    char cCharAt2 = str.charAt(i4 - 1);
                    if (Character.isLowerCase(cCharAt2) || (Character.isUpperCase(cCharAt2) && (i2 = i4 + 1) < str.length() && Character.isLowerCase(str.charAt(i2)))) {
                        arrayList.add(str.substring(i3, i4).toLowerCase(Locale.ROOT));
                        i3 = i4;
                    }
                }
                if (i3 < 0) {
                    i3 = i4;
                }
            }
        }
        if (i3 >= 0) {
            arrayList.add(str.substring(i3).toLowerCase(Locale.ROOT));
        }
        if (arrayList.isEmpty()) {
            return;
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        set.add(new kk1(strArr, z));
        if (z2) {
            String[] strArr2 = (String[]) strArr.clone();
            int i5 = 0;
            while (i5 < strArr.length) {
                if (b(strArr[i5])) {
                    StringBuilder sb = new StringBuilder();
                    int i6 = i5;
                    while (true) {
                        i = i6 + 1;
                        sb.append(strArr[i6]);
                        if (i >= strArr.length || !b(strArr[i])) {
                            break;
                        } else {
                            i6 = i;
                        }
                    }
                    String[] strArrSplit = bx2.h(y52.g(sb.toString(), " ")).split(" ");
                    System.arraycopy(strArrSplit, 0, strArr2, i5, strArrSplit.length);
                    i5 = i;
                } else {
                    i5++;
                }
            }
            set.add(new kk1(strArr2, z));
        }
    }

    public static boolean b(String str) {
        return str.length() == 1 && y52.e(str.charAt(0));
    }

    public boolean c(String str) {
        if (str.isEmpty()) {
            return false;
        }
        for (int i = 0; i < this.a.length; i++) {
            int i2 = 0;
            for (int i3 = i; i3 < this.a.length; i3++) {
                if (this.b && d(i3, str, i2)) {
                    return true;
                }
                String str2 = this.a[i3];
                int iMin = Math.min(str2.length(), str.length() - i2);
                if (!str2.regionMatches(0, str, i2, iMin)) {
                    break;
                }
                i2 += iMin;
                if (i2 == str.length()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean d(int i, String str, int i2) {
        if (str.length() - i2 > this.a.length - i) {
            return false;
        }
        while (i2 < str.length()) {
            if (this.a[i].charAt(0) != str.charAt(i2)) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kk1)) {
            return false;
        }
        kk1 kk1Var = (kk1) obj;
        return this.b == kk1Var.b && Arrays.equals(this.a, kk1Var.a);
    }

    public int hashCode() {
        return (Arrays.hashCode(this.a) * 31) + (this.b ? 1 : 0);
    }
}
