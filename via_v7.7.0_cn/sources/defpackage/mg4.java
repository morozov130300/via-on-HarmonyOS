package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class mg4 {
    public static final lg4 a;
    public static final lg4 b;

    static {
        lg4 lg4Var = null;
        try {
            lg4Var = (lg4) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = lg4Var;
        b = new lg4();
    }

    public static lg4 a() {
        return a;
    }

    public static lg4 b() {
        return b;
    }
}
