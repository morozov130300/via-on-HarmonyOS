package defpackage;

import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class l00 extends g00 {
    public final Throwable a;

    public l00(Throwable th) {
        this.a = th;
    }

    @Override // defpackage.g00
    public void i(n00 n00Var) {
        EmptyDisposable.error(this.a, n00Var);
    }
}
