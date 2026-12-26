package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class qw1 extends iw1 {
    public final Object[] c;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a extends fc {
        public final ex1 c;
        public final Object[] e;
        public int m;
        public boolean n;
        public volatile boolean o;

        public a(ex1 ex1Var, Object[] objArr) {
            this.c = ex1Var;
            this.e = objArr;
        }

        public void a() {
            Object[] objArr = this.e;
            int length = objArr.length;
            for (int i = 0; i < length && !isDisposed(); i++) {
                Object obj = objArr[i];
                ex1 ex1Var = this.c;
                if (obj == null) {
                    ex1Var.onError(new NullPointerException("The element at index " + i + " is null"));
                    return;
                }
                ex1Var.onNext(obj);
            }
            if (isDisposed()) {
                return;
            }
            this.c.onComplete();
        }

        @Override // defpackage.jz2
        public void clear() {
            this.m = this.e.length;
        }

        @Override // defpackage.wj0
        public void dispose() {
            this.o = true;
        }

        @Override // defpackage.wj0
        public boolean isDisposed() {
            return this.o;
        }

        @Override // defpackage.jz2
        public boolean isEmpty() {
            return this.m == this.e.length;
        }

        @Override // defpackage.jz2
        public Object poll() {
            int i = this.m;
            Object[] objArr = this.e;
            if (i == objArr.length) {
                return null;
            }
            this.m = i + 1;
            Object obj = objArr[i];
            Objects.requireNonNull(obj, "The array element is null");
            return obj;
        }

        @Override // defpackage.ya2
        public int requestFusion(int i) {
            if ((i & 1) == 0) {
                return 0;
            }
            this.n = true;
            return 1;
        }
    }

    public qw1(Object[] objArr) {
        this.c = objArr;
    }

    @Override // defpackage.iw1
    public void H(ex1 ex1Var) {
        a aVar = new a(ex1Var, this.c);
        ex1Var.onSubscribe(aVar);
        if (aVar.n) {
            return;
        }
        aVar.a();
    }
}
