package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class b53 implements Closeable {
    public final InputStream c;
    public final Charset e;
    public byte[] m;
    public int n;
    public int o;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends ByteArrayOutputStream {
        public a(int i) {
            super(i);
        }

        @Override // java.io.ByteArrayOutputStream
        public String toString() {
            int i = ((ByteArrayOutputStream) this).count;
            if (i > 0 && ((ByteArrayOutputStream) this).buf[i - 1] == 13) {
                i--;
            }
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, i, b53.this.e.name());
            } catch (UnsupportedEncodingException e) {
                throw new AssertionError(e);
            }
        }
    }

    public b53(InputStream inputStream, int i, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i < 0) {
            py1.a("capacity <= 0");
            throw null;
        }
        if (!charset.equals(il3.a)) {
            py1.a("Unsupported encoding");
            throw null;
        }
        this.c = inputStream;
        this.e = charset;
        this.m = new byte[i];
    }

    public final void b() throws IOException {
        InputStream inputStream = this.c;
        byte[] bArr = this.m;
        int i = inputStream.read(bArr, 0, bArr.length);
        if (i == -1) {
            throw new EOFException();
        }
        this.n = 0;
        this.o = i;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.c) {
            try {
                if (this.m != null) {
                    this.m = null;
                    this.c.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002f  */
    public String d() {
        int i;
        byte[] bArr;
        int i2;
        synchronized (this.c) {
            try {
                if (this.m == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.n >= this.o) {
                    b();
                }
                for (int i3 = this.n; i3 != this.o; i3++) {
                    byte[] bArr2 = this.m;
                    if (bArr2[i3] == 10) {
                        int i4 = this.n;
                        if (i3 != i4) {
                            i2 = i3 - 1;
                            if (bArr2[i2] != 13) {
                                i2 = i3;
                            }
                        } else {
                            i2 = i3;
                        }
                        String str = new String(bArr2, i4, i2 - i4, this.e.name());
                        this.n = i3 + 1;
                        return str;
                    }
                }
                a aVar = new a((this.o - this.n) + 80);
                loop1: while (true) {
                    byte[] bArr3 = this.m;
                    int i5 = this.n;
                    aVar.write(bArr3, i5, this.o - i5);
                    this.o = -1;
                    b();
                    i = this.n;
                    while (i != this.o) {
                        bArr = this.m;
                        if (bArr[i] == 10) {
                            break loop1;
                        }
                        i++;
                    }
                }
                int i6 = this.n;
                if (i != i6) {
                    aVar.write(bArr, i6, i - i6);
                }
                this.n = i + 1;
                return aVar.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public b53(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }
}
