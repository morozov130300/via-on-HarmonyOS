package androidx.profileinstaller;

import defpackage.aw0;
import defpackage.fj0;
import defpackage.g92;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final byte[] a = {112, 114, 111, 0};
    public static final byte[] b = {112, 114, 109, 0};

    public static void A(InputStream inputStream) {
        aw0.h(inputStream);
        int iJ = aw0.j(inputStream);
        if (iJ == 6 || iJ == 7) {
            return;
        }
        while (iJ > 0) {
            aw0.j(inputStream);
            for (int iJ2 = aw0.j(inputStream); iJ2 > 0; iJ2--) {
                aw0.h(inputStream);
            }
            iJ--;
        }
    }

    public static boolean B(OutputStream outputStream, byte[] bArr, fj0[] fj0VarArr) throws IOException {
        if (Arrays.equals(bArr, g92.a)) {
            N(outputStream, fj0VarArr);
            return true;
        }
        if (Arrays.equals(bArr, g92.b)) {
            M(outputStream, fj0VarArr);
            return true;
        }
        if (Arrays.equals(bArr, g92.d)) {
            K(outputStream, fj0VarArr);
            return true;
        }
        if (Arrays.equals(bArr, g92.c)) {
            L(outputStream, fj0VarArr);
            return true;
        }
        if (!Arrays.equals(bArr, g92.e)) {
            return false;
        }
        J(outputStream, fj0VarArr);
        return true;
    }

    public static void C(OutputStream outputStream, fj0 fj0Var) throws IOException {
        int[] iArr = fj0Var.h;
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = iArr[i];
            aw0.p(outputStream, i3 - i2);
            i++;
            i2 = i3;
        }
    }

    public static f D(fj0[] fj0VarArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            aw0.p(byteArrayOutputStream, fj0VarArr.length);
            int i = 2;
            for (fj0 fj0Var : fj0VarArr) {
                aw0.q(byteArrayOutputStream, fj0Var.c);
                aw0.q(byteArrayOutputStream, fj0Var.d);
                aw0.q(byteArrayOutputStream, fj0Var.g);
                String strJ = j(fj0Var.a, fj0Var.b, g92.a);
                int iK = aw0.k(strJ);
                aw0.p(byteArrayOutputStream, iK);
                i = i + 14 + iK;
                aw0.n(byteArrayOutputStream, strJ);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (i == byteArray.length) {
                f fVar = new f(FileSectionType.DEX_FILES, i, byteArray, false);
                byteArrayOutputStream.close();
                return fVar;
            }
            throw aw0.c("Expected size " + i + ", does not match actual size " + byteArray.length);
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static void E(OutputStream outputStream, byte[] bArr) throws IOException {
        outputStream.write(a);
        outputStream.write(bArr);
    }

    public static void F(OutputStream outputStream, fj0 fj0Var) throws IOException {
        I(outputStream, fj0Var);
        C(outputStream, fj0Var);
        H(outputStream, fj0Var);
    }

    public static void G(OutputStream outputStream, fj0 fj0Var, String str) throws IOException {
        aw0.p(outputStream, aw0.k(str));
        aw0.p(outputStream, fj0Var.e);
        aw0.q(outputStream, fj0Var.f);
        aw0.q(outputStream, fj0Var.c);
        aw0.q(outputStream, fj0Var.g);
        aw0.n(outputStream, str);
    }

    public static void H(OutputStream outputStream, fj0 fj0Var) throws IOException {
        byte[] bArr = new byte[k(fj0Var.g)];
        for (Map.Entry entry : fj0Var.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                z(bArr, 2, iIntValue, fj0Var);
            }
            if ((iIntValue2 & 4) != 0) {
                z(bArr, 4, iIntValue, fj0Var);
            }
        }
        outputStream.write(bArr);
    }

    public static void I(OutputStream outputStream, fj0 fj0Var) throws IOException {
        int i = 0;
        for (Map.Entry entry : fj0Var.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                aw0.p(outputStream, iIntValue - i);
                aw0.p(outputStream, 0);
                i = iIntValue;
            }
        }
    }

    public static void J(OutputStream outputStream, fj0[] fj0VarArr) throws IOException {
        aw0.p(outputStream, fj0VarArr.length);
        for (fj0 fj0Var : fj0VarArr) {
            String strJ = j(fj0Var.a, fj0Var.b, g92.e);
            aw0.p(outputStream, aw0.k(strJ));
            aw0.p(outputStream, fj0Var.i.size());
            aw0.p(outputStream, fj0Var.h.length);
            aw0.q(outputStream, fj0Var.c);
            aw0.n(outputStream, strJ);
            Iterator it = fj0Var.i.keySet().iterator();
            while (it.hasNext()) {
                aw0.p(outputStream, ((Integer) it.next()).intValue());
            }
            for (int i : fj0Var.h) {
                aw0.p(outputStream, i);
            }
        }
    }

    public static void K(OutputStream outputStream, fj0[] fj0VarArr) throws IOException {
        aw0.r(outputStream, fj0VarArr.length);
        for (fj0 fj0Var : fj0VarArr) {
            int size = fj0Var.i.size() * 4;
            String strJ = j(fj0Var.a, fj0Var.b, g92.d);
            aw0.p(outputStream, aw0.k(strJ));
            aw0.p(outputStream, fj0Var.h.length);
            aw0.q(outputStream, size);
            aw0.q(outputStream, fj0Var.c);
            aw0.n(outputStream, strJ);
            Iterator it = fj0Var.i.keySet().iterator();
            while (it.hasNext()) {
                aw0.p(outputStream, ((Integer) it.next()).intValue());
                aw0.p(outputStream, 0);
            }
            for (int i : fj0Var.h) {
                aw0.p(outputStream, i);
            }
        }
    }

    public static void L(OutputStream outputStream, fj0[] fj0VarArr) throws IOException {
        byte[] bArrB = b(fj0VarArr, g92.c);
        aw0.r(outputStream, fj0VarArr.length);
        aw0.m(outputStream, bArrB);
    }

    public static void M(OutputStream outputStream, fj0[] fj0VarArr) throws IOException {
        byte[] bArrB = b(fj0VarArr, g92.b);
        aw0.r(outputStream, fj0VarArr.length);
        aw0.m(outputStream, bArrB);
    }

    public static void N(OutputStream outputStream, fj0[] fj0VarArr) throws IOException {
        O(outputStream, fj0VarArr);
    }

    public static void O(OutputStream outputStream, fj0[] fj0VarArr) throws IOException {
        int length;
        ArrayList arrayList = new ArrayList(3);
        ArrayList arrayList2 = new ArrayList(3);
        arrayList.add(D(fj0VarArr));
        arrayList.add(c(fj0VarArr));
        arrayList.add(d(fj0VarArr));
        long length2 = ((long) g92.a.length) + ((long) a.length) + 4 + ((long) (arrayList.size() * 16));
        aw0.q(outputStream, arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            f fVar = (f) arrayList.get(i);
            aw0.q(outputStream, fVar.a.getValue());
            aw0.q(outputStream, length2);
            boolean z = fVar.d;
            byte[] bArr = fVar.c;
            if (z) {
                long length3 = bArr.length;
                byte[] bArrB = aw0.b(bArr);
                arrayList2.add(bArrB);
                aw0.q(outputStream, bArrB.length);
                aw0.q(outputStream, length3);
                length = bArrB.length;
            } else {
                arrayList2.add(bArr);
                aw0.q(outputStream, fVar.c.length);
                aw0.q(outputStream, 0L);
                length = fVar.c.length;
            }
            length2 += (long) length;
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            outputStream.write((byte[]) arrayList2.get(i2));
        }
    }

    public static int a(fj0 fj0Var) {
        Iterator it = fj0Var.i.entrySet().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue |= ((Integer) ((Map.Entry) it.next()).getValue()).intValue();
        }
        return iIntValue;
    }

    public static byte[] b(fj0[] fj0VarArr, byte[] bArr) throws IOException {
        int i = 0;
        int iK = 0;
        for (fj0 fj0Var : fj0VarArr) {
            iK += aw0.k(j(fj0Var.a, fj0Var.b, bArr)) + 16 + (fj0Var.e * 2) + fj0Var.f + k(fj0Var.g);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(iK);
        if (Arrays.equals(bArr, g92.c)) {
            int length = fj0VarArr.length;
            while (i < length) {
                fj0 fj0Var2 = fj0VarArr[i];
                G(byteArrayOutputStream, fj0Var2, j(fj0Var2.a, fj0Var2.b, bArr));
                F(byteArrayOutputStream, fj0Var2);
                i++;
            }
        } else {
            for (fj0 fj0Var3 : fj0VarArr) {
                G(byteArrayOutputStream, fj0Var3, j(fj0Var3.a, fj0Var3.b, bArr));
            }
            int length2 = fj0VarArr.length;
            while (i < length2) {
                F(byteArrayOutputStream, fj0VarArr[i]);
                i++;
            }
        }
        if (byteArrayOutputStream.size() == iK) {
            return byteArrayOutputStream.toByteArray();
        }
        throw aw0.c("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + iK);
    }

    public static f c(fj0[] fj0VarArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 0;
        for (int i2 = 0; i2 < fj0VarArr.length; i2++) {
            try {
                fj0 fj0Var = fj0VarArr[i2];
                aw0.p(byteArrayOutputStream, i2);
                aw0.p(byteArrayOutputStream, fj0Var.e);
                i = i + 4 + (fj0Var.e * 2);
                C(byteArrayOutputStream, fj0Var);
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i == byteArray.length) {
            f fVar = new f(FileSectionType.CLASSES, i, byteArray, true);
            byteArrayOutputStream.close();
            return fVar;
        }
        throw aw0.c("Expected size " + i + ", does not match actual size " + byteArray.length);
    }

    public static f d(fj0[] fj0VarArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 0;
        for (int i2 = 0; i2 < fj0VarArr.length; i2++) {
            try {
                fj0 fj0Var = fj0VarArr[i2];
                int iA = a(fj0Var);
                byte[] bArrE = e(fj0Var);
                byte[] bArrF = f(fj0Var);
                aw0.p(byteArrayOutputStream, i2);
                int length = bArrE.length + 2 + bArrF.length;
                aw0.q(byteArrayOutputStream, length);
                aw0.p(byteArrayOutputStream, iA);
                byteArrayOutputStream.write(bArrE);
                byteArrayOutputStream.write(bArrF);
                i = i + 6 + length;
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i == byteArray.length) {
            f fVar = new f(FileSectionType.METHODS, i, byteArray, true);
            byteArrayOutputStream.close();
            return fVar;
        }
        throw aw0.c("Expected size " + i + ", does not match actual size " + byteArray.length);
    }

    public static byte[] e(fj0 fj0Var) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            H(byteArrayOutputStream, fj0Var);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static byte[] f(fj0 fj0Var) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            I(byteArrayOutputStream, fj0Var);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static String g(String str, String str2) {
        if ("!".equals(str2)) {
            return str.replace(":", "!");
        }
        return ":".equals(str2) ? str.replace("!", ":") : str;
    }

    public static String h(String str) {
        int iIndexOf = str.indexOf("!");
        if (iIndexOf < 0) {
            iIndexOf = str.indexOf(":");
        }
        return iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
    }

    public static fj0 i(fj0[] fj0VarArr, String str) {
        if (fj0VarArr.length <= 0) {
            return null;
        }
        String strH = h(str);
        for (int i = 0; i < fj0VarArr.length; i++) {
            if (fj0VarArr[i].b.equals(strH)) {
                return fj0VarArr[i];
            }
        }
        return null;
    }

    public static String j(String str, String str2, byte[] bArr) {
        String strA = g92.a(bArr);
        if (str.length() <= 0) {
            return g(str2, strA);
        }
        if (str2.equals("classes.dex")) {
            return str;
        }
        if (str2.contains("!") || str2.contains(":")) {
            return g(str2, strA);
        }
        if (str2.endsWith(".apk")) {
            return str2;
        }
        return str + g92.a(bArr) + str2;
    }

    public static int k(int i) {
        return y(i * 2) / 8;
    }

    public static int l(int i, int i2, int i3) {
        if (i == 1) {
            throw aw0.c("HOT methods are not stored in the bitmap");
        }
        if (i == 2) {
            return i2;
        }
        if (i == 4) {
            return i2 + i3;
        }
        throw aw0.c("Unexpected flag: " + i);
    }

    public static int[] m(InputStream inputStream, int i) {
        int[] iArr = new int[i];
        int iH = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iH += aw0.h(inputStream);
            iArr[i2] = iH;
        }
        return iArr;
    }

    public static int n(BitSet bitSet, int i, int i2) {
        int i3 = bitSet.get(l(2, i, i2)) ? 2 : 0;
        return bitSet.get(l(4, i, i2)) ? i3 | 4 : i3;
    }

    public static byte[] o(InputStream inputStream, byte[] bArr) {
        if (Arrays.equals(bArr, aw0.d(inputStream, bArr.length))) {
            return aw0.d(inputStream, g92.b.length);
        }
        throw aw0.c("Invalid magic");
    }

    public static void p(InputStream inputStream, fj0 fj0Var) {
        int iAvailable = inputStream.available() - fj0Var.f;
        int iH = 0;
        while (inputStream.available() > iAvailable) {
            iH += aw0.h(inputStream);
            fj0Var.i.put(Integer.valueOf(iH), 1);
            for (int iH2 = aw0.h(inputStream); iH2 > 0; iH2--) {
                A(inputStream);
            }
        }
        if (inputStream.available() != iAvailable) {
            throw aw0.c("Read too much data during profile line parse");
        }
    }

    public static fj0[] q(InputStream inputStream, byte[] bArr, byte[] bArr2, fj0[] fj0VarArr) {
        if (Arrays.equals(bArr, g92.f)) {
            if (Arrays.equals(g92.a, bArr2)) {
                throw aw0.c("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            }
            return r(inputStream, bArr, fj0VarArr);
        }
        if (Arrays.equals(bArr, g92.g)) {
            return t(inputStream, bArr2, fj0VarArr);
        }
        throw aw0.c("Unsupported meta version");
    }

    public static fj0[] r(InputStream inputStream, byte[] bArr, fj0[] fj0VarArr) throws IOException {
        if (!Arrays.equals(bArr, g92.f)) {
            throw aw0.c("Unsupported meta version");
        }
        int iJ = aw0.j(inputStream);
        byte[] bArrE = aw0.e(inputStream, (int) aw0.i(inputStream), (int) aw0.i(inputStream));
        if (inputStream.read() > 0) {
            throw aw0.c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrE);
        try {
            fj0[] fj0VarArrS = s(byteArrayInputStream, iJ, fj0VarArr);
            byteArrayInputStream.close();
            return fj0VarArrS;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static fj0[] s(InputStream inputStream, int i, fj0[] fj0VarArr) {
        if (inputStream.available() == 0) {
            return new fj0[0];
        }
        if (i != fj0VarArr.length) {
            throw aw0.c("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i];
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int iH = aw0.h(inputStream);
            iArr[i2] = aw0.h(inputStream);
            strArr[i2] = aw0.f(inputStream, iH);
        }
        for (int i3 = 0; i3 < i; i3++) {
            fj0 fj0Var = fj0VarArr[i3];
            if (!fj0Var.b.equals(strArr[i3])) {
                throw aw0.c("Order of dexfiles in metadata did not match baseline");
            }
            int i4 = iArr[i3];
            fj0Var.e = i4;
            fj0Var.h = m(inputStream, i4);
        }
        return fj0VarArr;
    }

    public static fj0[] t(InputStream inputStream, byte[] bArr, fj0[] fj0VarArr) throws IOException {
        int iH = aw0.h(inputStream);
        byte[] bArrE = aw0.e(inputStream, (int) aw0.i(inputStream), (int) aw0.i(inputStream));
        if (inputStream.read() > 0) {
            throw aw0.c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrE);
        try {
            fj0[] fj0VarArrU = u(byteArrayInputStream, bArr, iH, fj0VarArr);
            byteArrayInputStream.close();
            return fj0VarArrU;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static fj0[] u(InputStream inputStream, byte[] bArr, int i, fj0[] fj0VarArr) {
        if (inputStream.available() == 0) {
            return new fj0[0];
        }
        if (i != fj0VarArr.length) {
            throw aw0.c("Mismatched number of dex files found in metadata");
        }
        for (int i2 = 0; i2 < i; i2++) {
            aw0.h(inputStream);
            String strF = aw0.f(inputStream, aw0.h(inputStream));
            long jI = aw0.i(inputStream);
            int iH = aw0.h(inputStream);
            fj0 fj0VarI = i(fj0VarArr, strF);
            if (fj0VarI == null) {
                throw aw0.c("Missing profile key: " + strF);
            }
            fj0VarI.d = jI;
            int[] iArrM = m(inputStream, iH);
            if (Arrays.equals(bArr, g92.e)) {
                fj0VarI.e = iH;
                fj0VarI.h = iArrM;
            }
        }
        return fj0VarArr;
    }

    public static void v(InputStream inputStream, fj0 fj0Var) {
        BitSet bitSetValueOf = BitSet.valueOf(aw0.d(inputStream, aw0.a(fj0Var.g * 2)));
        int i = 0;
        while (true) {
            int i2 = fj0Var.g;
            if (i >= i2) {
                return;
            }
            int iN = n(bitSetValueOf, i, i2);
            if (iN != 0) {
                Integer num = (Integer) fj0Var.i.get(Integer.valueOf(i));
                if (num == null) {
                    num = 0;
                }
                fj0Var.i.put(Integer.valueOf(i), Integer.valueOf(iN | num.intValue()));
            }
            i++;
        }
    }

    public static fj0[] w(InputStream inputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, g92.b)) {
            throw aw0.c("Unsupported version");
        }
        int iJ = aw0.j(inputStream);
        byte[] bArrE = aw0.e(inputStream, (int) aw0.i(inputStream), (int) aw0.i(inputStream));
        if (inputStream.read() > 0) {
            throw aw0.c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrE);
        try {
            fj0[] fj0VarArrX = x(byteArrayInputStream, str, iJ);
            byteArrayInputStream.close();
            return fj0VarArrX;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static fj0[] x(InputStream inputStream, String str, int i) {
        if (inputStream.available() == 0) {
            return new fj0[0];
        }
        fj0[] fj0VarArr = new fj0[i];
        for (int i2 = 0; i2 < i; i2++) {
            int iH = aw0.h(inputStream);
            int iH2 = aw0.h(inputStream);
            long jI = aw0.i(inputStream);
            fj0VarArr[i2] = new fj0(str, aw0.f(inputStream, iH), aw0.i(inputStream), 0L, iH2, (int) jI, (int) aw0.i(inputStream), new int[iH2], new TreeMap());
        }
        for (int i3 = 0; i3 < i; i3++) {
            fj0 fj0Var = fj0VarArr[i3];
            p(inputStream, fj0Var);
            fj0Var.h = m(inputStream, fj0Var.e);
            v(inputStream, fj0Var);
        }
        return fj0VarArr;
    }

    public static int y(int i) {
        return (i + 7) & (-8);
    }

    public static void z(byte[] bArr, int i, int i2, fj0 fj0Var) {
        int iL = l(i, i2, fj0Var.g);
        int i3 = iL / 8;
        bArr[i3] = (byte) ((1 << (iL % 8)) | bArr[i3]);
    }
}
