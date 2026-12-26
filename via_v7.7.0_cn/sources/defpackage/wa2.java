package defpackage;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class wa2 implements Closeable {
    public static final Logger q = Logger.getLogger(wa2.class.getName());
    public final RandomAccessFile c;
    public int e;
    public int m;
    public b n;
    public b o;
    public final byte[] p = new byte[16];

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements d {
        public boolean a = true;
        public final /* synthetic */ StringBuilder b;

        public a(StringBuilder sb) {
            this.b = sb;
        }

        @Override // wa2.d
        public void a(InputStream inputStream, int i) {
            if (this.a) {
                this.a = false;
            } else {
                this.b.append(", ");
            }
            this.b.append(i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class b {
        public static final b c = new b(0, 0);
        public final int a;
        public final int b;

        public b(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public String toString() {
            return getClass().getSimpleName() + "[position = " + this.a + ", length = " + this.b + "]";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface d {
        void a(InputStream inputStream, int i);
    }

    public wa2(File file) throws IOException {
        if (!file.exists()) {
            l(file);
        }
        this.c = o(file);
        q();
    }

    public static void e0(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 >> 24);
        bArr[i + 1] = (byte) (i2 >> 16);
        bArr[i + 2] = (byte) (i2 >> 8);
        bArr[i + 3] = (byte) i2;
    }

    public static void f0(byte[] bArr, int... iArr) {
        int i = 0;
        for (int i2 : iArr) {
            e0(bArr, i, i2);
            i += 4;
        }
    }

    public static void l(File file) throws IOException {
        File file2 = new File(file.getPath() + ".tmp");
        RandomAccessFile randomAccessFileO = o(file2);
        try {
            randomAccessFileO.setLength(4096L);
            randomAccessFileO.seek(0L);
            byte[] bArr = new byte[16];
            f0(bArr, 4096, 0, 0, 0);
            randomAccessFileO.write(bArr);
            randomAccessFileO.close();
            if (file2.renameTo(file)) {
                return;
            }
            qy1.a("Rename failed!");
        } catch (Throwable th) {
            randomAccessFileO.close();
            throw th;
        }
    }

    public static Object n(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        di2.a(str);
        return null;
    }

    public static RandomAccessFile o(File file) {
        return new RandomAccessFile(file, "rwd");
    }

    public static int r(byte[] bArr, int i) {
        return ((bArr[i] & 255) << 24) + ((bArr[i + 1] & 255) << 16) + ((bArr[i + 2] & 255) << 8) + (bArr[i + 3] & 255);
    }

    public final int Y(int i) {
        int i2 = this.e;
        return i < i2 ? i : (i + 16) - i2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.c.close();
    }

    public final void d0(int i, int i2, int i3, int i4) throws IOException {
        f0(this.p, i, i2, i3, i4);
        this.c.seek(0L);
        this.c.write(this.p);
    }

    public void f(byte[] bArr) {
        g(bArr, 0, bArr.length);
    }

    public synchronized void g(byte[] bArr, int i, int i2) {
        int iY;
        try {
            n(bArr, "buffer");
            if ((i | i2) < 0 || i2 > bArr.length - i) {
                throw new IndexOutOfBoundsException();
            }
            j(i2);
            boolean zM = m();
            if (zM) {
                iY = 16;
            } else {
                b bVar = this.o;
                iY = Y(bVar.a + 4 + bVar.b);
            }
            b bVar2 = new b(iY, i2);
            e0(this.p, 0, i2);
            v(bVar2.a, this.p, 0, 4);
            v(bVar2.a + 4, bArr, i, i2);
            d0(this.e, this.m + 1, zM ? bVar2.a : this.n.a, bVar2.a);
            this.o = bVar2;
            this.m++;
            if (zM) {
                this.n = bVar2;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void h() {
        try {
            d0(4096, 0, 0, 0);
            this.m = 0;
            b bVar = b.c;
            this.n = bVar;
            this.o = bVar;
            if (this.e > 4096) {
                w(4096);
            }
            this.e = 4096;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void j(int i) throws IOException {
        int i2 = i + 4;
        int iS = s();
        if (iS >= i2) {
            return;
        }
        int i3 = this.e;
        do {
            iS += i3;
            i3 <<= 1;
        } while (iS < i2);
        w(i3);
        b bVar = this.o;
        int iY = Y(bVar.a + 4 + bVar.b);
        if (iY < this.n.a) {
            FileChannel channel = this.c.getChannel();
            channel.position(this.e);
            long j = iY - 4;
            if (channel.transferTo(16L, j, channel) != j) {
                throw new AssertionError("Copied insufficient number of bytes!");
            }
        }
        int i4 = this.o.a;
        int i5 = this.n.a;
        if (i4 < i5) {
            int i6 = (this.e + i4) - 16;
            d0(i3, this.m, i5, i6);
            this.o = new b(i6, this.o.b);
        } else {
            d0(i3, this.m, i5, i4);
        }
        this.e = i3;
    }

    public synchronized void k(d dVar) {
        int iY = this.n.a;
        for (int i = 0; i < this.m; i++) {
            b bVarP = p(iY);
            dVar.a(new c(this, bVarP, null), bVarP.b);
            iY = Y(bVarP.a + 4 + bVarP.b);
        }
    }

    public synchronized boolean m() {
        return this.m == 0;
    }

    public final b p(int i) throws IOException {
        if (i == 0) {
            return b.c;
        }
        this.c.seek(i);
        return new b(i, this.c.readInt());
    }

    public final void q() throws IOException {
        this.c.seek(0L);
        this.c.readFully(this.p);
        int iR = r(this.p, 0);
        this.e = iR;
        if (iR <= this.c.length()) {
            this.m = r(this.p, 4);
            int iR2 = r(this.p, 8);
            int iR3 = r(this.p, 12);
            this.n = p(iR2);
            this.o = p(iR3);
            return;
        }
        throw new IOException("File is truncated. Expected length: " + this.e + ", Actual length: " + this.c.length());
    }

    public final int s() {
        return this.e - x();
    }

    public synchronized void t() {
        try {
            if (m()) {
                throw new NoSuchElementException();
            }
            if (this.m == 1) {
                h();
            } else {
                b bVar = this.n;
                int iY = Y(bVar.a + 4 + bVar.b);
                u(iY, this.p, 0, 4);
                int iR = r(this.p, 0);
                d0(this.e, this.m - 1, iY, this.o.a);
                this.m--;
                this.n = new b(iY, iR);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("[fileLength=");
        sb.append(this.e);
        sb.append(", size=");
        sb.append(this.m);
        sb.append(", first=");
        sb.append(this.n);
        sb.append(", last=");
        sb.append(this.o);
        sb.append(", element lengths=[");
        try {
            k(new a(sb));
        } catch (IOException e) {
            q.log(Level.WARNING, "read error", (Throwable) e);
        }
        sb.append("]]");
        return sb.toString();
    }

    public final void u(int i, byte[] bArr, int i2, int i3) throws IOException {
        int iY = Y(i);
        int i4 = iY + i3;
        int i5 = this.e;
        RandomAccessFile randomAccessFile = this.c;
        if (i4 <= i5) {
            randomAccessFile.seek(iY);
            this.c.readFully(bArr, i2, i3);
            return;
        }
        int i6 = i5 - iY;
        randomAccessFile.seek(iY);
        this.c.readFully(bArr, i2, i6);
        this.c.seek(16L);
        this.c.readFully(bArr, i2 + i6, i3 - i6);
    }

    public final void v(int i, byte[] bArr, int i2, int i3) throws IOException {
        int iY = Y(i);
        int i4 = iY + i3;
        int i5 = this.e;
        RandomAccessFile randomAccessFile = this.c;
        if (i4 <= i5) {
            randomAccessFile.seek(iY);
            this.c.write(bArr, i2, i3);
            return;
        }
        int i6 = i5 - iY;
        randomAccessFile.seek(iY);
        this.c.write(bArr, i2, i6);
        this.c.seek(16L);
        this.c.write(bArr, i2 + i6, i3 - i6);
    }

    public final void w(int i) throws IOException {
        this.c.setLength(i);
        this.c.getChannel().force(true);
    }

    public int x() {
        if (this.m == 0) {
            return 16;
        }
        b bVar = this.o;
        int i = bVar.a;
        int i2 = this.n.a;
        return i >= i2 ? (i - i2) + 4 + bVar.b + 16 : (((i + 4) + bVar.b) + this.e) - i2;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public final class c extends InputStream {
        public int c;
        public int e;

        public c(b bVar) {
            this.c = wa2.this.Y(bVar.a + 4);
            this.e = bVar.b;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            wa2.n(bArr, "buffer");
            if ((i | i2) < 0 || i2 > bArr.length - i) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i3 = this.e;
            if (i3 <= 0) {
                return -1;
            }
            if (i2 > i3) {
                i2 = i3;
            }
            wa2.this.u(this.c, bArr, i, i2);
            this.c = wa2.this.Y(this.c + i2);
            this.e -= i2;
            return i2;
        }

        public /* synthetic */ c(wa2 wa2Var, b bVar, a aVar) {
            this(bVar);
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (this.e == 0) {
                return -1;
            }
            wa2.this.c.seek(this.c);
            int i = wa2.this.c.read();
            this.c = wa2.this.Y(this.c + 1);
            this.e--;
            return i;
        }
    }
}
