package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class jc0 implements bc3 {
    public static final String o = "jc0";
    public final rl0 c;
    public final pz1 e;
    public final x01 m;
    public final String n;

    public jc0(rl0 rl0Var, x01 x01Var, pz1 pz1Var) {
        this.c = rl0Var;
        this.n = rl0Var.t();
        this.e = pz1Var;
        this.m = x01Var;
        rl0Var.T(null);
    }

    @Override // defpackage.bc3
    public void a() {
        gz2.d(o, "Data uri task can not be paused");
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ol0 call() {
        if (ql0.e(this.c.q())) {
            return ol0.d();
        }
        yk0 yk0VarF = !nc0.e(this.n) ? yk0.f(2) : null;
        if (yk0VarF == null) {
            yk0VarF = d();
        }
        if (yk0VarF == null) {
            c(100);
            return ol0.d();
        }
        this.c.A(yk0VarF.c());
        this.c.B(yk0VarF.d());
        c(200);
        return ol0.c(yk0VarF);
    }

    public final void c(int i) {
        if (this.c.q() == i) {
            return;
        }
        int iQ = this.c.q();
        this.c.Q(i);
        this.e.b(this.c, iQ, i);
    }

    public final yk0 d() {
        yk0 yk0VarF;
        try {
            r01 r01VarA = this.m.a(this.c.g());
            try {
                try {
                    r01VarA.a(0L);
                    if (nc0.h(this.n, r01VarA)) {
                        r01VarA.b();
                        yk0VarF = null;
                    } else {
                        yk0VarF = yk0.f(40);
                    }
                    try {
                        r01VarA.close();
                        return yk0VarF;
                    } catch (IOException e) {
                        return yk0VarF == null ? yk0.h(12, e) : yk0VarF;
                    }
                } catch (IOException e2) {
                    yk0 yk0VarH = yk0.h(12, e2);
                    try {
                        r01VarA.close();
                        return yk0VarH;
                    } catch (IOException e3) {
                        return yk0VarH == null ? yk0.h(12, e3) : yk0VarH;
                    }
                }
            } catch (Throwable th) {
                try {
                    r01VarA.close();
                } catch (IOException e4) {
                    yk0.h(12, e4);
                }
                throw th;
            }
        } catch (IOException | IllegalArgumentException e5) {
            gz2.c(o, e5.getMessage(), e5);
            return yk0.h(12, e5);
        }
    }
}
