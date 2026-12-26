package defpackage;

import com.google.android.gms.internal.measurement.c;
import com.google.android.gms.internal.measurement.e;
import com.google.android.gms.internal.measurement.x;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class in4 extends fn4 {
    public final e g;
    public final /* synthetic */ fs3 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public in4(fs3 fs3Var, String str, int i, e eVar) {
        super(str, i);
        this.h = fs3Var;
        this.g = eVar;
    }

    @Override // defpackage.fn4
    public final int a() {
        return this.g.D();
    }

    @Override // defpackage.fn4
    public final boolean b() {
        return false;
    }

    @Override // defpackage.fn4
    public final boolean c() {
        return true;
    }

    public final boolean k(Long l, Long l2, x xVar, boolean z) {
        wi4.b();
        boolean zB = this.h.a.z().B(this.a, a24.Y);
        boolean zJ = this.g.J();
        boolean zK = this.g.K();
        boolean zL = this.g.L();
        boolean z2 = zJ || zK || zL;
        Boolean boolJ = null;
        boolJ = null;
        boolJ = null;
        boolJ = null;
        boolJ = null;
        if (z && !z2) {
            this.h.a.d().v().c("Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(this.b), this.g.M() ? Integer.valueOf(this.g.D()) : null);
            return true;
        }
        c cVarE = this.g.E();
        boolean zJ2 = cVarE.J();
        if (xVar.T()) {
            if (cVarE.L()) {
                boolJ = fn4.j(fn4.h(xVar.E(), cVarE.F()), zJ2);
            } else {
                this.h.a.d().w().b("No number filter for long property. property", this.h.a.D().f(xVar.I()));
            }
        } else if (xVar.S()) {
            if (cVarE.L()) {
                boolJ = fn4.j(fn4.g(xVar.D(), cVarE.F()), zJ2);
            } else {
                this.h.a.d().w().b("No number filter for double property. property", this.h.a.D().f(xVar.I()));
            }
        } else if (!xVar.V()) {
            this.h.a.d().w().b("User property has no value, property", this.h.a.D().f(xVar.I()));
        } else if (cVarE.N()) {
            boolJ = fn4.j(fn4.f(xVar.J(), cVarE.G(), this.h.a.d()), zJ2);
        } else if (!cVarE.L()) {
            this.h.a.d().w().b("No string or number filter defined. property", this.h.a.D().f(xVar.I()));
        } else if (mf4.P(xVar.J())) {
            boolJ = fn4.j(fn4.i(xVar.J(), cVarE.F()), zJ2);
        } else {
            this.h.a.d().w().c("Invalid user property value for Numeric number filter. property, value", this.h.a.D().f(xVar.I()), xVar.J());
        }
        this.h.a.d().v().b("Property filter result", boolJ == null ? "null" : boolJ);
        if (boolJ == null) {
            return false;
        }
        this.c = Boolean.TRUE;
        if (zL && !boolJ.booleanValue()) {
            return true;
        }
        if (!z || this.g.J()) {
            this.d = boolJ;
        }
        if (boolJ.booleanValue() && z2 && xVar.U()) {
            long jF = xVar.F();
            if (l != null) {
                jF = l.longValue();
            }
            if (zB && this.g.J() && !this.g.K() && l2 != null) {
                jF = l2.longValue();
            }
            if (this.g.K()) {
                this.f = Long.valueOf(jF);
            } else {
                this.e = Long.valueOf(jF);
            }
        }
        return true;
    }
}
