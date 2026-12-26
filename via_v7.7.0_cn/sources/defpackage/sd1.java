package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import okhttp3.internal.http2.ErrorCode;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class sd1 implements Closeable {
    public static final Logger o = Logger.getLogger(pd1.class.getName());
    public final ev c;
    public final a e;
    public final boolean m;
    public final id1.a n;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface b {
        void a();

        void b(boolean z, int i, int i2, List list);

        void c(boolean z, int i, ev evVar, int i2);

        void d(int i, long j);

        void e(boolean z, int i, int i2);

        void f(int i, int i2, int i3, boolean z);

        void g(int i, ErrorCode errorCode);

        void h(int i, int i2, List list);

        void i(int i, ErrorCode errorCode, ByteString byteString);

        void j(boolean z, lw2 lw2Var);
    }

    public sd1(ev evVar, boolean z) {
        this.c = evVar;
        this.m = z;
        a aVar = new a(evVar);
        this.e = aVar;
        this.n = new id1.a(4096, aVar);
    }

    public static int a(int i, byte b2, short s) throws IOException {
        if ((b2 & 8) != 0) {
            i--;
        }
        if (s <= i) {
            return (short) (i - s);
        }
        throw pd1.d("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s), Integer.valueOf(i));
    }

    public static int j(ev evVar) {
        return (evVar.readByte() & 255) | ((evVar.readByte() & 255) << 16) | ((evVar.readByte() & 255) << 8);
    }

    public boolean b(boolean z, b bVar) throws IOException {
        try {
            this.c.Z(9L);
            int iJ = j(this.c);
            if (iJ < 0 || iJ > 16384) {
                throw pd1.d("FRAME_SIZE_ERROR: %s", Integer.valueOf(iJ));
            }
            byte b2 = (byte) (this.c.readByte() & 255);
            if (z && b2 != 4) {
                throw pd1.d("Expected a SETTINGS frame but was %s", Byte.valueOf(b2));
            }
            byte b3 = (byte) (this.c.readByte() & 255);
            int i = this.c.readInt() & Integer.MAX_VALUE;
            Logger logger = o;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(pd1.b(true, i, iJ, b2, b3));
            }
            switch (b2) {
                case 0:
                    e(bVar, iJ, b3, i);
                    return true;
                case 1:
                    h(bVar, iJ, b3, i);
                    return true;
                case 2:
                    m(bVar, iJ, b3, i);
                    return true;
                case 3:
                    o(bVar, iJ, b3, i);
                    return true;
                case 4:
                    p(bVar, iJ, b3, i);
                    return true;
                case 5:
                    n(bVar, iJ, b3, i);
                    return true;
                case 6:
                    k(bVar, iJ, b3, i);
                    return true;
                case 7:
                    f(bVar, iJ, b3, i);
                    return true;
                case 8:
                    q(bVar, iJ, b3, i);
                    return true;
                default:
                    this.c.skip(iJ);
                    return true;
            }
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.c.close();
    }

    public void d(b bVar) throws IOException {
        if (this.m) {
            if (!b(true, bVar)) {
                throw pd1.d("Required SETTINGS preface not received", new Object[0]);
            }
            return;
        }
        ev evVar = this.c;
        ByteString byteString = pd1.a;
        ByteString byteStringB = evVar.B(byteString.size());
        Logger logger = o;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(fl3.r("<< CONNECTION %s", byteStringB.hex()));
        }
        if (!byteString.equals(byteStringB)) {
            throw pd1.d("Expected a connection header but was %s", byteStringB.utf8());
        }
    }

    public final void e(b bVar, int i, byte b2, int i2) throws IOException {
        if (i2 == 0) {
            throw pd1.d("PROTOCOL_ERROR: TYPE_DATA streamId == 0", new Object[0]);
        }
        boolean z = (b2 & 1) != 0;
        if ((b2 & 32) != 0) {
            throw pd1.d("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
        }
        short s = (b2 & 8) != 0 ? (short) (this.c.readByte() & 255) : (short) 0;
        bVar.c(z, i2, this.c, a(i, b2, s));
        this.c.skip(s);
    }

    public final void f(b bVar, int i, byte b2, int i2) throws IOException {
        if (i < 8) {
            throw pd1.d("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i));
        }
        if (i2 != 0) {
            throw pd1.d("TYPE_GOAWAY streamId != 0", new Object[0]);
        }
        int i3 = this.c.readInt();
        int i4 = this.c.readInt();
        int i5 = i - 8;
        ErrorCode errorCodeFromHttp2 = ErrorCode.fromHttp2(i4);
        if (errorCodeFromHttp2 == null) {
            throw pd1.d("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(i4));
        }
        ByteString byteStringB = ByteString.EMPTY;
        if (i5 > 0) {
            byteStringB = this.c.B(i5);
        }
        bVar.i(i3, errorCodeFromHttp2, byteStringB);
    }

    public final List g(int i, short s, byte b2, int i2) throws IOException {
        a aVar = this.e;
        aVar.o = i;
        aVar.e = i;
        aVar.p = s;
        aVar.m = b2;
        aVar.n = i2;
        this.n.k();
        return this.n.e();
    }

    public final void h(b bVar, int i, byte b2, int i2) throws IOException {
        if (i2 == 0) {
            throw pd1.d("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
        }
        boolean z = (b2 & 1) != 0;
        short s = (b2 & 8) != 0 ? (short) (this.c.readByte() & 255) : (short) 0;
        if ((b2 & 32) != 0) {
            l(bVar, i2);
            i -= 5;
        }
        bVar.b(z, i2, -1, g(a(i, b2, s), s, b2, i2));
    }

    public final void k(b bVar, int i, byte b2, int i2) throws IOException {
        if (i != 8) {
            throw pd1.d("TYPE_PING length != 8: %s", Integer.valueOf(i));
        }
        if (i2 != 0) {
            throw pd1.d("TYPE_PING streamId != 0", new Object[0]);
        }
        bVar.e((b2 & 1) != 0, this.c.readInt(), this.c.readInt());
    }

    public final void l(b bVar, int i) {
        int i2 = this.c.readInt();
        bVar.f(i, i2 & Integer.MAX_VALUE, (this.c.readByte() & 255) + 1, (Integer.MIN_VALUE & i2) != 0);
    }

    public final void m(b bVar, int i, byte b2, int i2) throws IOException {
        if (i != 5) {
            throw pd1.d("TYPE_PRIORITY length: %d != 5", Integer.valueOf(i));
        }
        if (i2 == 0) {
            throw pd1.d("TYPE_PRIORITY streamId == 0", new Object[0]);
        }
        l(bVar, i2);
    }

    public final void n(b bVar, int i, byte b2, int i2) throws IOException {
        if (i2 == 0) {
            throw pd1.d("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
        }
        short s = (b2 & 8) != 0 ? (short) (this.c.readByte() & 255) : (short) 0;
        bVar.h(i2, this.c.readInt() & Integer.MAX_VALUE, g(a(i - 4, b2, s), s, b2, i2));
    }

    public final void o(b bVar, int i, byte b2, int i2) throws IOException {
        if (i != 4) {
            throw pd1.d("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i));
        }
        if (i2 == 0) {
            throw pd1.d("TYPE_RST_STREAM streamId == 0", new Object[0]);
        }
        int i3 = this.c.readInt();
        ErrorCode errorCodeFromHttp2 = ErrorCode.fromHttp2(i3);
        if (errorCodeFromHttp2 == null) {
            throw pd1.d("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(i3));
        }
        bVar.g(i2, errorCodeFromHttp2);
    }

    public final void p(b bVar, int i, byte b2, int i2) throws IOException {
        if (i2 != 0) {
            throw pd1.d("TYPE_SETTINGS streamId != 0", new Object[0]);
        }
        if ((b2 & 1) != 0) {
            if (i != 0) {
                throw pd1.d("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
            }
            bVar.a();
            return;
        }
        if (i % 6 != 0) {
            throw pd1.d("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i));
        }
        lw2 lw2Var = new lw2();
        for (int i3 = 0; i3 < i; i3 += 6) {
            int i4 = this.c.readShort() & 65535;
            int i5 = this.c.readInt();
            if (i4 == 2) {
                if (i5 != 0 && i5 != 1) {
                    throw pd1.d("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                }
            } else if (i4 == 3) {
                i4 = 4;
            } else if (i4 != 4) {
                if (i4 == 5 && (i5 < 16384 || i5 > 16777215)) {
                    throw pd1.d("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(i5));
                }
            } else {
                if (i5 < 0) {
                    throw pd1.d("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                }
                i4 = 7;
            }
            lw2Var.i(i4, i5);
        }
        bVar.j(false, lw2Var);
    }

    public final void q(b bVar, int i, byte b2, int i2) throws IOException {
        if (i != 4) {
            throw pd1.d("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i));
        }
        long j = ((long) this.c.readInt()) & 2147483647L;
        if (j == 0) {
            throw pd1.d("windowSizeIncrement was 0", Long.valueOf(j));
        }
        bVar.d(i2, j);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a implements w33 {
        public final ev c;
        public int e;
        public byte m;
        public int n;
        public int o;
        public short p;

        public a(ev evVar) {
            this.c = evVar;
        }

        @Override // defpackage.w33
        public long V(okio.a aVar, long j) throws IOException {
            while (true) {
                int i = this.o;
                ev evVar = this.c;
                if (i != 0) {
                    long jV = evVar.V(aVar, Math.min(j, i));
                    if (jV == -1) {
                        return -1L;
                    }
                    this.o = (int) (((long) this.o) - jV);
                    return jV;
                }
                evVar.skip(this.p);
                this.p = (short) 0;
                if ((this.m & 4) != 0) {
                    return -1L;
                }
                a();
            }
        }

        public final void a() throws IOException {
            int i = this.n;
            int iJ = sd1.j(this.c);
            this.o = iJ;
            this.e = iJ;
            byte b = (byte) (this.c.readByte() & 255);
            this.m = (byte) (this.c.readByte() & 255);
            Logger logger = sd1.o;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(pd1.b(true, this.n, this.e, b, this.m));
            }
            int i2 = this.c.readInt() & Integer.MAX_VALUE;
            this.n = i2;
            if (b != 9) {
                throw pd1.d("%s != TYPE_CONTINUATION", Byte.valueOf(b));
            }
            if (i2 != i) {
                throw pd1.d("TYPE_CONTINUATION streamId changed", new Object[0]);
            }
        }

        @Override // defpackage.w33
        public ne3 i() {
            return this.c.i();
        }

        @Override // defpackage.w33, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }
}
