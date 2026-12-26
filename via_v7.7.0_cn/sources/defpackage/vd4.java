package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class vd4 {
    public long a;
    public long b;
    public final st3 c;
    public final /* synthetic */ zd4 d;

    public vd4(zd4 zd4Var) {
        this.d = zd4Var;
        this.c = new td4(this, zd4Var.a);
        long jB = zd4Var.a.a().b();
        this.a = jB;
        this.b = jB;
    }

    public final void a() {
        this.c.b();
        this.a = 0L;
        this.b = 0L;
    }

    public final void b(long j) {
        this.c.b();
    }

    public final void c(long j) {
        this.d.h();
        this.c.b();
        this.a = j;
        this.b = j;
    }

    public final boolean d(boolean z, boolean z2, long j) {
        this.d.h();
        this.d.i();
        lj4.b();
        boolean zB = this.d.a.z().B(null, a24.h0);
        zd4 zd4Var = this.d;
        if (!zB) {
            zd4Var.a.F().o.b(this.d.a.a().a());
        } else if (zd4Var.a.o()) {
            this.d.a.F().o.b(this.d.a.a().a());
        }
        long j2 = j - this.a;
        if (!z && j2 < 1000) {
            this.d.a.d().v().b("Screen exposed for less than 1000 ms. Event not sent. time", Long.valueOf(j2));
            return false;
        }
        if (!z2) {
            j2 = j - this.b;
            this.b = j;
        }
        this.d.a.d().v().b("Recording user engagement, ms", Long.valueOf(j2));
        Bundle bundle = new Bundle();
        bundle.putLong("_et", j2);
        sf4.y(this.d.a.K().s(!this.d.a.z().D()), bundle, true);
        if (!z2) {
            this.d.a.I().u("auto", "_e", bundle);
        }
        this.a = j;
        this.c.b();
        this.c.d(3600000L);
        return true;
    }
}
