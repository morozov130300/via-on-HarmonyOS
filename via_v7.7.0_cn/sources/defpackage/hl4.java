package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class hl4 implements gl4 {
    public static final o94 a;
    public static final o94 b;
    public static final o94 c;
    public static final o94 d;
    public static final o94 e;
    public static final o94 f;

    static {
        c94 c94VarA = new c94(n84.a("com.google.android.gms.measurement")).b().a();
        a = c94VarA.f("measurement.client.sessions.background_sessions_enabled", true);
        b = c94VarA.f("measurement.client.sessions.enable_fix_background_engagement", false);
        c = c94VarA.f("measurement.client.sessions.immediate_start_enabled_foreground", true);
        d = c94VarA.f("measurement.client.sessions.remove_expired_session_properties_enabled", true);
        e = c94VarA.f("measurement.client.sessions.session_id_enabled", true);
        f = c94VarA.d("measurement.id.client.sessions.enable_fix_background_engagement", 0L);
    }

    @Override // defpackage.gl4
    public final boolean zza() {
        return ((Boolean) b.b()).booleanValue();
    }
}
