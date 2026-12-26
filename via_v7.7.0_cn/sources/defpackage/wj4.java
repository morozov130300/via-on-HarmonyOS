package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class wj4 implements vj4 {
    public static final o94 a;
    public static final o94 b;
    public static final o94 c;

    static {
        c94 c94VarA = new c94(n84.a("com.google.android.gms.measurement")).b().a();
        a = c94VarA.f("measurement.item_scoped_custom_parameters.client", true);
        b = c94VarA.f("measurement.item_scoped_custom_parameters.service", false);
        c = c94VarA.d("measurement.id.item_scoped_custom_parameters.service", 0L);
    }

    @Override // defpackage.vj4
    public final boolean a() {
        return ((Boolean) a.b()).booleanValue();
    }

    @Override // defpackage.vj4
    public final boolean b() {
        return ((Boolean) b.b()).booleanValue();
    }

    @Override // defpackage.vj4
    public final boolean zza() {
        return true;
    }
}
