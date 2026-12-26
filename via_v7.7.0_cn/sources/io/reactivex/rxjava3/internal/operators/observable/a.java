package io.reactivex.rxjava3.internal.operators.observable;

import defpackage.bk2;
import defpackage.ex1;
import defpackage.iw1;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class a extends iw1 implements bk2 {
    public final Object c;

    public a(Object obj) {
        this.c = obj;
    }

    @Override // defpackage.iw1
    public void H(ex1 ex1Var) {
        ObservableScalarXMap.ScalarDisposable scalarDisposable = new ObservableScalarXMap.ScalarDisposable(ex1Var, this.c);
        ex1Var.onSubscribe(scalarDisposable);
        scalarDisposable.run();
    }

    @Override // defpackage.bk2, defpackage.k73
    public Object get() {
        return this.c;
    }
}
