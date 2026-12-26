package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class y93 implements qn0 {
    public static volatile y93 d;
    public final el0 a;
    public final rn0 b;
    public final pz1 c;

    public y93(Context context) {
        we0 we0VarF = we0.f();
        we0VarF.g(context);
        pz1 pz1VarC = we0VarF.c();
        this.c = pz1VarC;
        rn0 rn0VarA = we0VarF.a();
        this.b = rn0VarA;
        this.a = new el0(new mh0(), we0VarF.e(), rn0VarA, pz1VarC);
    }

    public static y93 q(Context context) {
        if (d == null) {
            synchronized (y93.class) {
                try {
                    if (d == null) {
                        d = new y93(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return d;
    }

    @Override // defpackage.qn0
    public List a() {
        return this.b.a();
    }

    @Override // defpackage.qn0
    public boolean b(rl0 rl0Var) {
        return this.b.b(rl0Var);
    }

    @Override // defpackage.qn0
    public void c(qz1 qz1Var) {
        this.c.c(qz1Var);
    }

    @Override // defpackage.qn0
    public void d(sz1 sz1Var) {
        this.c.d(sz1Var);
    }

    @Override // defpackage.qn0
    public void e(qz1 qz1Var) {
        this.c.e(qz1Var);
    }

    @Override // defpackage.qn0
    public void f(sz1 sz1Var) {
        this.c.f(sz1Var);
    }

    @Override // defpackage.qn0
    public boolean g() {
        return this.a.g();
    }

    @Override // defpackage.qn0
    public boolean h(long j) {
        return this.a.l(j);
    }

    @Override // defpackage.qn0
    public long i(rl0 rl0Var) {
        return this.a.e(rl0Var);
    }

    @Override // defpackage.qn0
    public boolean j() {
        return this.a.f();
    }

    @Override // defpackage.qn0
    public boolean k() {
        return this.a.j();
    }

    @Override // defpackage.qn0
    public boolean l(long j) {
        return this.a.k(j);
    }

    @Override // defpackage.qn0
    public boolean m(long j) {
        return this.a.c(j);
    }

    @Override // defpackage.qn0
    public boolean n(long j) {
        return this.a.i(j);
    }

    @Override // defpackage.qn0
    public boolean o() {
        return this.a.m();
    }

    public bc3 p(rl0 rl0Var) {
        return this.a.d(rl0Var);
    }

    public rl0 r(long j) {
        return this.b.l(j);
    }
}
