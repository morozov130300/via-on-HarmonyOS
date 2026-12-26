package defpackage;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class dx1 extends nz2 {
    public final zw1 a;
    public final k73 b;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a implements ex1, wj0 {
        public final yz2 c;
        public Collection e;
        public wj0 m;

        public a(yz2 yz2Var, Collection collection) {
            this.c = yz2Var;
            this.e = collection;
        }

        @Override // defpackage.wj0
        public void dispose() {
            this.m.dispose();
        }

        @Override // defpackage.wj0
        public boolean isDisposed() {
            return this.m.isDisposed();
        }

        @Override // defpackage.ex1
        public void onComplete() {
            Collection collection = this.e;
            this.e = null;
            this.c.onSuccess(collection);
        }

        @Override // defpackage.ex1
        public void onError(Throwable th) {
            this.e = null;
            this.c.onError(th);
        }

        @Override // defpackage.ex1
        public void onNext(Object obj) {
            this.e.add(obj);
        }

        @Override // defpackage.ex1
        public void onSubscribe(wj0 wj0Var) {
            if (DisposableHelper.validate(this.m, wj0Var)) {
                this.m = wj0Var;
                this.c.onSubscribe(this);
            }
        }
    }

    public dx1(zw1 zw1Var, int i) {
        this.a = zw1Var;
        this.b = y71.a(i);
    }

    @Override // defpackage.nz2
    public void q(yz2 yz2Var) {
        try {
            this.a.b(new a(yz2Var, (Collection) ExceptionHelper.c(this.b.get(), "The collectionSupplier returned a null Collection.")));
        } catch (Throwable th) {
            hx0.b(th);
            EmptyDisposable.error(th, yz2Var);
        }
    }
}
