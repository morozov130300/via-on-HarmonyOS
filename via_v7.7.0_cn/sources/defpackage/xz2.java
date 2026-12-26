package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class xz2 extends wt1 {
    public final AtomicBoolean l = new AtomicBoolean(false);

    public static /* synthetic */ void n(xz2 xz2Var, fx1 fx1Var, Object obj) {
        if (xz2Var.l.compareAndSet(true, false)) {
            fx1Var.a(obj);
        }
    }

    @Override // androidx.lifecycle.LiveData
    public void g(ql1 ql1Var, final fx1 fx1Var) {
        if (f()) {
            he3.i("Multiple observers registered but only one will be notified of changes.", new Object[0]);
        }
        super.g(ql1Var, new fx1() { // from class: wz2
            @Override // defpackage.fx1
            public final void a(Object obj) {
                xz2.n(this.a, fx1Var, obj);
            }
        });
    }

    @Override // defpackage.wt1, androidx.lifecycle.LiveData
    public void m(Object obj) {
        this.l.set(true);
        super.m(obj);
    }

    public void o() {
        m(null);
    }
}
