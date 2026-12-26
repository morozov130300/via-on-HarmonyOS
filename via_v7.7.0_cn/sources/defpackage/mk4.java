package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class mk4 implements lk4 {
    public static final o94 a;
    public static final o94 b;
    public static final o94 c;
    public static final o94 d;
    public static final o94 e;

    static {
        c94 c94VarA = new c94(n84.a("com.google.android.gms.measurement")).a();
        a = c94VarA.f("measurement.test.boolean_flag", false);
        b = c94VarA.c("measurement.test.double_flag", -3.0d);
        c = c94VarA.d("measurement.test.int_flag", -2L);
        d = c94VarA.d("measurement.test.long_flag", -1L);
        e = c94VarA.e("measurement.test.string_flag", "---");
    }

    @Override // defpackage.lk4
    public final long a() {
        return ((Long) c.b()).longValue();
    }

    @Override // defpackage.lk4
    public final long b() {
        return ((Long) d.b()).longValue();
    }

    @Override // defpackage.lk4
    public final String c() {
        return (String) e.b();
    }

    @Override // defpackage.lk4
    public final boolean d() {
        return ((Boolean) a.b()).booleanValue();
    }

    @Override // defpackage.lk4
    public final double zza() {
        return ((Double) b.b()).doubleValue();
    }
}
