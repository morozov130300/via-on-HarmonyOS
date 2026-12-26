package defpackage;

import androidx.lifecycle.LiveData;
import java.util.List;
import java.util.concurrent.Callable;
import mark.via.common.rx.AutoDisposeViewModel;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class hy1 extends AutoDisposeViewModel {
    public final ky1 f;
    public final wt1 g = new wt1();
    public final wt1 h = new wt1();
    public boolean i = false;
    public long j;

    public hy1(ky1 ky1Var) {
        this.f = ky1Var;
    }

    public static /* synthetic */ void l(hy1 hy1Var, List list) {
        hy1Var.g.m(list);
        hy1Var.h.m(Boolean.valueOf(list.isEmpty()));
    }

    public static /* synthetic */ boolean m(hy1 hy1Var, long j, List list) {
        return j == hy1Var.j;
    }

    public static /* synthetic */ void o(hy1 hy1Var, List list) {
        hy1Var.i = true;
        hy1Var.g.m(list);
        hy1Var.h.m(Boolean.valueOf(list.isEmpty()));
    }

    public static /* synthetic */ boolean q(hy1 hy1Var, long j, List list) {
        return j == hy1Var.j;
    }

    public LiveData r() {
        return this.g;
    }

    public void s() {
        this.j++;
    }

    public LiveData t() {
        return this.h;
    }

    public void u() {
        final long j = this.j + 1;
        this.j = j;
        ((as1) nz2.k(new Callable() { // from class: ey1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                hy1 hy1Var = this.c;
                return hy1Var.f.b(hy1Var.i);
            }
        }).r(tk2.c()).n(j4.b()).i(new g82() { // from class: fy1
            @Override // defpackage.g82
            public final boolean test(Object obj) {
                return hy1.q(this.c, j, (List) obj);
            }
        }).q(ji2.c(this))).a(new l20() { // from class: gy1
            @Override // defpackage.l20
            public final void accept(Object obj) {
                hy1.o(this.c, (List) obj);
            }
        }, new c73());
    }

    public jy1 v(int i) {
        List list = (List) this.g.e();
        if (list == null || i < 0 || i >= list.size()) {
            return null;
        }
        jy1 jy1Var = (jy1) list.remove(i);
        this.f.a(jy1Var);
        if (list.isEmpty()) {
            this.h.m(Boolean.TRUE);
        }
        return jy1Var;
    }

    public void w(final String str) {
        if (str == null || str.length() == 0) {
            u();
            return;
        }
        final long j = this.j + 1;
        this.j = j;
        ((as1) nz2.k(new Callable() { // from class: by1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.c.f.c(str);
            }
        }).r(tk2.c()).n(j4.b()).i(new g82() { // from class: cy1
            @Override // defpackage.g82
            public final boolean test(Object obj) {
                return hy1.m(this.c, j, (List) obj);
            }
        }).q(ji2.c(this))).a(new l20() { // from class: dy1
            @Override // defpackage.l20
            public final void accept(Object obj) {
                hy1.l(this.c, (List) obj);
            }
        }, new c73());
    }
}
