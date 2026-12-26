package defpackage;

import com.google.android.gms.internal.measurement.i0;
import com.google.android.gms.internal.measurement.l0;
import com.google.android.gms.internal.measurement.zzka;
import com.google.android.gms.internal.measurement.zzll;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class cc4 {
    public static int a(byte[] bArr, int i, ac4 ac4Var) {
        int iJ = j(bArr, i, ac4Var);
        int i2 = ac4Var.a;
        if (i2 < 0) {
            throw zzll.zzd();
        }
        if (i2 > bArr.length - iJ) {
            throw zzll.zzf();
        }
        if (i2 == 0) {
            ac4Var.c = zzka.zzb;
            return iJ;
        }
        ac4Var.c = zzka.zzl(bArr, iJ, i2);
        return iJ + i2;
    }

    public static int b(byte[] bArr, int i) {
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    public static int c(yg4 yg4Var, byte[] bArr, int i, int i2, int i3, ac4 ac4Var) {
        Object objD = yg4Var.d();
        int iN = n(objD, yg4Var, bArr, i, i2, i3, ac4Var);
        yg4Var.a(objD);
        ac4Var.c = objD;
        return iN;
    }

    public static int d(yg4 yg4Var, byte[] bArr, int i, int i2, ac4 ac4Var) {
        Object objD = yg4Var.d();
        int iO = o(objD, yg4Var, bArr, i, i2, ac4Var);
        yg4Var.a(objD);
        ac4Var.c = objD;
        return iO;
    }

    public static int e(yg4 yg4Var, int i, byte[] bArr, int i2, int i3, lf4 lf4Var, ac4 ac4Var) {
        int iD = d(yg4Var, bArr, i2, i3, ac4Var);
        lf4Var.add(ac4Var.c);
        while (iD < i3) {
            int iJ = j(bArr, iD, ac4Var);
            if (i != ac4Var.a) {
                break;
            }
            iD = d(yg4Var, bArr, iJ, i3, ac4Var);
            lf4Var.add(ac4Var.c);
        }
        return iD;
    }

    public static int f(byte[] bArr, int i, lf4 lf4Var, ac4 ac4Var) {
        af4 af4Var = (af4) lf4Var;
        int iJ = j(bArr, i, ac4Var);
        int i2 = ac4Var.a + iJ;
        while (iJ < i2) {
            iJ = j(bArr, iJ, ac4Var);
            af4Var.h(ac4Var.a);
        }
        if (iJ == i2) {
            return iJ;
        }
        throw zzll.zzf();
    }

    public static int g(byte[] bArr, int i, ac4 ac4Var) throws zzll {
        int iJ = j(bArr, i, ac4Var);
        int i2 = ac4Var.a;
        if (i2 < 0) {
            throw zzll.zzd();
        }
        if (i2 == 0) {
            ac4Var.c = "";
            return iJ;
        }
        ac4Var.c = new String(bArr, iJ, i2, nf4.b);
        return iJ + i2;
    }

    public static int h(byte[] bArr, int i, ac4 ac4Var) throws zzll {
        int iJ = j(bArr, i, ac4Var);
        int i2 = ac4Var.a;
        if (i2 < 0) {
            throw zzll.zzd();
        }
        if (i2 == 0) {
            ac4Var.c = "";
            return iJ;
        }
        th4 th4Var = l0.a;
        int length = bArr.length;
        if ((((length - iJ) - i2) | iJ | i2) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iJ), Integer.valueOf(i2)));
        }
        int i3 = iJ + i2;
        char[] cArr = new char[i2];
        int i4 = 0;
        while (iJ < i3) {
            byte b = bArr[iJ];
            if (!sh4.d(b)) {
                break;
            }
            iJ++;
            cArr[i4] = (char) b;
            i4++;
        }
        int i5 = i4;
        while (iJ < i3) {
            int i6 = iJ + 1;
            byte b2 = bArr[iJ];
            if (sh4.d(b2)) {
                cArr[i5] = (char) b2;
                i5++;
                iJ = i6;
                while (iJ < i3) {
                    byte b3 = bArr[iJ];
                    if (!sh4.d(b3)) {
                        break;
                    }
                    iJ++;
                    cArr[i5] = (char) b3;
                    i5++;
                }
            } else if (b2 < -32) {
                if (i6 >= i3) {
                    throw zzll.zzc();
                }
                iJ += 2;
                sh4.c(b2, bArr[i6], cArr, i5);
                i5++;
            } else if (b2 < -16) {
                if (i6 >= i3 - 1) {
                    throw zzll.zzc();
                }
                int i7 = iJ + 2;
                iJ += 3;
                sh4.b(b2, bArr[i6], bArr[i7], cArr, i5);
                i5++;
            } else {
                if (i6 >= i3 - 2) {
                    throw zzll.zzc();
                }
                byte b4 = bArr[i6];
                int i8 = iJ + 3;
                byte b5 = bArr[iJ + 2];
                iJ += 4;
                sh4.a(b2, b4, b5, bArr[i8], cArr, i5);
                i5 += 2;
            }
        }
        ac4Var.c = new String(cArr, 0, i5);
        return i3;
    }

    public static int i(int i, byte[] bArr, int i2, int i3, jh4 jh4Var, ac4 ac4Var) throws zzll {
        if ((i >>> 3) == 0) {
            throw zzll.zzb();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iM = m(bArr, i2, ac4Var);
            jh4Var.j(i, Long.valueOf(ac4Var.b));
            return iM;
        }
        if (i4 == 1) {
            jh4Var.j(i, Long.valueOf(p(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iJ = j(bArr, i2, ac4Var);
            int i5 = ac4Var.a;
            if (i5 < 0) {
                throw zzll.zzd();
            }
            if (i5 > bArr.length - iJ) {
                throw zzll.zzf();
            }
            if (i5 == 0) {
                jh4Var.j(i, zzka.zzb);
            } else {
                jh4Var.j(i, zzka.zzl(bArr, iJ, i5));
            }
            return iJ + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw zzll.zzb();
            }
            jh4Var.j(i, Integer.valueOf(b(bArr, i2)));
            return i2 + 4;
        }
        int i6 = (i & (-8)) | 4;
        jh4 jh4VarF = jh4.f();
        int i7 = 0;
        while (i2 < i3) {
            int iJ2 = j(bArr, i2, ac4Var);
            i7 = ac4Var.a;
            if (i7 == i6) {
                i2 = iJ2;
                break;
            }
            i2 = i(i7, bArr, iJ2, i3, jh4VarF, ac4Var);
        }
        if (i2 > i3 || i7 != i6) {
            throw zzll.zze();
        }
        jh4Var.j(i, jh4VarF);
        return i2;
    }

    public static int j(byte[] bArr, int i, ac4 ac4Var) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return k(b, bArr, i2, ac4Var);
        }
        ac4Var.a = b;
        return i2;
    }

    public static int k(int i, byte[] bArr, int i2, ac4 ac4Var) {
        byte b = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & 127;
        if (b >= 0) {
            ac4Var.a = i4 | (b << 7);
            return i3;
        }
        int i5 = i4 | ((b & 127) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            ac4Var.a = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & 127) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            ac4Var.a = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & 127) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            ac4Var.a = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                ac4Var.a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static int l(int i, byte[] bArr, int i2, int i3, lf4 lf4Var, ac4 ac4Var) {
        af4 af4Var = (af4) lf4Var;
        int iJ = j(bArr, i2, ac4Var);
        af4Var.h(ac4Var.a);
        while (iJ < i3) {
            int iJ2 = j(bArr, iJ, ac4Var);
            if (i != ac4Var.a) {
                break;
            }
            iJ = j(bArr, iJ2, ac4Var);
            af4Var.h(ac4Var.a);
        }
        return iJ;
    }

    public static int m(byte[] bArr, int i, ac4 ac4Var) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            ac4Var.b = j;
            return i2;
        }
        int i3 = i + 2;
        byte b = bArr[i2];
        long j2 = (j & 127) | (((long) (b & 127)) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            byte b2 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b2 & 127)) << i4;
            b = b2;
            i3 = i5;
        }
        ac4Var.b = j2;
        return i3;
    }

    public static int n(Object obj, yg4 yg4Var, byte[] bArr, int i, int i2, int i3, ac4 ac4Var) {
        int iF = ((i0) yg4Var).F(obj, bArr, i, i2, i3, ac4Var);
        ac4Var.c = obj;
        return iF;
    }

    public static int o(Object obj, yg4 yg4Var, byte[] bArr, int i, int i2, ac4 ac4Var) {
        int iK = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iK = k(i3, bArr, iK, ac4Var);
            i3 = ac4Var.a;
        }
        int i4 = iK;
        if (i3 < 0 || i3 > i2 - i4) {
            throw zzll.zzf();
        }
        int i5 = i4 + i3;
        yg4Var.h(obj, bArr, i4, i5, ac4Var);
        ac4Var.c = obj;
        return i5;
    }

    public static long p(byte[] bArr, int i) {
        return (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }
}
