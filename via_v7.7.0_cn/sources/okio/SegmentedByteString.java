package okio;

import defpackage.hl3;
import defpackage.py1;
import defpackage.st2;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
final class SegmentedByteString extends ByteString {
    final transient int[] directory;
    final transient byte[][] segments;

    public SegmentedByteString(a aVar, int i) {
        super(null);
        hl3.b(aVar.e, 0L, i);
        st2 st2Var = aVar.c;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            int i5 = st2Var.c;
            int i6 = st2Var.b;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            st2Var = st2Var.f;
        }
        this.segments = new byte[i4][];
        this.directory = new int[i4 * 2];
        st2 st2Var2 = aVar.c;
        int i7 = 0;
        while (i2 < i) {
            byte[][] bArr = this.segments;
            bArr[i7] = st2Var2.a;
            int i8 = st2Var2.c;
            int i9 = st2Var2.b;
            i2 += i8 - i9;
            if (i2 > i) {
                i2 = i;
            }
            int[] iArr = this.directory;
            iArr[i7] = i2;
            iArr[bArr.length + i7] = i9;
            st2Var2.d = true;
            i7++;
            st2Var2 = st2Var2.f;
        }
    }

    private Object writeReplace() {
        return g();
    }

    @Override // okio.ByteString
    public ByteBuffer asByteBuffer() {
        return ByteBuffer.wrap(toByteArray()).asReadOnlyBuffer();
    }

    @Override // okio.ByteString
    public String base64() {
        return g().base64();
    }

    @Override // okio.ByteString
    public String base64Url() {
        return g().base64Url();
    }

    @Override // okio.ByteString
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.size() == size() && rangeEquals(0, byteString, 0, size())) {
                return true;
            }
        }
        return false;
    }

    public final int f(int i) {
        int iBinarySearch = Arrays.binarySearch(this.directory, 0, this.segments.length, i + 1);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    public final ByteString g() {
        return new ByteString(toByteArray());
    }

    @Override // okio.ByteString
    public byte getByte(int i) {
        hl3.b(this.directory[this.segments.length - 1], i, 1L);
        int iF = f(i);
        int i2 = iF == 0 ? 0 : this.directory[iF - 1];
        int[] iArr = this.directory;
        byte[][] bArr = this.segments;
        return bArr[iF][(i - i2) + iArr[bArr.length + iF]];
    }

    @Override // okio.ByteString
    public int hashCode() {
        int i = this.hashCode;
        if (i != 0) {
            return i;
        }
        int length = this.segments.length;
        int i2 = 0;
        int i3 = 0;
        int i4 = 1;
        while (i2 < length) {
            byte[] bArr = this.segments[i2];
            int[] iArr = this.directory;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            int i7 = (i6 - i3) + i5;
            while (i5 < i7) {
                i4 = (i4 * 31) + bArr[i5];
                i5++;
            }
            i2++;
            i3 = i6;
        }
        this.hashCode = i4;
        return i4;
    }

    @Override // okio.ByteString
    public String hex() {
        return g().hex();
    }

    @Override // okio.ByteString
    public ByteString hmacSha1(ByteString byteString) {
        return g().hmacSha1(byteString);
    }

    @Override // okio.ByteString
    public ByteString hmacSha256(ByteString byteString) {
        return g().hmacSha256(byteString);
    }

    @Override // okio.ByteString
    public int indexOf(byte[] bArr, int i) {
        return g().indexOf(bArr, i);
    }

    @Override // okio.ByteString
    public byte[] internalArray() {
        return toByteArray();
    }

    @Override // okio.ByteString
    public int lastIndexOf(byte[] bArr, int i) {
        return g().lastIndexOf(bArr, i);
    }

    @Override // okio.ByteString
    public ByteString md5() {
        return g().md5();
    }

    @Override // okio.ByteString
    public boolean rangeEquals(int i, byte[] bArr, int i2, int i3) {
        if (i < 0 || i > size() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int iF = f(i);
        while (i3 > 0) {
            int i4 = iF == 0 ? 0 : this.directory[iF - 1];
            int iMin = Math.min(i3, ((this.directory[iF] - i4) + i4) - i);
            int[] iArr = this.directory;
            byte[][] bArr2 = this.segments;
            if (!hl3.a(bArr2[iF], (i - i4) + iArr[bArr2.length + iF], bArr, i2, iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iF++;
        }
        return true;
    }

    @Override // okio.ByteString
    public ByteString sha1() {
        return g().sha1();
    }

    @Override // okio.ByteString
    public ByteString sha256() {
        return g().sha256();
    }

    @Override // okio.ByteString
    public int size() {
        return this.directory[this.segments.length - 1];
    }

    @Override // okio.ByteString
    public String string(Charset charset) {
        return g().string(charset);
    }

    @Override // okio.ByteString
    public ByteString substring(int i) {
        return g().substring(i);
    }

    @Override // okio.ByteString
    public ByteString toAsciiLowercase() {
        return g().toAsciiLowercase();
    }

    @Override // okio.ByteString
    public ByteString toAsciiUppercase() {
        return g().toAsciiUppercase();
    }

    @Override // okio.ByteString
    public byte[] toByteArray() {
        int[] iArr = this.directory;
        byte[][] bArr = this.segments;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr2 = this.directory;
            int i3 = iArr2[length + i];
            int i4 = iArr2[i];
            System.arraycopy(this.segments[i], i3, bArr2, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr2;
    }

    @Override // okio.ByteString
    public String toString() {
        return g().toString();
    }

    @Override // okio.ByteString
    public String utf8() {
        return g().utf8();
    }

    @Override // okio.ByteString
    public void write(a aVar) {
        int length = this.segments.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.directory;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            st2 st2Var = new st2(this.segments[i], i3, (i3 + i4) - i2, true, false);
            st2 st2Var2 = aVar.c;
            if (st2Var2 == null) {
                st2Var.g = st2Var;
                st2Var.f = st2Var;
                aVar.c = st2Var;
            } else {
                st2Var2.g.c(st2Var);
            }
            i++;
            i2 = i4;
        }
        aVar.e += (long) i2;
    }

    @Override // okio.ByteString
    public ByteString substring(int i, int i2) {
        return g().substring(i, i2);
    }

    @Override // okio.ByteString
    public void write(OutputStream outputStream) throws IOException {
        if (outputStream != null) {
            int length = this.segments.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                int[] iArr = this.directory;
                int i3 = iArr[length + i];
                int i4 = iArr[i];
                outputStream.write(this.segments[i], i3, i4 - i2);
                i++;
                i2 = i4;
            }
            return;
        }
        py1.a("out == null");
    }

    @Override // okio.ByteString
    public boolean rangeEquals(int i, ByteString byteString, int i2, int i3) {
        if (i < 0 || i > size() - i3) {
            return false;
        }
        int iF = f(i);
        while (i3 > 0) {
            int i4 = iF == 0 ? 0 : this.directory[iF - 1];
            int iMin = Math.min(i3, ((this.directory[iF] - i4) + i4) - i);
            int[] iArr = this.directory;
            byte[][] bArr = this.segments;
            if (!byteString.rangeEquals(i2, bArr[iF], (i - i4) + iArr[bArr.length + iF], iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iF++;
        }
        return true;
    }
}
