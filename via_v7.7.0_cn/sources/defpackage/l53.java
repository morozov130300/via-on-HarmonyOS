package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.text.a;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class l53 extends i53 {
    public static final y61 d(final String str) {
        return str.length() == 0 ? new y61() { // from class: j53
            @Override // defpackage.y61
            public final Object invoke(Object obj) {
                return l53.e((String) obj);
            }
        } : new y61() { // from class: k53
            @Override // defpackage.y61
            public final Object invoke(Object obj) {
                return l53.f(str, (String) obj);
            }
        };
    }

    public static final String e(String str) {
        str.getClass();
        return str;
    }

    public static final String f(String str, String str2) {
        str2.getClass();
        return str + str2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0019  */
    /* JADX WARN: Code duplicated, block: B:13:0x001e A[RETURN] */
    public static final int g(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            if (!a.d(str.charAt(i))) {
                if (i == -1) {
                    return str.length();
                }
                return i;
            }
            i++;
        }
        i = -1;
        if (i == -1) {
            return str.length();
        }
        return i;
    }

    public static final String h(String str, String str2) {
        String str3;
        str.getClass();
        str2.getClass();
        List listG0 = w53.g0(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listG0) {
            if (!w53.Z((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(mz.o(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            arrayList2.add(Integer.valueOf(g((String) obj2)));
        }
        Integer num = (Integer) tz.T(arrayList2);
        int iIntValue = num != null ? num.intValue() : 0;
        int length = str.length() + (str2.length() * listG0.size());
        y61 y61VarD = d(str2);
        int iJ = lz.j(listG0);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : listG0) {
            int i3 = i + 1;
            if (i < 0) {
                lz.n();
            }
            String str4 = (String) obj3;
            if ((i == 0 || i == iJ) && w53.Z(str4)) {
                str4 = null;
            } else {
                String strS0 = a63.S0(str4, iIntValue);
                if (strS0 != null && (str3 = (String) y61VarD.invoke(strS0)) != null) {
                    str4 = str3;
                }
            }
            if (str4 != null) {
                arrayList3.add(str4);
            }
            i = i3;
        }
        return ((StringBuilder) tz.M(arrayList3, new StringBuilder(length), (124 & 2) != 0 ? ", " : "\n", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null)).toString();
    }

    public static String i(String str) {
        str.getClass();
        return h(str, "");
    }
}
