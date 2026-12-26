package defpackage;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class fu1 {
    public static fu1 b;
    public final HashMap a = new HashMap();

    public static fu1 c() {
        fu1 fu1Var = b;
        if (fu1Var != null) {
            return fu1Var;
        }
        fu1 fu1Var2 = new fu1();
        b = fu1Var2;
        return fu1Var2;
    }

    public boolean a(int i, int i2, String str, boolean z, boolean z2) {
        eu1 eu1VarE = e(i);
        eu1VarE.a(i2, str, z, z2);
        return !eu1VarE.e();
    }

    public void b(int i) {
        e(i).b();
    }

    public List d(int i, boolean z, int i2) {
        return e(i).c(z, i2);
    }

    public final eu1 e(int i) {
        eu1 eu1Var = (eu1) this.a.get(Integer.valueOf(i));
        if (eu1Var != null) {
            return eu1Var;
        }
        eu1 eu1Var2 = new eu1();
        this.a.put(Integer.valueOf(i), eu1Var2);
        return eu1Var2;
    }

    public boolean f(int i) {
        return !e(i).d();
    }

    public boolean g(int i) {
        return !e(i).e();
    }

    public void h(int i, int i2) {
        e(i).f(i2);
    }

    public void i(int i, int i2, String str) {
        eu1 eu1VarE = e(i);
        eu1VarE.b();
        eu1VarE.h(i2);
        eu1VarE.g(p13.a.c(str));
    }
}
