package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class zg1 implements vg1 {
    public static final Pattern i = Pattern.compile("^[!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]");
    public static final Pattern j = Pattern.compile("^(?:<[A-Za-z][A-Za-z0-9-]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)*\\s*/?>|</[A-Za-z][A-Za-z0-9-]*\\s*[>]|<!---->|<!--(?:-?[^>-])(?:-?[^-])*-->|[<][?].*?[?][>]|<![A-Z]+\\s+[^>]*>|<!\\[CDATA\\[[\\s\\S]*?\\]\\]>)", 2);
    public static final Pattern k = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");
    public static final Pattern l = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);
    public static final Pattern m = Pattern.compile("`+");
    public static final Pattern n = Pattern.compile("^`+");
    public static final Pattern o = Pattern.compile("^<([a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?(?:\\.[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?)*)>");
    public static final Pattern p = Pattern.compile("^<[a-zA-Z][a-zA-Z0-9.+-]{1,31}:[^<>\u0000- ]*>");
    public static final Pattern q = Pattern.compile("^ *(?:\n *)?");
    public static final Pattern r = Pattern.compile("^[\\p{Zs}\t\r\n\f]");
    public static final Pattern s = Pattern.compile("\\s+");
    public static final Pattern t = Pattern.compile(" *$");
    public final BitSet a;
    public final BitSet b;
    public final Map c;
    public final wg1 d;
    public String e;
    public int f;
    public hi0 g;
    public vj h;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class a {
        public final int a;
        public final boolean b;
        public final boolean c;

        public a(int i, boolean z, boolean z2) {
            this.a = i;
            this.c = z;
            this.b = z2;
        }
    }

    public zg1(wg1 wg1Var) {
        Map mapF = f(wg1Var.b());
        this.c = mapF;
        BitSet bitSetE = e(mapF.keySet());
        this.b = bitSetE;
        this.a = g(bitSetE);
        this.d = wg1Var;
    }

    public static void c(char c, ii0 ii0Var, Map map) {
        if (((ii0) map.put(Character.valueOf(c), ii0Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void d(Iterable iterable, Map map) {
        p43 p43Var;
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            ii0 ii0Var = (ii0) it.next();
            char cE = ii0Var.e();
            char c = ii0Var.c();
            if (cE == c) {
                ii0 ii0Var2 = (ii0) map.get(Character.valueOf(cE));
                if (ii0Var2 == null || ii0Var2.e() != ii0Var2.c()) {
                    c(cE, ii0Var, map);
                } else {
                    if (ii0Var2 instanceof p43) {
                        p43Var = (p43) ii0Var2;
                    } else {
                        p43 p43Var2 = new p43(cE);
                        p43Var2.f(ii0Var2);
                        p43Var = p43Var2;
                    }
                    p43Var.f(ii0Var);
                    map.put(Character.valueOf(cE), p43Var);
                }
            } else {
                c(cE, ii0Var, map);
                c(c, ii0Var, map);
            }
        }
    }

    public static BitSet e(Set set) {
        BitSet bitSet = new BitSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            bitSet.set(((Character) it.next()).charValue());
        }
        return bitSet;
    }

    public static Map f(List list) {
        HashMap map = new HashMap();
        d(Arrays.asList(new e7(), new sh3()), map);
        d(list, map);
        return map;
    }

    public static BitSet g(BitSet bitSet) {
        BitSet bitSet2 = new BitSet();
        bitSet2.or(bitSet);
        bitSet2.set(10);
        bitSet2.set(96);
        bitSet2.set(91);
        bitSet2.set(93);
        bitSet2.set(92);
        bitSet2.set(33);
        bitSet2.set(60);
        bitSet2.set(38);
        return bitSet2;
    }

    public final qu1 A() {
        int i2 = this.f;
        int length = this.e.length();
        while (true) {
            int i3 = this.f;
            if (i3 == length || this.a.get(this.e.charAt(i3))) {
                break;
            }
            this.f++;
        }
        int i4 = this.f;
        if (i2 != i4) {
            return M(this.e, i2, i4);
        }
        return null;
    }

    public final char B() {
        if (this.f < this.e.length()) {
            return this.e.charAt(this.f);
        }
        return (char) 0;
    }

    public final void C(hi0 hi0Var) {
        boolean z;
        HashMap map = new HashMap();
        hi0 hi0Var2 = this.g;
        while (hi0Var2 != null) {
            hi0 hi0Var3 = hi0Var2.e;
            if (hi0Var3 == hi0Var) {
                break;
            } else {
                hi0Var2 = hi0Var3;
            }
        }
        while (hi0Var2 != null) {
            char c = hi0Var2.b;
            ii0 ii0Var = (ii0) this.c.get(Character.valueOf(c));
            if (!hi0Var2.d || ii0Var == null) {
                hi0Var2 = hi0Var2.f;
            } else {
                char cE = ii0Var.e();
                hi0 hi0Var4 = hi0Var2.e;
                int iA = 0;
                boolean z2 = false;
                while (true) {
                    if (hi0Var4 == null || hi0Var4 == hi0Var || hi0Var4 == map.get(Character.valueOf(c))) {
                        z = z2;
                        z2 = false;
                        break;
                    }
                    if (hi0Var4.c && hi0Var4.b == cE) {
                        iA = ii0Var.a(hi0Var4, hi0Var2);
                        z2 = true;
                        if (iA > 0) {
                            z = true;
                            break;
                        }
                    }
                    hi0Var4 = hi0Var4.e;
                }
                if (z2) {
                    fc3 fc3Var = hi0Var4.a;
                    fc3 fc3Var2 = hi0Var2.a;
                    hi0Var4.g -= iA;
                    hi0Var2.g -= iA;
                    fc3Var.n(fc3Var.m().substring(0, fc3Var.m().length() - iA));
                    fc3Var2.n(fc3Var2.m().substring(0, fc3Var2.m().length() - iA));
                    G(hi0Var4, hi0Var2);
                    k(fc3Var, fc3Var2);
                    ii0Var.b(fc3Var, fc3Var2, iA);
                    if (hi0Var4.g == 0) {
                        E(hi0Var4);
                    }
                    if (hi0Var2.g == 0) {
                        hi0 hi0Var5 = hi0Var2.f;
                        E(hi0Var2);
                        hi0Var2 = hi0Var5;
                    }
                } else {
                    if (!z) {
                        map.put(Character.valueOf(c), hi0Var2.e);
                        if (!hi0Var2.c) {
                            F(hi0Var2);
                        }
                    }
                    hi0Var2 = hi0Var2.f;
                }
            }
        }
        while (true) {
            hi0 hi0Var6 = this.g;
            if (hi0Var6 == null || hi0Var6 == hi0Var) {
                return;
            } else {
                F(hi0Var6);
            }
        }
    }

    public final void D(hi0 hi0Var) {
        hi0 hi0Var2 = hi0Var.e;
        if (hi0Var2 != null) {
            hi0Var2.f = hi0Var.f;
        }
        hi0 hi0Var3 = hi0Var.f;
        if (hi0Var3 == null) {
            this.g = hi0Var2;
        } else {
            hi0Var3.e = hi0Var2;
        }
    }

    public final void E(hi0 hi0Var) {
        hi0Var.a.l();
        D(hi0Var);
    }

    public final void F(hi0 hi0Var) {
        D(hi0Var);
    }

    public final void G(hi0 hi0Var, hi0 hi0Var2) {
        hi0 hi0Var3 = hi0Var2.e;
        while (hi0Var3 != null && hi0Var3 != hi0Var) {
            hi0 hi0Var4 = hi0Var3.e;
            F(hi0Var3);
            hi0Var3 = hi0Var4;
        }
    }

    public final void H() {
        this.h = this.h.d;
    }

    public void I(String str) {
        this.e = str;
        this.f = 0;
        this.g = null;
        this.h = null;
    }

    public final a J(ii0 ii0Var, char c) {
        boolean z;
        int i2 = this.f;
        boolean z2 = false;
        int i3 = 0;
        while (B() == c) {
            i3++;
            this.f++;
        }
        if (i3 < ii0Var.d()) {
            this.f = i2;
            return null;
        }
        String strSubstring = i2 == 0 ? "\n" : this.e.substring(i2 - 1, i2);
        char cB = B();
        String strValueOf = cB != 0 ? String.valueOf(cB) : "\n";
        Pattern pattern = i;
        boolean zMatches = pattern.matcher(strSubstring).matches();
        Pattern pattern2 = r;
        boolean zMatches2 = pattern2.matcher(strSubstring).matches();
        boolean zMatches3 = pattern.matcher(strValueOf).matches();
        boolean zMatches4 = pattern2.matcher(strValueOf).matches();
        boolean z3 = !zMatches4 && (!zMatches3 || zMatches2 || zMatches);
        boolean z4 = !zMatches2 && (!zMatches || zMatches4 || zMatches3);
        if (c == '_') {
            z = z3 && (!z4 || zMatches);
            if (z4 && (!z3 || zMatches3)) {
                z2 = true;
            }
        } else {
            boolean z5 = z3 && c == ii0Var.e();
            if (z4 && c == ii0Var.c()) {
                z2 = true;
            }
            z = z5;
        }
        this.f = i2;
        return new a(i3, z, z2);
    }

    public final void K() {
        h(q);
    }

    public final fc3 L(String str) {
        return new fc3(str);
    }

    public final fc3 M(String str, int i2, int i3) {
        return new fc3(str.substring(i2, i3));
    }

    @Override // defpackage.vg1
    public void a(String str, qu1 qu1Var) {
        I(str.trim());
        qu1 qu1VarU = null;
        while (true) {
            qu1VarU = u(qu1VarU);
            if (qu1VarU == null) {
                C(null);
                i(qu1Var);
                return;
            }
            qu1Var.b(qu1VarU);
        }
    }

    public final void b(vj vjVar) {
        vj vjVar2 = this.h;
        if (vjVar2 != null) {
            vjVar2.g = true;
        }
        this.h = vjVar;
    }

    public final String h(Pattern pattern) {
        if (this.f >= this.e.length()) {
            return null;
        }
        Matcher matcher = pattern.matcher(this.e);
        matcher.region(this.f, this.e.length());
        if (!matcher.find()) {
            return null;
        }
        this.f = matcher.end();
        return matcher.group();
    }

    public final void i(qu1 qu1Var) {
        if (qu1Var.c() == qu1Var.d()) {
            return;
        }
        l(qu1Var.c(), qu1Var.d());
    }

    public final void j(fc3 fc3Var, fc3 fc3Var2, int i2) {
        if (fc3Var == null || fc3Var2 == null || fc3Var == fc3Var2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i2);
        sb.append(fc3Var.m());
        qu1 qu1VarE = fc3Var.e();
        qu1 qu1VarE2 = fc3Var2.e();
        while (qu1VarE != qu1VarE2) {
            sb.append(((fc3) qu1VarE).m());
            qu1 qu1VarE3 = qu1VarE.e();
            qu1VarE.l();
            qu1VarE = qu1VarE3;
        }
        fc3Var.n(sb.toString());
    }

    public final void k(qu1 qu1Var, qu1 qu1Var2) {
        if (qu1Var == qu1Var2 || qu1Var.e() == qu1Var2) {
            return;
        }
        l(qu1Var.e(), qu1Var2.g());
    }

    public final void l(qu1 qu1Var, qu1 qu1Var2) {
        fc3 fc3Var = null;
        fc3 fc3Var2 = null;
        int length = 0;
        while (qu1Var != null) {
            if (qu1Var instanceof fc3) {
                fc3Var2 = (fc3) qu1Var;
                if (fc3Var == null) {
                    fc3Var = fc3Var2;
                }
                length += fc3Var2.m().length();
            } else {
                j(fc3Var, fc3Var2, length);
                fc3Var = null;
                fc3Var2 = null;
                length = 0;
            }
            if (qu1Var == qu1Var2) {
                break;
            } else {
                qu1Var = qu1Var.e();
            }
        }
        j(fc3Var, fc3Var2, length);
    }

    public final qu1 m() {
        String strH = h(o);
        if (strH != null) {
            String strSubstring = strH.substring(1, strH.length() - 1);
            yl1 yl1Var = new yl1("mailto:".concat(strSubstring), null);
            yl1Var.b(new fc3(strSubstring));
            return yl1Var;
        }
        String strH2 = h(p);
        if (strH2 == null) {
            return null;
        }
        String strSubstring2 = strH2.substring(1, strH2.length() - 1);
        yl1 yl1Var2 = new yl1(strSubstring2, null);
        yl1Var2.b(new fc3(strSubstring2));
        return yl1Var2;
    }

    public final qu1 n() {
        this.f++;
        if (B() == '\n') {
            ab1 ab1Var = new ab1();
            this.f++;
            return ab1Var;
        }
        if (this.f < this.e.length()) {
            Pattern pattern = k;
            String str = this.e;
            int i2 = this.f;
            if (pattern.matcher(str.substring(i2, i2 + 1)).matches()) {
                String str2 = this.e;
                int i3 = this.f;
                fc3 fc3VarM = M(str2, i3, i3 + 1);
                this.f++;
                return fc3VarM;
            }
        }
        return L("\\");
    }

    public final qu1 o() {
        String strH;
        String strH2 = h(n);
        if (strH2 == null) {
            return null;
        }
        int i2 = this.f;
        do {
            strH = h(m);
            if (strH == null) {
                this.f = i2;
                return L(strH2);
            }
        } while (!strH.equals(strH2));
        dz dzVar = new dz();
        String strReplace = this.e.substring(i2, this.f - strH2.length()).replace('\n', ' ');
        if (strReplace.length() >= 3 && strReplace.charAt(0) == ' ' && strReplace.charAt(strReplace.length() - 1) == ' ' && s22.e(strReplace)) {
            strReplace = strReplace.substring(1, strReplace.length() - 1);
        }
        dzVar.n(strReplace);
        return dzVar;
    }

    public final qu1 p() {
        int i2 = this.f;
        this.f = i2 + 1;
        if (B() != '[') {
            return L("!");
        }
        this.f++;
        fc3 fc3VarL = L("![");
        b(vj.a(fc3VarL, i2 + 1, this.h, this.g));
        return fc3VarL;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0071  */
    /* JADX WARN: Code duplicated, block: B:28:0x007c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0084  */
    /* JADX WARN: Code duplicated, block: B:31:0x0088  */
    /* JADX WARN: Code duplicated, block: B:33:0x0092  */
    /* JADX WARN: Code duplicated, block: B:35:0x009e  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c1 A[LOOP:0: B:43:0x00bf->B:44:0x00c1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:47:0x00de  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e8 A[SYNTHETIC] */
    public final qu1 q() {
        String strM;
        String strO;
        boolean z;
        qu1 yl1Var;
        qu1 qu1VarE;
        vj vjVar;
        int i2;
        int i3;
        bm1 bm1VarA;
        boolean z2 = true;
        int i4 = this.f + 1;
        this.f = i4;
        vj vjVar2 = this.h;
        if (vjVar2 == null) {
            return L("]");
        }
        if (!vjVar2.f) {
            H();
            return L("]");
        }
        String strSubstring = null;
        if (B() == '(') {
            this.f++;
            K();
            strM = v();
            if (strM != null) {
                K();
                Pattern pattern = s;
                String str = this.e;
                int i5 = this.f;
                if (pattern.matcher(str.substring(i5 - 1, i5)).matches()) {
                    strO = x();
                    K();
                } else {
                    strO = null;
                }
                if (B() == ')') {
                    this.f++;
                    z = true;
                } else {
                    this.f = i4;
                }
                if (z) {
                    z2 = z;
                } else {
                    i2 = this.f;
                    w();
                    i3 = this.f - i2;
                    if (i3 > 2) {
                        strSubstring = this.e.substring(i2, i3 + i2);
                    } else if (!vjVar2.g) {
                        strSubstring = this.e.substring(vjVar2.b, i4);
                    }
                    if (strSubstring != null) {
                        bm1VarA = this.d.a(kw0.c(strSubstring));
                        if (bm1VarA != null) {
                            strM = bm1VarA.m();
                            strO = bm1VarA.o();
                        } else {
                            z2 = z;
                        }
                    } else {
                        z2 = z;
                    }
                }
                if (z2) {
                    this.f = i4;
                    H();
                    return L("]");
                }
                if (vjVar2.c) {
                    yl1Var = new qf1(strM, strO);
                } else {
                    yl1Var = new yl1(strM, strO);
                }
                qu1VarE = vjVar2.a.e();
                while (qu1VarE != null) {
                    qu1 qu1VarE2 = qu1VarE.e();
                    yl1Var.b(qu1VarE);
                    qu1VarE = qu1VarE2;
                }
                C(vjVar2.e);
                i(yl1Var);
                vjVar2.a.l();
                H();
                if (!vjVar2.c) {
                    for (vjVar = this.h; vjVar != null; vjVar = vjVar.d) {
                        if (!vjVar.c) {
                            vjVar.f = false;
                        }
                    }
                }
                return yl1Var;
            }
            strO = null;
        } else {
            strM = null;
            strO = null;
        }
        z = false;
        if (z) {
            i2 = this.f;
            w();
            i3 = this.f - i2;
            if (i3 > 2) {
                strSubstring = this.e.substring(i2, i3 + i2);
            } else if (!vjVar2.g) {
                strSubstring = this.e.substring(vjVar2.b, i4);
            }
            if (strSubstring != null) {
                bm1VarA = this.d.a(kw0.c(strSubstring));
                if (bm1VarA != null) {
                    strM = bm1VarA.m();
                    strO = bm1VarA.o();
                } else {
                    z2 = z;
                }
            } else {
                z2 = z;
            }
        } else {
            z2 = z;
        }
        if (z2) {
            this.f = i4;
            H();
            return L("]");
        }
        if (vjVar2.c) {
            yl1Var = new qf1(strM, strO);
        } else {
            yl1Var = new yl1(strM, strO);
        }
        qu1VarE = vjVar2.a.e();
        while (qu1VarE != null) {
            qu1 qu1VarE3 = qu1VarE.e();
            yl1Var.b(qu1VarE);
            qu1VarE = qu1VarE3;
        }
        C(vjVar2.e);
        i(yl1Var);
        vjVar2.a.l();
        H();
        if (!vjVar2.c) {
            while (vjVar != null) {
                if (!vjVar.c) {
                    vjVar.f = false;
                }
            }
        }
        return yl1Var;
    }

    public final qu1 r(ii0 ii0Var, char c) {
        a aVarJ = J(ii0Var, c);
        if (aVarJ == null) {
            return null;
        }
        int i2 = aVarJ.a;
        int i3 = this.f;
        int i4 = i3 + i2;
        this.f = i4;
        fc3 fc3VarM = M(this.e, i3, i4);
        hi0 hi0Var = new hi0(fc3VarM, c, aVarJ.c, aVarJ.b, this.g);
        this.g = hi0Var;
        hi0Var.g = i2;
        hi0Var.h = i2;
        hi0 hi0Var2 = hi0Var.e;
        if (hi0Var2 != null) {
            hi0Var2.f = hi0Var;
        }
        return fc3VarM;
    }

    public final qu1 s() {
        String strH = h(l);
        if (strH != null) {
            return L(jd1.a(strH));
        }
        return null;
    }

    public final qu1 t() {
        String strH = h(j);
        if (strH == null) {
            return null;
        }
        nd1 nd1Var = new nd1();
        nd1Var.m(strH);
        return nd1Var;
    }

    public final qu1 u(qu1 qu1Var) {
        qu1 qu1VarY;
        char cB = B();
        if (cB == 0) {
            return null;
        }
        if (cB == '\n') {
            qu1VarY = y(qu1Var);
        } else if (cB == '!') {
            qu1VarY = p();
        } else if (cB == '&') {
            qu1VarY = s();
        } else if (cB == '<') {
            qu1VarY = m();
            if (qu1VarY == null) {
                qu1VarY = t();
            }
        } else if (cB != '`') {
            switch (cB) {
                case '[':
                    qu1VarY = z();
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 92 */:
                    qu1VarY = n();
                    break;
                case ']':
                    qu1VarY = q();
                    break;
                default:
                    qu1VarY = !this.b.get(cB) ? A() : r((ii0) this.c.get(Character.valueOf(cB)), cB);
                    break;
            }
        } else {
            qu1VarY = o();
        }
        if (qu1VarY != null) {
            return qu1VarY;
        }
        this.f++;
        return L(String.valueOf(cB));
    }

    public final String v() {
        int iA = em1.a(this.e, this.f);
        if (iA == -1) {
            return null;
        }
        char cB = B();
        String str = this.e;
        String strSubstring = cB == '<' ? str.substring(this.f + 1, iA - 1) : str.substring(this.f, iA);
        this.f = iA;
        return kw0.e(strSubstring);
    }

    public int w() {
        if (this.f < this.e.length() && this.e.charAt(this.f) == '[') {
            int i2 = this.f + 1;
            int iC = em1.c(this.e, i2);
            int i3 = iC - i2;
            if (iC != -1 && i3 <= 999 && iC < this.e.length() && this.e.charAt(iC) == ']') {
                this.f = iC + 1;
                return i3 + 2;
            }
        }
        return 0;
    }

    public final String x() {
        int iD = em1.d(this.e, this.f);
        if (iD == -1) {
            return null;
        }
        String strSubstring = this.e.substring(this.f + 1, iD - 1);
        this.f = iD;
        return kw0.e(strSubstring);
    }

    public final qu1 y(qu1 qu1Var) {
        this.f++;
        if (qu1Var instanceof fc3) {
            fc3 fc3Var = (fc3) qu1Var;
            if (fc3Var.m().endsWith(" ")) {
                String strM = fc3Var.m();
                Matcher matcher = t.matcher(strM);
                int iEnd = matcher.find() ? matcher.end() - matcher.start() : 0;
                if (iEnd > 0) {
                    fc3Var.n(strM.substring(0, strM.length() - iEnd));
                }
                return iEnd >= 2 ? new ab1() : new v33();
            }
        }
        return new v33();
    }

    public final qu1 z() {
        int i2 = this.f;
        this.f = i2 + 1;
        fc3 fc3VarL = L("[");
        b(vj.b(fc3VarL, i2, this.h, this.g));
        return fc3VarL;
    }
}
