package defpackage;

import com.google.android.gms.internal.measurement.zzbl;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class tv3 extends ju3 {
    public tv3() {
        this.a.add(zzbl.FOR_IN);
        this.a.add(zzbl.FOR_IN_CONST);
        this.a.add(zzbl.FOR_IN_LET);
        this.a.add(zzbl.FOR_LET);
        this.a.add(zzbl.FOR_OF);
        this.a.add(zzbl.FOR_OF_CONST);
        this.a.add(zzbl.FOR_OF_LET);
        this.a.add(zzbl.WHILE);
    }

    public static xt3 c(pv3 pv3Var, Iterator it, xt3 xt3Var) {
        if (it != null) {
            while (it.hasNext()) {
                xt3 xt3VarC = pv3Var.a((xt3) it.next()).c((rs3) xt3Var);
                if (xt3VarC instanceof zs3) {
                    zs3 zs3Var = (zs3) xt3VarC;
                    if ("break".equals(zs3Var.b())) {
                        return xt3.d;
                    }
                    if ("return".equals(zs3Var.b())) {
                        return zs3Var;
                    }
                }
            }
        }
        return xt3.d;
    }

    public static xt3 d(pv3 pv3Var, xt3 xt3Var, xt3 xt3Var2) {
        return c(pv3Var, xt3Var.h(), xt3Var2);
    }

    public static xt3 e(pv3 pv3Var, xt3 xt3Var, xt3 xt3Var2) {
        if (xt3Var instanceof Iterable) {
            return c(pv3Var, ((Iterable) xt3Var).iterator(), xt3Var2);
        }
        py1.a("Non-iterable type in for...of loop.");
        return null;
    }

    @Override // defpackage.ju3
    public final xt3 a(String str, f54 f54Var, List list) {
        zzbl zzblVar = zzbl.ADD;
        int iOrdinal = c74.e(str).ordinal();
        if (iOrdinal == 65) {
            c74.h(zzbl.WHILE.name(), 4, list);
            xt3 xt3Var = (xt3) list.get(0);
            xt3 xt3Var2 = (xt3) list.get(1);
            xt3 xt3Var3 = (xt3) list.get(2);
            xt3 xt3VarB = f54Var.b((xt3) list.get(3));
            if (f54Var.b(xt3Var3).g().booleanValue()) {
                xt3 xt3VarC = f54Var.c((rs3) xt3VarB);
                if (xt3VarC instanceof zs3) {
                    zs3 zs3Var = (zs3) xt3VarC;
                    if ("break".equals(zs3Var.b())) {
                        return xt3.d;
                    }
                    if ("return".equals(zs3Var.b())) {
                        return zs3Var;
                    }
                }
            }
            while (f54Var.b(xt3Var).g().booleanValue()) {
                xt3 xt3VarC2 = f54Var.c((rs3) xt3VarB);
                if (xt3VarC2 instanceof zs3) {
                    zs3 zs3Var2 = (zs3) xt3VarC2;
                    if ("break".equals(zs3Var2.b())) {
                        return xt3.d;
                    }
                    if ("return".equals(zs3Var2.b())) {
                        return zs3Var2;
                    }
                }
                f54Var.b(xt3Var2);
            }
            return xt3.d;
        }
        switch (iOrdinal) {
            case 26:
                c74.h(zzbl.FOR_IN.name(), 3, list);
                if (!(list.get(0) instanceof eu3)) {
                    py1.a("Variable name in FOR_IN must be a string");
                    return null;
                }
                String strF = ((xt3) list.get(0)).f();
                return d(new rv3(f54Var, strF), f54Var.b((xt3) list.get(1)), f54Var.b((xt3) list.get(2)));
            case 27:
                c74.h(zzbl.FOR_IN_CONST.name(), 3, list);
                if (!(list.get(0) instanceof eu3)) {
                    py1.a("Variable name in FOR_IN_CONST must be a string");
                    return null;
                }
                String strF2 = ((xt3) list.get(0)).f();
                return d(new lv3(f54Var, strF2), f54Var.b((xt3) list.get(1)), f54Var.b((xt3) list.get(2)));
            case 28:
                c74.h(zzbl.FOR_IN_LET.name(), 3, list);
                if (!(list.get(0) instanceof eu3)) {
                    py1.a("Variable name in FOR_IN_LET must be a string");
                    return null;
                }
                String strF3 = ((xt3) list.get(0)).f();
                return d(new nv3(f54Var, strF3), f54Var.b((xt3) list.get(1)), f54Var.b((xt3) list.get(2)));
            case 29:
                c74.h(zzbl.FOR_LET.name(), 4, list);
                xt3 xt3VarB2 = f54Var.b((xt3) list.get(0));
                if (!(xt3VarB2 instanceof rs3)) {
                    py1.a("Initializer variables in FOR_LET must be an ArrayList");
                    return null;
                }
                rs3 rs3Var = (rs3) xt3VarB2;
                xt3 xt3Var4 = (xt3) list.get(1);
                xt3 xt3Var5 = (xt3) list.get(2);
                xt3 xt3VarB3 = f54Var.b((xt3) list.get(3));
                f54 f54VarA = f54Var.a();
                for (int i = 0; i < rs3Var.t(); i++) {
                    String strF4 = rs3Var.u(i).f();
                    f54VarA.g(strF4, f54Var.d(strF4));
                }
                while (f54Var.b(xt3Var4).g().booleanValue()) {
                    xt3 xt3VarC3 = f54Var.c((rs3) xt3VarB3);
                    if (xt3VarC3 instanceof zs3) {
                        zs3 zs3Var3 = (zs3) xt3VarC3;
                        if ("break".equals(zs3Var3.b())) {
                            return xt3.d;
                        }
                        if ("return".equals(zs3Var3.b())) {
                            return zs3Var3;
                        }
                    }
                    f54 f54VarA2 = f54Var.a();
                    for (int i2 = 0; i2 < rs3Var.t(); i2++) {
                        String strF5 = rs3Var.u(i2).f();
                        f54VarA2.g(strF5, f54VarA.d(strF5));
                    }
                    f54VarA2.b(xt3Var5);
                    f54VarA = f54VarA2;
                }
                return xt3.d;
            case 30:
                c74.h(zzbl.FOR_OF.name(), 3, list);
                if (!(list.get(0) instanceof eu3)) {
                    py1.a("Variable name in FOR_OF must be a string");
                    return null;
                }
                String strF6 = ((xt3) list.get(0)).f();
                return e(new rv3(f54Var, strF6), f54Var.b((xt3) list.get(1)), f54Var.b((xt3) list.get(2)));
            case 31:
                c74.h(zzbl.FOR_OF_CONST.name(), 3, list);
                if (!(list.get(0) instanceof eu3)) {
                    py1.a("Variable name in FOR_OF_CONST must be a string");
                    return null;
                }
                String strF7 = ((xt3) list.get(0)).f();
                return e(new lv3(f54Var, strF7), f54Var.b((xt3) list.get(1)), f54Var.b((xt3) list.get(2)));
            case 32:
                c74.h(zzbl.FOR_OF_LET.name(), 3, list);
                if (!(list.get(0) instanceof eu3)) {
                    py1.a("Variable name in FOR_OF_LET must be a string");
                    return null;
                }
                String strF8 = ((xt3) list.get(0)).f();
                return e(new nv3(f54Var, strF8), f54Var.b((xt3) list.get(1)), f54Var.b((xt3) list.get(2)));
            default:
                return super.b(str);
        }
    }
}
