package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import okio.a;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ua1 implements w33 {
    public final ev e;
    public final Inflater m;
    public final ng1 n;
    public int c = 0;
    public final CRC32 o = new CRC32();

    public ua1(w33 w33Var) {
        if (w33Var == null) {
            py1.a("source == null");
            throw null;
        }
        Inflater inflater = new Inflater(true);
        this.m = inflater;
        ev evVarC = ry1.c(w33Var);
        this.e = evVarC;
        this.n = new ng1(evVarC, inflater);
    }

    @Override // defpackage.w33
    public long V(a aVar, long j) throws IOException {
        if (j < 0) {
            cv.a("byteCount < 0: ", j);
            return 0L;
        }
        if (j == 0) {
            return 0L;
        }
        int i = this.c;
        if (i == 0) {
            b();
            this.c = 1;
            i = 1;
        }
        if (i == 1) {
            long j2 = aVar.e;
            long jV = this.n.V(aVar, j);
            if (jV != -1) {
                e(aVar, j2, jV);
                return jV;
            }
            this.c = 2;
            i = 2;
        }
        if (i == 2) {
            d();
            this.c = 3;
            if (!this.e.D()) {
                qy1.a("gzip finished without exhausting source");
                return 0L;
            }
        }
        return -1L;
    }

    public final void a(String str, int i, int i2) throws IOException {
        if (i2 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", str, Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }

    public final void b() throws IOException {
        this.e.Z(10L);
        byte bK = this.e.c().k(3L);
        boolean z = ((bK >> 1) & 1) == 1;
        if (z) {
            e(this.e.c(), 0L, 10L);
        }
        a("ID1ID2", 8075, this.e.readShort());
        this.e.skip(8L);
        if (((bK >> 2) & 1) == 1) {
            this.e.Z(2L);
            if (z) {
                e(this.e.c(), 0L, 2L);
            }
            long jU = this.e.c().U();
            this.e.Z(jU);
            if (z) {
                e(this.e.c(), 0L, jU);
            }
            this.e.skip(jU);
        }
        if (((bK >> 3) & 1) == 1) {
            long jA0 = this.e.a0((byte) 0);
            if (jA0 == -1) {
                throw new EOFException();
            }
            if (z) {
                e(this.e.c(), 0L, jA0 + 1);
            }
            this.e.skip(jA0 + 1);
        }
        if (((bK >> 4) & 1) == 1) {
            long jA1 = this.e.a0((byte) 0);
            if (jA1 == -1) {
                throw new EOFException();
            }
            if (z) {
                e(this.e.c(), 0L, jA1 + 1);
            }
            this.e.skip(jA1 + 1);
        }
        if (z) {
            a("FHCRC", this.e.U(), (short) this.o.getValue());
            this.o.reset();
        }
    }

    @Override // defpackage.w33, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.n.close();
    }

    public final void d() throws IOException {
        a("CRC", this.e.R(), (int) this.o.getValue());
        a("ISIZE", this.e.R(), (int) this.m.getBytesWritten());
    }

    public final void e(a aVar, long j, long j2) {
        st2 st2Var = aVar.c;
        while (true) {
            int i = st2Var.c;
            int i2 = st2Var.b;
            if (j < i - i2) {
                break;
            }
            j -= (long) (i - i2);
            st2Var = st2Var.f;
        }
        while (j2 > 0) {
            int i3 = (int) (((long) st2Var.b) + j);
            int iMin = (int) Math.min(st2Var.c - i3, j2);
            this.o.update(st2Var.a, i3, iMin);
            j2 -= (long) iMin;
            st2Var = st2Var.f;
            j = 0;
        }
    }

    @Override // defpackage.w33
    public ne3 i() {
        return this.e.i();
    }
}
