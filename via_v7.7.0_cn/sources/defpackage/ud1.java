package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import okhttp3.internal.http2.ErrorCode;
import okio.a;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ud1 implements Closeable {
    public static final Logger q = Logger.getLogger(pd1.class.getName());
    public final dv c;
    public final boolean e;
    public final a m;
    public int n;
    public boolean o;
    public final id1.b p;

    public ud1(dv dvVar, boolean z) {
        this.c = dvVar;
        this.e = z;
        a aVar = new a();
        this.m = aVar;
        this.p = new id1.b(aVar);
        this.n = 16384;
    }

    public static void r(dv dvVar, int i) {
        dvVar.writeByte((i >>> 16) & 255);
        dvVar.writeByte((i >>> 8) & 255);
        dvVar.writeByte(i & 255);
    }

    public synchronized void a(lw2 lw2Var) {
        try {
            if (this.o) {
                throw new IOException("closed");
            }
            this.n = lw2Var.f(this.n);
            if (lw2Var.c() != -1) {
                this.p.e(lw2Var.c());
            }
            f(0, 0, (byte) 4, (byte) 1);
            this.c.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void b() {
        try {
            if (this.o) {
                throw new IOException("closed");
            }
            if (this.e) {
                Logger logger = q;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(fl3.r(">> CONNECTION %s", pd1.a.hex()));
                }
                this.c.write(pd1.a.toByteArray());
                this.c.flush();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.o = true;
        this.c.close();
    }

    public synchronized void d(boolean z, int i, a aVar, int i2) {
        if (this.o) {
            throw new IOException("closed");
        }
        e(i, z ? (byte) 1 : (byte) 0, aVar, i2);
    }

    public void e(int i, byte b, a aVar, int i2) {
        f(i, i2, (byte) 0, b);
        if (i2 > 0) {
            this.c.M(aVar, i2);
        }
    }

    public void f(int i, int i2, byte b, byte b2) {
        Logger logger = q;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(pd1.b(false, i, i2, b, b2));
        }
        int i3 = this.n;
        if (i2 > i3) {
            throw pd1.c("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i3), Integer.valueOf(i2));
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            throw pd1.c("reserved bit set: %s", Integer.valueOf(i));
        }
        r(this.c, i2);
        this.c.writeByte(b & 255);
        this.c.writeByte(b2 & 255);
        this.c.writeInt(i & Integer.MAX_VALUE);
    }

    public synchronized void flush() {
        if (this.o) {
            throw new IOException("closed");
        }
        this.c.flush();
    }

    public synchronized void g(int i, ErrorCode errorCode, byte[] bArr) {
        try {
            if (this.o) {
                throw new IOException("closed");
            }
            if (errorCode.httpCode == -1) {
                throw pd1.c("errorCode.httpCode == -1", new Object[0]);
            }
            f(0, bArr.length + 8, (byte) 7, (byte) 0);
            this.c.writeInt(i);
            this.c.writeInt(errorCode.httpCode);
            if (bArr.length > 0) {
                this.c.write(bArr);
            }
            this.c.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public void h(boolean z, int i, List list) throws IOException {
        if (this.o) {
            qy1.a("closed");
            return;
        }
        this.p.g(list);
        long size = this.m.size();
        int iMin = (int) Math.min(this.n, size);
        long j = iMin;
        byte b = size == j ? (byte) 4 : (byte) 0;
        if (z) {
            b = (byte) (b | 1);
        }
        f(i, iMin, (byte) 1, b);
        this.c.M(this.m, j);
        if (size > j) {
            q(i, size - j);
        }
    }

    public int j() {
        return this.n;
    }

    public synchronized void k(boolean z, int i, int i2) {
        if (this.o) {
            throw new IOException("closed");
        }
        f(0, 8, (byte) 6, z ? (byte) 1 : (byte) 0);
        this.c.writeInt(i);
        this.c.writeInt(i2);
        this.c.flush();
    }

    public synchronized void l(int i, int i2, List list) {
        if (this.o) {
            throw new IOException("closed");
        }
        this.p.g(list);
        long size = this.m.size();
        int iMin = (int) Math.min(this.n - 4, size);
        long j = iMin;
        f(i, iMin + 4, (byte) 5, size == j ? (byte) 4 : (byte) 0);
        this.c.writeInt(i2 & Integer.MAX_VALUE);
        this.c.M(this.m, j);
        if (size > j) {
            q(i, size - j);
        }
    }

    public synchronized void m(int i, ErrorCode errorCode) {
        if (this.o) {
            throw new IOException("closed");
        }
        if (errorCode.httpCode == -1) {
            throw new IllegalArgumentException();
        }
        f(i, 4, (byte) 3, (byte) 0);
        this.c.writeInt(errorCode.httpCode);
        this.c.flush();
    }

    public synchronized void n(lw2 lw2Var) {
        int i;
        try {
            if (this.o) {
                throw new IOException("closed");
            }
            int i2 = 0;
            f(0, lw2Var.j() * 6, (byte) 4, (byte) 0);
            while (i2 < 10) {
                if (lw2Var.g(i2)) {
                    if (i2 == 4) {
                        i = 3;
                    } else {
                        i = i2 == 7 ? 4 : i2;
                    }
                    this.c.writeShort(i);
                    this.c.writeInt(lw2Var.b(i2));
                }
                i2++;
            }
            this.c.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void o(boolean z, int i, int i2, List list) {
        if (this.o) {
            throw new IOException("closed");
        }
        h(z, i, list);
    }

    public synchronized void p(int i, long j) {
        if (this.o) {
            throw new IOException("closed");
        }
        if (j == 0 || j > 2147483647L) {
            throw pd1.c("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j));
        }
        f(i, 4, (byte) 8, (byte) 0);
        this.c.writeInt((int) j);
        this.c.flush();
    }

    public final void q(int i, long j) {
        while (j > 0) {
            int iMin = (int) Math.min(this.n, j);
            long j2 = iMin;
            j -= j2;
            f(i, iMin, (byte) 9, j == 0 ? (byte) 4 : (byte) 0);
            this.c.M(this.m, j2);
        }
    }
}
