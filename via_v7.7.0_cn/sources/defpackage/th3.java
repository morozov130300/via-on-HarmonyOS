package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PushbackInputStream;
import java.io.Reader;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class th3 extends Reader {
    public final InputStreamReader c;
    public final String e;

    public th3(InputStream inputStream, String str) throws IOException {
        String str2;
        int i;
        this.e = str;
        byte[] bArr = new byte[4];
        PushbackInputStream pushbackInputStream = new PushbackInputStream(inputStream, 4);
        int i2 = pushbackInputStream.read(bArr, 0, 4);
        byte b = bArr[0];
        if (b == -17 && bArr[1] == -69 && bArr[2] == -65) {
            i = i2 - 3;
            str2 = "UTF-8";
        } else if (b == -2 && bArr[1] == -1) {
            i = i2 - 2;
            str2 = "UTF-16BE";
        } else if (b == -1 && bArr[1] == -2) {
            i = i2 - 2;
            str2 = "UTF-16LE";
        } else if (b == 0 && bArr[1] == 0 && bArr[2] == -2 && bArr[3] == -1) {
            i = i2 - 4;
            str2 = "UTF-32BE";
        } else if (b == -1 && bArr[1] == -2 && bArr[2] == 0 && bArr[3] == 0) {
            i = i2 - 4;
            str2 = "UTF-32LE";
        } else {
            str2 = str;
            i = i2;
        }
        if (i > 0) {
            pushbackInputStream.unread(bArr, i2 - i, i);
        } else if (i < -1) {
            pushbackInputStream.unread(bArr, 0, 0);
        }
        if (str2 == null) {
            this.c = new InputStreamReader(pushbackInputStream);
        } else {
            this.c = new InputStreamReader(pushbackInputStream, str2);
        }
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.c.close();
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i, int i2) {
        return this.c.read(cArr, i, i2);
    }
}
