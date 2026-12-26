package defpackage;

import android.content.Context;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ng0 {
    public static final String a;
    public static final String b;
    public static final String c;

    static {
        String string = UUID.randomUUID().toString();
        a = string;
        String str = "via-translation-" + UUID.randomUUID();
        b = str;
        c = "function(message,receive){message.action='translationSettings';var sent=JSON.parse(window.via.call('" + string + "',JSON.stringify(message)))===true;if(sent)window.addEventListener('" + str + "',receive,{once:true});return sent;}";
    }

    public static String a() {
        return rf3.a.f().replace("\"via:translator:standalone\"", c);
    }

    public static jb3 b() {
        return kb3.c();
    }

    public static boolean c() {
        tl2 tl2VarB = b().b();
        tq2 tq2VarR = tl2VarB.r("fa6f3153b591e06fbf0170d935ad0afe");
        return tq2VarR != null ? tq2VarR.j() : tl2VarB.t(-99);
    }

    public static void d(boolean z, boolean z2) {
        tl2 tl2VarB = b().b();
        tq2 tq2VarR = tl2VarB.r("fa6f3153b591e06fbf0170d935ad0afe");
        if (tq2VarR != null) {
            if (z2) {
                return;
            }
            tl2VarB.l(tq2VarR.e(), z);
        } else {
            if (tl2VarB.v(-99, z) || !z) {
                return;
            }
            final d8 d8Var = d8.a;
            il2 il2VarE = il2.e(d8Var.b(), null);
            if (il2VarE == null) {
                return;
            }
            il2VarE.g(-99);
            tl2VarB.C(il2VarE, d8Var.c(), new l73() { // from class: kg0
                @Override // defpackage.l73
                public final Object get() {
                    return d8Var.a();
                }
            });
        }
    }

    public static void e(boolean z) {
        tl2 tl2VarB = b().b();
        if (tl2VarB.v(-102, z) || !z) {
            return;
        }
        final am1 am1Var = am1.a;
        il2 il2VarE = il2.e(am1Var.b(), null);
        if (il2VarE != null) {
            il2VarE.g(-102);
            tl2VarB.C(il2VarE, am1Var.c(), new l73() { // from class: lg0
                @Override // defpackage.l73
                public final Object get() {
                    return am1Var.a();
                }
            });
        }
    }

    public static void f(Context context, boolean z) {
        tl2 tl2VarB = b().b();
        if (tl2VarB.v(-101, z) || !z) {
            return;
        }
        rf3 rf3Var = rf3.a;
        il2 il2VarE = il2.e(rf3Var.g(), null);
        if (il2VarE == null) {
            return;
        }
        il2VarE.a().A("434ac3d1c485c21999283f07f207746d");
        il2VarE.a().y(hg3.b(context));
        il2VarE.g(-101);
        tl2VarB.C(il2VarE, (rf3Var.h() - 27) + c.length(), new l73() { // from class: mg0
            @Override // defpackage.l73
            public final Object get() {
                return ng0.a();
            }
        });
    }
}
