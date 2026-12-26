package defpackage;

import com.google.android.gms.internal.measurement.zzbl;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class zv3 extends ju3 {
    public zv3() {
        this.a.add(zzbl.ASSIGN);
        this.a.add(zzbl.CONST);
        this.a.add(zzbl.CREATE_ARRAY);
        this.a.add(zzbl.CREATE_OBJECT);
        this.a.add(zzbl.EXPRESSION_LIST);
        this.a.add(zzbl.GET);
        this.a.add(zzbl.GET_INDEX);
        this.a.add(zzbl.GET_PROPERTY);
        this.a.add(zzbl.NULL);
        this.a.add(zzbl.SET_PROPERTY);
        this.a.add(zzbl.TYPEOF);
        this.a.add(zzbl.UNDEFINED);
        this.a.add(zzbl.VAR);
    }

    @Override // defpackage.ju3
    public final xt3 a(String str, f54 f54Var, List list) {
        String str2;
        zzbl zzblVar = zzbl.ADD;
        int iOrdinal = c74.e(str).ordinal();
        int i = 0;
        if (iOrdinal == 3) {
            c74.h(zzbl.ASSIGN.name(), 2, list);
            xt3 xt3VarB = f54Var.b((xt3) list.get(0));
            if (!(xt3VarB instanceof eu3)) {
                bv.a("Expected string for assign var. got %s", new Object[]{xt3VarB.getClass().getCanonicalName()});
                return null;
            }
            if (!f54Var.h(xt3VarB.f())) {
                bv.a("Attempting to assign undefined value %s", new Object[]{xt3VarB.f()});
                return null;
            }
            xt3 xt3VarB2 = f54Var.b((xt3) list.get(1));
            f54Var.g(xt3VarB.f(), xt3VarB2);
            return xt3VarB2;
        }
        if (iOrdinal == 14) {
            c74.i(zzbl.CONST.name(), 2, list);
            if (list.size() % 2 != 0) {
                bv.a("CONST requires an even number of arguments, found %s", new Object[]{Integer.valueOf(list.size())});
                return null;
            }
            for (int i2 = 0; i2 < list.size() - 1; i2 += 2) {
                xt3 xt3VarB3 = f54Var.b((xt3) list.get(i2));
                if (!(xt3VarB3 instanceof eu3)) {
                    bv.a("Expected string for const name. got %s", new Object[]{xt3VarB3.getClass().getCanonicalName()});
                    return null;
                }
                f54Var.f(xt3VarB3.f(), f54Var.b((xt3) list.get(i2 + 1)));
            }
            return xt3.d;
        }
        if (iOrdinal == 24) {
            c74.i(zzbl.EXPRESSION_LIST.name(), 1, list);
            xt3 xt3VarB4 = xt3.d;
            while (i < list.size()) {
                xt3VarB4 = f54Var.b((xt3) list.get(i));
                if (xt3VarB4 instanceof zs3) {
                    xu.a("ControlValue cannot be in an expression list");
                    return null;
                }
                i++;
            }
            return xt3VarB4;
        }
        if (iOrdinal == 33) {
            c74.h(zzbl.GET.name(), 1, list);
            xt3 xt3VarB5 = f54Var.b((xt3) list.get(0));
            if (xt3VarB5 instanceof eu3) {
                return f54Var.d(xt3VarB5.f());
            }
            bv.a("Expected string for get var. got %s", new Object[]{xt3VarB5.getClass().getCanonicalName()});
            return null;
        }
        if (iOrdinal == 49) {
            c74.h(zzbl.NULL.name(), 0, list);
            return xt3.f;
        }
        if (iOrdinal == 58) {
            c74.h(zzbl.SET_PROPERTY.name(), 3, list);
            xt3 xt3VarB6 = f54Var.b((xt3) list.get(0));
            xt3 xt3VarB7 = f54Var.b((xt3) list.get(1));
            xt3 xt3VarB8 = f54Var.b((xt3) list.get(2));
            if (xt3VarB6 == xt3.d || xt3VarB6 == xt3.f) {
                throw new IllegalStateException(String.format("Can't set property %s of %s", xt3VarB7.f(), xt3VarB6.f()));
            }
            if ((xt3VarB6 instanceof rs3) && (xt3VarB7 instanceof dt3)) {
                ((rs3) xt3VarB6).B(xt3VarB7.e().intValue(), xt3VarB8);
                return xt3VarB8;
            }
            if (xt3VarB6 instanceof pt3) {
                ((pt3) xt3VarB6).p(xt3VarB7.f(), xt3VarB8);
            }
            return xt3VarB8;
        }
        if (iOrdinal == 17) {
            if (list.isEmpty()) {
                return new rs3();
            }
            rs3 rs3Var = new rs3();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                xt3 xt3VarB9 = f54Var.b((xt3) it.next());
                if (xt3VarB9 instanceof zs3) {
                    xu.a("Failed to evaluate array element");
                    return null;
                }
                rs3Var.B(i, xt3VarB9);
                i++;
            }
            return rs3Var;
        }
        if (iOrdinal == 18) {
            if (list.isEmpty()) {
                return new rt3();
            }
            if (list.size() % 2 != 0) {
                bv.a("CREATE_OBJECT requires an even number of arguments, found %s", new Object[]{Integer.valueOf(list.size())});
                return null;
            }
            rt3 rt3Var = new rt3();
            while (i < list.size() - 1) {
                xt3 xt3VarB10 = f54Var.b((xt3) list.get(i));
                xt3 xt3VarB11 = f54Var.b((xt3) list.get(i + 1));
                if ((xt3VarB10 instanceof zs3) || (xt3VarB11 instanceof zs3)) {
                    xu.a("Failed to evaluate map entry");
                    return null;
                }
                rt3Var.p(xt3VarB10.f(), xt3VarB11);
                i += 2;
            }
            return rt3Var;
        }
        if (iOrdinal == 35 || iOrdinal == 36) {
            c74.h(zzbl.GET_PROPERTY.name(), 2, list);
            xt3 xt3VarB12 = f54Var.b((xt3) list.get(0));
            xt3 xt3VarB13 = f54Var.b((xt3) list.get(1));
            if ((xt3VarB12 instanceof rs3) && c74.k(xt3VarB13)) {
                return ((rs3) xt3VarB12).u(xt3VarB13.e().intValue());
            }
            if (xt3VarB12 instanceof pt3) {
                return ((pt3) xt3VarB12).o(xt3VarB13.f());
            }
            if (xt3VarB12 instanceof eu3) {
                if ("length".equals(xt3VarB13.f())) {
                    return new dt3(Double.valueOf(xt3VarB12.f().length()));
                }
                if (c74.k(xt3VarB13) && xt3VarB13.e().doubleValue() < xt3VarB12.f().length()) {
                    return new eu3(String.valueOf(xt3VarB12.f().charAt(xt3VarB13.e().intValue())));
                }
            }
            return xt3.d;
        }
        switch (iOrdinal) {
            case 62:
                c74.h(zzbl.TYPEOF.name(), 1, list);
                xt3 xt3VarB14 = f54Var.b((xt3) list.get(0));
                if (xt3VarB14 instanceof fu3) {
                    str2 = "undefined";
                } else if (xt3VarB14 instanceof vs3) {
                    str2 = "boolean";
                } else if (xt3VarB14 instanceof dt3) {
                    str2 = "number";
                } else if (xt3VarB14 instanceof eu3) {
                    str2 = "string";
                } else if (xt3VarB14 instanceof vt3) {
                    str2 = "function";
                } else {
                    if ((xt3VarB14 instanceof zt3) || (xt3VarB14 instanceof zs3)) {
                        bv.a("Unsupported value type %s in typeof", new Object[]{xt3VarB14});
                        return null;
                    }
                    str2 = "object";
                }
                return new eu3(str2);
            case 63:
                c74.h(zzbl.UNDEFINED.name(), 0, list);
                return xt3.d;
            case 64:
                c74.i(zzbl.VAR.name(), 1, list);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    xt3 xt3VarB15 = f54Var.b((xt3) it2.next());
                    if (!(xt3VarB15 instanceof eu3)) {
                        bv.a("Expected string for var name. got %s", new Object[]{xt3VarB15.getClass().getCanonicalName()});
                        return null;
                    }
                    f54Var.e(xt3VarB15.f(), xt3.d);
                }
                return xt3.d;
            default:
                return super.b(str);
        }
    }
}
