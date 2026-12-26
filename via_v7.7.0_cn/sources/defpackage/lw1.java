package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class lw1 extends b0 {
    public final n71 e;
    public final nc m;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a extends bc {
        public final n71 p;
        public final nc q;
        public Object r;
        public boolean s;

        public a(ex1 ex1Var, n71 n71Var, nc ncVar) {
            super(ex1Var);
            this.p = n71Var;
            this.q = ncVar;
        }

        @Override // defpackage.ex1
        public void onNext(Object obj) {
            if (this.n) {
                return;
            }
            if (this.o != 0) {
                this.c.onNext(obj);
                return;
            }
            try {
                Object objApply = this.p.apply(obj);
                if (this.s) {
                    boolean zA = this.q.a(this.r, objApply);
                    this.r = objApply;
                    if (zA) {
                        return;
                    }
                } else {
                    this.s = true;
                    this.r = objApply;
                }
                this.c.onNext(obj);
            } catch (Throwable th) {
                c(th);
            }
        }

        @Override // defpackage.jz2
        public Object poll() {
            while (true) {
                Object objPoll = this.m.poll();
                if (objPoll == null) {
                    return null;
                }
                Object objApply = this.p.apply(objPoll);
                if (!this.s) {
                    this.s = true;
                    this.r = objApply;
                    return objPoll;
                }
                if (!this.q.a(this.r, objApply)) {
                    this.r = objApply;
                    return objPoll;
                }
                this.r = objApply;
            }
        }

        @Override // defpackage.ya2
        public int requestFusion(int i) {
            return d(i);
        }
    }

    public lw1(zw1 zw1Var, n71 n71Var, nc ncVar) {
        super(zw1Var);
        this.e = n71Var;
        this.m = ncVar;
    }

    @Override // defpackage.iw1
    public void H(ex1 ex1Var) {
        this.c.b(new a(ex1Var, this.e, this.m));
    }
}
