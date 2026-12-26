package defpackage;

import java.io.EOFException;
import java.nio.ByteBuffer;
import okio.a;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class we2 implements dv {
    public final a c = new a();
    public final d03 e;
    public boolean m;

    public we2(d03 d03Var) {
        if (d03Var != null) {
            this.e = d03Var;
        } else {
            di2.a("sink == null");
            throw null;
        }
    }

    @Override // defpackage.dv
    public long G(w33 w33Var) {
        long j = 0;
        if (w33Var == null) {
            py1.a("source == null");
            return 0L;
        }
        while (true) {
            long jV = w33Var.V(this.c, 8192L);
            if (jV == -1) {
                return j;
            }
            j += jV;
            a();
        }
    }

    @Override // defpackage.dv
    public dv I(String str) {
        if (this.m) {
            xu.a("closed");
            return null;
        }
        this.c.I(str);
        return a();
    }

    @Override // defpackage.d03
    public void M(a aVar, long j) {
        if (this.m) {
            xu.a("closed");
        } else {
            this.c.M(aVar, j);
            a();
        }
    }

    @Override // defpackage.dv
    public dv N(long j) {
        if (this.m) {
            xu.a("closed");
            return null;
        }
        this.c.N(j);
        return a();
    }

    @Override // defpackage.dv
    public dv O(w33 w33Var, long j) throws EOFException {
        while (j > 0) {
            long jV = w33Var.V(this.c, j);
            if (jV == -1) {
                throw new EOFException();
            }
            j -= jV;
            a();
        }
        return this;
    }

    public dv a() {
        if (this.m) {
            xu.a("closed");
            return null;
        }
        long jH = this.c.h();
        if (jH > 0) {
            this.e.M(this.c, jH);
        }
        return this;
    }

    @Override // defpackage.dv
    public a c() {
        return this.c;
    }

    @Override // defpackage.d03, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.m) {
            return;
        }
        a aVar = this.c;
        long j = aVar.e;
        if (j > 0) {
            this.e.M(aVar, j);
        }
        th = null;
        try {
            this.e.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.m = true;
        if (th != null) {
            hl3.e(th);
        }
    }

    @Override // defpackage.dv, defpackage.d03, java.io.Flushable
    public void flush() {
        if (this.m) {
            xu.a("closed");
            return;
        }
        a aVar = this.c;
        long j = aVar.e;
        if (j > 0) {
            this.e.M(aVar, j);
        }
        this.e.flush();
    }

    @Override // defpackage.d03
    public ne3 i() {
        return this.e.i();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.m;
    }

    public String toString() {
        return "buffer(" + this.e + ")";
    }

    @Override // defpackage.dv
    public dv write(byte[] bArr) {
        if (this.m) {
            xu.a("closed");
            return null;
        }
        this.c.write(bArr);
        return a();
    }

    @Override // defpackage.dv
    public dv writeByte(int i) {
        if (this.m) {
            xu.a("closed");
            return null;
        }
        this.c.writeByte(i);
        return a();
    }

    @Override // defpackage.dv
    public dv writeInt(int i) {
        if (this.m) {
            xu.a("closed");
            return null;
        }
        this.c.writeInt(i);
        return a();
    }

    @Override // defpackage.dv
    public dv writeShort(int i) {
        if (this.m) {
            xu.a("closed");
            return null;
        }
        this.c.writeShort(i);
        return a();
    }

    @Override // defpackage.dv
    public dv write(byte[] bArr, int i, int i2) {
        if (!this.m) {
            this.c.write(bArr, i, i2);
            return a();
        }
        xu.a("closed");
        return null;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        if (!this.m) {
            int iWrite = this.c.write(byteBuffer);
            a();
            return iWrite;
        }
        xu.a("closed");
        return 0;
    }
}
