package defpackage;

import com.google.android.gms.internal.measurement.zzbl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class lu3 {
    public final Map a = new HashMap();
    public final xv3 b = new xv3();

    public lu3() {
        b(new hu3());
        b(new nu3());
        b(new pu3());
        b(new jv3());
        b(new tv3());
        b(new vv3());
        b(new zv3());
    }

    public final xt3 a(f54 f54Var, xt3 xt3Var) {
        c74.c(f54Var);
        if (!(xt3Var instanceof zt3)) {
            return xt3Var;
        }
        zt3 zt3Var = (zt3) xt3Var;
        ArrayList arrayListB = zt3Var.b();
        String strA = zt3Var.a();
        return (this.a.containsKey(strA) ? (ju3) this.a.get(strA) : this.b).a(strA, f54Var, arrayListB);
    }

    public final void b(ju3 ju3Var) {
        Iterator it = ju3Var.a.iterator();
        while (it.hasNext()) {
            this.a.put(((zzbl) it.next()).zzb().toString(), ju3Var);
        }
    }
}
