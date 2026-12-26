package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class kb3 {
    public static kb3 a;

    public static kb3 a() {
        kb3 kb3Var = a;
        if (kb3Var != null) {
            return kb3Var;
        }
        kb3 kb3Var2 = new kb3();
        a = kb3Var2;
        return kb3Var2;
    }

    public static jb3 c() {
        return a().b();
    }

    public final jb3 b() {
        return sg1.m();
    }
}
