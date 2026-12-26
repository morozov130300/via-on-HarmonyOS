package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class id1 {
    public static final fb1[] a;
    public static final Map b;

    static {
        fb1 fb1Var = new fb1(fb1.i, "");
        ByteString byteString = fb1.f;
        fb1 fb1Var2 = new fb1(byteString, "GET");
        fb1 fb1Var3 = new fb1(byteString, "POST");
        ByteString byteString2 = fb1.g;
        fb1 fb1Var4 = new fb1(byteString2, "/");
        fb1 fb1Var5 = new fb1(byteString2, "/index.html");
        ByteString byteString3 = fb1.h;
        fb1 fb1Var6 = new fb1(byteString3, "http");
        fb1 fb1Var7 = new fb1(byteString3, "https");
        ByteString byteString4 = fb1.e;
        a = new fb1[]{fb1Var, fb1Var2, fb1Var3, fb1Var4, fb1Var5, fb1Var6, fb1Var7, new fb1(byteString4, "200"), new fb1(byteString4, "204"), new fb1(byteString4, "206"), new fb1(byteString4, "304"), new fb1(byteString4, "400"), new fb1(byteString4, "404"), new fb1(byteString4, "500"), new fb1("accept-charset", ""), new fb1("accept-encoding", "gzip, deflate"), new fb1("accept-language", ""), new fb1("accept-ranges", ""), new fb1("accept", ""), new fb1("access-control-allow-origin", ""), new fb1("age", ""), new fb1("allow", ""), new fb1("authorization", ""), new fb1("cache-control", ""), new fb1("content-disposition", ""), new fb1("content-encoding", ""), new fb1("content-language", ""), new fb1("content-length", ""), new fb1("content-location", ""), new fb1("content-range", ""), new fb1("content-type", ""), new fb1("cookie", ""), new fb1("date", ""), new fb1("etag", ""), new fb1("expect", ""), new fb1("expires", ""), new fb1("from", ""), new fb1("host", ""), new fb1("if-match", ""), new fb1("if-modified-since", ""), new fb1("if-none-match", ""), new fb1("if-range", ""), new fb1("if-unmodified-since", ""), new fb1("last-modified", ""), new fb1("link", ""), new fb1("location", ""), new fb1("max-forwards", ""), new fb1("proxy-authenticate", ""), new fb1("proxy-authorization", ""), new fb1("range", ""), new fb1("referer", ""), new fb1("refresh", ""), new fb1("retry-after", ""), new fb1("server", ""), new fb1("set-cookie", ""), new fb1("strict-transport-security", ""), new fb1("transfer-encoding", ""), new fb1("user-agent", ""), new fb1("vary", ""), new fb1("via", ""), new fb1("www-authenticate", "")};
        b = b();
    }

    public static ByteString a(ByteString byteString) throws IOException {
        int size = byteString.size();
        for (int i = 0; i < size; i++) {
            byte b2 = byteString.getByte(i);
            if (b2 >= 65 && b2 <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + byteString.utf8());
            }
        }
        return byteString;
    }

    public static Map b() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(a.length);
        int i = 0;
        while (true) {
            fb1[] fb1VarArr = a;
            if (i >= fb1VarArr.length) {
                return Collections.unmodifiableMap(linkedHashMap);
            }
            if (!linkedHashMap.containsKey(fb1VarArr[i].a)) {
                linkedHashMap.put(fb1VarArr[i].a, Integer.valueOf(i));
            }
            i++;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b {
        public final okio.a a;
        public final boolean b;
        public int c;
        public boolean d;
        public int e;
        public int f;
        public fb1[] g;
        public int h;
        public int i;
        public int j;

        public b(int i, boolean z, okio.a aVar) {
            this.c = Integer.MAX_VALUE;
            fb1[] fb1VarArr = new fb1[8];
            this.g = fb1VarArr;
            this.h = fb1VarArr.length - 1;
            this.i = 0;
            this.j = 0;
            this.e = i;
            this.f = i;
            this.b = z;
            this.a = aVar;
        }

        public final void a() {
            int i = this.f;
            int i2 = this.j;
            if (i < i2) {
                if (i == 0) {
                    b();
                } else {
                    c(i2 - i);
                }
            }
        }

        public final void b() {
            Arrays.fill(this.g, (Object) null);
            this.h = this.g.length - 1;
            this.i = 0;
            this.j = 0;
        }

        public final int c(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.g.length;
                while (true) {
                    length--;
                    i2 = this.h;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    int i4 = this.g[length].c;
                    i -= i4;
                    this.j -= i4;
                    this.i--;
                    i3++;
                }
                fb1[] fb1VarArr = this.g;
                System.arraycopy(fb1VarArr, i2 + 1, fb1VarArr, i2 + 1 + i3, this.i);
                fb1[] fb1VarArr2 = this.g;
                int i5 = this.h;
                Arrays.fill(fb1VarArr2, i5 + 1, i5 + 1 + i3, (Object) null);
                this.h += i3;
            }
            return i3;
        }

        public final void d(fb1 fb1Var) {
            int i = fb1Var.c;
            int i2 = this.f;
            if (i > i2) {
                b();
                return;
            }
            c((this.j + i) - i2);
            int i3 = this.i + 1;
            fb1[] fb1VarArr = this.g;
            if (i3 > fb1VarArr.length) {
                fb1[] fb1VarArr2 = new fb1[fb1VarArr.length * 2];
                System.arraycopy(fb1VarArr, 0, fb1VarArr2, fb1VarArr.length, fb1VarArr.length);
                this.h = this.g.length - 1;
                this.g = fb1VarArr2;
                fb1VarArr = fb1VarArr2;
            }
            int i4 = this.h;
            this.h = i4 - 1;
            fb1VarArr[i4] = fb1Var;
            this.i++;
            this.j += i;
        }

        public void e(int i) {
            this.e = i;
            int iMin = Math.min(i, 16384);
            int i2 = this.f;
            if (i2 == iMin) {
                return;
            }
            if (iMin < i2) {
                this.c = Math.min(this.c, iMin);
            }
            this.d = true;
            this.f = iMin;
            a();
        }

        public void f(ByteString byteString) {
            if (!this.b || ve1.f().e(byteString) >= byteString.size()) {
                h(byteString.size(), 127, 0);
                this.a.v(byteString);
                return;
            }
            okio.a aVar = new okio.a();
            ve1.f().d(byteString, aVar);
            ByteString byteStringN = aVar.n();
            h(byteStringN.size(), 127, 128);
            this.a.v(byteStringN);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0070  */
        /* JADX WARN: Code duplicated, block: B:28:0x0078  */
        /* JADX WARN: Code duplicated, block: B:30:0x0084  */
        /* JADX WARN: Code duplicated, block: B:33:0x0099 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:34:0x009b  */
        /* JADX WARN: Code duplicated, block: B:37:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:38:0x00b0  */
        /* JADX WARN: Code duplicated, block: B:40:0x00b4  */
        /* JADX WARN: Code duplicated, block: B:41:0x00c3  */
        /* JADX WARN: Code duplicated, block: B:46:0x00dc  */
        /* JADX WARN: Code duplicated, block: B:55:0x0090 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:57:0x00a3 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:58:0x00a3 A[SYNTHETIC] */
        public void g(List list) {
            int length;
            int length2;
            int i;
            int length3;
            if (this.d) {
                int i2 = this.c;
                if (i2 < this.f) {
                    h(i2, 31, 32);
                }
                this.d = false;
                this.c = Integer.MAX_VALUE;
                h(this.f, 31, 32);
            }
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                fb1 fb1Var = (fb1) list.get(i3);
                ByteString asciiLowercase = fb1Var.a.toAsciiLowercase();
                ByteString byteString = fb1Var.b;
                Integer num = (Integer) id1.b.get(asciiLowercase);
                if (num != null) {
                    int iIntValue = num.intValue();
                    length2 = iIntValue + 1;
                    if (length2 > 1 && length2 < 8) {
                        fb1[] fb1VarArr = id1.a;
                        if (fl3.q(fb1VarArr[iIntValue].b, byteString)) {
                            length = length2;
                        } else if (fl3.q(fb1VarArr[length2].b, byteString)) {
                            length2 = iIntValue + 2;
                            length = length2;
                        }
                        if (length2 == -1) {
                            length3 = this.g.length;
                            for (i = this.h + 1; i < length3; i++) {
                                if (!fl3.q(this.g[i].a, asciiLowercase)) {
                                    if (fl3.q(this.g[i].b, byteString)) {
                                        length2 = (i - this.h) + id1.a.length;
                                        break;
                                    } else if (length == -1) {
                                        length = (i - this.h) + id1.a.length;
                                    }
                                }
                            }
                        }
                        if (length2 != -1) {
                            h(length2, 127, 128);
                        } else if (length == -1) {
                            this.a.writeByte(64);
                            f(asciiLowercase);
                            f(byteString);
                            d(fb1Var);
                        } else if (asciiLowercase.startsWith(fb1.d) || fb1.i.equals(asciiLowercase)) {
                            h(length, 63, 64);
                            f(byteString);
                            d(fb1Var);
                        } else {
                            h(length, 15, 0);
                            f(byteString);
                        }
                    }
                    length = length2;
                } else {
                    length = -1;
                }
                length2 = -1;
                if (length2 == -1) {
                    length3 = this.g.length;
                    while (i < length3) {
                        if (!fl3.q(this.g[i].a, asciiLowercase)) {
                            if (fl3.q(this.g[i].b, byteString)) {
                                length2 = (i - this.h) + id1.a.length;
                                break;
                            } else if (length == -1) {
                                length = (i - this.h) + id1.a.length;
                            }
                        }
                    }
                }
                if (length2 != -1) {
                    h(length2, 127, 128);
                } else if (length == -1) {
                    this.a.writeByte(64);
                    f(asciiLowercase);
                    f(byteString);
                    d(fb1Var);
                } else if (asciiLowercase.startsWith(fb1.d)) {
                    h(length, 63, 64);
                    f(byteString);
                    d(fb1Var);
                } else {
                    h(length, 63, 64);
                    f(byteString);
                    d(fb1Var);
                }
            }
        }

        public void h(int i, int i2, int i3) {
            okio.a aVar = this.a;
            if (i < i2) {
                aVar.writeByte(i | i3);
                return;
            }
            aVar.writeByte(i3 | i2);
            int i4 = i - i2;
            while (true) {
                okio.a aVar2 = this.a;
                if (i4 < 128) {
                    aVar2.writeByte(i4);
                    return;
                } else {
                    aVar2.writeByte(128 | (i4 & 127));
                    i4 >>>= 7;
                }
            }
        }

        public b(okio.a aVar) {
            this(4096, true, aVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public final List a;
        public final ev b;
        public final int c;
        public int d;
        public fb1[] e;
        public int f;
        public int g;
        public int h;

        public a(int i, int i2, w33 w33Var) {
            this.a = new ArrayList();
            fb1[] fb1VarArr = new fb1[8];
            this.e = fb1VarArr;
            this.f = fb1VarArr.length - 1;
            this.g = 0;
            this.h = 0;
            this.c = i;
            this.d = i2;
            this.b = ry1.c(w33Var);
        }

        public final void a() {
            int i = this.d;
            int i2 = this.h;
            if (i < i2) {
                if (i == 0) {
                    b();
                } else {
                    d(i2 - i);
                }
            }
        }

        public final void b() {
            Arrays.fill(this.e, (Object) null);
            this.f = this.e.length - 1;
            this.g = 0;
            this.h = 0;
        }

        public final int c(int i) {
            return this.f + 1 + i;
        }

        public final int d(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.e.length;
                while (true) {
                    length--;
                    i2 = this.f;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    int i4 = this.e[length].c;
                    i -= i4;
                    this.h -= i4;
                    this.g--;
                    i3++;
                }
                fb1[] fb1VarArr = this.e;
                System.arraycopy(fb1VarArr, i2 + 1, fb1VarArr, i2 + 1 + i3, this.g);
                this.f += i3;
            }
            return i3;
        }

        public List e() {
            ArrayList arrayList = new ArrayList(this.a);
            this.a.clear();
            return arrayList;
        }

        public final ByteString f(int i) throws IOException {
            if (h(i)) {
                return id1.a[i].a;
            }
            int iC = c(i - id1.a.length);
            if (iC >= 0) {
                fb1[] fb1VarArr = this.e;
                if (iC < fb1VarArr.length) {
                    return fb1VarArr[iC].a;
                }
            }
            hd1.a("Header index too large ", i + 1);
            return null;
        }

        public final void g(int i, fb1 fb1Var) {
            this.a.add(fb1Var);
            int i2 = fb1Var.c;
            if (i != -1) {
                i2 -= this.e[c(i)].c;
            }
            int i3 = this.d;
            if (i2 > i3) {
                b();
                return;
            }
            int iD = d((this.h + i2) - i3);
            if (i == -1) {
                int i4 = this.g + 1;
                fb1[] fb1VarArr = this.e;
                if (i4 > fb1VarArr.length) {
                    fb1[] fb1VarArr2 = new fb1[fb1VarArr.length * 2];
                    System.arraycopy(fb1VarArr, 0, fb1VarArr2, fb1VarArr.length, fb1VarArr.length);
                    this.f = this.e.length - 1;
                    this.e = fb1VarArr2;
                    fb1VarArr = fb1VarArr2;
                }
                int i5 = this.f;
                this.f = i5 - 1;
                fb1VarArr[i5] = fb1Var;
                this.g++;
            } else {
                this.e[i + c(i) + iD] = fb1Var;
            }
            this.h += i2;
        }

        public final boolean h(int i) {
            return i >= 0 && i <= id1.a.length - 1;
        }

        public final int i() {
            return this.b.readByte() & 255;
        }

        public ByteString j() {
            int i = i();
            boolean z = (i & 128) == 128;
            int iM = m(i, 127);
            return z ? ByteString.of(ve1.f().c(this.b.T(iM))) : this.b.B(iM);
        }

        public void k() throws IOException {
            while (!this.b.D()) {
                byte b = this.b.readByte();
                int i = b & 255;
                if (i == 128) {
                    qy1.a("index == 0");
                    return;
                }
                if ((b & 128) == 128) {
                    l(m(i, 127) - 1);
                } else if (i == 64) {
                    o();
                } else if ((b & 64) == 64) {
                    n(m(i, 63) - 1);
                } else if ((b & 32) == 32) {
                    int iM = m(i, 31);
                    this.d = iM;
                    if (iM < 0 || iM > this.c) {
                        hd1.a("Invalid dynamic table size update ", this.d);
                        return;
                    }
                    a();
                } else if (i == 16 || i == 0) {
                    q();
                } else {
                    p(m(i, 15) - 1);
                }
            }
        }

        public final void l(int i) throws IOException {
            if (h(i)) {
                this.a.add(id1.a[i]);
                return;
            }
            int iC = c(i - id1.a.length);
            if (iC >= 0) {
                fb1[] fb1VarArr = this.e;
                if (iC < fb1VarArr.length) {
                    this.a.add(fb1VarArr[iC]);
                    return;
                }
            }
            hd1.a("Header index too large ", i + 1);
        }

        public int m(int i, int i2) {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                int i5 = i();
                if ((i5 & 128) == 0) {
                    return i2 + (i5 << i4);
                }
                i2 += (i5 & 127) << i4;
                i4 += 7;
            }
        }

        public final void n(int i) {
            g(-1, new fb1(f(i), j()));
        }

        public final void o() {
            g(-1, new fb1(id1.a(j()), j()));
        }

        public final void p(int i) throws IOException {
            this.a.add(new fb1(f(i), j()));
        }

        public final void q() throws IOException {
            this.a.add(new fb1(id1.a(j()), j()));
        }

        public a(int i, w33 w33Var) {
            this(i, i, w33Var);
        }
    }
}
