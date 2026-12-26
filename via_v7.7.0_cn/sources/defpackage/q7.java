package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class q7 {
    public static volatile tj a;

    public static boolean a(tj tjVar) {
        if (tjVar == null) {
            di2.a("defaultChecker == null");
            return false;
        }
        tj tjVar2 = a;
        try {
            return tjVar2 == null ? tjVar.a() : tjVar2.a();
        } catch (Throwable th) {
            throw hx0.a(th);
        }
    }
}
