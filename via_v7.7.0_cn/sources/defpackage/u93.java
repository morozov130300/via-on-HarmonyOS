package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class u93 implements ty {
    public static u93 a;

    public static u93 b() {
        u93 u93Var = a;
        if (u93Var != null) {
            return u93Var;
        }
        u93 u93Var2 = new u93();
        a = u93Var2;
        return u93Var2;
    }

    @Override // defpackage.ty
    public long a() {
        return System.currentTimeMillis();
    }
}
