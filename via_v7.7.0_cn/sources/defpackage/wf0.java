package defpackage;

import android.os.SystemClock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class wf0 implements pz1 {
    public final mx0 b;
    public final rn0 c;
    public final Map a = new HashMap();
    public final rz1 d = new rz1();
    public final tz1 e = new tz1();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements Runnable {
        public final /* synthetic */ rl0 c;
        public final /* synthetic */ int e;
        public final /* synthetic */ int m;

        public a(rl0 rl0Var, int i, int i2) {
            this.c = rl0Var;
            this.e = i;
            this.m = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            wf0.this.c.b(this.c);
            wf0.this.e.v(this.c, this.e, this.m);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements Runnable {
        public final /* synthetic */ rl0 c;

        public b(rl0 rl0Var) {
            this.c = rl0Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            rz1 rz1Var = wf0.this.d;
            rl0 rl0Var = this.c;
            rz1Var.S(rl0Var, rl0Var.c(), this.c.r());
        }
    }

    public wf0(mx0 mx0Var, rn0 rn0Var) {
        this.b = mx0Var;
        this.c = rn0Var;
    }

    @Override // defpackage.pz1
    public void a(rl0 rl0Var, uk0 uk0Var, long j, long j2) {
        Long l = (Long) this.a.get(Long.valueOf(rl0Var.j()));
        long jElapsedRealtime = l == null ? 0L : SystemClock.elapsedRealtime() - l.longValue();
        if (l == null || jElapsedRealtime > 1000 || (j == j2 && rl0Var.c() != rl0Var.r())) {
            this.a.put(Long.valueOf(rl0Var.j()), Long.valueOf(SystemClock.elapsedRealtime()));
            List<uk0> listG = this.c.g(rl0Var.j());
            if (listG == null || listG.isEmpty()) {
                return;
            }
            long jB = 0;
            for (uk0 uk0Var2 : listG) {
                jB += uk0Var2.b();
                uk0Var2.g();
            }
            if (rl0Var.r() <= 0 || jB < rl0Var.r()) {
                long jC = ((jB < rl0Var.c() ? jB : jB - rl0Var.c()) * 1000) / Math.max(100L, jElapsedRealtime);
                if (rl0Var.p() != 0) {
                    jC = ((rl0Var.p() * 3) + jC) / 4;
                }
                rl0Var.P(jC);
            } else {
                rl0Var.P(-1L);
            }
            rl0Var.z(jB);
            this.c.i(uk0Var);
            this.c.b(rl0Var);
            this.b.a().execute(new b(rl0Var));
        }
    }

    @Override // defpackage.pz1
    public void b(rl0 rl0Var, int i, int i2) {
        if (i2 == 92) {
            this.a.put(Long.valueOf(rl0Var.j()), Long.valueOf(SystemClock.elapsedRealtime()));
        }
        this.b.a().execute(new a(rl0Var, i, i2));
    }

    @Override // defpackage.pz1
    public void c(qz1 qz1Var) {
        this.d.a(qz1Var);
    }

    @Override // defpackage.pz1
    public void d(sz1 sz1Var) {
        this.e.a(sz1Var);
    }

    @Override // defpackage.pz1
    public void e(qz1 qz1Var) {
        this.d.b(qz1Var);
    }

    @Override // defpackage.pz1
    public void f(sz1 sz1Var) {
        this.e.b(sz1Var);
    }
}
