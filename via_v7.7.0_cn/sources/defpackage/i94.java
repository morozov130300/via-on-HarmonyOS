package defpackage;

import com.google.android.gms.internal.measurement.b0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class i94 {
    public static xt3 a(b0 b0Var) {
        if (b0Var == null) {
            return xt3.d;
        }
        int iM = b0Var.M() - 1;
        if (iM == 1) {
            return b0Var.L() ? new eu3(b0Var.G()) : xt3.l;
        }
        if (iM == 2) {
            return b0Var.K() ? new dt3(Double.valueOf(b0Var.D())) : new dt3(null);
        }
        if (iM == 3) {
            return b0Var.J() ? new vs3(Boolean.valueOf(b0Var.I())) : new vs3(null);
        }
        if (iM != 4) {
            py1.a("Unknown type found. Cannot convert entity");
            return null;
        }
        List listH = b0Var.H();
        ArrayList arrayList = new ArrayList();
        Iterator it = listH.iterator();
        while (it.hasNext()) {
            arrayList.add(a((b0) it.next()));
        }
        return new zt3(b0Var.F(), arrayList);
    }

    public static xt3 b(Object obj) {
        if (obj == null) {
            return xt3.f;
        }
        if (obj instanceof String) {
            return new eu3((String) obj);
        }
        if (obj instanceof Double) {
            return new dt3((Double) obj);
        }
        if (obj instanceof Long) {
            return new dt3(Double.valueOf(((Long) obj).doubleValue()));
        }
        if (obj instanceof Integer) {
            return new dt3(Double.valueOf(((Integer) obj).doubleValue()));
        }
        if (obj instanceof Boolean) {
            return new vs3((Boolean) obj);
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                py1.a("Invalid value type");
                return null;
            }
            rs3 rs3Var = new rs3();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                rs3Var.B(rs3Var.t(), b(it.next()));
            }
            return rs3Var;
        }
        rt3 rt3Var = new rt3();
        Map map = (Map) obj;
        for (Object string : map.keySet()) {
            xt3 xt3VarB = b(map.get(string));
            if (string != null) {
                if (!(string instanceof String)) {
                    string = string.toString();
                }
                rt3Var.p((String) string, xt3VarB);
            }
        }
        return rt3Var;
    }
}
