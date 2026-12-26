package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class jk4 implements ik4 {
    public static final o94 a;
    public static final o94 b;

    static {
        c94 c94VarA = new c94(n84.a("com.google.android.gms.measurement")).b().a();
        a = c94VarA.f("measurement.collection.client.log_target_api_version", true);
        b = c94VarA.f("measurement.collection.service.log_target_api_version", true);
    }

    @Override // defpackage.ik4
    public final boolean a() {
        return ((Boolean) a.b()).booleanValue();
    }

    @Override // defpackage.ik4
    public final boolean b() {
        return ((Boolean) b.b()).booleanValue();
    }

    @Override // defpackage.ik4
    public final boolean zza() {
        return true;
    }
}
