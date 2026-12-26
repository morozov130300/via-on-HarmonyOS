package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ej4 implements xi4 {
    public static final o94 a;
    public static final o94 b;
    public static final o94 c;
    public static final o94 d;

    static {
        c94 c94VarA = new c94(n84.a("com.google.android.gms.measurement")).a();
        a = c94VarA.f("measurement.service.audience.fix_skip_audience_with_failed_filters", true);
        b = c94VarA.f("measurement.audience.refresh_event_count_filters_timestamp", false);
        c = c94VarA.f("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", false);
        d = c94VarA.f("measurement.audience.use_bundle_timestamp_for_event_count_filters", false);
    }

    @Override // defpackage.xi4
    public final boolean a() {
        return ((Boolean) b.b()).booleanValue();
    }

    @Override // defpackage.xi4
    public final boolean b() {
        return ((Boolean) c.b()).booleanValue();
    }

    @Override // defpackage.xi4
    public final boolean c() {
        return ((Boolean) d.b()).booleanValue();
    }

    @Override // defpackage.xi4
    public final boolean zza() {
        return true;
    }
}
