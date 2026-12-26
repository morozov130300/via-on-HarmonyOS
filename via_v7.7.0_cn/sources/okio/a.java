package okio;

import defpackage.av;
import defpackage.bv;
import defpackage.cv;
import defpackage.d03;
import defpackage.dv;
import defpackage.ev;
import defpackage.hl3;
import defpackage.ne3;
import defpackage.py1;
import defpackage.st2;
import defpackage.tt2;
import defpackage.w33;
import defpackage.wu;
import defpackage.xu;
import defpackage.yu;
import defpackage.zu;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class a implements ev, dv, Cloneable, ByteChannel {
    public static final byte[] m = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    public st2 c;
    public long e;

    @Override // defpackage.ev
    public ByteString B(long j) {
        return new ByteString(T(j));
    }

    @Override // defpackage.ev
    public byte[] C() {
        try {
            return T(this.e);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // defpackage.ev
    public boolean D() {
        return this.e == 0;
    }

    @Override // defpackage.dv
    public long G(w33 w33Var) {
        long j = 0;
        if (w33Var == null) {
            py1.a("source == null");
            return 0L;
        }
        while (true) {
            long jV = w33Var.V(this, 8192L);
            if (jV == -1) {
                return j;
            }
            j += jV;
        }
    }

    @Override // defpackage.ev
    public String H(long j) throws EOFException {
        if (j < 0) {
            cv.a("limit < 0: ", j);
            return null;
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jL = l((byte) 10, 0L, j2);
        if (jL != -1) {
            return r(jL);
        }
        if (j2 < size() && k(j2 - 1) == 13 && k(j2) == 10) {
            return r(j2);
        }
        a aVar = new a();
        j(aVar, 0L, Math.min(32L, size()));
        throw new EOFException("\\n not found: limit=" + Math.min(size(), j) + " content=" + aVar.n().hex() + (char) 8230);
    }

    @Override // defpackage.ev
    public long J(d03 d03Var) {
        long j = this.e;
        if (j > 0) {
            d03Var.M(this, j);
        }
        return j;
    }

    @Override // defpackage.ev
    public boolean K(long j, ByteString byteString) {
        return m(j, byteString, 0, byteString.size());
    }

    @Override // defpackage.ev
    public String L(Charset charset) {
        try {
            return o(this.e, charset);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // defpackage.d03
    public void M(a aVar, long j) {
        if (aVar == null) {
            py1.a("source == null");
            return;
        }
        if (aVar == this) {
            py1.a("source == this");
            return;
        }
        hl3.b(aVar.e, 0L, j);
        while (j > 0) {
            st2 st2VarE = aVar.c;
            if (j < st2VarE.c - st2VarE.b) {
                st2 st2Var = this.c;
                st2 st2Var2 = st2Var != null ? st2Var.g : null;
                if (st2Var2 != null && st2Var2.e) {
                    if ((((long) st2Var2.c) + j) - ((long) (st2Var2.d ? 0 : st2Var2.b)) <= 8192) {
                        st2VarE.f(st2Var2, (int) j);
                        aVar.e -= j;
                        this.e += j;
                        return;
                    }
                }
                st2VarE = st2VarE.e((int) j);
                aVar.c = st2VarE;
            }
            long j2 = st2VarE.c - st2VarE.b;
            aVar.c = st2VarE.b();
            st2 st2Var3 = this.c;
            if (st2Var3 == null) {
                this.c = st2VarE;
                st2VarE.g = st2VarE;
                st2VarE.f = st2VarE;
            } else {
                st2Var3.g.c(st2VarE).a();
            }
            aVar.e -= j2;
            this.e += j2;
            j -= j2;
        }
    }

    @Override // defpackage.dv
    public dv O(w33 w33Var, long j) throws EOFException {
        while (j > 0) {
            long jV = w33Var.V(this, j);
            if (jV == -1) {
                throw new EOFException();
            }
            j -= jV;
        }
        return this;
    }

    @Override // defpackage.ev
    public String P() {
        return H(Long.MAX_VALUE);
    }

    @Override // defpackage.ev
    public int R() {
        return hl3.c(readInt());
    }

    @Override // defpackage.ev
    public byte[] T(long j) throws EOFException {
        hl3.b(this.e, 0L, j);
        if (j > 2147483647L) {
            cv.a("byteCount > Integer.MAX_VALUE: ", j);
            return null;
        }
        byte[] bArr = new byte[(int) j];
        readFully(bArr);
        return bArr;
    }

    @Override // defpackage.ev
    public short U() {
        return hl3.d(readShort());
    }

    @Override // defpackage.w33
    public long V(a aVar, long j) {
        if (aVar == null) {
            py1.a("sink == null");
            return 0L;
        }
        if (j < 0) {
            cv.a("byteCount < 0: ", j);
            return 0L;
        }
        long j2 = this.e;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        aVar.M(this, j);
        return j;
    }

    @Override // defpackage.dv
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public a writeByte(int i) {
        st2 st2VarU = u(1);
        byte[] bArr = st2VarU.a;
        int i2 = st2VarU.c;
        st2VarU.c = i2 + 1;
        bArr[i2] = (byte) i;
        this.e++;
        return this;
    }

    @Override // defpackage.ev
    public void Z(long j) throws EOFException {
        if (this.e < j) {
            throw new EOFException();
        }
    }

    @Override // defpackage.ev
    public long a0(byte b) {
        return l(b, 0L, Long.MAX_VALUE);
    }

    @Override // defpackage.ev
    public long b0() {
        int i;
        if (this.e == 0) {
            xu.a("size == 0");
            return 0L;
        }
        int i2 = 0;
        long j = 0;
        boolean z = false;
        do {
            st2 st2Var = this.c;
            byte[] bArr = st2Var.a;
            int i3 = st2Var.b;
            int i4 = st2Var.c;
            while (i3 < i4) {
                byte b = bArr[i3];
                if (b >= 48 && b <= 57) {
                    i = b - 48;
                } else if (b >= 97 && b <= 102) {
                    i = b - 87;
                } else {
                    if (b < 65 || b > 70) {
                        if (i2 != 0) {
                            z = true;
                            break;
                        }
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + Integer.toHexString(b));
                    }
                    i = b - 55;
                }
                if (((-1152921504606846976L) & j) != 0) {
                    throw new NumberFormatException("Number too large: " + new a().N(j).writeByte(b).p());
                }
                j = (j << 4) | ((long) i);
                i3++;
                i2++;
            }
            if (i3 == i4) {
                this.c = st2Var.b();
                tt2.a(st2Var);
            } else {
                st2Var.b = i3;
            }
            if (z) {
                break;
            }
        } while (this.c != null);
        this.e -= (long) i2;
        return j;
    }

    @Override // defpackage.ev
    public InputStream c0() {
        return new C0047a();
    }

    @Override // defpackage.dv
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public a N(long j) {
        if (j == 0) {
            return writeByte(48);
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        st2 st2VarU = u(iNumberOfTrailingZeros);
        byte[] bArr = st2VarU.a;
        int i = st2VarU.c;
        for (int i2 = (i + iNumberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = m[(int) (15 & j)];
            j >>>= 4;
        }
        st2VarU.c += iNumberOfTrailingZeros;
        this.e += (long) iNumberOfTrailingZeros;
        return this;
    }

    @Override // defpackage.dv
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public a writeInt(int i) {
        st2 st2VarU = u(4);
        byte[] bArr = st2VarU.a;
        int i2 = st2VarU.c;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        st2VarU.c = i2 + 4;
        this.e += 4;
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        long j = this.e;
        if (j != aVar.e) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        st2 st2Var = this.c;
        st2 st2Var2 = aVar.c;
        int i = st2Var.b;
        int i2 = st2Var2.b;
        while (j2 < this.e) {
            long jMin = Math.min(st2Var.c - i, st2Var2.c - i2);
            int i3 = 0;
            while (i3 < jMin) {
                int i4 = i + 1;
                int i5 = i2 + 1;
                if (st2Var.a[i] != st2Var2.a[i2]) {
                    return false;
                }
                i3++;
                i = i4;
                i2 = i5;
            }
            if (i == st2Var.c) {
                st2Var = st2Var.f;
                i = st2Var.b;
            }
            if (i2 == st2Var2.c) {
                st2Var2 = st2Var2.f;
                i2 = st2Var2.b;
            }
            j2 += jMin;
        }
        return true;
    }

    public final void f() {
        try {
            skip(this.e);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // defpackage.dv
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public a writeShort(int i) {
        st2 st2VarU = u(2);
        byte[] bArr = st2VarU.a;
        int i2 = st2VarU.c;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        st2VarU.c = i2 + 2;
        this.e += 2;
        return this;
    }

    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public a clone() {
        a aVar = new a();
        if (this.e == 0) {
            return aVar;
        }
        st2 st2VarD = this.c.d();
        aVar.c = st2VarD;
        st2VarD.g = st2VarD;
        st2VarD.f = st2VarD;
        st2 st2Var = this.c;
        while (true) {
            st2Var = st2Var.f;
            if (st2Var == this.c) {
                aVar.e = this.e;
                return aVar;
            }
            aVar.c.g.c(st2Var.d());
        }
    }

    public a g0(String str, int i, int i2, Charset charset) {
        if (str == null) {
            py1.a("string == null");
            return null;
        }
        if (i < 0) {
            throw new IllegalAccessError("beginIndex < 0: " + i);
        }
        if (i2 < i) {
            zu.a("endIndex < beginIndex: ", i2, " < ", i);
            return null;
        }
        if (i2 > str.length()) {
            yu.a("endIndex > string.length: ", i2, " > ", str.length());
            return null;
        }
        if (charset == null) {
            py1.a("charset == null");
            return null;
        }
        if (charset.equals(hl3.a)) {
            return i0(str, i, i2);
        }
        byte[] bytes = str.substring(i, i2).getBytes(charset);
        return write(bytes, 0, bytes.length);
    }

    public final long h() {
        long j = this.e;
        if (j == 0) {
            return 0L;
        }
        st2 st2Var = this.c.g;
        int i = st2Var.c;
        return (i >= 8192 || !st2Var.e) ? j : j - ((long) (i - st2Var.b));
    }

    @Override // defpackage.dv
    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
    public a I(String str) {
        return i0(str, 0, str.length());
    }

    public int hashCode() {
        st2 st2Var = this.c;
        if (st2Var == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = st2Var.c;
            for (int i3 = st2Var.b; i3 < i2; i3++) {
                i = (i * 31) + st2Var.a[i3];
            }
            st2Var = st2Var.f;
        } while (st2Var != this.c);
        return i;
    }

    @Override // defpackage.w33
    public ne3 i() {
        return ne3.d;
    }

    public a i0(String str, int i, int i2) {
        if (str == null) {
            py1.a("string == null");
            return null;
        }
        if (i < 0) {
            wu.a("beginIndex < 0: ", i);
            return null;
        }
        if (i2 < i) {
            zu.a("endIndex < beginIndex: ", i2, " < ", i);
            return null;
        }
        if (i2 > str.length()) {
            yu.a("endIndex > string.length: ", i2, " > ", str.length());
            return null;
        }
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt < 128) {
                st2 st2VarU = u(1);
                byte[] bArr = st2VarU.a;
                int i3 = st2VarU.c - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) cCharAt;
                while (i4 < iMin) {
                    char cCharAt2 = str.charAt(i4);
                    if (cCharAt2 >= 128) {
                        break;
                    }
                    bArr[i4 + i3] = (byte) cCharAt2;
                    i4++;
                }
                int i5 = st2VarU.c;
                int i6 = (i3 + i4) - i5;
                st2VarU.c = i5 + i6;
                this.e += (long) i6;
                i = i4;
            } else {
                if (cCharAt < 2048) {
                    writeByte((cCharAt >> 6) | 192);
                    writeByte((cCharAt & '?') | 128);
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    writeByte((cCharAt >> '\f') | 224);
                    writeByte(((cCharAt >> 6) & 63) | 128);
                    writeByte((cCharAt & '?') | 128);
                } else {
                    int i7 = i + 1;
                    char cCharAt3 = i7 < i2 ? str.charAt(i7) : (char) 0;
                    if (cCharAt > 56319 || cCharAt3 < 56320 || cCharAt3 > 57343) {
                        writeByte(63);
                        i = i7;
                    } else {
                        int i8 = (((cCharAt & 10239) << 10) | (9215 & cCharAt3)) + 65536;
                        writeByte((i8 >> 18) | 240);
                        writeByte(((i8 >> 12) & 63) | 128);
                        writeByte(((i8 >> 6) & 63) | 128);
                        writeByte((i8 & 63) | 128);
                        i += 2;
                    }
                }
                i++;
            }
        }
        return this;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public final a j(a aVar, long j, long j2) {
        if (aVar == null) {
            py1.a("out == null");
            return null;
        }
        long j3 = j;
        hl3.b(this.e, j3, j2);
        if (j2 != 0) {
            aVar.e += j2;
            st2 st2Var = this.c;
            while (true) {
                int i = st2Var.c;
                int i2 = st2Var.b;
                if (j3 < i - i2) {
                    break;
                }
                j3 -= (long) (i - i2);
                st2Var = st2Var.f;
            }
            st2 st2Var2 = st2Var;
            long j4 = j2;
            while (j4 > 0) {
                st2 st2VarD = st2Var2.d();
                int i3 = (int) (((long) st2VarD.b) + j3);
                st2VarD.b = i3;
                st2VarD.c = Math.min(i3 + ((int) j4), st2VarD.c);
                st2 st2Var3 = aVar.c;
                if (st2Var3 == null) {
                    st2VarD.g = st2VarD;
                    st2VarD.f = st2VarD;
                    aVar.c = st2VarD;
                } else {
                    st2Var3.g.c(st2VarD);
                }
                j4 -= (long) (st2VarD.c - st2VarD.b);
                st2Var2 = st2Var2.f;
                j3 = 0;
            }
        }
        return this;
    }

    public a j0(int i) {
        if (i < 128) {
            writeByte(i);
            return this;
        }
        if (i < 2048) {
            writeByte((i >> 6) | 192);
            writeByte((i & 63) | 128);
            return this;
        }
        if (i < 65536) {
            if (i >= 55296 && i <= 57343) {
                writeByte(63);
                return this;
            }
            writeByte((i >> 12) | 224);
            writeByte(((i >> 6) & 63) | 128);
            writeByte((i & 63) | 128);
            return this;
        }
        if (i > 1114111) {
            av.a("Unexpected code point: ", Integer.toHexString(i));
            return null;
        }
        writeByte((i >> 18) | 240);
        writeByte(((i >> 12) & 63) | 128);
        writeByte(((i >> 6) & 63) | 128);
        writeByte((i & 63) | 128);
        return this;
    }

    public final byte k(long j) {
        int i;
        hl3.b(this.e, j, 1L);
        long j2 = this.e;
        long j3 = j2 - j;
        st2 st2Var = this.c;
        if (j3 <= j) {
            long j4 = j - j2;
            do {
                st2Var = st2Var.g;
                int i2 = st2Var.c;
                i = st2Var.b;
                j4 += (long) (i2 - i);
            } while (j4 < 0);
            return st2Var.a[i + ((int) j4)];
        }
        long j5 = j;
        while (true) {
            int i3 = st2Var.c;
            int i4 = st2Var.b;
            long j6 = i3 - i4;
            if (j5 < j6) {
                return st2Var.a[i4 + ((int) j5)];
            }
            j5 -= j6;
            st2Var = st2Var.f;
        }
    }

    public long l(byte b, long j, long j2) {
        st2 st2Var;
        long j3 = 0;
        if (j < 0 || j2 < j) {
            bv.a("size=%s fromIndex=%s toIndex=%s", new Object[]{Long.valueOf(this.e), Long.valueOf(j), Long.valueOf(j2)});
            return 0L;
        }
        long j4 = this.e;
        long j5 = j2 > j4 ? j4 : j2;
        if (j == j5 || (st2Var = this.c) == null) {
            return -1L;
        }
        if (j4 - j < j) {
            while (j4 > j) {
                st2Var = st2Var.g;
                j4 -= (long) (st2Var.c - st2Var.b);
            }
        } else {
            while (true) {
                long j6 = ((long) (st2Var.c - st2Var.b)) + j3;
                if (j6 >= j) {
                    break;
                }
                st2Var = st2Var.f;
                j3 = j6;
            }
            j4 = j3;
        }
        long j7 = j;
        while (j4 < j5) {
            byte[] bArr = st2Var.a;
            int iMin = (int) Math.min(st2Var.c, (((long) st2Var.b) + j5) - j4);
            for (int i = (int) ((((long) st2Var.b) + j7) - j4); i < iMin; i++) {
                if (bArr[i] == b) {
                    return ((long) (i - st2Var.b)) + j4;
                }
            }
            j4 += (long) (st2Var.c - st2Var.b);
            st2Var = st2Var.f;
            j7 = j4;
        }
        return -1L;
    }

    public boolean m(long j, ByteString byteString, int i, int i2) {
        if (j < 0 || i < 0 || i2 < 0 || this.e - j < i2 || byteString.size() - i < i2) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (k(((long) i3) + j) != byteString.getByte(i + i3)) {
                return false;
            }
        }
        return true;
    }

    public ByteString n() {
        return new ByteString(C());
    }

    public String o(long j, Charset charset) {
        hl3.b(this.e, 0L, j);
        if (charset == null) {
            py1.a("charset == null");
            return null;
        }
        if (j > 2147483647L) {
            cv.a("byteCount > Integer.MAX_VALUE: ", j);
            return null;
        }
        if (j == 0) {
            return "";
        }
        st2 st2Var = this.c;
        int i = st2Var.b;
        if (((long) i) + j > st2Var.c) {
            return new String(T(j), charset);
        }
        String str = new String(st2Var.a, i, (int) j, charset);
        int i2 = (int) (((long) st2Var.b) + j);
        st2Var.b = i2;
        this.e -= j;
        if (i2 == st2Var.c) {
            this.c = st2Var.b();
            tt2.a(st2Var);
        }
        return str;
    }

    public String p() {
        try {
            return o(this.e, hl3.a);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public String q(long j) {
        return o(j, hl3.a);
    }

    public String r(long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (k(j2) == 13) {
                String strQ = q(j2);
                skip(2L);
                return strQ;
            }
        }
        String strQ2 = q(j);
        skip(1L);
        return strQ2;
    }

    public int read(byte[] bArr, int i, int i2) {
        hl3.b(bArr.length, i, i2);
        st2 st2Var = this.c;
        if (st2Var == null) {
            return -1;
        }
        int iMin = Math.min(i2, st2Var.c - st2Var.b);
        System.arraycopy(st2Var.a, st2Var.b, bArr, i, iMin);
        int i3 = st2Var.b + iMin;
        st2Var.b = i3;
        this.e -= (long) iMin;
        if (i3 == st2Var.c) {
            this.c = st2Var.b();
            tt2.a(st2Var);
        }
        return iMin;
    }

    @Override // defpackage.ev
    public byte readByte() {
        long j = this.e;
        if (j == 0) {
            xu.a("size == 0");
            return (byte) 0;
        }
        st2 st2Var = this.c;
        int i = st2Var.b;
        int i2 = st2Var.c;
        int i3 = i + 1;
        byte b = st2Var.a[i];
        this.e = j - 1;
        if (i3 != i2) {
            st2Var.b = i3;
            return b;
        }
        this.c = st2Var.b();
        tt2.a(st2Var);
        return b;
    }

    @Override // defpackage.ev
    public void readFully(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int i2 = read(bArr, i, bArr.length - i);
            if (i2 == -1) {
                throw new EOFException();
            }
            i += i2;
        }
    }

    @Override // defpackage.ev
    public int readInt() {
        long j = this.e;
        if (j < 4) {
            throw new IllegalStateException("size < 4: " + this.e);
        }
        st2 st2Var = this.c;
        int i = st2Var.b;
        int i2 = st2Var.c;
        if (i2 - i < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = st2Var.a;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
        int i5 = i + 4;
        int i6 = (bArr[i3] & 255) | i4;
        this.e = j - 4;
        if (i5 != i2) {
            st2Var.b = i5;
            return i6;
        }
        this.c = st2Var.b();
        tt2.a(st2Var);
        return i6;
    }

    @Override // defpackage.ev
    public short readShort() {
        long j = this.e;
        if (j < 2) {
            throw new IllegalStateException("size < 2: " + this.e);
        }
        st2 st2Var = this.c;
        int i = st2Var.b;
        int i2 = st2Var.c;
        if (i2 - i < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        byte[] bArr = st2Var.a;
        int i3 = i + 1;
        int i4 = (bArr[i] & 255) << 8;
        int i5 = i + 2;
        int i6 = (bArr[i3] & 255) | i4;
        this.e = j - 2;
        if (i5 == i2) {
            this.c = st2Var.b();
            tt2.a(st2Var);
        } else {
            st2Var.b = i5;
        }
        return (short) i6;
    }

    public final ByteString s() {
        long j = this.e;
        if (j <= 2147483647L) {
            return t((int) j);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.e);
    }

    public final long size() {
        return this.e;
    }

    @Override // defpackage.ev
    public void skip(long j) throws EOFException {
        while (j > 0) {
            st2 st2Var = this.c;
            if (st2Var == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, st2Var.c - st2Var.b);
            long j2 = iMin;
            this.e -= j2;
            j -= j2;
            st2 st2Var2 = this.c;
            int i = st2Var2.b + iMin;
            st2Var2.b = i;
            if (i == st2Var2.c) {
                this.c = st2Var2.b();
                tt2.a(st2Var2);
            }
        }
    }

    public final ByteString t(int i) {
        return i == 0 ? ByteString.EMPTY : new SegmentedByteString(this, i);
    }

    public String toString() {
        return s().toString();
    }

    public st2 u(int i) {
        if (i < 1 || i > 8192) {
            throw new IllegalArgumentException();
        }
        st2 st2Var = this.c;
        if (st2Var != null) {
            st2 st2Var2 = st2Var.g;
            return (st2Var2.c + i > 8192 || !st2Var2.e) ? st2Var2.c(tt2.b()) : st2Var2;
        }
        st2 st2VarB = tt2.b();
        this.c = st2VarB;
        st2VarB.g = st2VarB;
        st2VarB.f = st2VarB;
        return st2VarB;
    }

    public a v(ByteString byteString) {
        if (byteString != null) {
            byteString.write(this);
            return this;
        }
        py1.a("byteString == null");
        return null;
    }

    @Override // defpackage.dv
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public a write(byte[] bArr) {
        if (bArr != null) {
            return write(bArr, 0, bArr.length);
        }
        py1.a("source == null");
        return null;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            py1.a("source == null");
            return 0;
        }
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            st2 st2VarU = u(1);
            int iMin = Math.min(i, 8192 - st2VarU.c);
            byteBuffer.get(st2VarU.a, st2VarU.c, iMin);
            i -= iMin;
            st2VarU.c += iMin;
        }
        this.e += (long) iRemaining;
        return iRemaining;
    }

    @Override // defpackage.dv
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public a write(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            py1.a("source == null");
            return null;
        }
        long j = i2;
        hl3.b(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            st2 st2VarU = u(1);
            int iMin = Math.min(i3 - i, 8192 - st2VarU.c);
            System.arraycopy(bArr, i, st2VarU.a, st2VarU.c, iMin);
            i += iMin;
            st2VarU.c += iMin;
        }
        this.e += j;
        return this;
    }

    /* JADX INFO: renamed from: okio.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class C0047a extends InputStream {
        public C0047a() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(a.this.e, 2147483647L);
        }

        @Override // java.io.InputStream
        public int read() {
            a aVar = a.this;
            if (aVar.e > 0) {
                return aVar.readByte() & 255;
            }
            return -1;
        }

        public String toString() {
            return a.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            return a.this.read(bArr, i, i2);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }

    @Override // defpackage.ev, defpackage.dv
    public a c() {
        return this;
    }

    @Override // defpackage.w33, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // defpackage.dv, defpackage.d03, java.io.Flushable
    public void flush() {
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        st2 st2Var = this.c;
        if (st2Var == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), st2Var.c - st2Var.b);
        byteBuffer.put(st2Var.a, st2Var.b, iMin);
        int i = st2Var.b + iMin;
        st2Var.b = i;
        this.e -= (long) iMin;
        if (i == st2Var.c) {
            this.c = st2Var.b();
            tt2.a(st2Var);
        }
        return iMin;
    }
}
