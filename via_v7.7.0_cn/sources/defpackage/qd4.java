package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class qd4 implements Runnable {
    public final long c;
    public final long e;
    public final /* synthetic */ rd4 m;

    public qd4(rd4 rd4Var, long j, long j2) {
        this.m = rd4Var;
        this.c = j;
        this.e = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.m.b.a.f().z(new Runnable() { // from class: od4
            @Override // java.lang.Runnable
            public final void run() {
                qd4 qd4Var = this.c;
                rd4 rd4Var = qd4Var.m;
                long j = qd4Var.c;
                long j2 = qd4Var.e;
                rd4Var.b.h();
                rd4Var.b.a.d().q().a("Application going to the background");
                rd4Var.b.a.F().r.a(true);
                rd4Var.b.s(true);
                if (!rd4Var.b.a.z().D()) {
                    rd4Var.b.f.b(j2);
                    rd4Var.b.f.d(false, false, j2);
                }
                wk4.b();
                boolean zB = rd4Var.b.a.z().B(null, a24.D0);
                zd4 zd4Var = rd4Var.b;
                if (zB) {
                    zd4Var.a.d().u().b("Application backgrounded at: timestamp_millis", Long.valueOf(j));
                } else {
                    zd4Var.a.I().v("auto", "_ab", j, new Bundle());
                }
            }
        });
    }
}
