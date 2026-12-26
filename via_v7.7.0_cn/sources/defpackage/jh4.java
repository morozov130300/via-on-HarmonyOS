package defpackage;

import com.google.android.gms.internal.measurement.f0;
import com.google.android.gms.internal.measurement.h0;
import com.google.android.gms.internal.measurement.zzka;
import com.google.android.gms.internal.measurement.zzll;
import java.util.Arrays;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class jh4 {
    public static final jh4 f = new jh4(0, new int[0], new Object[0], false);
    public int a;
    public int[] b;
    public Object[] c;
    public int d = -1;
    public boolean e;

    public jh4(int i, int[] iArr, Object[] objArr, boolean z) {
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public static jh4 c() {
        return f;
    }

    public static jh4 e(jh4 jh4Var, jh4 jh4Var2) {
        int i = jh4Var.a + jh4Var2.a;
        int[] iArrCopyOf = Arrays.copyOf(jh4Var.b, i);
        System.arraycopy(jh4Var2.b, 0, iArrCopyOf, jh4Var.a, jh4Var2.a);
        Object[] objArrCopyOf = Arrays.copyOf(jh4Var.c, i);
        System.arraycopy(jh4Var2.c, 0, objArrCopyOf, jh4Var.a, jh4Var2.a);
        return new jh4(i, iArrCopyOf, objArrCopyOf, true);
    }

    public static jh4 f() {
        return new jh4(0, new int[8], new Object[8], true);
    }

    public final int a() {
        int iZ;
        int iY;
        int iY2;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            int i4 = this.b[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 != 0) {
                if (i6 == 1) {
                    ((Long) this.c[i3]).getClass();
                    iY2 = f0.y(i5 << 3) + 8;
                } else if (i6 == 2) {
                    zzka zzkaVar = (zzka) this.c[i3];
                    Logger logger = f0.b;
                    int iZzd = zzkaVar.zzd();
                    iY2 = f0.y(i5 << 3) + f0.y(iZzd) + iZzd;
                } else if (i6 == 3) {
                    int i7 = i5 << 3;
                    Logger logger2 = f0.b;
                    iZ = ((jh4) this.c[i3]).a();
                    int iY3 = f0.y(i7);
                    iY = iY3 + iY3;
                } else {
                    if (i6 != 5) {
                        throw new IllegalStateException(zzll.zza());
                    }
                    ((Integer) this.c[i3]).getClass();
                    iY2 = f0.y(i5 << 3) + 4;
                }
                i2 += iY2;
            } else {
                int i8 = i5 << 3;
                iZ = f0.z(((Long) this.c[i3]).longValue());
                iY = f0.y(i8);
            }
            iY2 = iY + iZ;
            i2 += iY2;
        }
        this.d = i2;
        return i2;
    }

    public final int b() {
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iY = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            int i3 = this.b[i2] >>> 3;
            zzka zzkaVar = (zzka) this.c[i2];
            Logger logger = f0.b;
            int iZzd = zzkaVar.zzd();
            int iY2 = f0.y(iZzd) + iZzd;
            int iY3 = f0.y(16);
            int iY4 = f0.y(i3);
            int iY5 = f0.y(8);
            iY += iY5 + iY5 + iY3 + iY4 + f0.y(24) + iY2;
        }
        this.d = iY;
        return iY;
    }

    public final jh4 d(jh4 jh4Var) {
        if (jh4Var.equals(f)) {
            return this;
        }
        g();
        int i = this.a + jh4Var.a;
        l(i);
        System.arraycopy(jh4Var.b, 0, this.b, this.a, jh4Var.a);
        System.arraycopy(jh4Var.c, 0, this.c, this.a, jh4Var.a);
        this.a = i;
        return this;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof jh4)) {
            return false;
        }
        jh4 jh4Var = (jh4) obj;
        int i = this.a;
        if (i == jh4Var.a) {
            int[] iArr = this.b;
            int[] iArr2 = jh4Var.b;
            for (int i2 = 0; i2 < i; i2++) {
                if (iArr[i2] == iArr2[i2]) {
                }
            }
            Object[] objArr = this.c;
            Object[] objArr2 = jh4Var.c;
            int i3 = this.a;
            for (int i4 = 0; i4 < i3; i4++) {
                if (objArr[i4].equals(objArr2[i4])) {
                }
            }
            return true;
        }
        return false;
    }

    public final void g() {
        if (!this.e) {
            throw new UnsupportedOperationException();
        }
    }

    public final void h() {
        if (this.e) {
            this.e = false;
        }
    }

    public final int hashCode() {
        int i = this.a;
        int i2 = i + 527;
        int[] iArr = this.b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = (i2 * 31) + i3;
        Object[] objArr = this.c;
        int i6 = this.a;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return (i5 * 31) + iHashCode;
    }

    public final void i(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.a; i2++) {
            h0.b(sb, i, String.valueOf(this.b[i2] >>> 3), this.c[i2]);
        }
    }

    public final void j(int i, Object obj) {
        g();
        l(this.a + 1);
        int[] iArr = this.b;
        int i2 = this.a;
        iArr[i2] = i;
        this.c[i2] = obj;
        this.a = i2 + 1;
    }

    public final void k(ai4 ai4Var) {
        if (this.a != 0) {
            for (int i = 0; i < this.a; i++) {
                int i2 = this.b[i];
                Object obj = this.c[i];
                int i3 = i2 & 7;
                int i4 = i2 >>> 3;
                if (i3 == 0) {
                    ai4Var.i(i4, ((Long) obj).longValue());
                } else if (i3 == 1) {
                    ai4Var.G(i4, ((Long) obj).longValue());
                } else if (i3 == 2) {
                    ai4Var.z(i4, (zzka) obj);
                } else if (i3 == 3) {
                    ai4Var.E(i4);
                    ((jh4) obj).k(ai4Var);
                    ai4Var.J(i4);
                } else {
                    if (i3 != 5) {
                        throw new RuntimeException(zzll.zza());
                    }
                    ai4Var.e(i4, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final void l(int i) {
        int[] iArr = this.b;
        if (i > iArr.length) {
            int i2 = this.a;
            int i3 = i2 + (i2 / 2);
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.b = Arrays.copyOf(iArr, i);
            this.c = Arrays.copyOf(this.c, i);
        }
    }
}
