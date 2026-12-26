package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class oo3 {
    public static final String a(io3 io3Var, String str, String str2) {
        io3Var.getClass();
        str.getClass();
        if (!io3Var.f()) {
            return io3Var.c() ? w3.d(str) : "";
        }
        if (str2 != null) {
            return str2;
        }
        xu.a("Required value was null.");
        return null;
    }
}
