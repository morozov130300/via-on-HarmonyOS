package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class jb1 extends n {
    public final ib1 a;
    public final String b;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class a extends o {
        @Override // defpackage.sd
        public yd a(r22 r22Var, hr1 hr1Var) {
            CharSequence charSequenceB;
            if (r22Var.b() >= s22.a) {
                return yd.c();
            }
            CharSequence charSequenceC = r22Var.c();
            int iD = r22Var.d();
            jb1 jb1VarK = jb1.k(charSequenceC, iD);
            if (jb1VarK != null) {
                return yd.d(jb1VarK).b(charSequenceC.length());
            }
            int iL = jb1.l(charSequenceC, iD);
            return (iL <= 0 || (charSequenceB = hr1Var.b()) == null) ? yd.c() : yd.d(new jb1(iL, charSequenceB.toString())).b(charSequenceC.length()).e();
        }
    }

    public jb1(int i, String str) {
        ib1 ib1Var = new ib1();
        this.a = ib1Var;
        ib1Var.o(i);
        this.b = str;
    }

    public static jb1 k(CharSequence charSequence, int i) {
        int iK = s22.k('#', charSequence, i, charSequence.length()) - i;
        if (iK == 0 || iK > 6) {
            return null;
        }
        int i2 = i + iK;
        if (i2 >= charSequence.length()) {
            return new jb1(iK, "");
        }
        char cCharAt = charSequence.charAt(i2);
        if (cCharAt != ' ' && cCharAt != '\t') {
            return null;
        }
        int iN = s22.n(charSequence, charSequence.length() - 1, i2);
        int iL = s22.l('#', charSequence, iN, i2);
        int iN2 = s22.n(charSequence, iL, i2);
        return iN2 != iL ? new jb1(iK, charSequence.subSequence(i2, iN2 + 1).toString()) : new jb1(iK, charSequence.subSequence(i2, iN + 1).toString());
    }

    public static int l(CharSequence charSequence, int i) {
        char cCharAt = charSequence.charAt(i);
        if (cCharAt != '-') {
            if (cCharAt != '=') {
                return 0;
            }
            if (m(charSequence, i + 1, '=')) {
                return 1;
            }
        }
        return m(charSequence, i + 1, '-') ? 2 : 0;
    }

    public static boolean m(CharSequence charSequence, int i, char c) {
        return s22.m(charSequence, s22.k(c, charSequence, i, charSequence.length()), charSequence.length()) >= charSequence.length();
    }

    @Override // defpackage.rd
    public md b(r22 r22Var) {
        return md.d();
    }

    @Override // defpackage.n, defpackage.rd
    public void d(vg1 vg1Var) {
        vg1Var.a(this.b, this.a);
    }

    @Override // defpackage.rd
    public kd g() {
        return this.a;
    }
}
