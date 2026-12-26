package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class xe2 implements ev {
    public final okio.a c = new okio.a();
    public final w33 e;
    public boolean m;

    public xe2(w33 w33Var) {
        if (w33Var != null) {
            this.e = w33Var;
        } else {
            di2.a("source == null");
            throw null;
        }
    }

    @Override // defpackage.ev
    public ByteString B(long j) throws EOFException {
        Z(j);
        return this.c.B(j);
    }

    @Override // defpackage.ev
    public byte[] C() {
        this.c.G(this.e);
        return this.c.C();
    }

    @Override // defpackage.ev
    public boolean D() {
        if (!this.m) {
            return this.c.D() && this.e.V(this.c, 8192L) == -1;
        }
        xu.a("closed");
        return false;
    }

    @Override // defpackage.ev
    public String H(long j) throws EOFException {
        if (j < 0) {
            cv.a("limit < 0: ", j);
            return null;
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jA = a((byte) 10, 0L, j2);
        if (jA != -1) {
            return this.c.r(jA);
        }
        if (j2 < Long.MAX_VALUE && d(j2) && this.c.k(j2 - 1) == 13 && d(1 + j2) && this.c.k(j2) == 10) {
            return this.c.r(j2);
        }
        okio.a aVar = new okio.a();
        okio.a aVar2 = this.c;
        aVar2.j(aVar, 0L, Math.min(32L, aVar2.size()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.c.size(), j) + " content=" + aVar.n().hex() + (char) 8230);
    }

    @Override // defpackage.ev
    public long J(d03 d03Var) {
        okio.a aVar;
        if (d03Var == null) {
            py1.a("sink == null");
            return 0L;
        }
        long j = 0;
        while (true) {
            long jV = this.e.V(this.c, 8192L);
            aVar = this.c;
            if (jV == -1) {
                break;
            }
            long jH = aVar.h();
            if (jH > 0) {
                j += jH;
                d03Var.M(this.c, jH);
            }
        }
        if (aVar.size() <= 0) {
            return j;
        }
        long size = j + this.c.size();
        okio.a aVar2 = this.c;
        d03Var.M(aVar2, aVar2.size());
        return size;
    }

    @Override // defpackage.ev
    public boolean K(long j, ByteString byteString) {
        return b(j, byteString, 0, byteString.size());
    }

    @Override // defpackage.ev
    public String L(Charset charset) {
        if (charset != null) {
            this.c.G(this.e);
            return this.c.L(charset);
        }
        py1.a("charset == null");
        return null;
    }

    @Override // defpackage.ev
    public String P() {
        return H(Long.MAX_VALUE);
    }

    @Override // defpackage.ev
    public int R() throws EOFException {
        Z(4L);
        return this.c.R();
    }

    @Override // defpackage.ev
    public byte[] T(long j) throws EOFException {
        Z(j);
        return this.c.T(j);
    }

    @Override // defpackage.ev
    public short U() throws EOFException {
        Z(2L);
        return this.c.U();
    }

    @Override // defpackage.w33
    public long V(okio.a aVar, long j) {
        if (aVar == null) {
            py1.a("sink == null");
            return 0L;
        }
        if (j < 0) {
            cv.a("byteCount < 0: ", j);
            return 0L;
        }
        if (this.m) {
            xu.a("closed");
            return 0L;
        }
        okio.a aVar2 = this.c;
        if (aVar2.e == 0 && this.e.V(aVar2, 8192L) == -1) {
            return -1L;
        }
        return this.c.V(aVar, Math.min(j, this.c.e));
    }

    @Override // defpackage.ev
    public void Z(long j) throws EOFException {
        if (!d(j)) {
            throw new EOFException();
        }
    }

    public long a(byte b, long j, long j2) {
        if (this.m) {
            xu.a("closed");
            return 0L;
        }
        if (j < 0 || j2 < j) {
            bv.a("fromIndex=%s toIndex=%s", new Object[]{Long.valueOf(j), Long.valueOf(j2)});
            return 0L;
        }
        long jMax = j;
        while (jMax < j2) {
            byte b2 = b;
            long j3 = j2;
            long jL = this.c.l(b2, jMax, j3);
            if (jL != -1) {
                return jL;
            }
            okio.a aVar = this.c;
            long j4 = aVar.e;
            if (j4 >= j3 || this.e.V(aVar, 8192L) == -1) {
                break;
            }
            jMax = Math.max(jMax, j4);
            b = b2;
            j2 = j3;
        }
        return -1L;
    }

    @Override // defpackage.ev
    public long a0(byte b) {
        return a(b, 0L, Long.MAX_VALUE);
    }

    public boolean b(long j, ByteString byteString, int i, int i2) {
        if (this.m) {
            xu.a("closed");
            return false;
        }
        if (j < 0 || i < 0 || i2 < 0 || byteString.size() - i < i2) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            long j2 = ((long) i3) + j;
            if (!d(1 + j2) || this.c.k(j2) != byteString.getByte(i + i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.ev
    public long b0() throws EOFException {
        Z(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!d(i2)) {
                break;
            }
            byte bK = this.c.k(i);
            if ((bK < 48 || bK > 57) && ((bK < 97 || bK > 102) && (bK < 65 || bK > 70))) {
                if (i != 0) {
                    break;
                }
                throw new NumberFormatException(String.format("Expected leading [0-9a-fA-F] character but was %#x", Byte.valueOf(bK)));
            }
            i = i2;
        }
        return this.c.b0();
    }

    @Override // defpackage.ev, defpackage.dv
    public okio.a c() {
        return this.c;
    }

    @Override // defpackage.ev
    public InputStream c0() {
        return new a();
    }

    @Override // defpackage.w33, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.m) {
            return;
        }
        this.m = true;
        this.e.close();
        this.c.f();
    }

    public boolean d(long j) {
        okio.a aVar;
        if (j < 0) {
            cv.a("byteCount < 0: ", j);
            return false;
        }
        if (this.m) {
            xu.a("closed");
            return false;
        }
        do {
            aVar = this.c;
            if (aVar.e >= j) {
                return true;
            }
        } while (this.e.V(aVar, 8192L) != -1);
        return false;
    }

    @Override // defpackage.w33
    public ne3 i() {
        return this.e.i();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.m;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        okio.a aVar = this.c;
        if (aVar.e == 0 && this.e.V(aVar, 8192L) == -1) {
            return -1;
        }
        return this.c.read(byteBuffer);
    }

    @Override // defpackage.ev
    public byte readByte() throws EOFException {
        Z(1L);
        return this.c.readByte();
    }

    @Override // defpackage.ev
    public void readFully(byte[] bArr) throws EOFException {
        try {
            Z(bArr.length);
            this.c.readFully(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (true) {
                okio.a aVar = this.c;
                long j = aVar.e;
                if (j <= 0) {
                    throw e;
                }
                int i2 = aVar.read(bArr, i, (int) j);
                if (i2 == -1) {
                    throw new AssertionError();
                }
                i += i2;
            }
        }
    }

    @Override // defpackage.ev
    public int readInt() throws EOFException {
        Z(4L);
        return this.c.readInt();
    }

    @Override // defpackage.ev
    public short readShort() throws EOFException {
        Z(2L);
        return this.c.readShort();
    }

    @Override // defpackage.ev
    public void skip(long j) throws EOFException {
        if (this.m) {
            xu.a("closed");
            return;
        }
        while (j > 0) {
            okio.a aVar = this.c;
            if (aVar.e == 0 && this.e.V(aVar, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, this.c.size());
            this.c.skip(jMin);
            j -= jMin;
        }
    }

    public String toString() {
        return "buffer(" + this.e + ")";
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends InputStream {
        public a() {
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            xe2 xe2Var = xe2.this;
            if (!xe2Var.m) {
                return (int) Math.min(xe2Var.c.e, 2147483647L);
            }
            qy1.a("closed");
            return 0;
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            xe2.this.close();
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            if (xe2.this.m) {
                qy1.a("closed");
                return 0;
            }
            hl3.b(bArr.length, i, i2);
            xe2 xe2Var = xe2.this;
            okio.a aVar = xe2Var.c;
            if (aVar.e == 0 && xe2Var.e.V(aVar, 8192L) == -1) {
                return -1;
            }
            return xe2.this.c.read(bArr, i, i2);
        }

        public String toString() {
            return xe2.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            xe2 xe2Var = xe2.this;
            if (!xe2Var.m) {
                okio.a aVar = xe2Var.c;
                if (aVar.e == 0 && xe2Var.e.V(aVar, 8192L) == -1) {
                    return -1;
                }
                return xe2.this.c.readByte() & 255;
            }
            qy1.a("closed");
            return 0;
        }
    }
}
