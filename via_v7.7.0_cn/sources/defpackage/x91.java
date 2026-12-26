package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class x91 {
    public final w91 a;
    public final int[] b;

    public x91(w91 w91Var, int[] iArr) {
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        this.a = w91Var;
        int length = iArr.length;
        int i = 1;
        if (length <= 1 || iArr[0] != 0) {
            this.b = iArr;
            return;
        }
        while (i < length && iArr[i] == 0) {
            i++;
        }
        if (i == length) {
            this.b = new int[]{0};
            return;
        }
        int[] iArr2 = new int[length - i];
        this.b = iArr2;
        System.arraycopy(iArr, i, iArr2, 0, iArr2.length);
    }

    public x91 a(x91 x91Var) {
        if (!this.a.equals(x91Var.a)) {
            py1.a("GenericGFPolys do not have same GenericGF field");
            return null;
        }
        if (g()) {
            return x91Var;
        }
        if (x91Var.g()) {
            return this;
        }
        int[] iArr = this.b;
        int[] iArr2 = x91Var.b;
        if (iArr.length <= iArr2.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        for (int i = length; i < iArr.length; i++) {
            iArr3[i] = w91.a(iArr2[i - length], iArr[i]);
        }
        return new x91(this.a, iArr3);
    }

    public x91[] b(x91 x91Var) {
        if (!this.a.equals(x91Var.a)) {
            py1.a("GenericGFPolys do not have same GenericGF field");
            return null;
        }
        if (x91Var.g()) {
            py1.a("Divide by 0");
            return null;
        }
        x91 x91VarG = this.a.g();
        int iH = this.a.h(x91Var.d(x91Var.f()));
        x91 x91VarA = this;
        while (x91VarA.f() >= x91Var.f() && !x91VarA.g()) {
            int iF = x91VarA.f() - x91Var.f();
            int iJ = this.a.j(x91VarA.d(x91VarA.f()), iH);
            x91 x91VarJ = x91Var.j(iF, iJ);
            x91VarG = x91VarG.a(this.a.b(iF, iJ));
            x91VarA = x91VarA.a(x91VarJ);
        }
        return new x91[]{x91VarG, x91VarA};
    }

    public int c(int i) {
        if (i == 0) {
            return d(0);
        }
        int[] iArr = this.b;
        if (i == 1) {
            int iA = 0;
            for (int i2 : iArr) {
                iA = w91.a(iA, i2);
            }
            return iA;
        }
        int iA2 = iArr[0];
        int length = iArr.length;
        for (int i3 = 1; i3 < length; i3++) {
            iA2 = w91.a(this.a.j(i, iA2), this.b[i3]);
        }
        return iA2;
    }

    public int d(int i) {
        int[] iArr = this.b;
        return iArr[(iArr.length - 1) - i];
    }

    public int[] e() {
        return this.b;
    }

    public int f() {
        return this.b.length - 1;
    }

    public boolean g() {
        return this.b[0] == 0;
    }

    public x91 h(int i) {
        if (i == 0) {
            return this.a.g();
        }
        if (i == 1) {
            return this;
        }
        int length = this.b.length;
        int[] iArr = new int[length];
        int i2 = 0;
        while (true) {
            w91 w91Var = this.a;
            if (i2 >= length) {
                return new x91(w91Var, iArr);
            }
            iArr[i2] = w91Var.j(this.b[i2], i);
            i2++;
        }
    }

    public x91 i(x91 x91Var) {
        if (!this.a.equals(x91Var.a)) {
            py1.a("GenericGFPolys do not have same GenericGF field");
            return null;
        }
        if (g() || x91Var.g()) {
            return this.a.g();
        }
        int[] iArr = this.b;
        int length = iArr.length;
        int[] iArr2 = x91Var.b;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i = 0; i < length; i++) {
            int i2 = iArr[i];
            for (int i3 = 0; i3 < length2; i3++) {
                int i4 = i + i3;
                iArr3[i4] = w91.a(iArr3[i4], this.a.j(i2, iArr2[i3]));
            }
        }
        return new x91(this.a, iArr3);
    }

    public x91 j(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        if (i2 == 0) {
            return this.a.g();
        }
        int length = this.b.length;
        int[] iArr = new int[i + length];
        int i3 = 0;
        while (true) {
            w91 w91Var = this.a;
            if (i3 >= length) {
                return new x91(w91Var, iArr);
            }
            iArr[i3] = w91Var.j(this.b[i3], i2);
            i3++;
        }
    }

    public String toString() {
        if (g()) {
            return "0";
        }
        StringBuilder sb = new StringBuilder(f() * 8);
        for (int iF = f(); iF >= 0; iF--) {
            int iD = d(iF);
            if (iD != 0) {
                if (iD < 0) {
                    if (iF == f()) {
                        sb.append("-");
                    } else {
                        sb.append(" - ");
                    }
                    iD = -iD;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (iF == 0 || iD != 1) {
                    int i = this.a.i(iD);
                    if (i == 0) {
                        sb.append('1');
                    } else if (i == 1) {
                        sb.append('a');
                    } else {
                        sb.append("a^");
                        sb.append(i);
                    }
                }
                if (iF != 0) {
                    if (iF == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(iF);
                    }
                }
            }
        }
        return sb.toString();
    }
}
