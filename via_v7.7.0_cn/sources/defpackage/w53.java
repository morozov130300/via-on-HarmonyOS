package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class w53 extends s53 {

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a implements fv2 {
        public final /* synthetic */ CharSequence a;

        public a(CharSequence charSequence) {
            this.a = charSequence;
        }

        @Override // defpackage.fv2
        public Iterator iterator() {
            return new xl1(this.a);
        }
    }

    public static /* synthetic */ boolean A0(CharSequence charSequence, char c, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return y0(charSequence, c, z);
    }

    public static /* synthetic */ boolean B0(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return z0(charSequence, charSequence2, z);
    }

    public static final String C0(CharSequence charSequence, qh1 qh1Var) {
        charSequence.getClass();
        qh1Var.getClass();
        return charSequence.subSequence(qh1Var.p().intValue(), qh1Var.o().intValue() + 1).toString();
    }

    public static String D0(String str, char c, String str2) {
        str.getClass();
        str2.getClass();
        int iV = V(str, c, 0, false, 6, null);
        return iV == -1 ? str2 : str.substring(iV + 1, str.length());
    }

    public static final String E0(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        int iW = W(str, str2, 0, false, 6, null);
        return iW == -1 ? str3 : str.substring(iW + str2.length(), str.length());
    }

    public static /* synthetic */ String F0(String str, char c, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return D0(str, c, str2);
    }

    public static /* synthetic */ String G0(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return E0(str, str2, str3);
    }

    public static final String H0(String str, char c, String str2) {
        str.getClass();
        str2.getClass();
        int iC0 = c0(str, c, 0, false, 6, null);
        return iC0 == -1 ? str2 : str.substring(iC0 + 1, str.length());
    }

    public static final boolean I(CharSequence charSequence, char c, boolean z) {
        charSequence.getClass();
        return V(charSequence, c, 0, z, 2, null) >= 0;
    }

    public static /* synthetic */ String I0(String str, char c, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return H0(str, c, str2);
    }

    public static final boolean J(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        if (charSequence2 instanceof String) {
            return W(charSequence, (String) charSequence2, 0, z, 2, null) >= 0;
        }
        return U(charSequence, charSequence2, 0, charSequence.length(), z, false, 16, null) >= 0;
    }

    public static final String J0(String str, char c, String str2) {
        str.getClass();
        str2.getClass();
        int iV = V(str, c, 0, false, 6, null);
        return iV == -1 ? str2 : str.substring(0, iV);
    }

    public static /* synthetic */ boolean K(CharSequence charSequence, char c, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return I(charSequence, c, z);
    }

    public static /* synthetic */ String K0(String str, char c, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return J0(str, c, str2);
    }

    public static /* synthetic */ boolean L(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return J(charSequence, charSequence2, z);
    }

    public static String L0(String str, char c, String str2) {
        str.getClass();
        str2.getClass();
        int iC0 = c0(str, c, 0, false, 6, null);
        return iC0 == -1 ? str2 : str.substring(0, iC0);
    }

    public static final boolean M(CharSequence charSequence, char c, boolean z) {
        charSequence.getClass();
        return charSequence.length() > 0 && jx.f(charSequence.charAt(Q(charSequence)), c, z);
    }

    public static CharSequence M0(CharSequence charSequence) {
        charSequence.getClass();
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zD = kotlin.text.a.d(charSequence.charAt(!z ? i : length));
            if (z) {
                if (!zD) {
                    break;
                }
                length--;
            } else if (zD) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    public static final boolean N(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        return (!z && (charSequence instanceof String) && (charSequence2 instanceof String)) ? s53.u((String) charSequence, (String) charSequence2, false, 2, null) : o0(charSequence, charSequence.length() - charSequence2.length(), charSequence2, 0, charSequence2.length(), z);
    }

    public static String N0(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        str.getClass();
        cArr.getClass();
        int length = str.length() - 1;
        if (length < 0) {
            charSequenceSubSequence = "";
            break;
        }
        while (true) {
            int i = length - 1;
            if (!c7.m(cArr, str.charAt(length))) {
                charSequenceSubSequence = str.subSequence(0, length + 1);
                break;
            }
            if (i < 0) {
                charSequenceSubSequence = "";
                break;
            }
            length = i;
        }
        return charSequenceSubSequence.toString();
    }

    public static /* synthetic */ boolean O(CharSequence charSequence, char c, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return M(charSequence, c, z);
    }

    public static CharSequence O0(CharSequence charSequence) {
        charSequence.getClass();
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            if (!kotlin.text.a.d(charSequence.charAt(i))) {
                return charSequence.subSequence(i, charSequence.length());
            }
        }
        return "";
    }

    public static /* synthetic */ boolean P(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return N(charSequence, charSequence2, z);
    }

    public static String P0(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        str.getClass();
        cArr.getClass();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!c7.m(cArr, str.charAt(i))) {
                charSequenceSubSequence = str.subSequence(i, str.length());
                return charSequenceSubSequence.toString();
            }
        }
        charSequenceSubSequence = "";
        return charSequenceSubSequence.toString();
    }

    public static int Q(CharSequence charSequence) {
        charSequence.getClass();
        return charSequence.length() - 1;
    }

    public static final int R(CharSequence charSequence, char c, int i, boolean z) {
        charSequence.getClass();
        return (z || !(charSequence instanceof String)) ? X(charSequence, new char[]{c}, i, z) : ((String) charSequence).indexOf(c, i);
    }

    public static int S(CharSequence charSequence, String str, int i, boolean z) {
        charSequence.getClass();
        str.getClass();
        return (z || !(charSequence instanceof String)) ? U(charSequence, str, i, charSequence.length(), z, false, 16, null) : ((String) charSequence).indexOf(str, i);
    }

    public static final int T(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        oh1 qh1Var = !z2 ? new qh1(tc2.a(i, 0), tc2.b(i2, charSequence.length())) : tc2.d(tc2.b(i, Q(charSequence)), tc2.a(i2, 0));
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int iC = qh1Var.c();
            int iF = qh1Var.f();
            int iG = qh1Var.g();
            if ((iG <= 0 || iC > iF) && (iG >= 0 || iF > iC)) {
                return -1;
            }
            int i3 = iC;
            while (true) {
                String str = (String) charSequence2;
                boolean z3 = z;
                if (s53.w(str, 0, (String) charSequence, i3, str.length(), z3)) {
                    return i3;
                }
                if (i3 == iF) {
                    return -1;
                }
                i3 += iG;
                z = z3;
            }
        } else {
            boolean z4 = z;
            int iC2 = qh1Var.c();
            int iF2 = qh1Var.f();
            int iG2 = qh1Var.g();
            if ((iG2 <= 0 || iC2 > iF2) && (iG2 >= 0 || iF2 > iC2)) {
                return -1;
            }
            int i4 = iC2;
            while (true) {
                boolean z5 = z4;
                CharSequence charSequence3 = charSequence;
                CharSequence charSequence4 = charSequence2;
                z4 = z5;
                if (o0(charSequence4, 0, charSequence3, i4, charSequence2.length(), z5)) {
                    return i4;
                }
                if (i4 == iF2) {
                    return -1;
                }
                i4 += iG2;
                charSequence2 = charSequence4;
                charSequence = charSequence3;
            }
        }
    }

    public static /* synthetic */ int U(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2, int i3, Object obj) {
        return T(charSequence, charSequence2, i, i2, z, (i3 & 16) != 0 ? false : z2);
    }

    public static /* synthetic */ int V(CharSequence charSequence, char c, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return R(charSequence, c, i, z);
    }

    public static /* synthetic */ int W(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return S(charSequence, str, i, z);
    }

    public static final int X(CharSequence charSequence, char[] cArr, int i, boolean z) {
        charSequence.getClass();
        cArr.getClass();
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(c7.w(cArr), i);
        }
        int iA = tc2.a(i, 0);
        int iQ = Q(charSequence);
        if (iA > iQ) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(iA);
            for (char c : cArr) {
                if (jx.f(c, cCharAt, z)) {
                    return iA;
                }
            }
            if (iA == iQ) {
                return -1;
            }
            iA++;
        }
    }

    public static /* synthetic */ int Y(CharSequence charSequence, char[] cArr, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return X(charSequence, cArr, i, z);
    }

    public static boolean Z(CharSequence charSequence) {
        charSequence.getClass();
        for (int i = 0; i < charSequence.length(); i++) {
            if (!kotlin.text.a.d(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static final int a0(CharSequence charSequence, char c, int i, boolean z) {
        charSequence.getClass();
        return (z || !(charSequence instanceof String)) ? e0(charSequence, new char[]{c}, i, z) : ((String) charSequence).lastIndexOf(c, i);
    }

    public static final int b0(CharSequence charSequence, String str, int i, boolean z) {
        charSequence.getClass();
        str.getClass();
        return (z || !(charSequence instanceof String)) ? T(charSequence, str, i, 0, z, true) : ((String) charSequence).lastIndexOf(str, i);
    }

    public static /* synthetic */ int c0(CharSequence charSequence, char c, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = Q(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return a0(charSequence, c, i, z);
    }

    public static /* synthetic */ int d0(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = Q(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return b0(charSequence, str, i, z);
    }

    public static final int e0(CharSequence charSequence, char[] cArr, int i, boolean z) {
        charSequence.getClass();
        cArr.getClass();
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(c7.w(cArr), i);
        }
        for (int iB = tc2.b(i, Q(charSequence)); -1 < iB; iB--) {
            char cCharAt = charSequence.charAt(iB);
            for (char c : cArr) {
                if (jx.f(c, cCharAt, z)) {
                    return iB;
                }
            }
        }
        return -1;
    }

    public static fv2 f0(CharSequence charSequence) {
        charSequence.getClass();
        return new a(charSequence);
    }

    public static final List g0(CharSequence charSequence) {
        charSequence.getClass();
        return pv2.A(f0(charSequence));
    }

    public static final CharSequence h0(CharSequence charSequence, int i, char c) {
        charSequence.getClass();
        if (i < 0) {
            u53.a("Desired length ", i, " is less than zero.");
            return null;
        }
        if (i <= charSequence.length()) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb = new StringBuilder(i);
        sb.append(charSequence);
        int length = i - charSequence.length();
        int i2 = 1;
        if (1 <= length) {
            while (true) {
                sb.append(c);
                if (i2 == length) {
                    break;
                }
                i2++;
            }
        }
        return sb;
    }

    public static String i0(String str, int i, char c) {
        str.getClass();
        return h0(str, i, c).toString();
    }

    public static final CharSequence j0(CharSequence charSequence, int i, char c) {
        charSequence.getClass();
        if (i < 0) {
            u53.a("Desired length ", i, " is less than zero.");
            return null;
        }
        if (i <= charSequence.length()) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb = new StringBuilder(i);
        int length = i - charSequence.length();
        int i2 = 1;
        if (1 <= length) {
            while (true) {
                sb.append(c);
                if (i2 == length) {
                    break;
                }
                i2++;
            }
        }
        sb.append(charSequence);
        return sb;
    }

    public static String k0(String str, int i, char c) {
        str.getClass();
        return j0(str, i, c).toString();
    }

    public static final fv2 l0(CharSequence charSequence, final char[] cArr, int i, final boolean z, int i2) {
        u0(i2);
        return new gi0(charSequence, i, i2, new m71() { // from class: v53
            @Override // defpackage.m71
            public final Object invoke(Object obj, Object obj2) {
                return w53.n0(cArr, z, (CharSequence) obj, ((Integer) obj2).intValue());
            }
        });
    }

    public static /* synthetic */ fv2 m0(CharSequence charSequence, char[] cArr, int i, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return l0(charSequence, cArr, i, z, i2);
    }

    public static final Pair n0(char[] cArr, boolean z, CharSequence charSequence, int i) {
        charSequence.getClass();
        int iX = X(charSequence, cArr, i, z);
        if (iX < 0) {
            return null;
        }
        return zg3.a(Integer.valueOf(iX), 1);
    }

    public static final boolean o0(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!jx.f(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    public static String p0(String str, CharSequence charSequence) {
        str.getClass();
        charSequence.getClass();
        return B0(str, charSequence, false, 2, null) ? str.substring(charSequence.length()) : str;
    }

    public static CharSequence q0(CharSequence charSequence, int i, int i2) {
        charSequence.getClass();
        if (i2 < i) {
            t53.a("End index (", i2, ") is less than start index (", i);
            return null;
        }
        if (i2 == i) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb = new StringBuilder(charSequence.length() - (i2 - i));
        sb.append(charSequence, 0, i);
        sb.append(charSequence, i2, charSequence.length());
        return sb;
    }

    public static String r0(String str, CharSequence charSequence) {
        str.getClass();
        charSequence.getClass();
        return P(str, charSequence, false, 2, null) ? str.substring(0, str.length() - charSequence.length()) : str;
    }

    public static String s0(String str, CharSequence charSequence, CharSequence charSequence2) {
        str.getClass();
        charSequence.getClass();
        charSequence2.getClass();
        return (str.length() >= charSequence.length() + charSequence2.length() && B0(str, charSequence, false, 2, null) && P(str, charSequence2, false, 2, null)) ? str.substring(charSequence.length(), str.length() - charSequence2.length()) : str;
    }

    public static CharSequence t0(CharSequence charSequence, int i, int i2, CharSequence charSequence2) {
        charSequence.getClass();
        charSequence2.getClass();
        if (i2 < i) {
            t53.a("End index (", i2, ") is less than start index (", i);
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence, 0, i);
        sb.append(charSequence2);
        sb.append(charSequence, i2, charSequence.length());
        return sb;
    }

    public static final void u0(int i) {
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i).toString());
    }

    public static final List v0(CharSequence charSequence, char[] cArr, boolean z, int i) {
        charSequence.getClass();
        cArr.getClass();
        if (cArr.length == 1) {
            return w0(charSequence, String.valueOf(cArr[0]), z, i);
        }
        Iterable iterableL = pv2.l(m0(charSequence, cArr, 0, z, i, 2, null));
        ArrayList arrayList = new ArrayList(mz.o(iterableL, 10));
        Iterator it = iterableL.iterator();
        while (it.hasNext()) {
            arrayList.add(C0(charSequence, (qh1) it.next()));
        }
        return arrayList;
    }

    public static final List w0(CharSequence charSequence, String str, boolean z, int i) {
        u0(i);
        int length = 0;
        int iS = S(charSequence, str, 0, z);
        if (iS == -1 || i == 1) {
            return kz.e(charSequence.toString());
        }
        boolean z2 = i > 0;
        ArrayList arrayList = new ArrayList(z2 ? tc2.b(i, 10) : 10);
        do {
            arrayList.add(charSequence.subSequence(length, iS).toString());
            length = str.length() + iS;
            if (z2 && arrayList.size() == i - 1) {
                break;
            }
            iS = S(charSequence, str, length, z);
        } while (iS != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static /* synthetic */ List x0(CharSequence charSequence, char[] cArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return v0(charSequence, cArr, z, i);
    }

    public static final boolean y0(CharSequence charSequence, char c, boolean z) {
        charSequence.getClass();
        return charSequence.length() > 0 && jx.f(charSequence.charAt(0), c, z);
    }

    public static final boolean z0(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        return (!z && (charSequence instanceof String) && (charSequence2 instanceof String)) ? s53.G((String) charSequence, (String) charSequence2, false, 2, null) : o0(charSequence, 0, charSequence2, 0, charSequence2.length(), z);
    }
}
