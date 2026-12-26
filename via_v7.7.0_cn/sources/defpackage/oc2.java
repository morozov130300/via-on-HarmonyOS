package defpackage;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class oc2 extends d0 {
    public static final int[] k = {7, 5, 4, 3, 1};
    public static final int[] l = {4, 20, 52, 104, 204};
    public static final int[] m = {0, 348, 1388, 2948, 3988};
    public static final int[][] n = {new int[]{1, 8, 4, 1}, new int[]{3, 6, 4, 1}, new int[]{3, 4, 6, 1}, new int[]{3, 2, 8, 1}, new int[]{2, 6, 5, 1}, new int[]{2, 2, 9, 1}};
    public static final int[][] o = {new int[]{1, 3, 9, 27, 81, 32, 96, 77}, new int[]{20, 60, 180, 118, 143, 7, 21, 63}, new int[]{189, 145, 13, 39, 117, 140, 209, 205}, new int[]{193, 157, 49, 147, 19, 57, 171, 91}, new int[]{62, 186, 136, 197, 169, 85, 44, 132}, new int[]{185, 133, 188, 142, 4, 12, 36, 108}, new int[]{113, 128, 173, 97, 80, 29, 87, 50}, new int[]{150, 28, 84, 41, 123, 158, 52, 156}, new int[]{46, 138, 203, 187, 139, 206, 196, 166}, new int[]{76, 17, 51, 153, 37, 111, 122, 155}, new int[]{43, 129, 176, 106, 107, 110, 119, 146}, new int[]{16, 48, 144, 10, 30, 90, 59, 177}, new int[]{109, 116, 137, 200, 178, 112, 125, 164}, new int[]{70, 210, 208, 202, 184, 130, 179, 115}, new int[]{134, 191, 151, 31, 93, 68, 204, 190}, new int[]{148, 22, 66, 198, 172, 94, 71, 2}, new int[]{6, 18, 54, 162, 64, 192, 154, 40}, new int[]{120, 149, 25, 75, 14, 42, 126, 167}, new int[]{79, 26, 78, 23, 69, 207, 199, 175}, new int[]{103, 98, 83, 38, 114, 131, 182, 124}, new int[]{161, 61, 183, 127, 170, 88, 53, 159}, new int[]{55, 165, 73, 8, 24, 72, 5, 15}, new int[]{45, 135, 194, 160, 58, 174, 100, 89}};
    public static final int[][] p = {new int[]{0, 0}, new int[]{0, 1, 1}, new int[]{0, 2, 1, 3}, new int[]{0, 4, 1, 3, 2}, new int[]{0, 4, 1, 3, 3, 5}, new int[]{0, 4, 1, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 2, 3, 3}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 4}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 3, 3, 4, 4, 5, 5}};
    public final List g = new ArrayList(11);
    public final List h = new ArrayList();
    public final int[] i = new int[2];
    public boolean j;

    public static boolean A(y21 y21Var, boolean z, boolean z2) {
        return (y21Var.c() == 0 && z && z2) ? false : true;
    }

    public static boolean B(Iterable iterable, Iterable iterable2) {
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            zx0 zx0Var = (zx0) it.next();
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                yx0 yx0Var = (yx0) it2.next();
                Iterator it3 = zx0Var.a().iterator();
                while (true) {
                    if (it3.hasNext()) {
                        if (yx0Var.equals((yx0) it3.next())) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static boolean C(List list) {
        for (int[] iArr : p) {
            if (list.size() <= iArr.length) {
                for (int i = 0; i < list.size(); i++) {
                    if (((yx0) list.get(i)).a().c() == iArr[i]) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static void E(Collection collection, Collection collection2) {
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            zx0 zx0Var = (zx0) it.next();
            if (zx0Var.a().size() != collection.size()) {
                Iterator it2 = zx0Var.a().iterator();
                do {
                    if (!it2.hasNext()) {
                        it.remove();
                        break;
                    }
                } while (collection.contains((yx0) it2.next()));
            }
        }
    }

    public static void G(int[] iArr) {
        int length = iArr.length;
        for (int i = 0; i < length / 2; i++) {
            int i2 = iArr[i];
            int i3 = (length - i) - 1;
            iArr[i] = iArr[i3];
            iArr[i3] = i2;
        }
    }

    public static sh2 v(List list) {
        String strD = r.a(uc.a(list)).d();
        th2[] th2VarArrA = ((yx0) list.get(0)).a().a();
        th2[] th2VarArrA2 = ((yx0) list.get(list.size() - 1)).a().a();
        sh2 sh2Var = new sh2(strD, null, new th2[]{th2VarArrA[0], th2VarArrA[1], th2VarArrA2[0], th2VarArrA2[1]}, BarcodeFormat.RSS_EXPANDED);
        sh2Var.h(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]e0");
        return sh2Var;
    }

    public static int z(tc tcVar, int i) {
        return tcVar.k(i) ? tcVar.l(tcVar.m(i)) : tcVar.m(tcVar.l(i));
    }

    public final y21 D(tc tcVar, int i, boolean z) {
        int i2;
        int iM;
        int i3;
        int[] iArr = this.i;
        if (z) {
            int i4 = iArr[0] - 1;
            while (i4 >= 0 && !tcVar.k(i4)) {
                i4--;
            }
            i2 = i4 + 1;
            int[] iArr2 = this.i;
            i3 = iArr2[0] - i2;
            iM = iArr2[1];
        } else {
            i2 = iArr[0];
            iM = tcVar.m(iArr[1] + 1);
            i3 = iM - this.i[1];
        }
        int i5 = iM;
        int i6 = i2;
        int[] iArrJ = j();
        System.arraycopy(iArrJ, 0, iArrJ, 1, iArrJ.length - 1);
        iArrJ[0] = i3;
        try {
            return new y21(d0.q(iArrJ, n), new int[]{i6, i5}, i6, i5, i);
        } catch (NotFoundException unused) {
            return null;
        }
    }

    public yx0 F(tc tcVar, List list, int i) throws NotFoundException {
        y21 y21VarD;
        sb0 sb0VarW;
        boolean z = list.size() % 2 == 0;
        if (this.j) {
            z = !z;
        }
        int iZ = -1;
        boolean z2 = true;
        do {
            y(tcVar, list, iZ);
            y21VarD = D(tcVar, i, z);
            if (y21VarD == null) {
                iZ = z(tcVar, this.i[0]);
            } else {
                z2 = false;
            }
        } while (z2);
        sb0 sb0VarW2 = w(tcVar, y21VarD, z, true);
        if (!list.isEmpty() && ((yx0) list.get(list.size() - 1)).d()) {
            throw NotFoundException.getNotFoundInstance();
        }
        try {
            sb0VarW = w(tcVar, y21VarD, z, false);
        } catch (NotFoundException unused) {
            sb0VarW = null;
        }
        return new yx0(sb0VarW2, sb0VarW, y21VarD);
    }

    public final void H(int i) {
        boolean zC = false;
        int i2 = 0;
        boolean zC2 = false;
        while (i2 < this.h.size()) {
            zx0 zx0Var = (zx0) this.h.get(i2);
            int iB = zx0Var.b();
            List list = this.g;
            if (iB > i) {
                zC = zx0Var.c(list);
                break;
            } else {
                zC2 = zx0Var.c(list);
                i2++;
            }
        }
        if (zC || zC2 || B(this.g, this.h)) {
            return;
        }
        this.h.add(i2, new zx0(this.g, i));
        E(this.g, this.h);
    }

    @Override // defpackage.vz1
    public sh2 c(int i, tc tcVar, Map map) {
        this.g.clear();
        this.j = false;
        try {
            return v(x(i, tcVar));
        } catch (NotFoundException unused) {
            this.g.clear();
            this.j = true;
            return v(x(i, tcVar));
        }
    }

    public final void r(int i) throws NotFoundException {
        boolean z;
        boolean z2;
        boolean z3;
        int iD = mr1.d(m());
        int iD2 = mr1.d(k());
        boolean z4 = true;
        if (iD > 13) {
            z4 = false;
            z = true;
        } else {
            z4 = iD < 4;
            z = false;
        }
        if (iD2 > 13) {
            z2 = false;
            z3 = true;
        } else {
            z2 = iD2 < 4;
            z3 = false;
        }
        int i2 = (iD + iD2) - i;
        boolean z5 = (iD & 1) == 1;
        boolean z6 = (iD2 & 1) == 0;
        if (i2 != -1) {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw NotFoundException.getNotFoundInstance();
                }
                if (z5) {
                    if (z6) {
                        throw NotFoundException.getNotFoundInstance();
                    }
                    z = true;
                } else {
                    if (!z6) {
                        throw NotFoundException.getNotFoundInstance();
                    }
                    z4 = z4;
                    z3 = true;
                }
            } else if (z5) {
                if (!z6) {
                    throw NotFoundException.getNotFoundInstance();
                }
                if (iD < iD2) {
                    z3 = true;
                } else {
                    z2 = true;
                    z = true;
                }
            } else {
                if (z6) {
                    throw NotFoundException.getNotFoundInstance();
                }
                z4 = z4;
            }
        } else if (z5) {
            if (z6) {
                throw NotFoundException.getNotFoundInstance();
            }
        } else {
            if (!z6) {
                throw NotFoundException.getNotFoundInstance();
            }
            z4 = z4;
            z2 = true;
        }
        if (z4) {
            if (z) {
                throw NotFoundException.getNotFoundInstance();
            }
            d0.o(m(), n());
        }
        if (z) {
            d0.h(m(), n());
        }
        if (z2) {
            if (z3) {
                throw NotFoundException.getNotFoundInstance();
            }
            d0.o(k(), n());
        }
        if (z3) {
            d0.h(k(), l());
        }
    }

    @Override // defpackage.vz1, defpackage.de2
    public void reset() {
        this.g.clear();
        this.h.clear();
    }

    public final boolean s() {
        yx0 yx0Var = (yx0) this.g.get(0);
        sb0 sb0VarB = yx0Var.b();
        sb0 sb0VarC = yx0Var.c();
        if (sb0VarC == null) {
            return false;
        }
        int iA = sb0VarC.a();
        int i = 2;
        for (int i2 = 1; i2 < this.g.size(); i2++) {
            yx0 yx0Var2 = (yx0) this.g.get(i2);
            iA += yx0Var2.b().a();
            int i3 = i + 1;
            sb0 sb0VarC2 = yx0Var2.c();
            if (sb0VarC2 != null) {
                iA += sb0VarC2.a();
                i += 2;
            } else {
                i = i3;
            }
        }
        return ((i + (-4)) * 211) + (iA % 211) == sb0VarB.b();
    }

    public final List t(List list, int i) throws NotFoundException {
        while (i < this.h.size()) {
            zx0 zx0Var = (zx0) this.h.get(i);
            this.g.clear();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.g.addAll(((zx0) it.next()).a());
            }
            this.g.addAll(zx0Var.a());
            if (C(this.g)) {
                if (s()) {
                    return this.g;
                }
                ArrayList arrayList = new ArrayList(list);
                arrayList.add(zx0Var);
                try {
                    return t(arrayList, i + 1);
                } catch (NotFoundException unused) {
                    continue;
                }
            }
            i++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final List u(boolean z) {
        List listT = null;
        if (this.h.size() > 25) {
            this.h.clear();
            return null;
        }
        this.g.clear();
        if (z) {
            Collections.reverse(this.h);
        }
        try {
            listT = t(new ArrayList(), 0);
        } catch (NotFoundException unused) {
        }
        if (z) {
            Collections.reverse(this.h);
        }
        return listT;
    }

    public sb0 w(tc tcVar, y21 y21Var, boolean z, boolean z2) throws NotFoundException {
        int[] iArrI = i();
        Arrays.fill(iArrI, 0);
        if (z2) {
            vz1.g(tcVar, y21Var.b()[0], iArrI);
        } else {
            vz1.f(tcVar, y21Var.b()[1], iArrI);
            int i = 0;
            for (int length = iArrI.length - 1; i < length; length--) {
                int i2 = iArrI[i];
                iArrI[i] = iArrI[length];
                iArrI[length] = i2;
                i++;
            }
        }
        float fD = mr1.d(iArrI) / 17.0f;
        float f = (y21Var.b()[1] - y21Var.b()[0]) / 15.0f;
        if (Math.abs(fD - f) / f > 0.3f) {
            throw NotFoundException.getNotFoundInstance();
        }
        int[] iArrM = m();
        int[] iArrK = k();
        float[] fArrN = n();
        float[] fArrL = l();
        for (int i3 = 0; i3 < iArrI.length; i3++) {
            float f2 = (iArrI[i3] * 1.0f) / fD;
            int i4 = (int) (0.5f + f2);
            if (i4 < 1) {
                if (f2 < 0.3f) {
                    throw NotFoundException.getNotFoundInstance();
                }
                i4 = 1;
            } else if (i4 > 8) {
                if (f2 > 8.7f) {
                    throw NotFoundException.getNotFoundInstance();
                }
                i4 = 8;
            }
            int i5 = i3 / 2;
            if ((i3 & 1) == 0) {
                iArrM[i5] = i4;
                fArrN[i5] = f2 - i4;
            } else {
                iArrK[i5] = i4;
                fArrL[i5] = f2 - i4;
            }
        }
        r(17);
        int iC = (((y21Var.c() * 4) + (z ? 0 : 2)) + (!z2 ? 1 : 0)) - 1;
        int i6 = 0;
        int i7 = 0;
        for (int length2 = iArrM.length - 1; length2 >= 0; length2--) {
            if (A(y21Var, z, z2)) {
                i6 += iArrM[length2] * o[iC][length2 * 2];
            }
            i7 += iArrM[length2];
        }
        int i8 = 0;
        for (int length3 = iArrK.length - 1; length3 >= 0; length3--) {
            if (A(y21Var, z, z2)) {
                i8 += iArrK[length3] * o[iC][(length3 * 2) + 1];
            }
        }
        int i9 = i6 + i8;
        if ((i7 & 1) != 0 || i7 > 13 || i7 < 4) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i10 = (13 - i7) / 2;
        int i11 = k[i10];
        return new sb0((pc2.b(iArrM, i11, true) * l[i10]) + pc2.b(iArrK, 9 - i11, false) + m[i10], i9);
    }

    public List x(int i, tc tcVar) throws NotFoundException {
        boolean z = false;
        while (!z) {
            try {
                List list = this.g;
                list.add(F(tcVar, list, i));
            } catch (NotFoundException e) {
                if (this.g.isEmpty()) {
                    throw e;
                }
                z = true;
            }
        }
        if (s()) {
            return this.g;
        }
        boolean zIsEmpty = this.h.isEmpty();
        H(i);
        if (!zIsEmpty) {
            List listU = u(false);
            if (listU != null) {
                return listU;
            }
            List listU2 = u(true);
            if (listU2 != null) {
                return listU2;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final void y(tc tcVar, List list, int i) throws NotFoundException {
        int[] iArrJ = j();
        iArrJ[0] = 0;
        iArrJ[1] = 0;
        iArrJ[2] = 0;
        iArrJ[3] = 0;
        int iN = tcVar.n();
        if (i < 0) {
            i = list.isEmpty() ? 0 : ((yx0) list.get(list.size() - 1)).a().b()[1];
        }
        boolean z = list.size() % 2 != 0;
        if (this.j) {
            z = !z;
        }
        boolean z2 = false;
        while (i < iN) {
            boolean zK = tcVar.k(i);
            boolean z3 = !zK;
            if (zK) {
                z2 = z3;
                break;
            } else {
                i++;
                z2 = z3;
            }
        }
        boolean z4 = z2;
        int i2 = 0;
        int i3 = i;
        while (i < iN) {
            if (tcVar.k(i) != z4) {
                iArrJ[i2] = iArrJ[i2] + 1;
            } else {
                if (i2 == 3) {
                    if (z) {
                        G(iArrJ);
                    }
                    if (d0.p(iArrJ)) {
                        int[] iArr = this.i;
                        iArr[0] = i3;
                        iArr[1] = i;
                        return;
                    }
                    if (z) {
                        G(iArrJ);
                    }
                    i3 += iArrJ[0] + iArrJ[1];
                    iArrJ[0] = iArrJ[2];
                    iArrJ[1] = iArrJ[3];
                    iArrJ[2] = 0;
                    iArrJ[3] = 0;
                    i2--;
                } else {
                    i2++;
                }
                iArrJ[i2] = 1;
                z4 = !z4;
            }
            i++;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
