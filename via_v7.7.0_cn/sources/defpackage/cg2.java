package defpackage;

import com.google.zxing.common.reedsolomon.ReedSolomonException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class cg2 {
    public final w91 a;

    public cg2(w91 w91Var) {
        this.a = w91Var;
    }

    public void a(int[] iArr, int i) throws ReedSolomonException {
        x91 x91Var = new x91(this.a, iArr);
        int[] iArr2 = new int[i];
        boolean z = true;
        for (int i2 = 0; i2 < i; i2++) {
            w91 w91Var = this.a;
            int iC = x91Var.c(w91Var.c(w91Var.d() + i2));
            iArr2[(i - 1) - i2] = iC;
            if (iC != 0) {
                z = false;
            }
        }
        if (z) {
            return;
        }
        x91[] x91VarArrD = d(this.a.b(i, 1), new x91(this.a, iArr2), i);
        x91 x91Var2 = x91VarArrD[0];
        x91 x91Var3 = x91VarArrD[1];
        int[] iArrB = b(x91Var2);
        int[] iArrC = c(x91Var3, iArrB);
        for (int i3 = 0; i3 < iArrB.length; i3++) {
            int length = (iArr.length - 1) - this.a.i(iArrB[i3]);
            if (length < 0) {
                throw new ReedSolomonException("Bad error location");
            }
            iArr[length] = w91.a(iArr[length], iArrC[i3]);
        }
    }

    public final int[] b(x91 x91Var) throws ReedSolomonException {
        int iF = x91Var.f();
        if (iF == 1) {
            return new int[]{x91Var.d(1)};
        }
        int[] iArr = new int[iF];
        int i = 0;
        for (int i2 = 1; i2 < this.a.f() && i < iF; i2++) {
            if (x91Var.c(i2) == 0) {
                iArr[i] = this.a.h(i2);
                i++;
            }
        }
        if (i == iF) {
            return iArr;
        }
        throw new ReedSolomonException("Error locator degree does not match number of roots");
    }

    public final int[] c(x91 x91Var, int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i = 0; i < length; i++) {
            int iH = this.a.h(iArr[i]);
            int iJ = 1;
            for (int i2 = 0; i2 < length; i2++) {
                if (i != i2) {
                    int iJ2 = this.a.j(iArr[i2], iH);
                    iJ = this.a.j(iJ, (iJ2 & 1) == 0 ? iJ2 | 1 : iJ2 & (-2));
                }
            }
            iArr2[i] = this.a.j(x91Var.c(iH), this.a.h(iJ));
            if (this.a.d() != 0) {
                iArr2[i] = this.a.j(iArr2[i], iH);
            }
        }
        return iArr2;
    }

    public final x91[] d(x91 x91Var, x91 x91Var2, int i) throws ReedSolomonException {
        if (x91Var.f() < x91Var2.f()) {
            x91Var2 = x91Var;
            x91Var = x91Var2;
        }
        x91 x91VarG = this.a.g();
        x91 x91VarE = this.a.e();
        do {
            x91 x91Var3 = x91Var2;
            x91Var2 = x91Var;
            x91Var = x91Var3;
            x91 x91Var4 = x91VarE;
            x91 x91Var5 = x91VarG;
            x91VarG = x91Var4;
            if (x91Var.f() * 2 < i) {
                int iD = x91VarG.d(0);
                if (iD == 0) {
                    throw new ReedSolomonException("sigmaTilde(0) was zero");
                }
                int iH = this.a.h(iD);
                return new x91[]{x91VarG.h(iH), x91Var.h(iH)};
            }
            if (x91Var.g()) {
                throw new ReedSolomonException("r_{i-1} was zero");
            }
            x91 x91VarG2 = this.a.g();
            int iH2 = this.a.h(x91Var.d(x91Var.f()));
            while (x91Var2.f() >= x91Var.f() && !x91Var2.g()) {
                int iF = x91Var2.f() - x91Var.f();
                int iJ = this.a.j(x91Var2.d(x91Var2.f()), iH2);
                x91VarG2 = x91VarG2.a(this.a.b(iF, iJ));
                x91Var2 = x91Var2.a(x91Var.j(iF, iJ));
            }
            x91VarE = x91VarG2.i(x91VarG).a(x91Var5);
        } while (x91Var2.f() < x91Var.f());
        throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + x91Var2 + ", rLast: " + x91Var);
    }
}
