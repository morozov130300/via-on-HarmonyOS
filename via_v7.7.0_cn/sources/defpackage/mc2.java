package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class mc2 extends dq1 {
    public final byte[] c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;

    public mc2(int i, int i2, int[] iArr, boolean z) {
        super(i, i2);
        this.d = i;
        this.e = i2;
        this.f = 0;
        this.g = 0;
        int i3 = i * i2;
        this.c = new byte[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = iArr[i4];
            int i6 = ((((i5 >> 16) & 255) + ((i5 >> 7) & 510)) + (i5 & 255)) / 4;
            if (z) {
                i6 = 255 - ((((255 - i6) * (i5 >>> 24)) + 127) / 255);
            }
            this.c[i4] = (byte) i6;
        }
    }

    @Override // defpackage.dq1
    public byte[] b() {
        int iD = d();
        int iA = a();
        int i = this.d;
        if (iD == i && iA == this.e) {
            return this.c;
        }
        int i2 = iD * iA;
        byte[] bArr = new byte[i2];
        int i3 = (this.g * i) + this.f;
        if (iD == i) {
            System.arraycopy(this.c, i3, bArr, 0, i2);
            return bArr;
        }
        for (int i4 = 0; i4 < iA; i4++) {
            System.arraycopy(this.c, i3, bArr, i4 * iD, iD);
            i3 += this.d;
        }
        return bArr;
    }

    @Override // defpackage.dq1
    public byte[] c(int i, byte[] bArr) {
        if (i < 0 || i >= a()) {
            wu.a("Requested row is outside the image: ", i);
            return null;
        }
        int iD = d();
        if (bArr == null || bArr.length < iD) {
            bArr = new byte[iD];
        }
        System.arraycopy(this.c, ((i + this.g) * this.d) + this.f, bArr, 0, iD);
        return bArr;
    }

    public mc2(int i, int i2, int[] iArr) {
        this(i, i2, iArr, false);
    }
}
