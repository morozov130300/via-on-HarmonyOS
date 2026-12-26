package io.reactivex.rxjava3.internal.disposables;

import defpackage.ii2;
import defpackage.v7;
import defpackage.wj0;
import io.reactivex.rxjava3.exceptions.ProtocolViolationException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public enum DisposableHelper implements wj0 {
    DISPOSED;

    public static boolean dispose(AtomicReference<wj0> atomicReference) {
        wj0 andSet;
        wj0 wj0Var = atomicReference.get();
        DisposableHelper disposableHelper = DISPOSED;
        if (wj0Var == disposableHelper || (andSet = atomicReference.getAndSet(disposableHelper)) == disposableHelper) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.dispose();
        return true;
    }

    public static boolean isDisposed(wj0 wj0Var) {
        return wj0Var == DISPOSED;
    }

    public static boolean replace(AtomicReference<wj0> atomicReference, wj0 wj0Var) {
        wj0 wj0Var2;
        do {
            wj0Var2 = atomicReference.get();
            if (wj0Var2 == DISPOSED) {
                if (wj0Var == null) {
                    return false;
                }
                wj0Var.dispose();
                return false;
            }
        } while (!v7.a(atomicReference, wj0Var2, wj0Var));
        return true;
    }

    public static void reportDisposableSet() {
        ii2.o(new ProtocolViolationException("Disposable already set!"));
    }

    public static boolean set(AtomicReference<wj0> atomicReference, wj0 wj0Var) {
        wj0 wj0Var2;
        do {
            wj0Var2 = atomicReference.get();
            if (wj0Var2 == DISPOSED) {
                if (wj0Var == null) {
                    return false;
                }
                wj0Var.dispose();
                return false;
            }
        } while (!v7.a(atomicReference, wj0Var2, wj0Var));
        if (wj0Var2 == null) {
            return true;
        }
        wj0Var2.dispose();
        return true;
    }

    public static boolean setOnce(AtomicReference<wj0> atomicReference, wj0 wj0Var) {
        Objects.requireNonNull(wj0Var, "d is null");
        if (v7.a(atomicReference, null, wj0Var)) {
            return true;
        }
        wj0Var.dispose();
        if (atomicReference.get() == DISPOSED) {
            return false;
        }
        reportDisposableSet();
        return false;
    }

    public static boolean trySet(AtomicReference<wj0> atomicReference, wj0 wj0Var) {
        if (v7.a(atomicReference, null, wj0Var)) {
            return true;
        }
        if (atomicReference.get() != DISPOSED) {
            return false;
        }
        wj0Var.dispose();
        return false;
    }

    public static boolean validate(wj0 wj0Var, wj0 wj0Var2) {
        if (wj0Var2 == null) {
            ii2.o(new NullPointerException("next is null"));
            return false;
        }
        if (wj0Var == null) {
            return true;
        }
        wj0Var2.dispose();
        reportDisposableSet();
        return false;
    }

    @Override // defpackage.wj0
    public boolean isDisposed() {
        return true;
    }

    @Override // defpackage.wj0
    public void dispose() {
    }
}
