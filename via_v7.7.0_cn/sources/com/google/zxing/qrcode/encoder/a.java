package com.google.zxing.qrcode.encoder;

import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;
import defpackage.dg2;
import defpackage.dr1;
import defpackage.g53;
import defpackage.ja2;
import defpackage.or1;
import defpackage.pd;
import defpackage.qv;
import defpackage.tc;
import defpackage.w91;
import defpackage.xl3;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final int[] a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};
    public static final Charset b = StandardCharsets.ISO_8859_1;

    /* JADX INFO: renamed from: com.google.zxing.qrcode.encoder.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static /* synthetic */ class C0030a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Mode.values().length];
            a = iArr;
            try {
                iArr[Mode.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Mode.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Mode.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[Mode.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static void a(String str, tc tcVar, Charset charset) {
        for (byte b2 : str.getBytes(charset)) {
            tcVar.g(b2, 8);
        }
    }

    public static void b(CharSequence charSequence, tc tcVar) throws WriterException {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int iP = p(charSequence.charAt(i));
            if (iP == -1) {
                throw new WriterException();
            }
            int i2 = i + 1;
            if (i2 < length) {
                int iP2 = p(charSequence.charAt(i2));
                if (iP2 == -1) {
                    throw new WriterException();
                }
                tcVar.g((iP * 45) + iP2, 11);
                i += 2;
            } else {
                tcVar.g(iP, 6);
                i = i2;
            }
        }
    }

    public static void c(String str, Mode mode, tc tcVar, Charset charset) {
        int i = C0030a.a[mode.ordinal()];
        if (i == 1) {
            h(str, tcVar);
            return;
        }
        if (i == 2) {
            b(str, tcVar);
            return;
        }
        if (i == 3) {
            a(str, tcVar, charset);
        } else if (i == 4) {
            e(str, tcVar);
        } else {
            throw new WriterException("Invalid mode: " + mode);
        }
    }

    public static void d(CharacterSetECI characterSetECI, tc tcVar) {
        tcVar.g(Mode.ECI.getBits(), 4);
        tcVar.g(characterSetECI.getValue(), 8);
    }

    public static void e(String str, tc tcVar) throws WriterException {
        int i;
        byte[] bytes = str.getBytes(g53.b);
        if (bytes.length % 2 != 0) {
            throw new WriterException("Kanji byte size not even");
        }
        int length = bytes.length - 1;
        for (int i2 = 0; i2 < length; i2 += 2) {
            int i3 = ((bytes[i2] & 255) << 8) | (bytes[i2 + 1] & 255);
            int i4 = 33088;
            if (i3 >= 33088 && i3 <= 40956) {
                i = i3 - i4;
            } else if (i3 < 57408 || i3 > 60351) {
                i = -1;
            } else {
                i4 = 49472;
                i = i3 - i4;
            }
            if (i == -1) {
                throw new WriterException("Invalid byte sequence");
            }
            tcVar.g(((i >> 8) * 192) + (i & 255), 13);
        }
    }

    public static void f(int i, xl3 xl3Var, Mode mode, tc tcVar) throws WriterException {
        int characterCountBits = mode.getCharacterCountBits(xl3Var);
        int i2 = 1 << characterCountBits;
        if (i < i2) {
            tcVar.g(i, characterCountBits);
            return;
        }
        throw new WriterException(i + " is bigger than " + (i2 - 1));
    }

    public static void g(Mode mode, tc tcVar) {
        tcVar.g(mode.getBits(), 4);
    }

    public static void h(CharSequence charSequence, tc tcVar) {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int iCharAt = charSequence.charAt(i) - '0';
            int i2 = i + 2;
            if (i2 < length) {
                tcVar.g((iCharAt * 100) + ((charSequence.charAt(i + 1) - '0') * 10) + (charSequence.charAt(i2) - '0'), 10);
                i += 3;
            } else {
                i++;
                if (i < length) {
                    tcVar.g((iCharAt * 10) + (charSequence.charAt(i) - '0'), 7);
                    i = i2;
                } else {
                    tcVar.g(iCharAt, 4);
                }
            }
        }
    }

    public static int i(Mode mode, tc tcVar, tc tcVar2, xl3 xl3Var) {
        return tcVar.n() + mode.getCharacterCountBits(xl3Var) + tcVar2.n();
    }

    public static int j(qv qvVar) {
        return dr1.a(qvVar) + dr1.c(qvVar) + dr1.d(qvVar) + dr1.e(qvVar);
    }

    public static int k(tc tcVar, ErrorCorrectionLevel errorCorrectionLevel, xl3 xl3Var, qv qvVar) throws WriterException {
        int i = Integer.MAX_VALUE;
        int i2 = -1;
        for (int i3 = 0; i3 < 8; i3++) {
            or1.a(tcVar, errorCorrectionLevel, xl3Var, i3, qvVar);
            int iJ = j(qvVar);
            if (iJ < i) {
                i2 = i3;
                i = iJ;
            }
        }
        return i2;
    }

    public static Mode l(String str, Charset charset) {
        if (g53.b.equals(charset) && s(str)) {
            return Mode.KANJI;
        }
        boolean z = false;
        boolean z2 = false;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= '0' && cCharAt <= '9') {
                z2 = true;
            } else {
                if (p(cCharAt) == -1) {
                    return Mode.BYTE;
                }
                z = true;
            }
        }
        if (z) {
            return Mode.ALPHANUMERIC;
        }
        return z2 ? Mode.NUMERIC : Mode.BYTE;
    }

    public static xl3 m(int i, ErrorCorrectionLevel errorCorrectionLevel) throws WriterException {
        for (int i2 = 1; i2 <= 40; i2++) {
            xl3 xl3VarI = xl3.i(i2);
            if (v(i, xl3VarI, errorCorrectionLevel)) {
                return xl3VarI;
            }
        }
        throw new WriterException("Data too big");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0037  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:60:0x013d  */
    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    public static ja2 n(String str, ErrorCorrectionLevel errorCorrectionLevel, Map map) throws WriterException {
        boolean z;
        boolean z2;
        xl3 xl3VarT;
        xl3 xl3VarE;
        tc tcVar;
        Mode mode;
        CharacterSetECI characterSetECI;
        int iK;
        boolean z3 = false;
        if (map != null) {
            EncodeHintType encodeHintType = EncodeHintType.GS1_FORMAT;
            if (map.containsKey(encodeHintType) && Boolean.parseBoolean(map.get(encodeHintType).toString())) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (map != null) {
            EncodeHintType encodeHintType2 = EncodeHintType.QR_COMPACT;
            if (map.containsKey(encodeHintType2) && Boolean.parseBoolean(map.get(encodeHintType2).toString())) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        Object obj = b;
        if (map != null && map.containsKey(EncodeHintType.CHARACTER_SET)) {
            z3 = true;
        }
        Charset charsetForName = z3 ? Charset.forName(map.get(EncodeHintType.CHARACTER_SET).toString()) : obj;
        if (z2) {
            mode = Mode.BYTE;
            if (charsetForName.equals(obj)) {
                charsetForName = null;
            }
            MinimalEncoder.c cVarI = MinimalEncoder.i(str, null, charsetForName, z, errorCorrectionLevel);
            tcVar = new tc();
            cVarI.b(tcVar);
            xl3VarE = cVarI.e();
        } else {
            Mode modeL = l(str, charsetForName);
            tc tcVar2 = new tc();
            Mode mode2 = Mode.BYTE;
            if (modeL == mode2 && z3 && (characterSetECI = CharacterSetECI.getCharacterSetECI(charsetForName)) != null) {
                d(characterSetECI, tcVar2);
            }
            if (z) {
                g(Mode.FNC1_FIRST_POSITION, tcVar2);
            }
            g(modeL, tcVar2);
            tc tcVar3 = new tc();
            c(str, modeL, tcVar3, charsetForName);
            if (map != null) {
                EncodeHintType encodeHintType3 = EncodeHintType.QR_VERSION;
                if (map.containsKey(encodeHintType3)) {
                    xl3VarT = xl3.i(Integer.parseInt(map.get(encodeHintType3).toString()));
                    if (!v(i(modeL, tcVar2, tcVar3, xl3VarT), xl3VarT, errorCorrectionLevel)) {
                        throw new WriterException("Data too big for requested version");
                    }
                } else {
                    xl3VarT = t(errorCorrectionLevel, modeL, tcVar2, tcVar3);
                }
            } else {
                xl3VarT = t(errorCorrectionLevel, modeL, tcVar2, tcVar3);
            }
            tc tcVar4 = new tc();
            tcVar4.f(tcVar2);
            f(modeL == mode2 ? tcVar3.o() : str.length(), xl3VarT, modeL, tcVar4);
            tcVar4.f(tcVar3);
            xl3VarE = xl3VarT;
            tcVar = tcVar4;
            mode = modeL;
        }
        xl3.b bVarF = xl3VarE.f(errorCorrectionLevel);
        int iH = xl3VarE.h() - bVarF.d();
        u(iH, tcVar);
        tc tcVarR = r(tcVar, xl3VarE.h(), iH, bVarF.c());
        ja2 ja2Var = new ja2();
        ja2Var.c(errorCorrectionLevel);
        ja2Var.f(mode);
        ja2Var.g(xl3VarE);
        int iE = xl3VarE.e();
        qv qvVar = new qv(iE, iE);
        if (map != null) {
            EncodeHintType encodeHintType4 = EncodeHintType.QR_MASK_PATTERN;
            if (map.containsKey(encodeHintType4)) {
                iK = Integer.parseInt(map.get(encodeHintType4).toString());
                if (!ja2.b(iK)) {
                    iK = -1;
                }
            } else {
                iK = -1;
            }
        } else {
            iK = -1;
        }
        if (iK == -1) {
            iK = k(tcVarR, errorCorrectionLevel, xl3VarE, qvVar);
        }
        ja2Var.d(iK);
        or1.a(tcVarR, errorCorrectionLevel, xl3VarE, iK, qvVar);
        ja2Var.e(qvVar);
        return ja2Var;
    }

    public static byte[] o(byte[] bArr, int i) {
        int length = bArr.length;
        int[] iArr = new int[length + i];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        new dg2(w91.l).b(iArr, i);
        byte[] bArr2 = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr2[i3] = (byte) iArr[length + i3];
        }
        return bArr2;
    }

    public static int p(int i) {
        int[] iArr = a;
        if (i < iArr.length) {
            return iArr[i];
        }
        return -1;
    }

    public static void q(int i, int i2, int i3, int i4, int[] iArr, int[] iArr2) throws WriterException {
        if (i4 >= i3) {
            throw new WriterException("Block ID too large");
        }
        int i5 = i % i3;
        int i6 = i3 - i5;
        int i7 = i / i3;
        int i8 = i7 + 1;
        int i9 = i2 / i3;
        int i10 = i9 + 1;
        int i11 = i7 - i9;
        int i12 = i8 - i10;
        if (i11 != i12) {
            throw new WriterException("EC bytes mismatch");
        }
        if (i3 != i6 + i5) {
            throw new WriterException("RS blocks mismatch");
        }
        if (i != ((i9 + i11) * i6) + ((i10 + i12) * i5)) {
            throw new WriterException("Total bytes mismatch");
        }
        if (i4 < i6) {
            iArr[0] = i9;
            iArr2[0] = i11;
        } else {
            iArr[0] = i10;
            iArr2[0] = i12;
        }
    }

    public static tc r(tc tcVar, int i, int i2, int i3) throws WriterException {
        if (tcVar.o() != i2) {
            throw new WriterException("Number of bits and data bytes does not match");
        }
        ArrayList arrayList = new ArrayList(i3);
        int i4 = 0;
        int i5 = 0;
        int iMax = 0;
        int iMax2 = 0;
        while (i4 < i3) {
            int[] iArr = new int[1];
            int[] iArr2 = new int[1];
            int i6 = i;
            int i7 = i2;
            int i8 = i3;
            q(i6, i7, i8, i4, iArr, iArr2);
            int i9 = iArr[0];
            byte[] bArr = new byte[i9];
            tcVar.t(i5 * 8, bArr, 0, i9);
            byte[] bArrO = o(bArr, iArr2[0]);
            arrayList.add(new pd(bArr, bArrO));
            iMax = Math.max(iMax, i9);
            iMax2 = Math.max(iMax2, bArrO.length);
            i5 += iArr[0];
            i4++;
            i = i6;
            i2 = i7;
            i3 = i8;
        }
        int i10 = i;
        if (i2 != i5) {
            throw new WriterException("Data bytes does not match offset");
        }
        tc tcVar2 = new tc();
        for (int i11 = 0; i11 < iMax; i11++) {
            int size = arrayList.size();
            int i12 = 0;
            while (i12 < size) {
                Object obj = arrayList.get(i12);
                i12++;
                byte[] bArrA = ((pd) obj).a();
                if (i11 < bArrA.length) {
                    tcVar2.g(bArrA[i11], 8);
                }
            }
        }
        for (int i13 = 0; i13 < iMax2; i13++) {
            int size2 = arrayList.size();
            int i14 = 0;
            while (i14 < size2) {
                Object obj2 = arrayList.get(i14);
                i14++;
                byte[] bArrB = ((pd) obj2).b();
                if (i13 < bArrB.length) {
                    tcVar2.g(bArrB[i13], 8);
                }
            }
        }
        if (i10 == tcVar2.o()) {
            return tcVar2;
        }
        throw new WriterException("Interleaving error: " + i10 + " and " + tcVar2.o() + " differ.");
    }

    public static boolean s(String str) {
        byte[] bytes = str.getBytes(g53.b);
        int length = bytes.length;
        if (length % 2 != 0) {
            return false;
        }
        for (int i = 0; i < length; i += 2) {
            int i2 = bytes[i] & 255;
            if ((i2 < 129 || i2 > 159) && (i2 < 224 || i2 > 235)) {
                return false;
            }
        }
        return true;
    }

    public static xl3 t(ErrorCorrectionLevel errorCorrectionLevel, Mode mode, tc tcVar, tc tcVar2) {
        return m(i(mode, tcVar, tcVar2, m(i(mode, tcVar, tcVar2, xl3.i(1)), errorCorrectionLevel)), errorCorrectionLevel);
    }

    public static void u(int i, tc tcVar) throws WriterException {
        int i2 = i * 8;
        if (tcVar.n() > i2) {
            throw new WriterException("data bits cannot fit in the QR Code" + tcVar.n() + " > " + i2);
        }
        for (int i3 = 0; i3 < 4 && tcVar.n() < i2; i3++) {
            tcVar.c(false);
        }
        int iN = tcVar.n() & 7;
        if (iN > 0) {
            while (iN < 8) {
                tcVar.c(false);
                iN++;
            }
        }
        int iO = i - tcVar.o();
        for (int i4 = 0; i4 < iO; i4++) {
            tcVar.g((i4 & 1) == 0 ? 236 : 17, 8);
        }
        if (tcVar.n() != i2) {
            throw new WriterException("Bits size does not equal capacity");
        }
    }

    public static boolean v(int i, xl3 xl3Var, ErrorCorrectionLevel errorCorrectionLevel) {
        return xl3Var.h() - xl3Var.f(errorCorrectionLevel).d() >= (i + 7) / 8;
    }
}
