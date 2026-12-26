package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class l01 extends n {
    public final k01 a;
    public String b;
    public StringBuilder c;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class a extends o {
        @Override // defpackage.sd
        public yd a(r22 r22Var, hr1 hr1Var) {
            int iB = r22Var.b();
            if (iB >= s22.a) {
                return yd.c();
            }
            int iD = r22Var.d();
            l01 l01VarK = l01.k(r22Var.c(), iD, iB);
            return l01VarK != null ? yd.d(l01VarK).b(iD + l01VarK.a.p()) : yd.c();
        }
    }

    public l01(char c, int i, int i2) {
        k01 k01Var = new k01();
        this.a = k01Var;
        this.c = new StringBuilder();
        k01Var.s(c);
        k01Var.u(i);
        k01Var.t(i2);
    }

    public static l01 k(CharSequence charSequence, int i, int i2) {
        int length = charSequence.length();
        int i3 = 0;
        int i4 = 0;
        for (int i5 = i; i5 < length; i5++) {
            char cCharAt = charSequence.charAt(i5);
            if (cCharAt == '`') {
                i3++;
            } else {
                if (cCharAt != '~') {
                    break;
                }
                i4++;
            }
        }
        if (i3 >= 3 && i4 == 0) {
            if (s22.b('`', charSequence, i + i3) != -1) {
                return null;
            }
            return new l01('`', i3, i2);
        }
        if (i4 < 3 || i3 != 0) {
            return null;
        }
        return new l01('~', i4, i2);
    }

    @Override // defpackage.rd
    public md b(r22 r22Var) {
        int iD = r22Var.d();
        int index = r22Var.getIndex();
        CharSequence charSequenceC = r22Var.c();
        if (r22Var.b() < s22.a && l(charSequenceC, iD)) {
            return md.c();
        }
        int length = charSequenceC.length();
        for (int iO = this.a.o(); iO > 0 && index < length && charSequenceC.charAt(index) == ' '; iO--) {
            index++;
        }
        return md.b(index);
    }

    @Override // defpackage.n, defpackage.rd
    public void c() {
        this.a.v(kw0.e(this.b.trim()));
        this.a.w(this.c.toString());
    }

    @Override // defpackage.rd
    public kd g() {
        return this.a;
    }

    @Override // defpackage.n, defpackage.rd
    public void h(CharSequence charSequence) {
        if (this.b == null) {
            this.b = charSequence.toString();
        } else {
            this.c.append(charSequence);
            this.c.append('\n');
        }
    }

    public final boolean l(CharSequence charSequence, int i) {
        char cN = this.a.n();
        int iP = this.a.p();
        int iK = s22.k(cN, charSequence, i, charSequence.length()) - i;
        return iK >= iP && s22.m(charSequence, i + iK, charSequence.length()) == charSequence.length();
    }
}
