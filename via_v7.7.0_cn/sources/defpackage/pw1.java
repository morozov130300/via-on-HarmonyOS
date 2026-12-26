package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class pw1 extends b0 {
    public final g82 e;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a extends bc {
        public final g82 p;

        public a(ex1 ex1Var, g82 g82Var) {
            super(ex1Var);
            this.p = g82Var;
        }

        @Override // defpackage.ex1
        public void onNext(Object obj) {
            if (this.o != 0) {
                this.c.onNext(null);
                return;
            }
            try {
                if (this.p.test(obj)) {
                    this.c.onNext(obj);
                }
            } catch (Throwable th) {
                c(th);
            }
        }

        @Override // defpackage.jz2
        public Object poll() {
            Object objPoll;
            do {
                objPoll = this.m.poll();
                if (objPoll == null) {
                    break;
                }
            } while (!this.p.test(objPoll));
            return objPoll;
        }

        @Override // defpackage.ya2
        public int requestFusion(int i) {
            return d(i);
        }
    }

    public pw1(zw1 zw1Var, g82 g82Var) {
        super(zw1Var);
        this.e = g82Var;
    }

    @Override // defpackage.iw1
    public void H(ex1 ex1Var) {
        this.c.b(new a(ex1Var, this.e));
    }
}
