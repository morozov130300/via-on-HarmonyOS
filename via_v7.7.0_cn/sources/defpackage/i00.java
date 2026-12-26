package defpackage;

import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class i00 extends g00 {
    public final k73 a;

    public i00(k73 k73Var) {
        this.a = k73Var;
    }

    @Override // defpackage.g00
    public void i(n00 n00Var) {
        try {
            Object obj = this.a.get();
            Objects.requireNonNull(obj, "The completableSupplier returned a null CompletableSource");
            ((p00) obj).a(n00Var);
        } catch (Throwable th) {
            hx0.b(th);
            EmptyDisposable.error(th, n00Var);
        }
    }
}
