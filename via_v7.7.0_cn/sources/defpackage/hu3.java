package defpackage;

import com.google.android.gms.internal.measurement.zzbl;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class hu3 extends ju3 {
    public hu3() {
        this.a.add(zzbl.BITWISE_AND);
        this.a.add(zzbl.BITWISE_LEFT_SHIFT);
        this.a.add(zzbl.BITWISE_NOT);
        this.a.add(zzbl.BITWISE_OR);
        this.a.add(zzbl.BITWISE_RIGHT_SHIFT);
        this.a.add(zzbl.BITWISE_UNSIGNED_RIGHT_SHIFT);
        this.a.add(zzbl.BITWISE_XOR);
    }

    @Override // defpackage.ju3
    public final xt3 a(String str, f54 f54Var, List list) {
        zzbl zzblVar = zzbl.ADD;
        switch (c74.e(str).ordinal()) {
            case 4:
                c74.h(zzbl.BITWISE_AND.name(), 2, list);
                return new dt3(Double.valueOf(c74.b(f54Var.b((xt3) list.get(0)).e().doubleValue()) & c74.b(f54Var.b((xt3) list.get(1)).e().doubleValue())));
            case 5:
                c74.h(zzbl.BITWISE_LEFT_SHIFT.name(), 2, list);
                return new dt3(Double.valueOf(c74.b(f54Var.b((xt3) list.get(0)).e().doubleValue()) << ((int) (c74.d(f54Var.b((xt3) list.get(1)).e().doubleValue()) & 31))));
            case 6:
                c74.h(zzbl.BITWISE_NOT.name(), 1, list);
                return new dt3(Double.valueOf(~c74.b(f54Var.b((xt3) list.get(0)).e().doubleValue())));
            case 7:
                c74.h(zzbl.BITWISE_OR.name(), 2, list);
                return new dt3(Double.valueOf(c74.b(f54Var.b((xt3) list.get(0)).e().doubleValue()) | c74.b(f54Var.b((xt3) list.get(1)).e().doubleValue())));
            case 8:
                c74.h(zzbl.BITWISE_RIGHT_SHIFT.name(), 2, list);
                return new dt3(Double.valueOf(c74.b(f54Var.b((xt3) list.get(0)).e().doubleValue()) >> ((int) (c74.d(f54Var.b((xt3) list.get(1)).e().doubleValue()) & 31))));
            case 9:
                c74.h(zzbl.BITWISE_UNSIGNED_RIGHT_SHIFT.name(), 2, list);
                return new dt3(Double.valueOf(c74.d(f54Var.b((xt3) list.get(0)).e().doubleValue()) >>> ((int) (c74.d(f54Var.b((xt3) list.get(1)).e().doubleValue()) & 31))));
            case 10:
                c74.h(zzbl.BITWISE_XOR.name(), 2, list);
                return new dt3(Double.valueOf(c74.b(f54Var.b((xt3) list.get(0)).e().doubleValue()) ^ c74.b(f54Var.b((xt3) list.get(1)).e().doubleValue())));
            default:
                return super.b(str);
        }
    }
}
