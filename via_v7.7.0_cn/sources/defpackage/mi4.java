package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class mi4 implements li4 {
    public static final o94 a;
    public static final o94 b;
    public static final o94 c;
    public static final o94 d;

    static {
        c94 c94VarA = new c94(n84.a("com.google.android.gms.measurement")).a();
        a = c94VarA.f("measurement.client.consent_state_v1", true);
        b = c94VarA.f("measurement.client.3p_consent_state_v1", true);
        c = c94VarA.f("measurement.service.consent_state_v1_W36", true);
        d = c94VarA.d("measurement.service.storage_consent_support_version", 203600L);
    }

    @Override // defpackage.li4
    public final long zza() {
        return ((Long) d.b()).longValue();
    }
}
