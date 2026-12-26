package defpackage;

import com.google.android.gms.internal.measurement.zzbl;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class vv3 extends ju3 {
    public vv3() {
        this.a.add(zzbl.ADD);
        this.a.add(zzbl.DIVIDE);
        this.a.add(zzbl.MODULUS);
        this.a.add(zzbl.MULTIPLY);
        this.a.add(zzbl.NEGATE);
        this.a.add(zzbl.POST_DECREMENT);
        this.a.add(zzbl.POST_INCREMENT);
        this.a.add(zzbl.PRE_DECREMENT);
        this.a.add(zzbl.PRE_INCREMENT);
        this.a.add(zzbl.SUBTRACT);
    }

    @Override // defpackage.ju3
    public final xt3 a(String str, f54 f54Var, List list) {
        zzbl zzblVar = zzbl.ADD;
        int iOrdinal = c74.e(str).ordinal();
        if (iOrdinal == 0) {
            c74.h(zzbl.ADD.name(), 2, list);
            xt3 xt3VarB = f54Var.b((xt3) list.get(0));
            xt3 xt3VarB2 = f54Var.b((xt3) list.get(1));
            if (!(xt3VarB instanceof pt3) && !(xt3VarB instanceof eu3) && !(xt3VarB2 instanceof pt3) && !(xt3VarB2 instanceof eu3)) {
                return new dt3(Double.valueOf(xt3VarB.e().doubleValue() + xt3VarB2.e().doubleValue()));
            }
            return new eu3(String.valueOf(xt3VarB.f()).concat(String.valueOf(xt3VarB2.f())));
        }
        if (iOrdinal == 21) {
            c74.h(zzbl.DIVIDE.name(), 2, list);
            return new dt3(Double.valueOf(f54Var.b((xt3) list.get(0)).e().doubleValue() / f54Var.b((xt3) list.get(1)).e().doubleValue()));
        }
        if (iOrdinal == 59) {
            c74.h(zzbl.SUBTRACT.name(), 2, list);
            return new dt3(Double.valueOf(f54Var.b((xt3) list.get(0)).e().doubleValue() + new dt3(Double.valueOf(-f54Var.b((xt3) list.get(1)).e().doubleValue())).e().doubleValue()));
        }
        if (iOrdinal == 52 || iOrdinal == 53) {
            c74.h(str, 2, list);
            xt3 xt3VarB3 = f54Var.b((xt3) list.get(0));
            f54Var.b((xt3) list.get(1));
            return xt3VarB3;
        }
        if (iOrdinal == 55 || iOrdinal == 56) {
            c74.h(str, 1, list);
            return f54Var.b((xt3) list.get(0));
        }
        switch (iOrdinal) {
            case 44:
                c74.h(zzbl.MODULUS.name(), 2, list);
                return new dt3(Double.valueOf(f54Var.b((xt3) list.get(0)).e().doubleValue() % f54Var.b((xt3) list.get(1)).e().doubleValue()));
            case 45:
                c74.h(zzbl.MULTIPLY.name(), 2, list);
                return new dt3(Double.valueOf(f54Var.b((xt3) list.get(0)).e().doubleValue() * f54Var.b((xt3) list.get(1)).e().doubleValue()));
            case 46:
                c74.h(zzbl.NEGATE.name(), 1, list);
                return new dt3(Double.valueOf(-f54Var.b((xt3) list.get(0)).e().doubleValue()));
            default:
                return super.b(str);
        }
    }
}
