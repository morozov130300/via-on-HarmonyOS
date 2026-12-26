package defpackage;

import okio.a;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class v41 implements d03 {
    public final d03 c;

    public v41(d03 d03Var) {
        if (d03Var != null) {
            this.c = d03Var;
        } else {
            py1.a("delegate == null");
            throw null;
        }
    }

    @Override // defpackage.d03
    public void M(a aVar, long j) {
        this.c.M(aVar, j);
    }

    @Override // defpackage.d03, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.c.close();
    }

    @Override // defpackage.d03, java.io.Flushable
    public void flush() {
        this.c.flush();
    }

    @Override // defpackage.d03
    public ne3 i() {
        return this.c.i();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.c.toString() + ")";
    }
}
