package defpackage;

import com.google.android.gms.internal.measurement.zzbl;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class nu3 extends ju3 {
    public nu3() {
        this.a.add(zzbl.EQUALS);
        this.a.add(zzbl.GREATER_THAN);
        this.a.add(zzbl.GREATER_THAN_EQUALS);
        this.a.add(zzbl.IDENTITY_EQUALS);
        this.a.add(zzbl.IDENTITY_NOT_EQUALS);
        this.a.add(zzbl.LESS_THAN);
        this.a.add(zzbl.LESS_THAN_EQUALS);
        this.a.add(zzbl.NOT_EQUALS);
    }

    public static boolean c(xt3 xt3Var, xt3 xt3Var2) {
        if (xt3Var.getClass().equals(xt3Var2.getClass())) {
            if ((xt3Var instanceof fu3) || (xt3Var instanceof tt3)) {
                return true;
            }
            if (xt3Var instanceof dt3) {
                return (Double.isNaN(xt3Var.e().doubleValue()) || Double.isNaN(xt3Var2.e().doubleValue()) || xt3Var.e().doubleValue() != xt3Var2.e().doubleValue()) ? false : true;
            }
            if (xt3Var instanceof eu3) {
                return xt3Var.f().equals(xt3Var2.f());
            }
            if (xt3Var instanceof vs3) {
                return xt3Var.g().equals(xt3Var2.g());
            }
            return xt3Var == xt3Var2;
        }
        if (((xt3Var instanceof fu3) || (xt3Var instanceof tt3)) && ((xt3Var2 instanceof fu3) || (xt3Var2 instanceof tt3))) {
            return true;
        }
        boolean z = xt3Var instanceof dt3;
        if (z && (xt3Var2 instanceof eu3)) {
            return c(xt3Var, new dt3(xt3Var2.e()));
        }
        boolean z2 = xt3Var instanceof eu3;
        if (z2 && (xt3Var2 instanceof dt3)) {
            return c(new dt3(xt3Var.e()), xt3Var2);
        }
        if (xt3Var instanceof vs3) {
            return c(new dt3(xt3Var.e()), xt3Var2);
        }
        if (xt3Var2 instanceof vs3) {
            return c(xt3Var, new dt3(xt3Var2.e()));
        }
        if ((z2 || z) && (xt3Var2 instanceof pt3)) {
            return c(xt3Var, new eu3(xt3Var2.f()));
        }
        if ((xt3Var instanceof pt3) && ((xt3Var2 instanceof eu3) || (xt3Var2 instanceof dt3))) {
            return c(new eu3(xt3Var.f()), xt3Var2);
        }
        return false;
    }

    public static boolean d(xt3 xt3Var, xt3 xt3Var2) {
        if (xt3Var instanceof pt3) {
            xt3Var = new eu3(xt3Var.f());
        }
        if (xt3Var2 instanceof pt3) {
            xt3Var2 = new eu3(xt3Var2.f());
        }
        if ((xt3Var instanceof eu3) && (xt3Var2 instanceof eu3)) {
            return xt3Var.f().compareTo(xt3Var2.f()) < 0;
        }
        double dDoubleValue = xt3Var.e().doubleValue();
        double dDoubleValue2 = xt3Var2.e().doubleValue();
        return (Double.isNaN(dDoubleValue) || Double.isNaN(dDoubleValue2) || (dDoubleValue == 0.0d && dDoubleValue2 == 0.0d) || ((dDoubleValue == 0.0d && dDoubleValue2 == 0.0d) || Double.compare(dDoubleValue, dDoubleValue2) >= 0)) ? false : true;
    }

    public static boolean e(xt3 xt3Var, xt3 xt3Var2) {
        if (xt3Var instanceof pt3) {
            xt3Var = new eu3(xt3Var.f());
        }
        if (xt3Var2 instanceof pt3) {
            xt3Var2 = new eu3(xt3Var2.f());
        }
        return (((xt3Var instanceof eu3) && (xt3Var2 instanceof eu3)) || !(Double.isNaN(xt3Var.e().doubleValue()) || Double.isNaN(xt3Var2.e().doubleValue()))) && !d(xt3Var2, xt3Var);
    }

    @Override // defpackage.ju3
    public final xt3 a(String str, f54 f54Var, List list) {
        boolean zC;
        boolean zC2;
        c74.h(c74.e(str).name(), 2, list);
        xt3 xt3VarB = f54Var.b((xt3) list.get(0));
        xt3 xt3VarB2 = f54Var.b((xt3) list.get(1));
        int iOrdinal = c74.e(str).ordinal();
        if (iOrdinal != 23) {
            if (iOrdinal == 48) {
                zC2 = c(xt3VarB, xt3VarB2);
            } else if (iOrdinal == 42) {
                zC = d(xt3VarB, xt3VarB2);
            } else if (iOrdinal != 43) {
                switch (iOrdinal) {
                    case 37:
                        zC = d(xt3VarB2, xt3VarB);
                        break;
                    case 38:
                        zC = e(xt3VarB2, xt3VarB);
                        break;
                    case 39:
                        zC = c74.l(xt3VarB, xt3VarB2);
                        break;
                    case 40:
                        zC2 = c74.l(xt3VarB, xt3VarB2);
                        break;
                    default:
                        return super.b(str);
                }
            } else {
                zC = e(xt3VarB, xt3VarB2);
            }
            zC = !zC2;
        } else {
            zC = c(xt3VarB, xt3VarB2);
        }
        return zC ? xt3.j : xt3.k;
    }
}
