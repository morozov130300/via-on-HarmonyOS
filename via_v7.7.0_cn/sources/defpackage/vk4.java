package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class vk4 implements uk4 {
    public static final o94 a;
    public static final o94 b;
    public static final o94 c;
    public static final o94 d;
    public static final o94 e;
    public static final o94 f;
    public static final o94 g;
    public static final o94 h;
    public static final o94 i;
    public static final o94 j;
    public static final o94 k;
    public static final o94 l;
    public static final o94 m;
    public static final o94 n;

    static {
        c94 c94VarA = new c94(n84.a("com.google.android.gms.measurement")).b().a();
        a = c94VarA.f("measurement.redaction.app_instance_id", true);
        b = c94VarA.f("measurement.redaction.client_ephemeral_aiid_generation", true);
        c = c94VarA.f("measurement.redaction.config_redacted_fields", true);
        d = c94VarA.f("measurement.redaction.device_info", true);
        e = c94VarA.f("measurement.redaction.e_tag", true);
        f = c94VarA.f("measurement.redaction.enhanced_uid", true);
        g = c94VarA.f("measurement.redaction.populate_ephemeral_app_instance_id", true);
        h = c94VarA.f("measurement.redaction.google_signals", true);
        i = c94VarA.f("measurement.redaction.no_aiid_in_config_request", true);
        j = c94VarA.f("measurement.redaction.retain_major_os_version", true);
        k = c94VarA.f("measurement.redaction.scion_payload_generator", true);
        l = c94VarA.f("measurement.redaction.upload_redacted_fields", true);
        m = c94VarA.f("measurement.redaction.upload_subdomain_override", true);
        n = c94VarA.f("measurement.redaction.user_id", true);
    }

    @Override // defpackage.uk4
    public final boolean a() {
        return ((Boolean) k.b()).booleanValue();
    }

    @Override // defpackage.uk4
    public final boolean zza() {
        return ((Boolean) j.b()).booleanValue();
    }
}
