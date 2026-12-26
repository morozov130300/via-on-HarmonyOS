package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class oz2 implements p92 {
    public static final Object c = new Object();
    public volatile p92 a;
    public volatile Object b = c;

    public oz2(p92 p92Var) {
        this.a = p92Var;
    }

    public static p92 a(p92 p92Var) {
        return ((p92Var instanceof oz2) || (p92Var instanceof rk0)) ? p92Var : new oz2((p92) e82.a(p92Var));
    }

    @Override // defpackage.p92
    public Object get() {
        Object obj = this.b;
        if (obj != c) {
            return obj;
        }
        p92 p92Var = this.a;
        if (p92Var == null) {
            return this.b;
        }
        Object obj2 = p92Var.get();
        this.b = obj2;
        this.a = null;
        return obj2;
    }
}
