package defpackage;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class qr2 implements lh2 {
    public final r82 a;
    public final tl2 b;

    public qr2(r82 r82Var, tl2 tl2Var) {
        this.a = r82Var;
        this.b = tl2Var;
    }

    public static /* synthetic */ wh3 c(qr2 qr2Var, tq2 tq2Var) {
        qr2Var.getClass();
        int iE = tq2Var.e();
        il2 il2VarE = il2.e(on0.c(tq2Var.b()), tq2Var.b());
        if (il2VarE == null || !qr2Var.b.k(iE, il2VarE)) {
            return wh3.a("Unknown error, script: " + tq2Var.g());
        }
        qr2Var.b.J(il2VarE.d());
        return wh3.b("Update " + tq2Var.g() + " done");
    }

    public static /* synthetic */ boolean d(long j, tq2 tq2Var) {
        return tq2Var.j() && tq2Var.b() != null && !tq2Var.b().isEmpty() && tq2Var.f() < j;
    }

    @Override // defpackage.lh2
    public iw1 a() {
        long jW = this.a.w("scripts");
        long jC2 = this.a.c2("scripts");
        final long jCurrentTimeMillis = System.currentTimeMillis() - jW;
        if (jW < 3600000 || jC2 >= jCurrentTimeMillis) {
            return iw1.o();
        }
        final tl2 tl2Var = this.b;
        Objects.requireNonNull(tl2Var);
        return nz2.k(new Callable() { // from class: kr2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return tl2Var.p();
            }
        }).j(new n71() { // from class: lr2
            @Override // defpackage.n71
            public final Object apply(Object obj) {
                return qr2.e((List) obj);
            }
        }).p(new g82() { // from class: mr2
            @Override // defpackage.g82
            public final boolean test(Object obj) {
                return qr2.d(jCurrentTimeMillis, (tq2) obj);
            }
        }).q(new n71() { // from class: nr2
            @Override // defpackage.n71
            public final Object apply(Object obj) {
                return this.c.g((tq2) obj);
            }
        }).l(new h1() { // from class: or2
            @Override // defpackage.h1
            public final void run() {
                this.a.a.l0("scripts", System.currentTimeMillis());
            }
        });
    }

    public final iw1 g(final tq2 tq2Var) {
        return iw1.x(new Callable() { // from class: pr2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return qr2.c(this.c, tq2Var);
            }
        }).I(tk2.c());
    }

    public static /* synthetic */ Iterable e(List list) {
        return list;
    }
}
