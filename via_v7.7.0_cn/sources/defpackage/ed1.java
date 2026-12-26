package defpackage;

import android.content.Context;
import android.util.Pair;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ed1 {
    public static /* synthetic */ String c(String str, String str2) {
        return "file://" + str2;
    }

    public static iw1 d(Context context) {
        zc1 zc1VarL = l(context);
        String absolutePath = new File(context.getFilesDir(), "homepage.css").getAbsolutePath();
        return iw1.Q(g(absolutePath, zc1VarL), e(context, new File(context.getFilesDir(), "homepage2.html").getAbsolutePath(), absolutePath, zc1VarL), new mc() { // from class: bd1
            @Override // defpackage.mc
            public final Object apply(Object obj, Object obj2) {
                return ed1.c((String) obj, (String) obj2);
            }
        });
    }

    public static iw1 e(final Context context, final String str, final String str2, final zc1 zc1Var) {
        return iw1.x(new Callable() { // from class: dd1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ed1.h(context, str, str2, zc1Var);
            }
        }).I(tk2.c());
    }

    public static String f(Context context) {
        zc1 zc1VarL = l(context);
        String absolutePath = new File(context.getFilesDir(), "homepage.css").getAbsolutePath();
        String absolutePath2 = new File(context.getFilesDir(), "homepage2.html").getAbsolutePath();
        i(absolutePath, zc1VarL);
        h(context, absolutePath2, absolutePath, zc1VarL);
        return "file://" + absolutePath2;
    }

    public static iw1 g(String str, zc1 zc1Var) {
        return iw1.B(new Pair(zc1Var, str)).C(new n71() { // from class: cd1
            @Override // defpackage.n71
            public final Object apply(Object obj) {
                Pair pair = (Pair) obj;
                return ed1.i((String) pair.second, (zc1) pair.first);
            }
        }).I(tk2.c());
    }

    public static String h(Context context, String str, String str2, zc1 zc1Var) {
        if (!xh3.e().g() && new File(str).exists()) {
            return str;
        }
        List<xc1> listH = sg1.f().h();
        ArrayList arrayList = new ArrayList();
        for (xc1 xc1Var : listH) {
            String strReplaceAll = xc1Var.e().trim().replaceAll("<.*?>", "");
            String strG = xc1Var.g();
            String strE = gl1.a.e(String.valueOf(xc1Var.c()));
            String strK = k(strG);
            ad1 ad1Var = new ad1(strE, strReplaceAll, f53.a(strReplaceAll), if3.n(strG), strK);
            ad1Var.g(strG);
            arrayList.add(ad1Var);
        }
        gd1.a.a(new y3(str), zc1Var, str2, sg1.j().W(), arrayList, context.getString(dc2.r6), context.getString(dc2.L0), context.getString(dc2.rc));
        xh3.e().m(false);
        return str;
    }

    public static String i(String str, zc1 zc1Var) {
        if (!xh3.e().f() && new File(str).exists()) {
            return str;
        }
        gd1.a.b(new y3(str), zc1Var);
        xh3.e().l(false);
        return str;
    }

    public static int j(String str) {
        return m(str) | (-16777216);
    }

    public static String k(String str) {
        return "#" + Integer.toHexString(m(str));
    }

    public static zc1 l(Context context) {
        r82 r82VarJ = sg1.j();
        zc1 zc1Var = new zc1();
        zc1Var.L(r82VarJ.e());
        zc1Var.M(so1.b(context));
        zc1Var.A(r82VarJ.Y());
        zc1Var.C(r82VarJ.d());
        iz0 iz0VarQ2 = r82VarJ.Q2();
        zc1Var.F(iz0VarQ2.d(), iz0VarQ2.b(), iz0VarQ2.c());
        zc1Var.D(iz0VarQ2.e());
        zc1Var.E(iz0VarQ2.f());
        yp1 yp1VarM0 = r82VarJ.m0();
        zc1Var.K(yp1VarM0.e(), yp1VarM0.c(), yp1VarM0.d());
        zc1Var.I(yp1VarM0.b());
        zc1Var.H(yp1VarM0.f());
        zc1Var.J(yp1VarM0.g());
        ur2 ur2VarO2 = r82VarJ.O2();
        zc1Var.O(ur2VarO2.l(), ur2VarO2.a(), ur2VarO2.d(), ur2VarO2.e(), ur2VarO2.c());
        u90 u90VarT = r82VarJ.T();
        zc1Var.N(!u90VarT.e());
        zc1Var.P(u90VarT.d());
        zc1Var.Q(u90VarT.c());
        ka kaVarE2 = r82VarJ.E2();
        zc1Var.G(kaVarE2.c() ? kaVarE2.d() : sn3.y(zc1Var.a()));
        zc1Var.B(r82VarJ.Z());
        return zc1Var;
    }

    public static int m(String str) {
        String strI = uu.I(str);
        String strSubstring = strI.substring(0, 3);
        String strSubstring2 = strI.substring((strI.length() / 2) - 3, strI.length() / 2);
        String strSubstring3 = strI.substring(strI.length() - 3);
        int i = Integer.parseInt(strSubstring, 16) % 128;
        int i2 = Integer.parseInt(strSubstring2, 16) % 128;
        return ((Integer.parseInt(strSubstring3, 16) % 128) + 90) | ((i + 90) << 16) | ((i2 + 90) << 8);
    }
}
