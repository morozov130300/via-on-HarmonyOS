package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class el4 implements dl4 {
    public static final o94 a;
    public static final o94 b;
    public static final o94 c;
    public static final o94 d;

    static {
        c94 c94VarA = new c94(n84.a("com.google.android.gms.measurement")).b().a();
        a = c94VarA.f("measurement.collection.enable_session_stitching_token.client.dev", true);
        b = c94VarA.f("measurement.collection.enable_session_stitching_token.first_open_fix", true);
        c = c94VarA.f("measurement.session_stitching_token_enabled", false);
        d = c94VarA.f("measurement.link_sst_to_sid", true);
    }

    @Override // defpackage.dl4
    public final boolean a() {
        return ((Boolean) a.b()).booleanValue();
    }

    @Override // defpackage.dl4
    public final boolean b() {
        return ((Boolean) b.b()).booleanValue();
    }

    @Override // defpackage.dl4
    public final boolean c() {
        return ((Boolean) c.b()).booleanValue();
    }

    @Override // defpackage.dl4
    public final boolean d() {
        return ((Boolean) d.b()).booleanValue();
    }

    @Override // defpackage.dl4
    public final boolean zza() {
        return true;
    }
}
