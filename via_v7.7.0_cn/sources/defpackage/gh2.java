package defpackage;

import java.net.Proxy;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class gh2 {
    public static String a(yg2 yg2Var, Proxy.Type type) {
        StringBuilder sb = new StringBuilder();
        sb.append(yg2Var.f());
        sb.append(' ');
        if (b(yg2Var, type)) {
            sb.append(yg2Var.h());
        } else {
            sb.append(c(yg2Var.h()));
        }
        sb.append(" HTTP/1.1");
        return sb.toString();
    }

    public static boolean b(yg2 yg2Var, Proxy.Type type) {
        return !yg2Var.e() && type == Proxy.Type.HTTP;
    }

    public static String c(te1 te1Var) {
        String strG = te1Var.g();
        String strI = te1Var.i();
        if (strI == null) {
            return strG;
        }
        return strG + '?' + strI;
    }
}
