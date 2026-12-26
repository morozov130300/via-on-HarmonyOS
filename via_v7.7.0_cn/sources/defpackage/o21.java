package defpackage;

import com.tuyafeng.blocker.utils.FilterUtils;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class o21 implements lh2 {
    public final r82 a;
    public final ae b;

    public o21(r82 r82Var, ae aeVar) {
        this.a = r82Var;
        this.b = aeVar;
    }

    public static /* synthetic */ b03 b(final o21 o21Var, final c21 c21Var) {
        o21Var.getClass();
        return nz2.k(new Callable() { // from class: n21
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.c.b.c(c21Var);
            }
        }).r(tk2.c());
    }

    public static /* synthetic */ wh3 c(FilterUtils.DownloadResult downloadResult) {
        return downloadResult == FilterUtils.DownloadResult.FAILED ? wh3.a("Subscription download failed") : wh3.b("Subscription download completed");
    }

    public static /* synthetic */ void f(o21 o21Var, List list) {
        if (o21Var.b.n()) {
            if (list.contains(FilterUtils.DownloadResult.CHANGED) || list.contains(FilterUtils.DownloadResult.UNCHANGED)) {
                o21Var.a.l0("filter_subscriptions", System.currentTimeMillis());
            }
        }
    }

    public static /* synthetic */ boolean g(long j, c21 c21Var) {
        return c21Var.h() && c21Var.g() != null && c21Var.d() < j;
    }

    @Override // defpackage.lh2
    public iw1 a() {
        long jW = this.a.w("filter_subscriptions");
        long jC2 = this.a.c2("filter_subscriptions");
        final long jCurrentTimeMillis = System.currentTimeMillis() - jW;
        if (jW < 3600000 || jC2 >= jCurrentTimeMillis) {
            return iw1.o();
        }
        final ae aeVar = this.b;
        Objects.requireNonNull(aeVar);
        return nz2.k(new Callable() { // from class: g21
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return aeVar.g();
            }
        }).j(new n71() { // from class: h21
            @Override // defpackage.n71
            public final Object apply(Object obj) {
                return o21.h((List) obj);
            }
        }).p(new g82() { // from class: i21
            @Override // defpackage.g82
            public final boolean test(Object obj) {
                return o21.g(jCurrentTimeMillis, (c21) obj);
            }
        }).u(new n71() { // from class: j21
            @Override // defpackage.n71
            public final Object apply(Object obj) {
                return o21.b(this.c, (c21) obj);
            }
        }).O().f(new l20() { // from class: k21
            @Override // defpackage.l20
            public final void accept(Object obj) {
                o21.f(this.c, (List) obj);
            }
        }).j(new n71() { // from class: l21
            @Override // defpackage.n71
            public final Object apply(Object obj) {
                return o21.e((List) obj);
            }
        }).C(new n71() { // from class: m21
            @Override // defpackage.n71
            public final Object apply(Object obj) {
                return o21.c((FilterUtils.DownloadResult) obj);
            }
        });
    }

    public static /* synthetic */ Iterable e(List list) {
        return list;
    }

    public static /* synthetic */ Iterable h(List list) {
        return list;
    }
}
