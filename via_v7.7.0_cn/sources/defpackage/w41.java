package defpackage;

import okio.a;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class w41 implements w33 {
    public final w33 c;

    public w41(w33 w33Var) {
        if (w33Var != null) {
            this.c = w33Var;
        } else {
            py1.a("delegate == null");
            throw null;
        }
    }

    @Override // defpackage.w33
    public long V(a aVar, long j) {
        return this.c.V(aVar, j);
    }

    public final w33 a() {
        return this.c;
    }

    @Override // defpackage.w33, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.c.close();
    }

    @Override // defpackage.w33
    public ne3 i() {
        return this.c.i();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.c.toString() + ")";
    }
}
