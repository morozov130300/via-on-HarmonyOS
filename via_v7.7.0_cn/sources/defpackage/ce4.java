package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ce4 {
    public static final yd4 a = new ae4();
    public static final yd4 b;

    static {
        yd4 yd4Var = null;
        try {
            yd4Var = (yd4) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = yd4Var;
    }

    public static yd4 a() {
        yd4 yd4Var = b;
        if (yd4Var != null) {
            return yd4Var;
        }
        xu.a("Protobuf runtime is not correctly loaded.");
        return null;
    }

    public static yd4 b() {
        return a;
    }
}
