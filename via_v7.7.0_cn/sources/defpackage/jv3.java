package defpackage;

import com.google.android.gms.internal.measurement.zzbl;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class jv3 extends ju3 {
    public jv3() {
        this.a.add(zzbl.AND);
        this.a.add(zzbl.NOT);
        this.a.add(zzbl.OR);
    }

    @Override // defpackage.ju3
    public final xt3 a(String str, f54 f54Var, List list) {
        zzbl zzblVar = zzbl.ADD;
        int iOrdinal = c74.e(str).ordinal();
        if (iOrdinal == 1) {
            c74.h(zzbl.AND.name(), 2, list);
            xt3 xt3VarB = f54Var.b((xt3) list.get(0));
            return !xt3VarB.g().booleanValue() ? xt3VarB : f54Var.b((xt3) list.get(1));
        }
        if (iOrdinal == 47) {
            c74.h(zzbl.NOT.name(), 1, list);
            return new vs3(Boolean.valueOf(!f54Var.b((xt3) list.get(0)).g().booleanValue()));
        }
        if (iOrdinal != 50) {
            return super.b(str);
        }
        c74.h(zzbl.OR.name(), 2, list);
        xt3 xt3VarB2 = f54Var.b((xt3) list.get(0));
        return xt3VarB2.g().booleanValue() ? xt3VarB2 : f54Var.b((xt3) list.get(1));
    }
}
