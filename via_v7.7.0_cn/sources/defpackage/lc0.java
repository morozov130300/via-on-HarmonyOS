package defpackage;

import android.content.Context;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class lc0 {
    public static final b90 c = new b90();
    public static final String d = d("hts/cahyiseot-agolai.o/1frlglgc/aclg", "tp:/rsltcrprsp.ogepscmv/ieo/eaybtho");
    public static final String e = d("AzSBpY4F0rHiHFdinTvM", "IayrSTFL9eJ69YeSUO2");
    public static final of3 f = new of3() { // from class: kc0
        @Override // defpackage.of3
        public final Object apply(Object obj) {
            return lc0.c.G((s80) obj).getBytes(Charset.forName("UTF-8"));
        }
    };
    public final ug2 a;
    public final of3 b;

    public lc0(ug2 ug2Var, of3 of3Var) {
        this.a = ug2Var;
        this.b = of3Var;
    }

    public static lc0 b(Context context, zw2 zw2Var, dz1 dz1Var) {
        pg3.f(context);
        lg3 lg3VarG = pg3.c().g(new tv(d, e));
        zv0 zv0VarB = zv0.b("json");
        of3 of3Var = f;
        return new lc0(new ug2(lg3VarG.a("FIREBASE_CRASHLYTICS_REPORT", s80.class, zv0VarB, of3Var), zw2Var.b(), dz1Var), of3Var);
    }

    public static String d(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            py1.a("Invalid input received");
            return null;
        }
        StringBuilder sb = new StringBuilder(str.length() + str2.length());
        for (int i = 0; i < str.length(); i++) {
            sb.append(str.charAt(i));
            if (str2.length() > i) {
                sb.append(str2.charAt(i));
            }
        }
        return sb.toString();
    }

    public xb3 c(h90 h90Var, boolean z) {
        return this.a.i(h90Var, z).a();
    }
}
