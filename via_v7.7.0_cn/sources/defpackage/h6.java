package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class h6 implements ry0 {
    public final y5 a;

    public h6(y5 y5Var) {
        this.a = y5Var;
    }

    public static h6 a(y5 y5Var) {
        return new h6(y5Var);
    }

    public static us2 c(y5 y5Var) {
        return (us2) e82.b(y5Var.j(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // defpackage.p92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public us2 get() {
        return c(this.a);
    }
}
