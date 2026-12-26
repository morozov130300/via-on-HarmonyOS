package defpackage;

import com.tuyafeng.wormhole.AdMarkingBridge;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class j2 {
    public static final j2 a = new j2();

    public final void a(wp3 wp3Var) {
        if (wp3Var == null) {
            return;
        }
        wp3.a.a(wp3Var, i2.a.b(), null, 2, null);
    }

    public final void b(wp3 wp3Var) {
        if (wp3Var == null) {
            return;
        }
        wp3.a.a(wp3Var, i2.a.d(), null, 2, null);
    }

    public final String c(String str) {
        str.getClass();
        return i2.a.e(s53.C(s53.C(s53.C(s53.C(str, "\\", "\\\\", false, 4, null), "\"", "\\\"", false, 4, null), "\n", "\\n", false, 4, null), "\r", "\\r", false, 4, null));
    }

    public final String d(boolean z) {
        return "window.__setMarkerPreview && window.__setMarkerPreview(" + z + ");";
    }

    public final String e(String str, AdMarkingBridge adMarkingBridge) {
        str.getClass();
        adMarkingBridge.getClass();
        i2 i2Var = i2.a;
        dl3 dl3Var = dl3.a;
        return i2Var.a(dl3Var.o(adMarkingBridge.name()), dl3Var.o(str));
    }

    public final void f(wp3 wp3Var, String str) {
        if (wp3Var == null || str == null || str.length() == 0) {
            return;
        }
        wp3.a.a(wp3Var, c(str), null, 2, null);
    }

    public final void g(wp3 wp3Var, String str) {
        if (wp3Var == null || str == null || str.length() == 0) {
            return;
        }
        wp3.a.a(wp3Var, e(str, AdMarkingBridge.LEGACY), null, 2, null);
    }

    public final void h(wp3 wp3Var) {
        if (wp3Var == null) {
            return;
        }
        wp3.a.a(wp3Var, i2.a.f(), null, 2, null);
    }

    public final void i(wp3 wp3Var) {
        if (wp3Var == null) {
            return;
        }
        wp3.a.a(wp3Var, i2.a.g(), null, 2, null);
    }

    public final void j(wp3 wp3Var, String str) {
        if (wp3Var == null || str == null || str.length() == 0) {
            return;
        }
        wp3.a.a(wp3Var, e(str, AdMarkingBridge.LEGACY), null, 2, null);
        wp3.a.a(wp3Var, i2.a.c(), null, 2, null);
    }
}
