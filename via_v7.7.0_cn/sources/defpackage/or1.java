package defpackage;

import com.google.zxing.WriterException;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class or1 {
    public static final int[][] a = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};
    public static final int[][] b = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};
    public static final int[][] c = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, 126, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, 134, -1}, new int[]{6, 34, 60, 86, 112, 138, -1}, new int[]{6, 30, 58, 86, 114, 142, -1}, new int[]{6, 34, 62, 90, 118, 146, -1}, new int[]{6, 30, 54, 78, 102, 126, 150}, new int[]{6, 24, 50, 76, 102, 128, 154}, new int[]{6, 28, 54, 80, 106, 132, 158}, new int[]{6, 32, 58, 84, 110, 136, 162}, new int[]{6, 26, 54, 82, 110, 138, 166}, new int[]{6, 30, 58, 86, 114, 142, 170}};
    public static final int[][] d = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    public static void a(tc tcVar, ErrorCorrectionLevel errorCorrectionLevel, xl3 xl3Var, int i, qv qvVar) throws WriterException {
        c(qvVar);
        d(xl3Var, qvVar);
        l(errorCorrectionLevel, i, qvVar);
        s(xl3Var, qvVar);
        f(tcVar, i, qvVar);
    }

    public static int b(int i, int i2) {
        if (i2 == 0) {
            py1.a("0 polynomial");
            return 0;
        }
        int iN = n(i2);
        int iN2 = i << (iN - 1);
        while (n(iN2) >= iN) {
            iN2 ^= i2 << (n(iN2) - iN);
        }
        return iN2;
    }

    public static void c(qv qvVar) {
        qvVar.a((byte) -1);
    }

    public static void d(xl3 xl3Var, qv qvVar) throws WriterException {
        j(qvVar);
        e(qvVar);
        r(xl3Var, qvVar);
        k(qvVar);
    }

    public static void e(qv qvVar) throws WriterException {
        if (qvVar.b(8, qvVar.d() - 8) == 0) {
            throw new WriterException();
        }
        qvVar.f(8, qvVar.d() - 8, 1);
    }

    public static void f(tc tcVar, int i, qv qvVar) throws WriterException {
        boolean zK;
        int iE = qvVar.e() - 1;
        int iD = qvVar.d() - 1;
        int i2 = 0;
        int i3 = -1;
        while (iE > 0) {
            if (iE == 6) {
                iE--;
            }
            while (iD >= 0 && iD < qvVar.d()) {
                for (int i4 = 0; i4 < 2; i4++) {
                    int i5 = iE - i4;
                    if (o(qvVar.b(i5, iD))) {
                        if (i2 < tcVar.n()) {
                            zK = tcVar.k(i2);
                            i2++;
                        } else {
                            zK = false;
                        }
                        if (i != -1 && dr1.f(i, i5, iD)) {
                            zK = !zK;
                        }
                        qvVar.g(i5, iD, zK);
                    }
                }
                iD += i3;
            }
            i3 = -i3;
            iD += i3;
            iE -= 2;
        }
        if (i2 == tcVar.n()) {
            return;
        }
        throw new WriterException("Not all bits consumed: " + i2 + '/' + tcVar.n());
    }

    public static void g(int i, int i2, qv qvVar) throws WriterException {
        for (int i3 = 0; i3 < 8; i3++) {
            int i4 = i + i3;
            if (!o(qvVar.b(i4, i2))) {
                throw new WriterException();
            }
            qvVar.f(i4, i2, 0);
        }
    }

    public static void h(int i, int i2, qv qvVar) {
        for (int i3 = 0; i3 < 5; i3++) {
            int[] iArr = b[i3];
            for (int i4 = 0; i4 < 5; i4++) {
                qvVar.f(i + i4, i2 + i3, iArr[i4]);
            }
        }
    }

    public static void i(int i, int i2, qv qvVar) {
        for (int i3 = 0; i3 < 7; i3++) {
            int[] iArr = a[i3];
            for (int i4 = 0; i4 < 7; i4++) {
                qvVar.f(i + i4, i2 + i3, iArr[i4]);
            }
        }
    }

    public static void j(qv qvVar) throws WriterException {
        int length = a[0].length;
        i(0, 0, qvVar);
        i(qvVar.e() - length, 0, qvVar);
        i(0, qvVar.e() - length, qvVar);
        g(0, 7, qvVar);
        g(qvVar.e() - 8, 7, qvVar);
        g(0, qvVar.e() - 8, qvVar);
        m(7, 0, qvVar);
        m(qvVar.d() - 8, 0, qvVar);
        m(7, qvVar.d() - 7, qvVar);
    }

    public static void k(qv qvVar) {
        int i = 8;
        while (i < qvVar.e() - 8) {
            int i2 = i + 1;
            int i3 = i2 % 2;
            if (o(qvVar.b(i, 6))) {
                qvVar.f(i, 6, i3);
            }
            if (o(qvVar.b(6, i))) {
                qvVar.f(6, i, i3);
            }
            i = i2;
        }
    }

    public static void l(ErrorCorrectionLevel errorCorrectionLevel, int i, qv qvVar) throws WriterException {
        int iD;
        tc tcVar = new tc();
        p(errorCorrectionLevel, i, tcVar);
        for (int i2 = 0; i2 < tcVar.n(); i2++) {
            boolean zK = tcVar.k((tcVar.n() - 1) - i2);
            int[] iArr = d[i2];
            qvVar.g(iArr[0], iArr[1], zK);
            int iE = 8;
            if (i2 < 8) {
                iE = (qvVar.e() - i2) - 1;
                iD = 8;
            } else {
                iD = (qvVar.d() - 7) + (i2 - 8);
            }
            qvVar.g(iE, iD, zK);
        }
    }

    public static void m(int i, int i2, qv qvVar) throws WriterException {
        for (int i3 = 0; i3 < 7; i3++) {
            int i4 = i2 + i3;
            if (!o(qvVar.b(i, i4))) {
                throw new WriterException();
            }
            qvVar.f(i, i4, 0);
        }
    }

    public static int n(int i) {
        return 32 - Integer.numberOfLeadingZeros(i);
    }

    public static boolean o(int i) {
        return i == -1;
    }

    public static void p(ErrorCorrectionLevel errorCorrectionLevel, int i, tc tcVar) throws WriterException {
        if (!ja2.b(i)) {
            throw new WriterException("Invalid mask pattern");
        }
        int bits = (errorCorrectionLevel.getBits() << 3) | i;
        tcVar.g(bits, 5);
        tcVar.g(b(bits, 1335), 10);
        tc tcVar2 = new tc();
        tcVar2.g(21522, 15);
        tcVar.u(tcVar2);
        if (tcVar.n() == 15) {
            return;
        }
        throw new WriterException("should not happen but we got: " + tcVar.n());
    }

    public static void q(xl3 xl3Var, tc tcVar) throws WriterException {
        tcVar.g(xl3Var.j(), 6);
        tcVar.g(b(xl3Var.j(), 7973), 12);
        if (tcVar.n() == 18) {
            return;
        }
        throw new WriterException("should not happen but we got: " + tcVar.n());
    }

    public static void r(xl3 xl3Var, qv qvVar) {
        if (xl3Var.j() < 2) {
            return;
        }
        int[] iArr = c[xl3Var.j() - 1];
        for (int i : iArr) {
            if (i >= 0) {
                for (int i2 : iArr) {
                    if (i2 >= 0 && o(qvVar.b(i2, i))) {
                        h(i2 - 2, i - 2, qvVar);
                    }
                }
            }
        }
    }

    public static void s(xl3 xl3Var, qv qvVar) throws WriterException {
        if (xl3Var.j() < 7) {
            return;
        }
        tc tcVar = new tc();
        q(xl3Var, tcVar);
        int i = 17;
        for (int i2 = 0; i2 < 6; i2++) {
            for (int i3 = 0; i3 < 3; i3++) {
                boolean zK = tcVar.k(i);
                i--;
                qvVar.g(i2, (qvVar.d() - 11) + i3, zK);
                qvVar.g((qvVar.d() - 11) + i3, i2, zK);
            }
        }
    }
}
