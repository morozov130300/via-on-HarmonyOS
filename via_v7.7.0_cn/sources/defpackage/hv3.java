package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class hv3 {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static xt3 a(String str, rs3 rs3Var, f54 f54Var, List list) {
        double dT;
        Double dValueOf = Double.valueOf(-1.0d);
        String strF = ",";
        double dT2 = 0.0d;
        gt3 gt3Var = null;
        int i = 0;
        switch (str.hashCode()) {
            case -1776922004:
                if (str.equals("toString")) {
                    c74.h("toString", 0, list);
                    return new eu3(rs3Var.v(","));
                }
                break;
            case -1354795244:
                if (str.equals("concat")) {
                    xt3 xt3VarC = rs3Var.c();
                    if (!list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            xt3 xt3VarB = f54Var.b((xt3) it.next());
                            if (xt3VarB instanceof zs3) {
                                xu.a("Failed evaluation of arguments");
                                return null;
                            }
                            rs3 rs3Var2 = (rs3) xt3VarC;
                            int iT = rs3Var2.t();
                            if (xt3VarB instanceof rs3) {
                                rs3 rs3Var3 = (rs3) xt3VarB;
                                Iterator itW = rs3Var3.w();
                                while (itW.hasNext()) {
                                    Integer num = (Integer) itW.next();
                                    rs3Var2.B(num.intValue() + iT, rs3Var3.u(num.intValue()));
                                }
                            } else {
                                rs3Var2.B(iT, xt3VarB);
                            }
                        }
                    }
                    return xt3VarC;
                }
                break;
            case -1274492040:
                if (str.equals("filter")) {
                    c74.h("filter", 1, list);
                    xt3 xt3VarB2 = f54Var.b((xt3) list.get(0));
                    if (!(xt3VarB2 instanceof vt3)) {
                        py1.a("Callback should be a method");
                        return null;
                    }
                    if (rs3Var.s() == 0) {
                        return new rs3();
                    }
                    xt3 xt3VarC2 = rs3Var.c();
                    rs3 rs3VarB = b(rs3Var, f54Var, (vt3) xt3VarB2, null, Boolean.TRUE);
                    rs3 rs3Var4 = new rs3();
                    Iterator itW2 = rs3VarB.w();
                    while (itW2.hasNext()) {
                        rs3Var4.B(rs3Var4.t(), ((rs3) xt3VarC2).u(((Integer) itW2.next()).intValue()));
                    }
                    return rs3Var4;
                }
                break;
            case -934873754:
                if (str.equals("reduce")) {
                    return c(rs3Var, f54Var, list, true);
                }
                break;
            case -895859076:
                if (str.equals("splice")) {
                    if (list.isEmpty()) {
                        return new rs3();
                    }
                    int iA = (int) c74.a(f54Var.b((xt3) list.get(0)).e().doubleValue());
                    if (iA < 0) {
                        iA = Math.max(0, iA + rs3Var.t());
                    } else if (iA > rs3Var.t()) {
                        iA = rs3Var.t();
                    }
                    int iT2 = rs3Var.t();
                    rs3 rs3Var5 = new rs3();
                    if (list.size() > 1) {
                        int iMax = Math.max(0, (int) c74.a(f54Var.b((xt3) list.get(1)).e().doubleValue()));
                        if (iMax > 0) {
                            for (int i2 = iA; i2 < Math.min(iT2, iA + iMax); i2++) {
                                rs3Var5.B(rs3Var5.t(), rs3Var.u(iA));
                                rs3Var.A(iA);
                            }
                        }
                        if (list.size() > 2) {
                            for (int i3 = 2; i3 < list.size(); i3++) {
                                xt3 xt3VarB3 = f54Var.b((xt3) list.get(i3));
                                if (xt3VarB3 instanceof zs3) {
                                    py1.a("Failed to parse elements to add");
                                    return null;
                                }
                                rs3Var.z((iA + i3) - 2, xt3VarB3);
                            }
                        }
                    } else {
                        while (iA < iT2) {
                            rs3Var5.B(rs3Var5.t(), rs3Var.u(iA));
                            rs3Var.B(iA, null);
                            iA++;
                        }
                    }
                    return rs3Var5;
                }
                break;
            case -678635926:
                if (str.equals("forEach")) {
                    c74.h("forEach", 1, list);
                    xt3 xt3VarB4 = f54Var.b((xt3) list.get(0));
                    if (!(xt3VarB4 instanceof vt3)) {
                        py1.a("Callback should be a method");
                        return null;
                    }
                    if (rs3Var.s() == 0) {
                        return xt3.d;
                    }
                    b(rs3Var, f54Var, (vt3) xt3VarB4, null, null);
                    return xt3.d;
                }
                break;
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    c74.j("lastIndexOf", 2, list);
                    xt3 xt3VarB5 = xt3.d;
                    if (!list.isEmpty()) {
                        xt3VarB5 = f54Var.b((xt3) list.get(0));
                    }
                    int iT3 = rs3Var.t() - 1;
                    if (list.size() > 1) {
                        xt3 xt3VarB6 = f54Var.b((xt3) list.get(1));
                        dT = Double.isNaN(xt3VarB6.e().doubleValue()) ? rs3Var.t() - 1 : c74.a(xt3VarB6.e().doubleValue());
                        if (dT < 0.0d) {
                            dT += (double) rs3Var.t();
                        }
                    } else {
                        dT = iT3;
                    }
                    if (dT < 0.0d) {
                        return new dt3(dValueOf);
                    }
                    for (int iMin = (int) Math.min(rs3Var.t(), dT); iMin >= 0; iMin--) {
                        if (rs3Var.C(iMin) && c74.l(rs3Var.u(iMin), xt3VarB5)) {
                            return new dt3(Double.valueOf(iMin));
                        }
                    }
                    return new dt3(dValueOf);
                }
                break;
            case -277637751:
                if (str.equals("unshift")) {
                    if (!list.isEmpty()) {
                        rs3 rs3Var6 = new rs3();
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            xt3 xt3VarB7 = f54Var.b((xt3) it2.next());
                            if (xt3VarB7 instanceof zs3) {
                                xu.a("Argument evaluation failed");
                                return null;
                            }
                            rs3Var6.B(rs3Var6.t(), xt3VarB7);
                        }
                        int iT4 = rs3Var6.t();
                        Iterator itW3 = rs3Var.w();
                        while (itW3.hasNext()) {
                            Integer num2 = (Integer) itW3.next();
                            rs3Var6.B(num2.intValue() + iT4, rs3Var.u(num2.intValue()));
                        }
                        rs3Var.y();
                        Iterator itW4 = rs3Var6.w();
                        while (itW4.hasNext()) {
                            Integer num3 = (Integer) itW4.next();
                            rs3Var.B(num3.intValue(), rs3Var6.u(num3.intValue()));
                        }
                    }
                    return new dt3(Double.valueOf(rs3Var.t()));
                }
                break;
            case 107868:
                if (str.equals("map")) {
                    c74.h("map", 1, list);
                    xt3 xt3VarB8 = f54Var.b((xt3) list.get(0));
                    if (xt3VarB8 instanceof vt3) {
                        return rs3Var.t() == 0 ? new rs3() : b(rs3Var, f54Var, (vt3) xt3VarB8, null, null);
                    }
                    py1.a("Callback should be a method");
                    return null;
                }
                break;
            case 111185:
                if (str.equals("pop")) {
                    c74.h("pop", 0, list);
                    int iT5 = rs3Var.t();
                    if (iT5 == 0) {
                        return xt3.d;
                    }
                    int i4 = iT5 - 1;
                    xt3 xt3VarU = rs3Var.u(i4);
                    rs3Var.A(i4);
                    return xt3VarU;
                }
                break;
            case 3267882:
                if (str.equals("join")) {
                    c74.j("join", 1, list);
                    if (rs3Var.t() == 0) {
                        return xt3.l;
                    }
                    if (!list.isEmpty()) {
                        xt3 xt3VarB9 = f54Var.b((xt3) list.get(0));
                        strF = ((xt3VarB9 instanceof tt3) || (xt3VarB9 instanceof fu3)) ? "" : xt3VarB9.f();
                    }
                    return new eu3(rs3Var.v(strF));
                }
                break;
            case 3452698:
                if (str.equals("push")) {
                    if (!list.isEmpty()) {
                        Iterator it3 = list.iterator();
                        while (it3.hasNext()) {
                            rs3Var.B(rs3Var.t(), f54Var.b((xt3) it3.next()));
                        }
                    }
                    return new dt3(Double.valueOf(rs3Var.t()));
                }
                break;
            case 3536116:
                if (str.equals("some")) {
                    c74.h("some", 1, list);
                    xt3 xt3VarB10 = f54Var.b((xt3) list.get(0));
                    if (!(xt3VarB10 instanceof gt3)) {
                        py1.a("Callback should be a method");
                        return null;
                    }
                    if (rs3Var.t() == 0) {
                        return xt3.k;
                    }
                    gt3 gt3Var2 = (gt3) xt3VarB10;
                    Iterator itW5 = rs3Var.w();
                    while (itW5.hasNext()) {
                        int iIntValue = ((Integer) itW5.next()).intValue();
                        if (rs3Var.C(iIntValue) && gt3Var2.a(f54Var, Arrays.asList(rs3Var.u(iIntValue), new dt3(Double.valueOf(iIntValue)), rs3Var)).g().booleanValue()) {
                            return xt3.j;
                        }
                    }
                    return xt3.k;
                }
                break;
            case 3536286:
                if (str.equals("sort")) {
                    c74.j("sort", 1, list);
                    if (rs3Var.t() >= 2) {
                        List listX = rs3Var.x();
                        if (!list.isEmpty()) {
                            xt3 xt3VarB11 = f54Var.b((xt3) list.get(0));
                            if (!(xt3VarB11 instanceof gt3)) {
                                py1.a("Comparator should be a method");
                                return null;
                            }
                            gt3Var = (gt3) xt3VarB11;
                        }
                        Collections.sort(listX, new fv3(gt3Var, f54Var));
                        rs3Var.y();
                        Iterator it4 = listX.iterator();
                        while (it4.hasNext()) {
                            rs3Var.B(i, (xt3) it4.next());
                            i++;
                        }
                    }
                    return rs3Var;
                }
                break;
            case 96891675:
                if (str.equals("every")) {
                    c74.h("every", 1, list);
                    xt3 xt3VarB12 = f54Var.b((xt3) list.get(0));
                    if (!(xt3VarB12 instanceof vt3)) {
                        py1.a("Callback should be a method");
                        return null;
                    }
                    if (rs3Var.t() == 0) {
                        return xt3.j;
                    }
                    return b(rs3Var, f54Var, (vt3) xt3VarB12, Boolean.FALSE, Boolean.TRUE).t() != rs3Var.t() ? xt3.k : xt3.j;
                }
                break;
            case 109407362:
                if (str.equals("shift")) {
                    c74.h("shift", 0, list);
                    if (rs3Var.t() == 0) {
                        return xt3.d;
                    }
                    xt3 xt3VarU2 = rs3Var.u(0);
                    rs3Var.A(0);
                    return xt3VarU2;
                }
                break;
            case 109526418:
                if (str.equals("slice")) {
                    c74.j("slice", 2, list);
                    if (list.isEmpty()) {
                        return rs3Var.c();
                    }
                    double dT3 = rs3Var.t();
                    double dA = c74.a(f54Var.b((xt3) list.get(0)).e().doubleValue());
                    double dMax = dA < 0.0d ? Math.max(dA + dT3, 0.0d) : Math.min(dA, dT3);
                    if (list.size() == 2) {
                        double dA2 = c74.a(f54Var.b((xt3) list.get(1)).e().doubleValue());
                        dT3 = dA2 < 0.0d ? Math.max(dT3 + dA2, 0.0d) : Math.min(dT3, dA2);
                    }
                    rs3 rs3Var7 = new rs3();
                    for (int i5 = (int) dMax; i5 < dT3; i5++) {
                        rs3Var7.B(rs3Var7.t(), rs3Var.u(i5));
                    }
                    return rs3Var7;
                }
                break;
            case 965561430:
                if (str.equals("reduceRight")) {
                    return c(rs3Var, f54Var, list, false);
                }
                break;
            case 1099846370:
                if (str.equals("reverse")) {
                    c74.h("reverse", 0, list);
                    int iT6 = rs3Var.t();
                    if (iT6 != 0) {
                        while (i < iT6 / 2) {
                            if (rs3Var.C(i)) {
                                xt3 xt3VarU3 = rs3Var.u(i);
                                rs3Var.B(i, null);
                                int i6 = (iT6 - 1) - i;
                                if (rs3Var.C(i6)) {
                                    rs3Var.B(i, rs3Var.u(i6));
                                }
                                rs3Var.B(i6, xt3VarU3);
                            }
                            i++;
                        }
                    }
                    return rs3Var;
                }
                break;
            case 1943291465:
                if (str.equals("indexOf")) {
                    c74.j("indexOf", 2, list);
                    xt3 xt3VarB13 = xt3.d;
                    if (!list.isEmpty()) {
                        xt3VarB13 = f54Var.b((xt3) list.get(0));
                    }
                    if (list.size() > 1) {
                        double dA3 = c74.a(f54Var.b((xt3) list.get(1)).e().doubleValue());
                        if (dA3 >= rs3Var.t()) {
                            return new dt3(dValueOf);
                        }
                        dT2 = dA3 < 0.0d ? ((double) rs3Var.t()) + dA3 : dA3;
                    }
                    Iterator itW6 = rs3Var.w();
                    while (itW6.hasNext()) {
                        int iIntValue2 = ((Integer) itW6.next()).intValue();
                        double d = iIntValue2;
                        if (d >= dT2 && c74.l(rs3Var.u(iIntValue2), xt3VarB13)) {
                            return new dt3(Double.valueOf(d));
                        }
                    }
                    return new dt3(dValueOf);
                }
                break;
        }
        py1.a("Command not supported");
        return null;
    }

    public static rs3 b(rs3 rs3Var, f54 f54Var, gt3 gt3Var, Boolean bool, Boolean bool2) {
        rs3 rs3Var2 = new rs3();
        Iterator itW = rs3Var.w();
        while (itW.hasNext()) {
            int iIntValue = ((Integer) itW.next()).intValue();
            if (rs3Var.C(iIntValue)) {
                xt3 xt3VarA = gt3Var.a(f54Var, Arrays.asList(rs3Var.u(iIntValue), new dt3(Double.valueOf(iIntValue)), rs3Var));
                if (xt3VarA.g().equals(bool)) {
                    break;
                }
                if (bool2 == null || xt3VarA.g().equals(bool2)) {
                    rs3Var2.B(iIntValue, xt3VarA);
                }
            }
        }
        return rs3Var2;
    }

    public static xt3 c(rs3 rs3Var, f54 f54Var, List list, boolean z) {
        xt3 xt3VarA;
        c74.i("reduce", 1, list);
        c74.j("reduce", 2, list);
        xt3 xt3VarB = f54Var.b((xt3) list.get(0));
        if (!(xt3VarB instanceof gt3)) {
            py1.a("Callback should be a method");
            return null;
        }
        if (list.size() == 2) {
            xt3VarA = f54Var.b((xt3) list.get(1));
            if (xt3VarA instanceof zs3) {
                py1.a("Failed to parse initial value");
                return null;
            }
        } else {
            if (rs3Var.t() == 0) {
                xu.a("Empty array with no initial value error");
                return null;
            }
            xt3VarA = null;
        }
        gt3 gt3Var = (gt3) xt3VarB;
        int iT = rs3Var.t();
        int i = z ? 0 : iT - 1;
        int i2 = z ? iT - 1 : 0;
        int i3 = true == z ? 1 : -1;
        if (xt3VarA == null) {
            xt3VarA = rs3Var.u(i);
            i += i3;
        }
        while ((i2 - i) * i3 >= 0) {
            if (rs3Var.C(i)) {
                xt3VarA = gt3Var.a(f54Var, Arrays.asList(xt3VarA, rs3Var.u(i), new dt3(Double.valueOf(i)), rs3Var));
                if (xt3VarA instanceof zs3) {
                    xu.a("Reduce operation failed");
                    return null;
                }
                i += i3;
            } else {
                i += i3;
            }
        }
        return xt3VarA;
    }
}
