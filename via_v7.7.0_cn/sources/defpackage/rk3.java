package defpackage;

import androidx.lifecycle.LiveData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import mark.via.common.rx.AutoDisposeViewModel;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class rk3 extends AutoDisposeViewModel {
    public final lk f;
    public final o03 g;
    public final r82 h;
    public final wt1 i = new wt1();
    public final wt1 j = new wt1();

    public rk3(lk lkVar, o03 o03Var, r82 r82Var) {
        this.f = lkVar;
        this.g = o03Var;
        this.h = r82Var;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void l(String str, rw2 rw2Var) {
        String strA = t23.a(str);
        List listO = o();
        if (listO == null || strA == null || strA.isEmpty() || rw2Var == null) {
            return;
        }
        xt1 xt1VarJ = this.g.j(strA);
        xt1VarJ.P(true);
        xt1VarJ.a0(rw2Var.d());
        if (rw2Var.d() == -999) {
            xt1VarJ.N(rw2Var.a());
        }
        s23 s23VarD = s23.d(strA, rw2Var);
        s23VarD.i(xt1VarJ.c(null));
        listO.remove(s23VarD);
        listO.add(s23VarD);
        Collections.sort(listO);
        this.j.m(listO);
        this.g.e(strA, xt1VarJ);
    }

    public List m() {
        return this.f.v().c(1);
    }

    public rw2 n() {
        return (rw2) this.i.e();
    }

    public List o() {
        return (List) this.j.e();
    }

    public LiveData p() {
        return this.j;
    }

    public rw2 q(String str) {
        return r(str, n());
    }

    public rw2 r(String str, rw2 rw2Var) {
        if (str != null && !str.isEmpty()) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            List<s23> listO = o();
            if (listO != null && !listO.isEmpty()) {
                for (s23 s23Var : listO) {
                    if (lowerCase.equals(s23Var.h())) {
                        return s23Var.j();
                    }
                }
            }
        }
        return rw2Var;
    }

    public LiveData s() {
        return this.i;
    }

    public void t(List list) {
        ArrayList arrayList = new ArrayList(list);
        arrayList.addAll(this.f.v().c(1));
        int iH0 = this.h.h0();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            rw2 rw2Var = (rw2) obj;
            if (rw2Var.d() == iH0) {
                this.i.m(rw2Var);
                break;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (String str : this.g.k()) {
            g03 g03VarG = this.g.g(str);
            if (g03VarG != null && g03VarG.s() && g03VarG.j() != -1000) {
                String strC = g03VarG.c(null);
                if (g03VarG.j() != -999) {
                    int size2 = arrayList.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        rw2 rw2Var2 = (rw2) obj2;
                        if (rw2Var2.d() == g03VarG.j()) {
                            s23 s23VarD = s23.d(str, rw2Var2);
                            s23VarD.i(strC);
                            arrayList2.add(s23VarD);
                            break;
                        }
                    }
                } else {
                    arrayList2.add(new s23(str, -999, strC, strC));
                }
            }
        }
        this.j.m(arrayList2);
    }

    public void u(String str) {
        String strA = t23.a(str);
        List listO = o();
        if (listO == null || strA == null || strA.isEmpty() || !listO.remove(new s23(strA))) {
            return;
        }
        this.j.m(listO);
        xt1 xt1VarJ = this.g.j(strA);
        xt1VarJ.a0(-1000);
        boolean zR = xt1VarJ.r();
        o03 o03Var = this.g;
        if (zR) {
            o03Var.b(strA);
        } else {
            o03Var.e(strA, xt1VarJ);
        }
    }
}
