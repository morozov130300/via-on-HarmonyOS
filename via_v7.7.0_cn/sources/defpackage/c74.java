package defpackage;

import com.google.android.gms.internal.measurement.zzbl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class c74 {
    public static double a(double d) {
        if (Double.isNaN(d)) {
            return 0.0d;
        }
        if (Double.isInfinite(d) || d == 0.0d || d == 0.0d) {
            return d;
        }
        return ((double) (d > 0.0d ? 1 : -1)) * Math.floor(Math.abs(d));
    }

    public static int b(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d) || d == 0.0d) {
            return 0;
        }
        return (int) ((((double) (d > 0.0d ? 1 : -1)) * Math.floor(Math.abs(d))) % 4.294967296E9d);
    }

    public static int c(f54 f54Var) {
        int iB = b(f54Var.d("runtime.counter").e().doubleValue() + 1.0d);
        if (iB <= 1000000) {
            f54Var.g("runtime.counter", new dt3(Double.valueOf(iB)));
            return iB;
        }
        xu.a("Instructions allowed exceeded");
        return 0;
    }

    public static long d(double d) {
        return ((long) b(d)) & 4294967295L;
    }

    public static zzbl e(String str) {
        zzbl zzblVarZza = (str == null || str.isEmpty()) ? null : zzbl.zza(Integer.parseInt(str));
        if (zzblVarZza != null) {
            return zzblVarZza;
        }
        bv.a("Unsupported commandId %s", new Object[]{str});
        return null;
    }

    public static Object f(xt3 xt3Var) {
        if (xt3.f.equals(xt3Var)) {
            return null;
        }
        if (xt3.d.equals(xt3Var)) {
            return "";
        }
        if (xt3Var instanceof rt3) {
            return g((rt3) xt3Var);
        }
        if (!(xt3Var instanceof rs3)) {
            return !xt3Var.e().isNaN() ? xt3Var.e() : xt3Var.f();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((rs3) xt3Var).iterator();
        while (it.hasNext()) {
            Object objF = f((xt3) it.next());
            if (objF != null) {
                arrayList.add(objF);
            }
        }
        return arrayList;
    }

    public static Map g(rt3 rt3Var) {
        HashMap map = new HashMap();
        for (String str : rt3Var.a()) {
            Object objF = f(rt3Var.o(str));
            if (objF != null) {
                map.put(str, objF);
            }
        }
        return map;
    }

    public static void h(String str, int i, List list) {
        if (list.size() == i) {
            return;
        }
        bv.a("%s operation requires %s parameters found %s", new Object[]{str, Integer.valueOf(i), Integer.valueOf(list.size())});
    }

    public static void i(String str, int i, List list) {
        if (list.size() >= i) {
            return;
        }
        bv.a("%s operation requires at least %s parameters found %s", new Object[]{str, Integer.valueOf(i), Integer.valueOf(list.size())});
    }

    public static void j(String str, int i, List list) {
        if (list.size() <= i) {
            return;
        }
        bv.a("%s operation requires at most %s parameters found %s", new Object[]{str, Integer.valueOf(i), Integer.valueOf(list.size())});
    }

    public static boolean k(xt3 xt3Var) {
        if (xt3Var == null) {
            return false;
        }
        Double dE = xt3Var.e();
        return !dE.isNaN() && dE.doubleValue() >= 0.0d && dE.equals(Double.valueOf(Math.floor(dE.doubleValue())));
    }

    public static boolean l(xt3 xt3Var, xt3 xt3Var2) {
        if (!xt3Var.getClass().equals(xt3Var2.getClass())) {
            return false;
        }
        if ((xt3Var instanceof fu3) || (xt3Var instanceof tt3)) {
            return true;
        }
        if (xt3Var instanceof dt3) {
            if (Double.isNaN(xt3Var.e().doubleValue()) || Double.isNaN(xt3Var2.e().doubleValue())) {
                return false;
            }
            return xt3Var.e().equals(xt3Var2.e());
        }
        if (xt3Var instanceof eu3) {
            return xt3Var.f().equals(xt3Var2.f());
        }
        if (xt3Var instanceof vs3) {
            return xt3Var.g().equals(xt3Var2.g());
        }
        return xt3Var == xt3Var2;
    }
}
