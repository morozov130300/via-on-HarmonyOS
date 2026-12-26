package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ue3 extends xn0 {
    public final vu r;
    public final r82 s;
    public ka3 t;
    public boolean u;

    public ue3(final vu vuVar, r82 r82Var, final m20 m20Var) {
        super(vuVar.F());
        this.r = vuVar;
        this.s = r82Var;
        setDragDistance(sn3.f(getContext(), 84.0f));
        setDragListener(new xn0.b() { // from class: te3
            @Override // xn0.b
            public final void a(float f, boolean z) {
                ue3.j(this.a, m20Var, vuVar, f, z);
            }
        });
    }

    public static /* synthetic */ void j(ue3 ue3Var, m20 m20Var, vu vuVar, float f, boolean z) {
        ue3Var.getClass();
        int iK = ue3Var.k(f > 0.0f);
        int iM = m(iK);
        if (z) {
            boolean z2 = Math.abs(f) > 1.0f;
            if (z2) {
                m20Var.accept(Integer.valueOf(iK));
            }
            if (z2 && iM == 0) {
                ue3Var.l();
            } else if (ue3Var.u) {
                ue3Var.t.h(ue3Var, vuVar.c(), vuVar.f());
            }
            ue3Var.u = false;
            return;
        }
        if (ue3Var.u || (iM != 0 && Math.abs(f) >= 0.2f)) {
            ka3 ka3Var = ue3Var.t;
            if (ka3Var == null) {
                ka3Var = new ka3(ue3Var);
                ue3Var.t = ka3Var;
            }
            if (ka3Var.l(ue3Var, vuVar.c(), vuVar.f(), iM, f)) {
                ue3Var.performHapticFeedback(3);
            }
            ue3Var.u = ue3Var.t.j();
        }
    }

    public static int m(int i) {
        if (i == 10) {
            return -1;
        }
        return i == 11 ? 1 : 0;
    }

    @Override // defpackage.xn0
    public boolean g(boolean z) {
        int i = this.r.i();
        if (i <= 1) {
            return false;
        }
        int iM = m(k(z));
        return (iM < 0 && this.r.f() == 0) || (iM > 0 && this.r.f() == i - 1);
    }

    public final int k(boolean z) {
        r82 r82Var = this.s;
        return z ? r82Var.Z1() : r82Var.e1();
    }

    public void l() {
        this.u = false;
        ka3 ka3Var = this.t;
        if (ka3Var != null) {
            ka3Var.f();
            this.t = null;
        }
    }
}
