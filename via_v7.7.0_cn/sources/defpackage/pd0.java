package defpackage;

import com.google.zxing.FormatException;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class pd0 {
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', ' ', '$', '%', '*', '+', '-', '.', '/', ':'};

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static /* synthetic */ class a {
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
            try {
                a[Mode.TERMINATOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[Mode.FNC1_FIRST_POSITION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[Mode.FNC1_SECOND_POSITION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[Mode.STRUCTURED_APPEND.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[Mode.ECI.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[Mode.HANZI.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:42:0x00ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:44:0x00cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x00da  */
    /* JADX WARN: Code duplicated, block: B:49:0x00dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00df  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:61:0x0103 A[LOOP:0: B:64:0x001e->B:61:0x0103, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x00c8 A[SYNTHETIC] */
    public static xd0 a(byte[] bArr, xl3 xl3Var, ErrorCorrectionLevel errorCorrectionLevel, Map map) throws FormatException {
        int i;
        String string;
        byte[] bArr2 = bArr;
        wc wcVar = new wc(bArr2);
        StringBuilder sb = new StringBuilder(50);
        ArrayList arrayList = new ArrayList(1);
        CharacterSetECI characterSetECIByValue = null;
        int iB = -1;
        int iB2 = -1;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            try {
                Mode modeForBits = wcVar.a() < 4 ? Mode.TERMINATOR : Mode.forBits(wcVar.b(4));
                int[] iArr = a.a;
                switch (iArr[modeForBits.ordinal()]) {
                    case 5:
                        if (modeForBits == Mode.TERMINATOR) {
                            if (characterSetECIByValue != null) {
                                if (z2) {
                                    i = 4;
                                } else if (z3) {
                                    i = 6;
                                } else {
                                    i = 2;
                                }
                            } else if (z2) {
                                i = 3;
                            } else if (z3) {
                                i = 5;
                            } else {
                                i = 1;
                            }
                            String string2 = sb.toString();
                            if (arrayList.isEmpty()) {
                                arrayList = null;
                            }
                            if (errorCorrectionLevel == null) {
                                string = null;
                            } else {
                                string = errorCorrectionLevel.toString();
                            }
                            return new xd0(bArr2, string2, arrayList, string, iB, iB2, i);
                        }
                        bArr2 = bArr;
                        break;
                    case 6:
                        modeForBits = modeForBits;
                        z = true;
                        z2 = true;
                        if (modeForBits == Mode.TERMINATOR) {
                            if (characterSetECIByValue != null) {
                                if (z2) {
                                    i = 4;
                                } else if (z3) {
                                    i = 6;
                                } else {
                                    i = 2;
                                }
                            } else if (z2) {
                                i = 3;
                            } else if (z3) {
                                i = 5;
                            } else {
                                i = 1;
                            }
                            String string3 = sb.toString();
                            if (arrayList.isEmpty()) {
                                arrayList = null;
                            }
                            if (errorCorrectionLevel == null) {
                                string = null;
                            } else {
                                string = errorCorrectionLevel.toString();
                            }
                            return new xd0(bArr2, string3, arrayList, string, iB, iB2, i);
                        }
                        bArr2 = bArr;
                        break;
                    case 7:
                        modeForBits = modeForBits;
                        z = true;
                        z3 = true;
                        if (modeForBits == Mode.TERMINATOR) {
                            if (characterSetECIByValue != null) {
                                if (z2) {
                                    i = 4;
                                } else if (z3) {
                                    i = 6;
                                } else {
                                    i = 2;
                                }
                            } else if (z2) {
                                i = 3;
                            } else if (z3) {
                                i = 5;
                            } else {
                                i = 1;
                            }
                            String string4 = sb.toString();
                            if (arrayList.isEmpty()) {
                                arrayList = null;
                            }
                            if (errorCorrectionLevel == null) {
                                string = null;
                            } else {
                                string = errorCorrectionLevel.toString();
                            }
                            return new xd0(bArr2, string4, arrayList, string, iB, iB2, i);
                        }
                        bArr2 = bArr;
                        break;
                    case 8:
                        modeForBits = modeForBits;
                        if (wcVar.a() < 16) {
                            throw FormatException.getFormatInstance();
                        }
                        iB = wcVar.b(8);
                        iB2 = wcVar.b(8);
                        if (modeForBits == Mode.TERMINATOR) {
                            if (characterSetECIByValue != null) {
                                if (z2) {
                                    i = 4;
                                } else if (z3) {
                                    i = 6;
                                } else {
                                    i = 2;
                                }
                            } else if (z2) {
                                i = 3;
                            } else if (z3) {
                                i = 5;
                            } else {
                                i = 1;
                            }
                            String string5 = sb.toString();
                            if (arrayList.isEmpty()) {
                                arrayList = null;
                            }
                            if (errorCorrectionLevel == null) {
                                string = null;
                            } else {
                                string = errorCorrectionLevel.toString();
                            }
                            return new xd0(bArr2, string5, arrayList, string, iB, iB2, i);
                        }
                        bArr2 = bArr;
                        break;
                        break;
                    case 9:
                        modeForBits = modeForBits;
                        characterSetECIByValue = CharacterSetECI.getCharacterSetECIByValue(g(wcVar));
                        if (characterSetECIByValue == null) {
                            throw FormatException.getFormatInstance();
                        }
                        if (modeForBits == Mode.TERMINATOR) {
                            if (characterSetECIByValue != null) {
                                if (z2) {
                                    i = 4;
                                } else if (z3) {
                                    i = 6;
                                } else {
                                    i = 2;
                                }
                            } else if (z2) {
                                i = 3;
                            } else if (z3) {
                                i = 5;
                            } else {
                                i = 1;
                            }
                            String string6 = sb.toString();
                            if (arrayList.isEmpty()) {
                                arrayList = null;
                            }
                            if (errorCorrectionLevel == null) {
                                string = null;
                            } else {
                                string = errorCorrectionLevel.toString();
                            }
                            return new xd0(bArr2, string6, arrayList, string, iB, iB2, i);
                        }
                        bArr2 = bArr;
                        break;
                        break;
                    case 10:
                        modeForBits = modeForBits;
                        int iB3 = wcVar.b(4);
                        int iB4 = wcVar.b(modeForBits.getCharacterCountBits(xl3Var));
                        if (iB3 == 1) {
                            d(wcVar, sb, iB4);
                        }
                        if (modeForBits == Mode.TERMINATOR) {
                            if (characterSetECIByValue != null) {
                                if (z2) {
                                    i = 4;
                                } else if (z3) {
                                    i = 6;
                                } else {
                                    i = 2;
                                }
                            } else if (z2) {
                                i = 3;
                            } else if (z3) {
                                i = 5;
                            } else {
                                i = 1;
                            }
                            String string7 = sb.toString();
                            if (arrayList.isEmpty()) {
                                arrayList = null;
                            }
                            if (errorCorrectionLevel == null) {
                                string = null;
                            } else {
                                string = errorCorrectionLevel.toString();
                            }
                            return new xd0(bArr2, string7, arrayList, string, iB, iB2, i);
                        }
                        bArr2 = bArr;
                        break;
                    default:
                        int iB5 = wcVar.b(modeForBits.getCharacterCountBits(xl3Var));
                        int i2 = iArr[modeForBits.ordinal()];
                        if (i2 == 1) {
                            f(wcVar, sb, iB5);
                        } else if (i2 == 2) {
                            b(wcVar, sb, iB5, z);
                        } else if (i2 == 3) {
                            c(wcVar, sb, iB5, characterSetECIByValue, arrayList, map);
                        } else {
                            if (i2 != 4) {
                                throw FormatException.getFormatInstance();
                            }
                            e(wcVar, sb, iB5);
                        }
                        if (modeForBits == Mode.TERMINATOR) {
                            if (characterSetECIByValue != null) {
                                if (z2) {
                                    i = 4;
                                } else if (z3) {
                                    i = 6;
                                } else {
                                    i = 2;
                                }
                            } else if (z2) {
                                i = 3;
                            } else if (z3) {
                                i = 5;
                            } else {
                                i = 1;
                            }
                            String string8 = sb.toString();
                            if (arrayList.isEmpty()) {
                                arrayList = null;
                            }
                            if (errorCorrectionLevel == null) {
                                string = null;
                            } else {
                                string = errorCorrectionLevel.toString();
                            }
                            return new xd0(bArr2, string8, arrayList, string, iB, iB2, i);
                        }
                        bArr2 = bArr;
                        break;
                }
            } catch (IllegalArgumentException unused) {
                throw FormatException.getFormatInstance();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    public static void b(wc wcVar, StringBuilder sb, int i, boolean z) throws FormatException {
        while (i > 1) {
            if (wcVar.a() < 11) {
                throw FormatException.getFormatInstance();
            }
            int iB = wcVar.b(11);
            sb.append(h(iB / 45));
            sb.append(h(iB % 45));
            i -= 2;
        }
        if (i == 1) {
            if (wcVar.a() < 6) {
                throw FormatException.getFormatInstance();
            }
            sb.append(h(wcVar.b(6)));
        }
        if (z) {
            for (int length = sb.length(); length < sb.length(); length++) {
                if (sb.charAt(length) == '%') {
                    if (length < sb.length() - 1) {
                        int i2 = length + 1;
                        if (sb.charAt(i2) == '%') {
                            sb.deleteCharAt(i2);
                        } else {
                            sb.setCharAt(length, (char) 29);
                        }
                    } else {
                        sb.setCharAt(length, (char) 29);
                    }
                }
            }
        }
    }

    public static void c(wc wcVar, StringBuilder sb, int i, CharacterSetECI characterSetECI, Collection collection, Map map) throws FormatException {
        if (i * 8 > wcVar.a()) {
            throw FormatException.getFormatInstance();
        }
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) wcVar.b(8);
        }
        sb.append(new String(bArr, characterSetECI == null ? g53.a(bArr, map) : characterSetECI.getCharset()));
        collection.add(bArr);
    }

    public static void d(wc wcVar, StringBuilder sb, int i) throws FormatException {
        if (g53.c == null) {
            throw FormatException.getFormatInstance();
        }
        if (i * 13 > wcVar.a()) {
            throw FormatException.getFormatInstance();
        }
        byte[] bArr = new byte[i * 2];
        int i2 = 0;
        while (i > 0) {
            int iB = wcVar.b(13);
            int i3 = (iB % 96) | ((iB / 96) << 8);
            int i4 = i3 + (i3 < 2560 ? 41377 : 42657);
            bArr[i2] = (byte) ((i4 >> 8) & 255);
            bArr[i2 + 1] = (byte) (i4 & 255);
            i2 += 2;
            i--;
        }
        sb.append(new String(bArr, g53.c));
    }

    public static void e(wc wcVar, StringBuilder sb, int i) throws FormatException {
        if (i * 13 > wcVar.a()) {
            throw FormatException.getFormatInstance();
        }
        byte[] bArr = new byte[i * 2];
        int i2 = 0;
        while (i > 0) {
            int iB = wcVar.b(13);
            int i3 = (iB % 192) | ((iB / 192) << 8);
            int i4 = i3 + (i3 < 7936 ? 33088 : 49472);
            bArr[i2] = (byte) (i4 >> 8);
            bArr[i2 + 1] = (byte) i4;
            i2 += 2;
            i--;
        }
        sb.append(new String(bArr, g53.b));
    }

    public static void f(wc wcVar, StringBuilder sb, int i) throws FormatException {
        while (i >= 3) {
            if (wcVar.a() < 10) {
                throw FormatException.getFormatInstance();
            }
            int iB = wcVar.b(10);
            if (iB >= 1000) {
                throw FormatException.getFormatInstance();
            }
            sb.append(h(iB / 100));
            sb.append(h((iB / 10) % 10));
            sb.append(h(iB % 10));
            i -= 3;
        }
        if (i == 2) {
            if (wcVar.a() < 7) {
                throw FormatException.getFormatInstance();
            }
            int iB2 = wcVar.b(7);
            if (iB2 >= 100) {
                throw FormatException.getFormatInstance();
            }
            sb.append(h(iB2 / 10));
            sb.append(h(iB2 % 10));
            return;
        }
        if (i == 1) {
            if (wcVar.a() < 4) {
                throw FormatException.getFormatInstance();
            }
            int iB3 = wcVar.b(4);
            if (iB3 >= 10) {
                throw FormatException.getFormatInstance();
            }
            sb.append(h(iB3));
        }
    }

    public static int g(wc wcVar) throws FormatException {
        int iB = wcVar.b(8);
        if ((iB & 128) == 0) {
            return iB & 127;
        }
        if ((iB & 192) == 128) {
            return wcVar.b(8) | ((iB & 63) << 8);
        }
        if ((iB & 224) == 192) {
            return wcVar.b(16) | ((iB & 31) << 16);
        }
        throw FormatException.getFormatInstance();
    }

    public static char h(int i) throws FormatException {
        char[] cArr = a;
        if (i < cArr.length) {
            return cArr[i];
        }
        throw FormatException.getFormatInstance();
    }
}
