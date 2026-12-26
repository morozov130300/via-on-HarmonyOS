package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class tg4 {
    public static final sg4 a;
    public static final sg4 b;

    static {
        sg4 sg4Var = null;
        try {
            sg4Var = (sg4) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = sg4Var;
        b = new sg4();
    }

    public static sg4 a() {
        return a;
    }

    public static sg4 b() {
        return b;
    }
}
