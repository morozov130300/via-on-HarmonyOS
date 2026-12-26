package defpackage;

import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class fl1 extends OutputStream {
    public long c = 0;

    public long a() {
        return this.c;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        int i3;
        if (i < 0 || i > bArr.length || i2 < 0 || (i3 = i + i2) > bArr.length || i3 < 0) {
            throw new IndexOutOfBoundsException();
        }
        this.c += (long) i2;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        this.c += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        this.c++;
    }
}
