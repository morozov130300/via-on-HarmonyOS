package com.google.android.gms.internal.measurement;

import defpackage.bv;
import defpackage.di2;
import defpackage.rh4;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class e0 extends f0 {
    public final byte[] d;
    public final int e;
    public int f;

    public e0(byte[] bArr, int i, int i2) {
        super(null);
        if (bArr == null) {
            di2.a("buffer");
            throw null;
        }
        int length = bArr.length;
        if (((length - i2) | i2) < 0) {
            bv.a("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", new Object[]{Integer.valueOf(length), 0, Integer.valueOf(i2)});
            throw null;
        }
        this.d = bArr;
        this.f = 0;
        this.e = i2;
    }

    public final void B(byte[] bArr, int i, int i2) {
        try {
            System.arraycopy(bArr, 0, this.d, this.f, i2);
            this.f += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new zzkg(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), Integer.valueOf(i2)), e);
        }
    }

    public final void C(String str) throws zzkg {
        int i = this.f;
        try {
            int iY = f0.y(str.length() * 3);
            int iY2 = f0.y(str.length());
            if (iY2 != iY) {
                r(l0.c(str));
                byte[] bArr = this.d;
                int i2 = this.f;
                this.f = l0.b(str, bArr, i2, this.e - i2);
                return;
            }
            int i3 = i + iY2;
            this.f = i3;
            int iB = l0.b(str, this.d, i3, this.e - i3);
            this.f = i;
            r((iB - i) - iY2);
            this.f = iB;
        } catch (zzny e) {
            this.f = i;
            b(str, e);
        } catch (IndexOutOfBoundsException e2) {
            throw new zzkg(e2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.f0
    public final int d() {
        return this.e - this.f;
    }

    @Override // com.google.android.gms.internal.measurement.f0
    public final void e(byte b) throws zzkg {
        try {
            byte[] bArr = this.d;
            int i = this.f;
            this.f = i + 1;
            bArr[i] = b;
        } catch (IndexOutOfBoundsException e) {
            throw new zzkg(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
        }
    }

    @Override // com.google.android.gms.internal.measurement.f0
    public final void f(int i, boolean z) throws zzkg {
        r(i << 3);
        e(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.measurement.f0
    public final void g(int i, zzka zzkaVar) throws zzkg {
        r((i << 3) | 2);
        r(zzkaVar.zzd());
        zzkaVar.zzh(this);
    }

    @Override // com.google.android.gms.internal.measurement.f0
    public final void h(int i, int i2) throws zzkg {
        r((i << 3) | 5);
        i(i2);
    }

    @Override // com.google.android.gms.internal.measurement.f0
    public final void i(int i) throws zzkg {
        try {
            byte[] bArr = this.d;
            int i2 = this.f;
            int i3 = i2 + 1;
            this.f = i3;
            bArr[i2] = (byte) (i & 255);
            int i4 = i2 + 2;
            this.f = i4;
            bArr[i3] = (byte) ((i >> 8) & 255);
            int i5 = i2 + 3;
            this.f = i5;
            bArr[i4] = (byte) ((i >> 16) & 255);
            this.f = i2 + 4;
            bArr[i5] = (byte) ((i >> 24) & 255);
        } catch (IndexOutOfBoundsException e) {
            throw new zzkg(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
        }
    }

    @Override // com.google.android.gms.internal.measurement.f0
    public final void j(int i, long j) throws zzkg {
        r((i << 3) | 1);
        k(j);
    }

    @Override // com.google.android.gms.internal.measurement.f0
    public final void k(long j) throws zzkg {
        try {
            byte[] bArr = this.d;
            int i = this.f;
            int i2 = i + 1;
            this.f = i2;
            bArr[i] = (byte) (((int) j) & 255);
            int i3 = i + 2;
            this.f = i3;
            bArr[i2] = (byte) (((int) (j >> 8)) & 255);
            int i4 = i + 3;
            this.f = i4;
            bArr[i3] = (byte) (((int) (j >> 16)) & 255);
            int i5 = i + 4;
            this.f = i5;
            bArr[i4] = (byte) (((int) (j >> 24)) & 255);
            int i6 = i + 5;
            this.f = i6;
            bArr[i5] = (byte) (((int) (j >> 32)) & 255);
            int i7 = i + 6;
            this.f = i7;
            bArr[i6] = (byte) (((int) (j >> 40)) & 255);
            int i8 = i + 7;
            this.f = i8;
            bArr[i7] = (byte) (((int) (j >> 48)) & 255);
            this.f = i + 8;
            bArr[i8] = (byte) (((int) (j >> 56)) & 255);
        } catch (IndexOutOfBoundsException e) {
            throw new zzkg(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
        }
    }

    @Override // com.google.android.gms.internal.measurement.f0
    public final void l(int i, int i2) throws zzkg {
        r(i << 3);
        m(i2);
    }

    @Override // com.google.android.gms.internal.measurement.f0
    public final void m(int i) throws zzkg {
        if (i >= 0) {
            r(i);
        } else {
            t(i);
        }
    }

    @Override // com.google.android.gms.internal.measurement.f0
    public final void n(byte[] bArr, int i, int i2) {
        B(bArr, 0, i2);
    }

    @Override // com.google.android.gms.internal.measurement.f0
    public final void o(int i, String str) throws zzkg {
        r((i << 3) | 2);
        C(str);
    }

    @Override // com.google.android.gms.internal.measurement.f0
    public final void p(int i, int i2) throws zzkg {
        r((i << 3) | i2);
    }

    @Override // com.google.android.gms.internal.measurement.f0
    public final void q(int i, int i2) throws zzkg {
        r(i << 3);
        r(i2);
    }

    @Override // com.google.android.gms.internal.measurement.f0
    public final void r(int i) throws zzkg {
        while (true) {
            int i2 = i & (-128);
            byte[] bArr = this.d;
            if (i2 == 0) {
                int i3 = this.f;
                this.f = i3 + 1;
                bArr[i3] = (byte) i;
                return;
            } else {
                try {
                    int i4 = this.f;
                    this.f = i4 + 1;
                    bArr[i4] = (byte) ((i & 127) | 128);
                    i >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new zzkg(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
                }
            }
            throw new zzkg(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
        }
    }

    @Override // com.google.android.gms.internal.measurement.f0
    public final void s(int i, long j) throws zzkg {
        r(i << 3);
        t(j);
    }

    @Override // com.google.android.gms.internal.measurement.f0
    public final void t(long j) throws zzkg {
        if (!f0.c || this.e - this.f < 10) {
            while (true) {
                long j2 = j & (-128);
                byte[] bArr = this.d;
                if (j2 == 0) {
                    int i = this.f;
                    this.f = i + 1;
                    bArr[i] = (byte) j;
                    return;
                } else {
                    try {
                        int i2 = this.f;
                        this.f = i2 + 1;
                        bArr[i2] = (byte) ((((int) j) & 127) | 128);
                        j >>>= 7;
                    } catch (IndexOutOfBoundsException e) {
                        throw new zzkg(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
                    }
                }
                throw new zzkg(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
            }
        }
        while (true) {
            long j3 = j & (-128);
            byte[] bArr2 = this.d;
            if (j3 == 0) {
                int i3 = this.f;
                this.f = i3 + 1;
                rh4.s(bArr2, i3, (byte) j);
                return;
            } else {
                int i4 = this.f;
                this.f = i4 + 1;
                rh4.s(bArr2, i4, (byte) ((((int) j) & 127) | 128));
                j >>>= 7;
            }
        }
    }
}
