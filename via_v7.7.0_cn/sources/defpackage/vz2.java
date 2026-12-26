package defpackage;

import io.reactivex.rxjava3.disposables.a;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class vz2 extends nz2 {
    public final Object a;

    public vz2(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.nz2
    public void q(yz2 yz2Var) {
        yz2Var.onSubscribe(a.a());
        yz2Var.onSuccess(this.a);
    }
}
