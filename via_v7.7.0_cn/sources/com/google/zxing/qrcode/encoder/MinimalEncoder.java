package com.google.zxing.qrcode.encoder;

import com.google.zxing.WriterException;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;
import defpackage.ig2;
import defpackage.lo0;
import defpackage.tc;
import defpackage.xl3;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class MinimalEncoder {
    public final String a;
    public final boolean b;
    public final lo0 c;
    public final ErrorCorrectionLevel d;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public enum VersionSize {
        SMALL("version 1-9"),
        MEDIUM("version 10-26"),
        LARGE("version 27-40");

        private final String description;

        VersionSize(String str) {
            this.description = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.description;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[Mode.values().length];
            b = iArr;
            try {
                iArr[Mode.KANJI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[Mode.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[Mode.NUMERIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[Mode.BYTE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[Mode.ECI.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[VersionSize.values().length];
            a = iArr2;
            try {
                iArr2[VersionSize.SMALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[VersionSize.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[VersionSize.LARGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public final class c {
        public final List a = new ArrayList();
        public final xl3 b;

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public final class a {
            public final Mode a;
            public final int b;
            public final int c;
            public final int d;

            public a(Mode mode, int i, int i2, int i3) {
                this.a = mode;
                this.b = i;
                this.c = i2;
                this.d = i3;
            }

            public final void d(tc tcVar) {
                tcVar.g(this.a.getBits(), 4);
                if (this.d > 0) {
                    tcVar.g(e(), this.a.getCharacterCountBits(c.this.b));
                }
                if (this.a == Mode.ECI) {
                    tcVar.g(MinimalEncoder.this.c.d(this.c), 8);
                } else if (this.d > 0) {
                    String str = MinimalEncoder.this.a;
                    int i = this.b;
                    com.google.zxing.qrcode.encoder.a.c(str.substring(i, this.d + i), this.a, tcVar, MinimalEncoder.this.c.c(this.c));
                }
            }

            public final int e() {
                if (this.a != Mode.BYTE) {
                    return this.d;
                }
                lo0 lo0Var = MinimalEncoder.this.c;
                String str = MinimalEncoder.this.a;
                int i = this.b;
                return lo0Var.b(str.substring(i, this.d + i), this.c).length;
            }

            public final int f(xl3 xl3Var) {
                int iE;
                int characterCountBits = this.a.getCharacterCountBits(xl3Var);
                int i = characterCountBits + 4;
                int i2 = a.b[this.a.ordinal()];
                if (i2 != 1) {
                    int i3 = 0;
                    if (i2 == 2) {
                        int i4 = this.d;
                        return i + ((i4 / 2) * 11) + (i4 % 2 == 1 ? 6 : 0);
                    }
                    if (i2 == 3) {
                        int i5 = this.d;
                        int i6 = i + ((i5 / 3) * 10);
                        int i7 = i5 % 3;
                        if (i7 == 1) {
                            i3 = 4;
                        } else if (i7 == 2) {
                            i3 = 7;
                        }
                        return i6 + i3;
                    }
                    if (i2 != 4) {
                        return i2 != 5 ? i : characterCountBits + 12;
                    }
                    iE = e() * 8;
                } else {
                    iE = this.d * 13;
                }
                return i + iE;
            }

            public final String g(String str) {
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < str.length(); i++) {
                    if (str.charAt(i) < ' ' || str.charAt(i) > '~') {
                        sb.append('.');
                    } else {
                        sb.append(str.charAt(i));
                    }
                }
                return sb.toString();
            }

            public String toString() {
                StringBuilder sb = new StringBuilder();
                sb.append(this.a);
                sb.append('(');
                Mode mode = this.a;
                Mode mode2 = Mode.ECI;
                c cVar = c.this;
                if (mode == mode2) {
                    sb.append(MinimalEncoder.this.c.c(this.c).displayName());
                } else {
                    String str = MinimalEncoder.this.a;
                    int i = this.b;
                    sb.append(g(str.substring(i, this.d + i)));
                }
                sb.append(')');
                return sb.toString();
            }
        }

        public c(xl3 xl3Var, b bVar) {
            int i;
            int i2;
            int i3;
            b bVar2 = bVar;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                i = 1;
                if (bVar2 == null) {
                    break;
                }
                int i6 = i4 + bVar2.d;
                b bVar3 = bVar2.e;
                boolean z = (bVar2.a == Mode.BYTE && bVar3 == null && bVar2.c != 0) || !(bVar3 == null || bVar2.c == bVar3.c);
                i = z ? 1 : i5;
                if (bVar3 == null || bVar3.a != bVar2.a || z) {
                    this.a.add(0, new a(bVar2.a, bVar2.b, bVar2.c, i6));
                    i3 = 0;
                } else {
                    i3 = i6;
                }
                if (z) {
                    this.a.add(0, new a(Mode.ECI, bVar2.b, bVar2.c, 0));
                }
                i5 = i;
                bVar2 = bVar3;
                i4 = i3;
            }
            if (MinimalEncoder.this.b) {
                a aVar = (a) this.a.get(0);
                if (aVar != null) {
                    Mode mode = aVar.a;
                    int i7 = i5;
                    Mode mode2 = Mode.ECI;
                    if (mode != mode2 && i7 != 0) {
                        this.a.add(0, new a(mode2, 0, 0, 0));
                    }
                }
                this.a.add(((a) this.a.get(0)).a == Mode.ECI ? 1 : 0, new a(Mode.FNC1_FIRST_POSITION, 0, 0, 0));
            }
            int iJ = xl3Var.j();
            int i8 = a.a[MinimalEncoder.m(xl3Var).ordinal()];
            if (i8 == 1) {
                i2 = 9;
            } else if (i8 != 2) {
                i = 27;
                i2 = 40;
            } else {
                i = 10;
                i2 = 26;
            }
            int iD = d(xl3Var);
            while (iJ < i2 && !com.google.zxing.qrcode.encoder.a.v(iD, xl3.i(iJ), MinimalEncoder.this.d)) {
                iJ++;
            }
            while (iJ > i && com.google.zxing.qrcode.encoder.a.v(iD, xl3.i(iJ - 1), MinimalEncoder.this.d)) {
                iJ--;
            }
            this.b = xl3.i(iJ);
        }

        public void b(tc tcVar) {
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                ((a) it.next()).d(tcVar);
            }
        }

        public int c() {
            return d(this.b);
        }

        public final int d(xl3 xl3Var) {
            Iterator it = this.a.iterator();
            int iF = 0;
            while (it.hasNext()) {
                iF += ((a) it.next()).f(xl3Var);
            }
            return iF;
        }

        public xl3 e() {
            return this.b;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            a aVar = null;
            for (a aVar2 : this.a) {
                if (aVar != null) {
                    sb.append(",");
                }
                sb.append(aVar2.toString());
                aVar = aVar2;
            }
            return sb.toString();
        }
    }

    public MinimalEncoder(String str, Charset charset, boolean z, ErrorCorrectionLevel errorCorrectionLevel) {
        this.a = str;
        this.b = z;
        this.c = new lo0(str, charset, -1);
        this.d = errorCorrectionLevel;
    }

    public static c i(String str, xl3 xl3Var, Charset charset, boolean z, ErrorCorrectionLevel errorCorrectionLevel) {
        return new MinimalEncoder(str, charset, z, errorCorrectionLevel).h(xl3Var);
    }

    public static int k(Mode mode) {
        int i;
        if (mode == null || (i = a.b[mode.ordinal()]) == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 3) {
            return 2;
        }
        if (i == 4) {
            return 3;
        }
        ig2.a("Illegal mode ", mode);
        return 0;
    }

    public static xl3 l(VersionSize versionSize) {
        int i = a.a[versionSize.ordinal()];
        if (i != 1) {
            return i != 2 ? xl3.i(40) : xl3.i(26);
        }
        return xl3.i(9);
    }

    public static VersionSize m(xl3 xl3Var) {
        if (xl3Var.j() <= 9) {
            return VersionSize.SMALL;
        }
        return xl3Var.j() <= 26 ? VersionSize.MEDIUM : VersionSize.LARGE;
    }

    public static boolean n(char c2) {
        return com.google.zxing.qrcode.encoder.a.p(c2) != -1;
    }

    public static boolean o(char c2) {
        return com.google.zxing.qrcode.encoder.a.s(String.valueOf(c2));
    }

    public static boolean p(char c2) {
        return c2 >= '0' && c2 <= '9';
    }

    public void e(b[][][] bVarArr, int i, b bVar) {
        b[] bVarArr2 = bVarArr[i + bVar.d][bVar.c];
        int iK = k(bVar.a);
        b bVar2 = bVarArr2[iK];
        if (bVar2 == null || bVar2.f > bVar.f) {
            bVarArr2[iK] = bVar;
        }
    }

    public void f(xl3 xl3Var, b[][][] bVarArr, int i, b bVar) {
        int i2;
        int iF = this.c.f();
        int iE = this.c.e();
        if (iE < 0 || !this.c.a(this.a.charAt(i), iE)) {
            iE = 0;
        } else {
            iF = iE + 1;
        }
        int i3 = iF;
        for (int i4 = iE; i4 < i3; i4++) {
            if (this.c.a(this.a.charAt(i), i4)) {
                e(bVarArr, i, new b(this, Mode.BYTE, i, i4, 1, bVar, xl3Var, null));
            }
        }
        Mode mode = Mode.KANJI;
        if (g(mode, this.a.charAt(i))) {
            e(bVarArr, i, new b(this, mode, i, 0, 1, bVar, xl3Var, null));
        }
        int length = this.a.length();
        Mode mode2 = Mode.ALPHANUMERIC;
        if (g(mode2, this.a.charAt(i))) {
            int i5 = i + 1;
            e(bVarArr, i, new b(this, mode2, i, 0, (i5 >= length || !g(mode2, this.a.charAt(i5))) ? 1 : 2, bVar, xl3Var, null));
        }
        Mode mode3 = Mode.NUMERIC;
        if (g(mode3, this.a.charAt(i))) {
            int i6 = i + 1;
            if (i6 >= length || !g(mode3, this.a.charAt(i6))) {
                i2 = 1;
            } else {
                int i7 = i + 2;
                i2 = (i7 >= length || !g(mode3, this.a.charAt(i7))) ? 2 : 3;
            }
            e(bVarArr, i, new b(this, mode3, i, 0, i2, bVar, xl3Var, null));
        }
    }

    public boolean g(Mode mode, char c2) {
        int i = a.b[mode.ordinal()];
        if (i == 1) {
            return o(c2);
        }
        if (i == 2) {
            return n(c2);
        }
        if (i != 3) {
            return i == 4;
        }
        return p(c2);
    }

    public c h(xl3 xl3Var) throws WriterException {
        if (xl3Var != null) {
            c cVarJ = j(xl3Var);
            if (com.google.zxing.qrcode.encoder.a.v(cVarJ.c(), l(m(cVarJ.e())), this.d)) {
                return cVarJ;
            }
            throw new WriterException("Data too big for version" + xl3Var);
        }
        xl3[] xl3VarArr = {l(VersionSize.SMALL), l(VersionSize.MEDIUM), l(VersionSize.LARGE)};
        c[] cVarArr = {j(xl3VarArr[0]), j(xl3VarArr[1]), j(xl3VarArr[2])};
        int i = Integer.MAX_VALUE;
        int i2 = -1;
        for (int i3 = 0; i3 < 3; i3++) {
            int iC = cVarArr[i3].c();
            if (com.google.zxing.qrcode.encoder.a.v(iC, xl3VarArr[i3], this.d) && iC < i) {
                i = iC;
                i2 = i3;
            }
        }
        if (i2 >= 0) {
            return cVarArr[i2];
        }
        throw new WriterException("Data too big for any version");
    }

    public c j(xl3 xl3Var) throws WriterException {
        int length = this.a.length();
        b[][][] bVarArr = (b[][][]) Array.newInstance((Class<?>) b.class, length + 1, this.c.f(), 4);
        f(xl3Var, bVarArr, 0, null);
        for (int i = 1; i <= length; i++) {
            for (int i2 = 0; i2 < this.c.f(); i2++) {
                for (int i3 = 0; i3 < 4; i3++) {
                    b bVar = bVarArr[i][i2][i3];
                    if (bVar != null && i < length) {
                        f(xl3Var, bVarArr, i, bVar);
                    }
                }
            }
        }
        int i4 = -1;
        int i5 = -1;
        int i6 = Integer.MAX_VALUE;
        for (int i7 = 0; i7 < this.c.f(); i7++) {
            for (int i8 = 0; i8 < 4; i8++) {
                b bVar2 = bVarArr[length][i7][i8];
                if (bVar2 != null && bVar2.f < i6) {
                    i6 = bVar2.f;
                    i4 = i7;
                    i5 = i8;
                }
            }
        }
        if (i4 >= 0) {
            return new c(xl3Var, bVarArr[length][i4][i5]);
        }
        throw new WriterException("Internal error: failed to encode \"" + this.a + "\"");
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public final class b {
        public final Mode a;
        public final int b;
        public final int c;
        public final int d;
        public final b e;
        public final int f;

        public b(Mode mode, int i, int i2, int i3, b bVar, xl3 xl3Var) {
            this.a = mode;
            this.b = i;
            Mode mode2 = Mode.BYTE;
            int i4 = (mode == mode2 || bVar == null) ? i2 : bVar.c;
            this.c = i4;
            this.d = i3;
            this.e = bVar;
            boolean z = false;
            int characterCountBits = bVar != null ? bVar.f : 0;
            if ((mode == mode2 && bVar == null && i4 != 0) || (bVar != null && i4 != bVar.c)) {
                z = true;
            }
            characterCountBits = (bVar == null || mode != bVar.a || z) ? characterCountBits + mode.getCharacterCountBits(xl3Var) + 4 : characterCountBits;
            int i5 = a.b[mode.ordinal()];
            if (i5 == 1) {
                characterCountBits += 13;
            } else if (i5 == 2) {
                characterCountBits += i3 == 1 ? 6 : 11;
            } else if (i5 == 3) {
                characterCountBits += i3 != 1 ? i3 == 2 ? 7 : 10 : 4;
            } else if (i5 == 4) {
                characterCountBits += MinimalEncoder.this.c.b(MinimalEncoder.this.a.substring(i, i3 + i), i2).length * 8;
                if (z) {
                    characterCountBits += 12;
                }
            }
            this.f = characterCountBits;
        }

        public /* synthetic */ b(MinimalEncoder minimalEncoder, Mode mode, int i, int i2, int i3, b bVar, xl3 xl3Var, a aVar) {
            this(mode, i, i2, i3, bVar, xl3Var);
        }
    }
}
