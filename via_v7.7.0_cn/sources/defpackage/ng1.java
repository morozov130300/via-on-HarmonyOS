package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import okio.a;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ng1 implements w33 {
    public final ev c;
    public final Inflater e;
    public int m;
    public boolean n;

    public ng1(ev evVar, Inflater inflater) {
        if (evVar == null) {
            py1.a("source == null");
            throw null;
        }
        if (inflater == null) {
            py1.a("inflater == null");
            throw null;
        }
        this.c = evVar;
        this.e = inflater;
    }

    @Override // defpackage.w33
    public long V(a aVar, long j) {
        boolean zA;
        if (j < 0) {
            cv.a("byteCount < 0: ", j);
            return 0L;
        }
        if (this.n) {
            xu.a("closed");
            return 0L;
        }
        if (j == 0) {
            return 0L;
        }
        do {
            zA = a();
            try {
                st2 st2VarU = aVar.u(1);
                int iInflate = this.e.inflate(st2VarU.a, st2VarU.c, (int) Math.min(j, 8192 - st2VarU.c));
                if (iInflate > 0) {
                    st2VarU.c += iInflate;
                    long j2 = iInflate;
                    aVar.e += j2;
                    return j2;
                }
                if (!this.e.finished() && !this.e.needsDictionary()) {
                }
                b();
                if (st2VarU.b != st2VarU.c) {
                    return -1L;
                }
                aVar.c = st2VarU.b();
                tt2.a(st2VarU);
                return -1L;
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        } while (!zA);
        throw new EOFException("source exhausted prematurely");
    }

    public final boolean a() {
        if (!this.e.needsInput()) {
            return false;
        }
        b();
        if (this.e.getRemaining() != 0) {
            xu.a("?");
            return false;
        }
        if (this.c.D()) {
            return true;
        }
        st2 st2Var = this.c.c().c;
        int i = st2Var.c;
        int i2 = st2Var.b;
        int i3 = i - i2;
        this.m = i3;
        this.e.setInput(st2Var.a, i2, i3);
        return false;
    }

    public final void b() {
        int i = this.m;
        if (i == 0) {
            return;
        }
        int remaining = i - this.e.getRemaining();
        this.m -= remaining;
        this.c.skip(remaining);
    }

    @Override // defpackage.w33, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.n) {
            return;
        }
        this.e.end();
        this.n = true;
        this.c.close();
    }

    @Override // defpackage.w33
    public ne3 i() {
        return this.c.i();
    }
}
