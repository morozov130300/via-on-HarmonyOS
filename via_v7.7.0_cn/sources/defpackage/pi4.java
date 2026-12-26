package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class pi4 implements oi4 {
    public static final o94 a;
    public static final o94 b;
    public static final o94 c;

    static {
        c94 c94VarA = new c94(n84.a("com.google.android.gms.measurement")).b().a();
        a = c94VarA.f("measurement.collection.event_safelist", true);
        b = c94VarA.f("measurement.service.store_null_safelist", true);
        c = c94VarA.f("measurement.service.store_safelist", true);
    }

    @Override // defpackage.oi4
    public final boolean a() {
        return ((Boolean) b.b()).booleanValue();
    }

    @Override // defpackage.oi4
    public final boolean b() {
        return ((Boolean) c.b()).booleanValue();
    }

    @Override // defpackage.oi4
    public final boolean zza() {
        return true;
    }
}
