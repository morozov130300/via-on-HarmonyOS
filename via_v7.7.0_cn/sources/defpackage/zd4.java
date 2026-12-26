package defpackage;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class zd4 extends l34 {
    public Handler c;
    public boolean d;
    public final xd4 e;
    public final vd4 f;
    public final rd4 g;

    public zd4(p54 p54Var) {
        super(p54Var);
        this.d = true;
        this.e = new xd4(this);
        this.f = new vd4(this);
        this.g = new rd4(this);
    }

    public static /* bridge */ /* synthetic */ void q(zd4 zd4Var, long j) {
        zd4Var.h();
        zd4Var.u();
        zd4Var.a.d().v().b("Activity paused, time", Long.valueOf(j));
        zd4Var.g.a(j);
        if (zd4Var.a.z().D()) {
            zd4Var.f.b(j);
        }
    }

    public static /* bridge */ /* synthetic */ void r(zd4 zd4Var, long j) {
        zd4Var.h();
        zd4Var.u();
        zd4Var.a.d().v().b("Activity resumed, time", Long.valueOf(j));
        boolean zB = zd4Var.a.z().B(null, a24.I0);
        p54 p54Var = zd4Var.a;
        if (zB) {
            if (p54Var.z().D() || zd4Var.d) {
                zd4Var.f.c(j);
            }
        } else if (p54Var.z().D() || zd4Var.a.F().r.b()) {
            zd4Var.f.c(j);
        }
        zd4Var.g.b();
        xd4 xd4Var = zd4Var.e;
        xd4Var.a.h();
        if (xd4Var.a.a.o()) {
            xd4Var.b(xd4Var.a.a.a().a(), false);
        }
    }

    @Override // defpackage.l34
    public final boolean n() {
        return false;
    }

    public final void s(boolean z) {
        h();
        this.d = z;
    }

    public final boolean t() {
        h();
        return this.d;
    }

    public final void u() {
        h();
        if (this.c == null) {
            this.c = new bx3(Looper.getMainLooper());
        }
    }
}
