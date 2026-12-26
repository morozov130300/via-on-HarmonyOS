package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class nj4 implements mj4 {
    public static final o94 a;
    public static final o94 b;
    public static final o94 c;

    static {
        c94 c94VarA = new c94(n84.a("com.google.android.gms.measurement")).a();
        a = c94VarA.f("measurement.client.sessions.check_on_reset_and_enable2", true);
        b = c94VarA.f("measurement.client.sessions.check_on_startup", true);
        c = c94VarA.f("measurement.client.sessions.start_session_before_view_screen", true);
    }

    @Override // defpackage.mj4
    public final boolean a() {
        return ((Boolean) a.b()).booleanValue();
    }

    @Override // defpackage.mj4
    public final boolean zza() {
        return true;
    }
}
