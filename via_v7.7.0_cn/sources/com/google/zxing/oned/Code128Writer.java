package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import defpackage.py1;
import defpackage.w9;
import defpackage.wu;
import defpackage.wz1;
import defpackage.yy;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class Code128Writer extends wz1 {

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public enum CType {
        UNCODABLE,
        ONE_DIGIT,
        TWO_DIGITS,
        FNC_1
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[MinimalEncoder.Charset.values().length];
            b = iArr;
            try {
                iArr[MinimalEncoder.Charset.A.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[MinimalEncoder.Charset.B.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[MinimalEncoder.Charset.C.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[MinimalEncoder.Latch.values().length];
            a = iArr2;
            try {
                iArr2[MinimalEncoder.Latch.A.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[MinimalEncoder.Latch.B.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[MinimalEncoder.Latch.C.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[MinimalEncoder.Latch.SHIFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:12:0x0029  */
    public static int i(String str, Map map) {
        int length = str.length();
        if (length < 1 || length > 80) {
            wu.a("Contents length should be between 1 and 80 characters, but got ", length);
            return 0;
        }
        int i = -1;
        if (map != null) {
            EncodeHintType encodeHintType = EncodeHintType.FORCE_CODE_SET;
            if (map.containsKey(encodeHintType)) {
                String string = map.get(encodeHintType).toString();
                string.getClass();
                switch (string) {
                    case "A":
                        i = 101;
                        break;
                    case "B":
                        i = 100;
                        break;
                    case "C":
                        i = 99;
                        break;
                    default:
                        py1.a("Unsupported code set hint: ".concat(string));
                        return 0;
                }
            }
        }
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            switch (cCharAt) {
                case 241:
                case 242:
                case 243:
                case 244:
                    break;
                default:
                    if (cCharAt > 127) {
                        wu.a("Bad character in input: ASCII value=", cCharAt);
                        return 0;
                    }
                    break;
            }
            switch (i) {
                case 99:
                    if (cCharAt < '0' || ((cCharAt > '9' && cCharAt <= 127) || cCharAt == 242 || cCharAt == 243 || cCharAt == 244)) {
                        wu.a("Bad character in input for forced code set C: ASCII value=", cCharAt);
                        return 0;
                    }
                    break;
                    break;
                case 100:
                    if (cCharAt <= ' ') {
                        wu.a("Bad character in input for forced code set B: ASCII value=", cCharAt);
                        return 0;
                    }
                    break;
                    break;
                case 101:
                    if (cCharAt > '_' && cCharAt <= 127) {
                        wu.a("Bad character in input for forced code set A: ASCII value=", cCharAt);
                        return 0;
                    }
                    break;
                    break;
            }
        }
        return i;
    }

    public static int j(CharSequence charSequence, int i, int i2) {
        CType cTypeL;
        CType cTypeL2;
        char cCharAt;
        CType cTypeL3 = l(charSequence, i);
        CType cType = CType.ONE_DIGIT;
        if (cTypeL3 == cType) {
            return i2 == 101 ? 101 : 100;
        }
        CType cType2 = CType.UNCODABLE;
        if (cTypeL3 == cType2) {
            return (i >= charSequence.length() || ((cCharAt = charSequence.charAt(i)) >= ' ' && (i2 != 101 || (cCharAt >= '`' && (cCharAt < 241 || cCharAt > 244))))) ? 100 : 101;
        }
        if (i2 == 101 && cTypeL3 == CType.FNC_1) {
            return 101;
        }
        if (i2 == 99) {
            return 99;
        }
        if (i2 != 100) {
            if (cTypeL3 == CType.FNC_1) {
                cTypeL3 = l(charSequence, i + 1);
            }
            return cTypeL3 == CType.TWO_DIGITS ? 99 : 100;
        }
        CType cType3 = CType.FNC_1;
        if (cTypeL3 == cType3 || (cTypeL = l(charSequence, i + 2)) == cType2 || cTypeL == cType) {
            return 100;
        }
        if (cTypeL == cType3) {
            return l(charSequence, i + 3) == CType.TWO_DIGITS ? 99 : 100;
        }
        int i3 = i + 4;
        while (true) {
            cTypeL2 = l(charSequence, i3);
            if (cTypeL2 != CType.TWO_DIGITS) {
                break;
            }
            i3 += 2;
        }
        return cTypeL2 == CType.ONE_DIGIT ? 100 : 99;
    }

    public static boolean[] k(String str, int i) {
        int length = str.length();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1;
        while (i2 < length) {
            int iJ = i == -1 ? j(str, i2, i4) : i;
            int iCharAt = 100;
            if (iJ == i4) {
                switch (str.charAt(i2)) {
                    case 241:
                        iCharAt = 102;
                        break;
                    case 242:
                        iCharAt = 97;
                        break;
                    case 243:
                        iCharAt = 96;
                        break;
                    case 244:
                        if (i4 == 101) {
                            iCharAt = 101;
                        }
                        break;
                    default:
                        if (i4 == 100) {
                            iCharAt = str.charAt(i2) - ' ';
                        } else if (i4 == 101) {
                            char cCharAt = str.charAt(i2);
                            iCharAt = cCharAt - ' ';
                            if (iCharAt < 0) {
                                iCharAt = cCharAt + '@';
                            }
                        } else {
                            int i6 = i2 + 1;
                            if (i6 == length) {
                                py1.a("Bad number of characters for digit only encoding.");
                                return null;
                            }
                            iCharAt = Integer.parseInt(str.substring(i2, i2 + 2));
                            i2 = i6;
                        }
                        break;
                }
                i2++;
            } else {
                if (i4 != 0) {
                    iCharAt = iJ;
                } else if (iJ != 100) {
                    iCharAt = iJ != 101 ? 105 : 103;
                } else {
                    iCharAt = 104;
                }
                i4 = iJ;
            }
            arrayList.add(yy.a[iCharAt]);
            i3 += iCharAt * i5;
            if (i2 != 0) {
                i5++;
            }
        }
        return m(arrayList, i3);
    }

    public static CType l(CharSequence charSequence, int i) {
        int length = charSequence.length();
        if (i >= length) {
            return CType.UNCODABLE;
        }
        char cCharAt = charSequence.charAt(i);
        if (cCharAt == 241) {
            return CType.FNC_1;
        }
        if (cCharAt < '0' || cCharAt > '9') {
            return CType.UNCODABLE;
        }
        int i2 = i + 1;
        if (i2 >= length) {
            return CType.ONE_DIGIT;
        }
        char cCharAt2 = charSequence.charAt(i2);
        return (cCharAt2 < '0' || cCharAt2 > '9') ? CType.ONE_DIGIT : CType.TWO_DIGITS;
    }

    public static boolean[] m(Collection collection, int i) {
        int[][] iArr = yy.a;
        collection.add(iArr[i % 103]);
        collection.add(iArr[106]);
        Iterator it = collection.iterator();
        int iB = 0;
        int i2 = 0;
        while (it.hasNext()) {
            for (int i3 : (int[]) it.next()) {
                i2 += i3;
            }
        }
        boolean[] zArr = new boolean[i2];
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            iB += wz1.b(zArr, iB, (int[]) it2.next(), true);
        }
        return zArr;
    }

    @Override // defpackage.wz1
    public boolean[] d(String str) {
        return e(str, null);
    }

    @Override // defpackage.wz1
    public boolean[] e(String str, Map map) {
        int i = i(str, map);
        if (map != null) {
            EncodeHintType encodeHintType = EncodeHintType.CODE128_COMPACT;
            if (map.containsKey(encodeHintType) && Boolean.parseBoolean(map.get(encodeHintType).toString())) {
                return new MinimalEncoder(null).e(str);
            }
        }
        return k(str, i);
    }

    @Override // defpackage.wz1
    public Collection g() {
        return Collections.singleton(BarcodeFormat.CODE_128);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class MinimalEncoder {
        public int[][] a;
        public Latch[][] b;

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public enum Charset {
            A,
            B,
            C,
            NONE
        }

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public enum Latch {
            A,
            B,
            C,
            SHIFT,
            NONE
        }

        public MinimalEncoder() {
        }

        public static void b(Collection collection, int i, int[] iArr, int[] iArr2, int i2) {
            collection.add(yy.a[i]);
            if (i2 != 0) {
                iArr2[0] = iArr2[0] + 1;
            }
            iArr[0] = iArr[0] + (i * iArr2[0]);
        }

        public static boolean f(char c) {
            return c >= '0' && c <= '9';
        }

        public final boolean c(CharSequence charSequence, Charset charset, int i) {
            int i2;
            char cCharAt = charSequence.charAt(i);
            int i3 = a.b[charset.ordinal()];
            if (i3 == 1) {
                return cCharAt == 241 || cCharAt == 242 || cCharAt == 243 || cCharAt == 244 || " !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_\u0000\u0001\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001fÿ".indexOf(cCharAt) >= 0;
            }
            if (i3 == 2) {
                return cCharAt == 241 || cCharAt == 242 || cCharAt == 243 || cCharAt == 244 || " !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u007fÿ".indexOf(cCharAt) >= 0;
            }
            if (i3 != 3) {
                return false;
            }
            return cCharAt == 241 || ((i2 = i + 1) < charSequence.length() && f(cCharAt) && f(charSequence.charAt(i2)));
        }

        public final int d(CharSequence charSequence, Charset charset, int i) {
            int iD;
            int iD2;
            int i2 = this.a[charset.ordinal()][i];
            if (i2 > 0) {
                return i2;
            }
            Latch latch = Latch.NONE;
            int i3 = i + 1;
            boolean z = i3 >= charSequence.length();
            Charset[] charsetArr = {Charset.A, Charset.B};
            int i4 = Integer.MAX_VALUE;
            for (int i5 = 0; i5 <= 1; i5++) {
                if (c(charSequence, charsetArr[i5], i)) {
                    Latch latchValueOf = Latch.NONE;
                    Charset charset2 = charsetArr[i5];
                    if (charset != charset2) {
                        latchValueOf = Latch.valueOf(charset2.toString());
                        iD2 = 2;
                    } else {
                        iD2 = 1;
                    }
                    if (!z) {
                        iD2 += d(charSequence, charsetArr[i5], i3);
                    }
                    if (iD2 < i4) {
                        latch = latchValueOf;
                        i4 = iD2;
                    }
                    if (charset == charsetArr[(i5 + 1) % 2]) {
                        Latch latch2 = Latch.SHIFT;
                        int iD3 = !z ? d(charSequence, charset, i3) + 2 : 2;
                        if (iD3 < i4) {
                            latch = latch2;
                            i4 = iD3;
                        }
                    }
                }
            }
            Charset charset3 = Charset.C;
            if (c(charSequence, charset3, i)) {
                Latch latch3 = Latch.NONE;
                if (charset != charset3) {
                    latch3 = Latch.C;
                    iD = 2;
                } else {
                    iD = 1;
                }
                int i6 = (charSequence.charAt(i) != 241 ? 2 : 1) + i;
                if (i6 < charSequence.length()) {
                    iD += d(charSequence, charset3, i6);
                }
                if (iD < i4) {
                    latch = latch3;
                    i4 = iD;
                }
            }
            if (i4 == Integer.MAX_VALUE) {
                w9.a("Bad character in input: ASCII value=", charSequence.charAt(i));
                return 0;
            }
            this.a[charset.ordinal()][i] = i4;
            this.b[charset.ordinal()][i] = latch;
            return i4;
        }

        /* JADX WARN: Code duplicated, block: B:30:0x00a3  */
        /* JADX WARN: Code duplicated, block: B:32:0x00ab  */
        /* JADX WARN: Code duplicated, block: B:33:0x00af  */
        /* JADX WARN: Code duplicated, block: B:35:0x00c0  */
        /* JADX WARN: Code duplicated, block: B:36:0x00c2  */
        /* JADX WARN: Code duplicated, block: B:38:0x00c9  */
        /* JADX WARN: Code duplicated, block: B:39:0x00d0  */
        /* JADX WARN: Code duplicated, block: B:49:0x00e4  */
        /* JADX WARN: Code duplicated, block: B:50:0x00e7  */
        /* JADX WARN: Code duplicated, block: B:51:0x00ea  */
        /* JADX WARN: Code duplicated, block: B:69:0x0103 A[SYNTHETIC] */
        public final boolean[] e(String str) {
            Charset charset;
            int i;
            this.a = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 4, str.length());
            this.b = (Latch[][]) Array.newInstance((Class<?>) Latch.class, 4, str.length());
            Charset charset2 = Charset.NONE;
            d(str, charset2, 0);
            ArrayList arrayList = new ArrayList();
            int[] iArr = {0};
            int[] iArr2 = {1};
            int length = str.length();
            int i2 = 0;
            while (i2 < length) {
                Latch latch = this.b[charset2.ordinal()][i2];
                int i3 = a.a[latch.ordinal()];
                int iCharAt = 101;
                if (i3 == 1) {
                    charset = Charset.A;
                    b(arrayList, i2 == 0 ? 103 : 101, iArr, iArr2, i2);
                } else if (i3 != 2) {
                    if (i3 == 3) {
                        charset = Charset.C;
                        b(arrayList, i2 == 0 ? 105 : 99, iArr, iArr2, i2);
                    } else if (i3 == 4) {
                        b(arrayList, 98, iArr, iArr2, i2);
                    }
                    if (charset2 == Charset.C) {
                        switch (str.charAt(i2)) {
                            case 241:
                                iCharAt = 102;
                                break;
                            case 242:
                                iCharAt = 97;
                                break;
                            case 243:
                                iCharAt = 96;
                                break;
                            case 244:
                                if ((charset2 != Charset.A || latch == Latch.SHIFT) && (charset2 != Charset.B || latch != Latch.SHIFT)) {
                                }
                                break;
                            default:
                                iCharAt = str.charAt(i2) - ' ';
                                break;
                        }
                        if (((charset2 != Charset.A && latch != Latch.SHIFT) || (charset2 == Charset.B && latch == Latch.SHIFT)) && iCharAt < 0) {
                        }
                        b(arrayList, iCharAt, iArr, iArr2, i2);
                    } else if (str.charAt(i2) == 241) {
                        b(arrayList, 102, iArr, iArr2, i2);
                    } else {
                        b(arrayList, Integer.parseInt(str.substring(i2, i2 + 2)), iArr, iArr2, i2);
                        i = i2 + 1;
                        if (i < length) {
                            i2 = i;
                        }
                    }
                    i2++;
                } else {
                    charset = Charset.B;
                    b(arrayList, i2 == 0 ? 104 : 100, iArr, iArr2, i2);
                }
                charset2 = charset;
                if (charset2 == Charset.C) {
                    switch (str.charAt(i2)) {
                        case 241:
                            iCharAt = 102;
                            break;
                        case 242:
                            iCharAt = 97;
                            break;
                        case 243:
                            iCharAt = 96;
                            break;
                        case 244:
                            iCharAt = charset2 != Charset.A ? 100 : 100;
                            break;
                        default:
                            iCharAt = str.charAt(i2) - ' ';
                            break;
                    }
                    iCharAt = charset2 != Charset.A ? iCharAt + 96 : iCharAt + 96;
                    b(arrayList, iCharAt, iArr, iArr2, i2);
                } else if (str.charAt(i2) == 241) {
                    b(arrayList, 102, iArr, iArr2, i2);
                } else {
                    b(arrayList, Integer.parseInt(str.substring(i2, i2 + 2)), iArr, iArr2, i2);
                    i = i2 + 1;
                    if (i < length) {
                        i2 = i;
                    }
                }
                i2++;
            }
            this.a = null;
            this.b = null;
            return Code128Writer.m(arrayList, iArr[0]);
        }

        public /* synthetic */ MinimalEncoder(a aVar) {
            this();
        }
    }
}
