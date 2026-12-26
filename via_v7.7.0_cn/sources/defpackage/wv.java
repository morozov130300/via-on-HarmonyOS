package defpackage;

import okhttp3.Protocol;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class wv implements sh1 {
    public wv(uh1 uh1Var) {
    }

    public static hb1 b(hb1 hb1Var, hb1 hb1Var2) {
        hb1.a aVar = new hb1.a();
        int i = hb1Var.i();
        for (int i2 = 0; i2 < i; i2++) {
            String strE = hb1Var.e(i2);
            String strJ = hb1Var.j(i2);
            if ((!"Warning".equalsIgnoreCase(strE) || !strJ.startsWith("1")) && (c(strE) || !d(strE) || hb1Var2.c(strE) == null)) {
                th1.a.b(aVar, strE, strJ);
            }
        }
        int i3 = hb1Var2.i();
        for (int i4 = 0; i4 < i3; i4++) {
            String strE2 = hb1Var2.e(i4);
            if (!c(strE2) && d(strE2)) {
                th1.a.b(aVar, strE2, hb1Var2.j(i4));
            }
        }
        return aVar.d();
    }

    public static boolean c(String str) {
        return "Content-Length".equalsIgnoreCase(str) || "Content-Encoding".equalsIgnoreCase(str) || "Content-Type".equalsIgnoreCase(str);
    }

    public static boolean d(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    public static oh2 e(oh2 oh2Var) {
        return (oh2Var == null || oh2Var.a() == null) ? oh2Var : oh2Var.l().b(null).c();
    }

    @Override // defpackage.sh1
    public oh2 a(sh1.a aVar) {
        yv yvVarC = new yv.a(System.currentTimeMillis(), aVar.e(), null).c();
        yg2 yg2Var = yvVarC.a;
        oh2 oh2Var = yvVarC.b;
        if (yg2Var == null && oh2Var == null) {
            return new oh2.a().p(aVar.e()).n(Protocol.HTTP_1_1).g(504).k("Unsatisfiable Request (only-if-cached)").b(fl3.c).q(-1L).o(System.currentTimeMillis()).c();
        }
        if (yg2Var == null) {
            return oh2Var.l().d(e(oh2Var)).c();
        }
        oh2 oh2VarC = aVar.c(yg2Var);
        if (oh2Var != null) {
            if (oh2VarC.d() == 304) {
                oh2Var.l().j(b(oh2Var.h(), oh2VarC.h())).q(oh2VarC.p()).o(oh2VarC.n()).d(e(oh2Var)).l(e(oh2VarC)).c();
                oh2VarC.a().close();
                throw null;
            }
            fl3.g(oh2Var.a());
        }
        return oh2VarC.l().d(e(oh2Var)).l(e(oh2VarC)).c();
    }
}
