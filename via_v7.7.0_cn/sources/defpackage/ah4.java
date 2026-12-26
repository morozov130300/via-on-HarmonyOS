package defpackage;

import com.google.android.gms.internal.measurement.f0;
import com.google.android.gms.internal.measurement.g0;
import com.google.android.gms.internal.measurement.k0;
import com.google.android.gms.internal.measurement.zzka;
import com.google.android.gms.internal.measurement.zzkg;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ah4 {
    public static final Class a;
    public static final ih4 b;
    public static final ih4 c;

    static {
        Class<?> cls;
        Class<?> cls2;
        ih4 ih4Var = null;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            cls2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused2) {
            cls2 = null;
        }
        if (cls2 != null) {
            try {
                ih4Var = (ih4) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        b = ih4Var;
        c = new k0();
    }

    public static int A(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (f0.y(i << 3) + 4);
    }

    public static int B(List list) {
        return list.size() * 4;
    }

    public static int C(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (f0.y(i << 3) + 8);
    }

    public static int D(List list) {
        return list.size() * 8;
    }

    public static int E(int i, List list, yg4 yg4Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iU = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iU += f0.u(i, (qg4) list.get(i2), yg4Var);
        }
        return iU;
    }

    public static int F(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return G(list) + (size * f0.y(i << 3));
    }

    public static int G(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof af4)) {
            int iV = 0;
            while (i < size) {
                iV += f0.v(((Integer) list.get(i)).intValue());
                i++;
            }
            return iV;
        }
        af4 af4Var = (af4) list;
        int iV2 = 0;
        while (i < size) {
            iV2 += f0.v(af4Var.f(i));
            i++;
        }
        return iV2;
    }

    public static int H(int i, List list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        return I(list) + (list.size() * f0.y(i << 3));
    }

    public static int I(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof bg4)) {
            int iZ = 0;
            while (i < size) {
                iZ += f0.z(((Long) list.get(i)).longValue());
                i++;
            }
            return iZ;
        }
        bg4 bg4Var = (bg4) list;
        int iZ2 = 0;
        while (i < size) {
            iZ2 += f0.z(bg4Var.i(i));
            i++;
        }
        return iZ2;
    }

    public static int J(int i, Object obj, yg4 yg4Var) {
        return f0.y(i << 3) + f0.w((qg4) obj, yg4Var);
    }

    public static int K(int i, List list, yg4 yg4Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iY = f0.y(i << 3) * size;
        for (int i2 = 0; i2 < size; i2++) {
            iY += f0.w((qg4) list.get(i2), yg4Var);
        }
        return iY;
    }

    public static int L(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return M(list) + (size * f0.y(i << 3));
    }

    public static int M(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof af4)) {
            int iY = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iY += f0.y((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i++;
            }
            return iY;
        }
        af4 af4Var = (af4) list;
        int iY2 = 0;
        while (i < size) {
            int iF = af4Var.f(i);
            iY2 += f0.y((iF >> 31) ^ (iF + iF));
            i++;
        }
        return iY2;
    }

    public static int N(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return O(list) + (size * f0.y(i << 3));
    }

    public static int O(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof bg4)) {
            int iZ = 0;
            while (i < size) {
                long jLongValue = ((Long) list.get(i)).longValue();
                iZ += f0.z((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i++;
            }
            return iZ;
        }
        bg4 bg4Var = (bg4) list;
        int iZ2 = 0;
        while (i < size) {
            long jI = bg4Var.i(i);
            iZ2 += f0.z((jI >> 63) ^ (jI + jI));
            i++;
        }
        return iZ2;
    }

    public static int P(int i, List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        boolean z = list instanceof uf4;
        int iY = f0.y(i << 3) * size;
        if (!z) {
            while (i2 < size) {
                Object obj = list.get(i2);
                if (obj instanceof zzka) {
                    int iZzd = ((zzka) obj).zzd();
                    iY += f0.y(iZzd) + iZzd;
                } else {
                    iY += f0.x((String) obj);
                }
                i2++;
            }
            return iY;
        }
        uf4 uf4Var = (uf4) list;
        while (i2 < size) {
            Object objM = uf4Var.m(i2);
            if (objM instanceof zzka) {
                int iZzd2 = ((zzka) objM).zzd();
                iY += f0.y(iZzd2) + iZzd2;
            } else {
                iY += f0.x((String) objM);
            }
            i2++;
        }
        return iY;
    }

    public static int Q(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return R(list) + (size * f0.y(i << 3));
    }

    public static int R(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof af4)) {
            int iY = 0;
            while (i < size) {
                iY += f0.y(((Integer) list.get(i)).intValue());
                i++;
            }
            return iY;
        }
        af4 af4Var = (af4) list;
        int iY2 = 0;
        while (i < size) {
            iY2 += f0.y(af4Var.f(i));
            i++;
        }
        return iY2;
    }

    public static int S(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return T(list) + (size * f0.y(i << 3));
    }

    public static int T(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof bg4)) {
            int iZ = 0;
            while (i < size) {
                iZ += f0.z(((Long) list.get(i)).longValue());
                i++;
            }
            return iZ;
        }
        bg4 bg4Var = (bg4) list;
        int iZ2 = 0;
        while (i < size) {
            iZ2 += f0.z(bg4Var.i(i));
            i++;
        }
        return iZ2;
    }

    public static ih4 U() {
        return b;
    }

    public static ih4 V() {
        return c;
    }

    public static Object a(Object obj, int i, int i2, Object obj2, ih4 ih4Var) {
        if (obj2 == null) {
            obj2 = ih4Var.c(obj);
        }
        ih4Var.f(obj2, i, i2);
        return obj2;
    }

    public static void b(ih4 ih4Var, Object obj, Object obj2) {
        ih4Var.h(obj, ih4Var.e(ih4Var.d(obj), ih4Var.d(obj2)));
    }

    public static void c(Class cls) {
        Class cls2;
        if (g0.class.isAssignableFrom(cls) || (cls2 = a) == null || cls2.isAssignableFrom(cls)) {
            return;
        }
        py1.a("Message classes must extend GeneratedMessage or GeneratedMessageLite");
    }

    public static void d(int i, List list, ai4 ai4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ai4Var.j(i, list, z);
    }

    public static void e(int i, List list, ai4 ai4Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ai4Var.c(i, list);
    }

    public static void f(int i, List list, ai4 ai4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ai4Var.B(i, list, z);
    }

    public static void g(int i, List list, ai4 ai4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ai4Var.p(i, list, z);
    }

    public static void h(int i, List list, ai4 ai4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ai4Var.m(i, list, z);
    }

    public static void i(int i, List list, ai4 ai4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ai4Var.t(i, list, z);
    }

    public static void j(int i, List list, ai4 ai4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ai4Var.F(i, list, z);
    }

    public static void k(int i, List list, ai4 ai4Var, yg4 yg4Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((pd4) ai4Var).C(i, list.get(i2), yg4Var);
        }
    }

    public static void l(int i, List list, ai4 ai4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ai4Var.n(i, list, z);
    }

    public static void m(int i, List list, ai4 ai4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ai4Var.x(i, list, z);
    }

    public static void n(int i, List list, ai4 ai4Var, yg4 yg4Var) throws zzkg {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((pd4) ai4Var).d(i, list.get(i2), yg4Var);
        }
    }

    public static void o(int i, List list, ai4 ai4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ai4Var.A(i, list, z);
    }

    public static void p(int i, List list, ai4 ai4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ai4Var.b(i, list, z);
    }

    public static void q(int i, List list, ai4 ai4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ai4Var.w(i, list, z);
    }

    public static void r(int i, List list, ai4 ai4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ai4Var.H(i, list, z);
    }

    public static void s(int i, List list, ai4 ai4Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ai4Var.r(i, list);
    }

    public static void t(int i, List list, ai4 ai4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ai4Var.l(i, list, z);
    }

    public static void u(int i, List list, ai4 ai4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ai4Var.y(i, list, z);
    }

    public static boolean v(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int w(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (f0.y(i << 3) + 1);
    }

    public static int x(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iY = size * f0.y(i << 3);
        for (int i2 = 0; i2 < list.size(); i2++) {
            int iZzd = ((zzka) list.get(i2)).zzd();
            iY += f0.y(iZzd) + iZzd;
        }
        return iY;
    }

    public static int y(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z(list) + (size * f0.y(i << 3));
    }

    public static int z(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof af4)) {
            int iV = 0;
            while (i < size) {
                iV += f0.v(((Integer) list.get(i)).intValue());
                i++;
            }
            return iV;
        }
        af4 af4Var = (af4) list;
        int iV2 = 0;
        while (i < size) {
            iV2 += f0.v(af4Var.f(i));
            i++;
        }
        return iV2;
    }
}
