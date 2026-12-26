package defpackage;

import com.google.android.gms.internal.measurement.g0;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class le4 implements og4 {
    public static final le4 a = new le4();

    public static le4 c() {
        return a;
    }

    @Override // defpackage.og4
    public final ng4 a(Class cls) {
        if (!g0.class.isAssignableFrom(cls)) {
            py1.a("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            return (ng4) g0.n(cls.asSubclass(g0.class)).C(3, null, null);
        } catch (Exception e) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
        }
    }

    @Override // defpackage.og4
    public final boolean b(Class cls) {
        return g0.class.isAssignableFrom(cls);
    }
}
