package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ck4 implements bk4 {
    public static final o94 a;
    public static final o94 b;
    public static final o94 c;

    static {
        c94 c94VarA = new c94(n84.a("com.google.android.gms.measurement")).a();
        a = c94VarA.d("measurement.id.lifecycle.app_in_background_parameter", 0L);
        b = c94VarA.f("measurement.lifecycle.app_backgrounded_tracking", true);
        c = c94VarA.f("measurement.lifecycle.app_in_background_parameter", false);
    }

    @Override // defpackage.bk4
    public final boolean zza() {
        return ((Boolean) c.b()).booleanValue();
    }
}
