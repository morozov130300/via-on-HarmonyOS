package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class im1 extends n {
    public final hm1 a;
    public boolean b;
    public int c;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class a extends o {
        @Override // defpackage.sd
        public yd a(r22 r22Var, hr1 hr1Var) {
            rd rdVarA = hr1Var.a();
            if (r22Var.b() >= s22.a) {
                return yd.c();
            }
            b bVarN = im1.n(r22Var.c(), r22Var.d(), r22Var.f() + r22Var.b(), hr1Var.b() != null);
            if (bVarN == null) {
                return yd.c();
            }
            int i = bVarN.b;
            mm1 mm1Var = new mm1(i - r22Var.f());
            if ((rdVarA instanceof im1) && im1.m((hm1) rdVarA.g(), bVarN.a)) {
                return yd.d(mm1Var).a(i);
            }
            im1 im1Var = new im1(bVarN.a);
            bVarN.a.o(true);
            return yd.d(im1Var, mm1Var).a(i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class b {
        public final hm1 a;
        public final int b;

        public b(hm1 hm1Var, int i) {
            this.a = hm1Var;
            this.b = i;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class c {
        public final hm1 a;
        public final int b;

        public c(hm1 hm1Var, int i) {
            this.a = hm1Var;
            this.b = i;
        }
    }

    public im1(hm1 hm1Var) {
        this.a = hm1Var;
    }

    public static boolean k(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static boolean l(CharSequence charSequence, int i) {
        char cCharAt;
        return i >= charSequence.length() || (cCharAt = charSequence.charAt(i)) == '\t' || cCharAt == ' ';
    }

    public static boolean m(hm1 hm1Var, hm1 hm1Var2) {
        if ((hm1Var instanceof iv) && (hm1Var2 instanceof iv)) {
            return k(Character.valueOf(((iv) hm1Var).p()), Character.valueOf(((iv) hm1Var2).p()));
        }
        if ((hm1Var instanceof l12) && (hm1Var2 instanceof l12)) {
            return k(Character.valueOf(((l12) hm1Var).p()), Character.valueOf(((l12) hm1Var2).p()));
        }
        return false;
    }

    public static b n(CharSequence charSequence, int i, int i2, boolean z) {
        boolean z2;
        c cVarO = o(charSequence, i);
        if (cVarO == null) {
            return null;
        }
        hm1 hm1Var = cVarO.a;
        int i3 = cVarO.b;
        int i4 = i2 + (i3 - i);
        int length = charSequence.length();
        int iA = i4;
        while (true) {
            if (i3 >= length) {
                z2 = false;
                break;
            }
            char cCharAt = charSequence.charAt(i3);
            if (cCharAt != '\t') {
                if (cCharAt != ' ') {
                    z2 = true;
                    break;
                }
                iA++;
            } else {
                iA += s22.a(iA);
            }
            i3++;
        }
        if (z && (((hm1Var instanceof l12) && ((l12) hm1Var).q() != 1) || !z2)) {
            return null;
        }
        if (!z2 || iA - i4 > s22.a) {
            iA = i4 + 1;
        }
        return new b(hm1Var, iA);
    }

    public static c o(CharSequence charSequence, int i) {
        char cCharAt = charSequence.charAt(i);
        if (cCharAt != '*' && cCharAt != '+' && cCharAt != '-') {
            return p(charSequence, i);
        }
        int i2 = i + 1;
        if (!l(charSequence, i2)) {
            return null;
        }
        iv ivVar = new iv();
        ivVar.q(cCharAt);
        return new c(ivVar, i2);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0026  */
    /* JADX WARN: Code duplicated, block: B:19:0x002e  */
    /* JADX WARN: Code duplicated, block: B:5:0x0009  */
    public static c p(CharSequence charSequence, int i) {
        int i2;
        int length = charSequence.length();
        int i3 = 0;
        for (int i4 = i; i4 < length; i4++) {
            char cCharAt = charSequence.charAt(i4);
            if (cCharAt != ')' || cCharAt == '.') {
                if (i3 >= 1) {
                    i2 = i4 + 1;
                    if (l(charSequence, i2)) {
                        String string = charSequence.subSequence(i, i4).toString();
                        l12 l12Var = new l12();
                        l12Var.s(Integer.parseInt(string));
                        l12Var.r(cCharAt);
                        return new c(l12Var, i2);
                    }
                }
                return null;
            }
            switch (cCharAt) {
                case '0':
                case '1':
                case '2':
                case '3':
                case '4':
                case '5':
                case '6':
                case '7':
                case '8':
                case '9':
                    i3++;
                    if (i3 > 9) {
                        return null;
                    }
                    break;
                    break;
                default:
                    return null;
            }
            while (i4 < length) {
                char cCharAt2 = charSequence.charAt(i4);
                if (cCharAt2 != ')') {
                }
                if (i3 >= 1) {
                    i2 = i4 + 1;
                    if (l(charSequence, i2)) {
                        String string2 = charSequence.subSequence(i, i4).toString();
                        l12 l12Var2 = new l12();
                        l12Var2.s(Integer.parseInt(string2));
                        l12Var2.r(cCharAt2);
                        return new c(l12Var2, i2);
                    }
                }
                return null;
            }
        }
        return null;
    }

    @Override // defpackage.n, defpackage.rd
    public boolean a() {
        return true;
    }

    @Override // defpackage.rd
    public md b(r22 r22Var) {
        if (r22Var.a()) {
            this.b = true;
            this.c = 0;
        } else if (this.b) {
            this.c++;
        }
        return md.b(r22Var.getIndex());
    }

    @Override // defpackage.n, defpackage.rd
    public boolean f(kd kdVar) {
        if (!(kdVar instanceof lm1)) {
            return false;
        }
        if (this.b && this.c == 1) {
            this.a.o(false);
            this.b = false;
        }
        return true;
    }

    @Override // defpackage.rd
    public kd g() {
        return this.a;
    }
}
