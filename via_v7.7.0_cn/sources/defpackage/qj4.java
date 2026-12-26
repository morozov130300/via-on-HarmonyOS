package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class qj4 implements pj4 {
    public static final o94 a;
    public static final o94 b;
    public static final o94 c;
    public static final o94 d;

    static {
        c94 c94VarA = new c94(n84.a("com.google.android.gms.measurement")).b().a();
        a = c94VarA.f("measurement.client.global_params", true);
        b = c94VarA.f("measurement.service.global_params_in_payload", true);
        c = c94VarA.f("measurement.service.clear_global_params_on_uninstall", true);
        d = c94VarA.f("measurement.service.global_params", true);
    }

    @Override // defpackage.pj4
    public final boolean a() {
        return ((Boolean) c.b()).booleanValue();
    }

    @Override // defpackage.pj4
    public final boolean zza() {
        return true;
    }
}
