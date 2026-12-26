package defpackage;

import com.google.android.gms.internal.measurement.zzbl;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class pu3 extends ju3 {
    public pu3() {
        this.a.add(zzbl.APPLY);
        this.a.add(zzbl.BLOCK);
        this.a.add(zzbl.BREAK);
        this.a.add(zzbl.CASE);
        this.a.add(zzbl.DEFAULT);
        this.a.add(zzbl.CONTINUE);
        this.a.add(zzbl.DEFINE_FUNCTION);
        this.a.add(zzbl.FN);
        this.a.add(zzbl.IF);
        this.a.add(zzbl.QUOTE);
        this.a.add(zzbl.RETURN);
        this.a.add(zzbl.SWITCH);
        this.a.add(zzbl.TERNARY);
    }

    public static xt3 c(f54 f54Var, List list) {
        c74.i(zzbl.FN.name(), 2, list);
        xt3 xt3VarB = f54Var.b((xt3) list.get(0));
        xt3 xt3VarB2 = f54Var.b((xt3) list.get(1));
        if (!(xt3VarB2 instanceof rs3)) {
            bv.a("FN requires an ArrayValue of parameter names found %s", new Object[]{xt3VarB2.getClass().getCanonicalName()});
            return null;
        }
        List listX = ((rs3) xt3VarB2).x();
        List arrayList = new ArrayList();
        if (list.size() > 2) {
            arrayList = list.subList(2, list.size());
        }
        return new vt3(xt3VarB.f(), listX, arrayList, f54Var);
    }

    @Override // defpackage.ju3
    public final xt3 a(String str, f54 f54Var, List list) {
        zzbl zzblVar = zzbl.ADD;
        int iOrdinal = c74.e(str).ordinal();
        if (iOrdinal == 2) {
            c74.h(zzbl.APPLY.name(), 3, list);
            xt3 xt3VarB = f54Var.b((xt3) list.get(0));
            String strF = f54Var.b((xt3) list.get(1)).f();
            xt3 xt3VarB2 = f54Var.b((xt3) list.get(2));
            if (!(xt3VarB2 instanceof rs3)) {
                bv.a("Function arguments for Apply are not a list found %s", new Object[]{xt3VarB2.getClass().getCanonicalName()});
                return null;
            }
            if (!strF.isEmpty()) {
                return xt3VarB.n(strF, f54Var, ((rs3) xt3VarB2).x());
            }
            py1.a("Function name for apply is undefined");
            return null;
        }
        if (iOrdinal == 15) {
            c74.h(zzbl.BREAK.name(), 0, list);
            return xt3.g;
        }
        if (iOrdinal == 25) {
            return c(f54Var, list);
        }
        if (iOrdinal == 41) {
            c74.i(zzbl.IF.name(), 2, list);
            xt3 xt3VarB3 = f54Var.b((xt3) list.get(0));
            xt3 xt3VarB4 = f54Var.b((xt3) list.get(1));
            xt3 xt3VarB5 = list.size() > 2 ? f54Var.b((xt3) list.get(2)) : null;
            xt3 xt3Var = xt3.d;
            xt3 xt3VarC = xt3VarB3.g().booleanValue() ? f54Var.c((rs3) xt3VarB4) : xt3VarB5 != null ? f54Var.c((rs3) xt3VarB5) : xt3Var;
            return xt3VarC instanceof zs3 ? xt3VarC : xt3Var;
        }
        if (iOrdinal == 54) {
            return new rs3(list);
        }
        if (iOrdinal == 57) {
            if (list.isEmpty()) {
                return xt3.i;
            }
            c74.h(zzbl.RETURN.name(), 1, list);
            return new zs3("return", f54Var.b((xt3) list.get(0)));
        }
        if (iOrdinal != 19) {
            if (iOrdinal == 20) {
                c74.i(zzbl.DEFINE_FUNCTION.name(), 2, list);
                xt3 xt3VarC2 = c(f54Var, list);
                gt3 gt3Var = (gt3) xt3VarC2;
                if (gt3Var.b() == null) {
                    f54Var.g("", xt3VarC2);
                    return xt3VarC2;
                }
                f54Var.g(gt3Var.b(), xt3VarC2);
                return xt3VarC2;
            }
            if (iOrdinal == 60) {
                c74.h(zzbl.SWITCH.name(), 3, list);
                xt3 xt3VarB6 = f54Var.b((xt3) list.get(0));
                xt3 xt3VarB7 = f54Var.b((xt3) list.get(1));
                xt3 xt3VarB8 = f54Var.b((xt3) list.get(2));
                if (!(xt3VarB7 instanceof rs3)) {
                    py1.a("Malformed SWITCH statement, cases are not a list");
                    return null;
                }
                if (!(xt3VarB8 instanceof rs3)) {
                    py1.a("Malformed SWITCH statement, case statements are not a list");
                    return null;
                }
                rs3 rs3Var = (rs3) xt3VarB7;
                rs3 rs3Var2 = (rs3) xt3VarB8;
                boolean z = false;
                for (int i = 0; i < rs3Var.t(); i++) {
                    if (z || xt3VarB6.equals(f54Var.b(rs3Var.u(i)))) {
                        xt3 xt3VarB9 = f54Var.b(rs3Var2.u(i));
                        if (xt3VarB9 instanceof zs3) {
                            return ((zs3) xt3VarB9).b().equals("break") ? xt3.d : xt3VarB9;
                        }
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (rs3Var.t() + 1 == rs3Var2.t()) {
                    xt3 xt3VarB10 = f54Var.b(rs3Var2.u(rs3Var.t()));
                    if (xt3VarB10 instanceof zs3) {
                        String strB = ((zs3) xt3VarB10).b();
                        if (strB.equals("return") || strB.equals("continue")) {
                            return xt3VarB10;
                        }
                    }
                }
                return xt3.d;
            }
            if (iOrdinal == 61) {
                c74.h(zzbl.TERNARY.name(), 3, list);
                return f54Var.b((xt3) list.get(0)).g().booleanValue() ? f54Var.b((xt3) list.get(1)) : f54Var.b((xt3) list.get(2));
            }
            switch (iOrdinal) {
                case 11:
                    return f54Var.a().c(new rs3(list));
                case 12:
                    c74.h(zzbl.BREAK.name(), 0, list);
                    return xt3.h;
                case 13:
                    break;
                default:
                    return super.b(str);
            }
        }
        if (list.isEmpty()) {
            return xt3.d;
        }
        xt3 xt3VarB11 = f54Var.b((xt3) list.get(0));
        return xt3VarB11 instanceof rs3 ? f54Var.c((rs3) xt3VarB11) : xt3.d;
    }
}
