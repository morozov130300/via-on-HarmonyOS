package defpackage;

import androidx.fragment.app.Fragment;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class s73 extends uy1 {
    public final Fragment d;
    public r73 e;
    public boolean f;

    public s73(Fragment fragment) {
        super(true);
        this.d = fragment;
    }

    @Override // defpackage.uy1
    public final void c() {
        if (this.f) {
            this.e.q();
            this.f = false;
        }
    }

    @Override // defpackage.uy1
    public final void d() {
        if (!this.f) {
            n();
            return;
        }
        this.f = false;
        boolean zO = o();
        r73 r73Var = this.e;
        if (zO) {
            r73Var.r();
        } else {
            r73Var.y();
            n();
        }
    }

    @Override // defpackage.uy1
    public final void e(v9 v9Var) {
        if (this.f) {
            this.e.B(v9Var.a());
        }
    }

    @Override // defpackage.uy1
    public final void f(v9 v9Var) {
        if (!this.f && x93.g(this.d.F()) && l() && this.d.X0() != null) {
            r73 r73VarM = m();
            this.e = r73VarM;
            this.f = r73VarM != null && r73VarM.z();
        }
    }

    public boolean l() {
        return true;
    }

    public final r73 m() {
        r73 r73Var;
        for (Fragment fragmentH0 = this.d; fragmentH0 != null; fragmentH0 = fragmentH0.H0()) {
            if (fragmentH0.X0() != null && (r73Var = (r73) fragmentH0.X0().findViewById(sn3.a)) != null) {
                return r73Var;
            }
        }
        return null;
    }

    public abstract void n();

    public abstract boolean o();
}
