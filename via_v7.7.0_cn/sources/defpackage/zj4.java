package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class zj4 implements yj4 {
    public static final o94 a;
    public static final o94 b;
    public static final o94 c;
    public static final o94 d;

    static {
        c94 c94VarA = new c94(n84.a("com.google.android.gms.measurement")).a();
        a = c94VarA.f("measurement.sdk.collection.enable_extend_user_property_size", true);
        b = c94VarA.f("measurement.sdk.collection.last_deep_link_referrer2", true);
        c = c94VarA.f("measurement.sdk.collection.last_deep_link_referrer_campaign2", false);
        d = c94VarA.d("measurement.id.sdk.collection.last_deep_link_referrer2", 0L);
    }

    @Override // defpackage.yj4
    public final boolean zza() {
        return ((Boolean) c.b()).booleanValue();
    }
}
