package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ww1 extends b0 {
    public final n71 e;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a extends bc {
        public final n71 p;

        public a(ex1 ex1Var, n71 n71Var) {
            super(ex1Var);
            this.p = n71Var;
        }

        @Override // defpackage.ex1
        public void onNext(Object obj) {
            if (this.n) {
                return;
            }
            if (this.o != 0) {
                this.c.onNext(null);
                return;
            }
            try {
                Object objApply = this.p.apply(obj);
                Objects.requireNonNull(objApply, "The mapper function returned a null value.");
                this.c.onNext(objApply);
            } catch (Throwable th) {
                c(th);
            }
        }

        @Override // defpackage.jz2
        public Object poll() {
            Object objPoll = this.m.poll();
            if (objPoll == null) {
                return null;
            }
            Object objApply = this.p.apply(objPoll);
            Objects.requireNonNull(objApply, "The mapper function returned a null value.");
            return objApply;
        }

        @Override // defpackage.ya2
        public int requestFusion(int i) {
            return d(i);
        }
    }

    public ww1(zw1 zw1Var, n71 n71Var) {
        super(zw1Var);
        this.e = n71Var;
    }

    @Override // defpackage.iw1
    public void H(ex1 ex1Var) {
        this.c.b(new a(ex1Var, this.e));
    }
}
