package defpackage;

import io.reactivex.rxjava3.disposables.a;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class vr1 extends pr1 implements bk2 {
    public final Object c;

    public vr1(Object obj) {
        this.c = obj;
    }

    @Override // defpackage.bk2, defpackage.k73
    public Object get() {
        return this.c;
    }

    @Override // defpackage.pr1
    public void n(xr1 xr1Var) {
        xr1Var.onSubscribe(a.a());
        xr1Var.onSuccess(this.c);
    }
}
