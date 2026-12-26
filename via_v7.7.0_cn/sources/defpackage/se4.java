package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class se4 extends rt3 {
    public final hs3 e;

    public se4(hs3 hs3Var) {
        this.e = hs3Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.rt3, defpackage.xt3
    public final xt3 n(String str, f54 f54Var, List list) {
        switch (str.hashCode()) {
            case 21624207:
                if (str.equals("getEventName")) {
                    c74.h("getEventName", 0, list);
                    return new eu3(this.e.b().d());
                }
                break;
            case 45521504:
                if (str.equals("getTimestamp")) {
                    c74.h("getTimestamp", 0, list);
                    return new dt3(Double.valueOf(this.e.b().a()));
                }
                break;
            case 146575578:
                if (str.equals("getParamValue")) {
                    c74.h("getParamValue", 1, list);
                    return i94.b(this.e.b().c(f54Var.b((xt3) list.get(0)).f()));
                }
                break;
            case 700587132:
                if (str.equals("getParams")) {
                    c74.h("getParams", 0, list);
                    Map mapE = this.e.b().e();
                    rt3 rt3Var = new rt3();
                    for (String str2 : mapE.keySet()) {
                        rt3Var.p(str2, i94.b(mapE.get(str2)));
                    }
                    return rt3Var;
                }
                break;
            case 920706790:
                if (str.equals("setParamValue")) {
                    c74.h("setParamValue", 2, list);
                    String strF = f54Var.b((xt3) list.get(0)).f();
                    xt3 xt3VarB = f54Var.b((xt3) list.get(1));
                    this.e.b().g(strF, c74.f(xt3VarB));
                    return xt3VarB;
                }
                break;
            case 1570616835:
                if (str.equals("setEventName")) {
                    c74.h("setEventName", 1, list);
                    xt3 xt3VarB2 = f54Var.b((xt3) list.get(0));
                    if (xt3.d.equals(xt3VarB2) || xt3.f.equals(xt3VarB2)) {
                        py1.a("Illegal event name");
                        return null;
                    }
                    this.e.b().f(xt3VarB2.f());
                    return new eu3(xt3VarB2.f());
                }
                break;
        }
        return super.n(str, f54Var, list);
    }
}
