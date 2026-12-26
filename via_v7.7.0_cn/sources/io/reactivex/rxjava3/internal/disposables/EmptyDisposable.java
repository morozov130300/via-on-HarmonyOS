package io.reactivex.rxjava3.internal.disposables;

import defpackage.ex1;
import defpackage.n00;
import defpackage.va2;
import defpackage.xr1;
import defpackage.yz2;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public enum EmptyDisposable implements va2 {
    INSTANCE,
    NEVER;

    public static void complete(ex1 ex1Var) {
        ex1Var.onSubscribe(INSTANCE);
        ex1Var.onComplete();
    }

    public static void error(Throwable th, ex1 ex1Var) {
        ex1Var.onSubscribe(INSTANCE);
        ex1Var.onError(th);
    }

    @Override // defpackage.wj0
    public boolean isDisposed() {
        return this == INSTANCE;
    }

    @Override // defpackage.jz2
    public boolean isEmpty() {
        return true;
    }

    @Override // defpackage.jz2
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // defpackage.jz2
    public Object poll() {
        return null;
    }

    @Override // defpackage.ya2
    public int requestFusion(int i) {
        return i & 2;
    }

    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public static void complete(xr1 xr1Var) {
        xr1Var.onSubscribe(INSTANCE);
        xr1Var.onComplete();
    }

    public static void error(Throwable th, n00 n00Var) {
        n00Var.onSubscribe(INSTANCE);
        n00Var.onError(th);
    }

    public static void complete(n00 n00Var) {
        n00Var.onSubscribe(INSTANCE);
        n00Var.onComplete();
    }

    public static void error(Throwable th, yz2 yz2Var) {
        yz2Var.onSubscribe(INSTANCE);
        yz2Var.onError(th);
    }

    public static void error(Throwable th, xr1 xr1Var) {
        xr1Var.onSubscribe(INSTANCE);
        xr1Var.onError(th);
    }

    @Override // defpackage.jz2
    public void clear() {
    }

    @Override // defpackage.wj0
    public void dispose() {
    }
}
