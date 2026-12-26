package defpackage;

import android.content.Context;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class pg3 implements og3 {
    public static volatile qg3 e;
    public final uy a;
    public final uy b;
    public final rk2 c;
    public final ji3 d;

    public pg3(uy uyVar, uy uyVar2, rk2 rk2Var, ji3 ji3Var, ir3 ir3Var) {
        this.a = uyVar;
        this.b = uyVar2;
        this.c = rk2Var;
        this.d = ji3Var;
        ir3Var.c();
    }

    public static pg3 c() {
        qg3 qg3Var = e;
        if (qg3Var != null) {
            return qg3Var.b();
        }
        xu.a("Not initialized!");
        return null;
    }

    public static Set d(yi0 yi0Var) {
        return yi0Var instanceof uv0 ? Collections.unmodifiableSet(((uv0) yi0Var).a()) : Collections.singleton(zv0.b("proto"));
    }

    public static void f(Context context) {
        if (e == null) {
            synchronized (pg3.class) {
                try {
                    if (e == null) {
                        e = qb0.d().a(context).build();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // defpackage.og3
    public void a(ev2 ev2Var, sg3 sg3Var) {
        this.c.a(ev2Var.f().f(ev2Var.c().c()), b(ev2Var), sg3Var);
    }

    public final rw0 b(ev2 ev2Var) {
        return rw0.a().i(this.a.a()).k(this.b.a()).j(ev2Var.g()).h(new vv0(ev2Var.b(), ev2Var.d())).g(ev2Var.c().a()).d();
    }

    public ji3 e() {
        return this.d;
    }

    public lg3 g(yi0 yi0Var) {
        return new mg3(d(yi0Var), kg3.a().b(yi0Var.getName()).c(yi0Var.getExtras()).a(), this);
    }
}
