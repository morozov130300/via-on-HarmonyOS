package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class h43 extends do0 {
    public i43 A;
    public float B;
    public boolean C;

    public h43(Object obj, x31 x31Var) {
        super(obj, x31Var);
        this.A = null;
        this.B = Float.MAX_VALUE;
        this.C = false;
    }

    @Override // defpackage.do0
    public void j() {
        n();
        this.A.g(e());
        super.j();
    }

    @Override // defpackage.do0
    public boolean l(long j) {
        float f;
        boolean z = this.C;
        float f2 = this.B;
        if (z) {
            if (f2 != Float.MAX_VALUE) {
                this.A.e(f2);
                this.B = Float.MAX_VALUE;
            }
            this.b = this.A.a();
            this.a = 0.0f;
            this.C = false;
            return true;
        }
        i43 i43Var = this.A;
        if (f2 != Float.MAX_VALUE) {
            i43Var.a();
            long j2 = j / 2;
            do0.o oVarH = this.A.h(this.b, this.a, j2);
            this.A.e(this.B);
            this.B = Float.MAX_VALUE;
            do0.o oVarH2 = this.A.h(oVarH.a, oVarH.b, j2);
            f = oVarH2.a;
            this.b = f;
            this.a = oVarH2.b;
        } else {
            do0.o oVarH3 = i43Var.h(this.b, this.a, j);
            f = oVarH3.a;
            this.b = f;
            this.a = oVarH3.b;
        }
        float fMax = Math.max(f, this.h);
        this.b = fMax;
        float fMin = Math.min(fMax, this.g);
        this.b = fMin;
        if (!m(fMin, this.a)) {
            return false;
        }
        this.b = this.A.a();
        this.a = 0.0f;
        return true;
    }

    public boolean m(float f, float f2) {
        return this.A.c(f, f2);
    }

    public final void n() {
        i43 i43Var = this.A;
        if (i43Var == null) {
            throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
        }
        double dA = i43Var.a();
        if (dA > this.g) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (dA < this.h) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
    }

    public h43 o(i43 i43Var) {
        this.A = i43Var;
        return this;
    }
}
