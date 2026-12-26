package io.reactivex.rxjava3.internal.operators.single;

import defpackage.b03;
import defpackage.hx0;
import defpackage.ii2;
import defpackage.n71;
import defpackage.nz2;
import defpackage.wj0;
import defpackage.yz2;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class SingleZipArray extends nz2 {
    public final b03[] a;
    public final n71 b;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class ZipCoordinator<T, R> extends AtomicInteger implements wj0 {
        private static final long serialVersionUID = -5556924161382950569L;
        final yz2 downstream;
        final ZipSingleObserver<T>[] observers;
        Object[] values;
        final n71 zipper;

        public ZipCoordinator(yz2 yz2Var, int i, n71 n71Var) {
            super(i);
            this.downstream = yz2Var;
            this.zipper = n71Var;
            ZipSingleObserver<T>[] zipSingleObserverArr = new ZipSingleObserver[i];
            for (int i2 = 0; i2 < i; i2++) {
                zipSingleObserverArr[i2] = new ZipSingleObserver<>(this, i2);
            }
            this.observers = zipSingleObserverArr;
            this.values = new Object[i];
        }

        @Override // defpackage.wj0
        public void dispose() {
            if (getAndSet(0) > 0) {
                for (ZipSingleObserver<T> zipSingleObserver : this.observers) {
                    zipSingleObserver.dispose();
                }
                this.values = null;
            }
        }

        public void disposeExcept(int i) {
            ZipSingleObserver<T>[] zipSingleObserverArr = this.observers;
            int length = zipSingleObserverArr.length;
            for (int i2 = 0; i2 < i; i2++) {
                zipSingleObserverArr[i2].dispose();
            }
            while (true) {
                i++;
                if (i >= length) {
                    return;
                } else {
                    zipSingleObserverArr[i].dispose();
                }
            }
        }

        public void innerError(Throwable th, int i) {
            if (getAndSet(0) <= 0) {
                ii2.o(th);
                return;
            }
            disposeExcept(i);
            this.values = null;
            this.downstream.onError(th);
        }

        public void innerSuccess(T t, int i) {
            Object[] objArr = this.values;
            if (objArr != null) {
                objArr[i] = t;
            }
            if (decrementAndGet() == 0) {
                try {
                    Object objApply = this.zipper.apply(objArr);
                    Objects.requireNonNull(objApply, "The zipper returned a null value");
                    this.values = null;
                    this.downstream.onSuccess(objApply);
                } catch (Throwable th) {
                    hx0.b(th);
                    this.values = null;
                    this.downstream.onError(th);
                }
            }
        }

        @Override // defpackage.wj0
        public boolean isDisposed() {
            return get() <= 0;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class ZipSingleObserver<T> extends AtomicReference<wj0> implements yz2 {
        private static final long serialVersionUID = 3323743579927613702L;
        final int index;
        final ZipCoordinator<T, ?> parent;

        public ZipSingleObserver(ZipCoordinator<T, ?> zipCoordinator, int i) {
            this.parent = zipCoordinator;
            this.index = i;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // defpackage.yz2
        public void onError(Throwable th) {
            this.parent.innerError(th, this.index);
        }

        @Override // defpackage.yz2
        public void onSubscribe(wj0 wj0Var) {
            DisposableHelper.setOnce(this, wj0Var);
        }

        @Override // defpackage.yz2
        public void onSuccess(T t) {
            this.parent.innerSuccess(t, this.index);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public final class a implements n71 {
        public a() {
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // defpackage.n71
        public Object apply(Object obj) {
            Object objApply = SingleZipArray.this.b.apply(new Object[]{obj});
            Objects.requireNonNull(objApply, "The zipper returned a null value");
            return objApply;
        }
    }

    public SingleZipArray(b03[] b03VarArr, n71 n71Var) {
        this.a = b03VarArr;
        this.b = n71Var;
    }

    @Override // defpackage.nz2
    public void q(yz2 yz2Var) {
        b03[] b03VarArr = this.a;
        int length = b03VarArr.length;
        if (length == 1) {
            b03VarArr[0].c(new io.reactivex.rxjava3.internal.operators.single.a.C0038a(yz2Var, new a()));
            return;
        }
        ZipCoordinator zipCoordinator = new ZipCoordinator(yz2Var, length, this.b);
        yz2Var.onSubscribe(zipCoordinator);
        for (int i = 0; i < length && !zipCoordinator.isDisposed(); i++) {
            b03 b03Var = b03VarArr[i];
            if (b03Var == null) {
                zipCoordinator.innerError(new NullPointerException("One of the sources is null"), i);
                return;
            }
            b03Var.c(zipCoordinator.observers[i]);
        }
    }
}
