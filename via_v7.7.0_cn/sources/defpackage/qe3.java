package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class qe3 {
    public static final int a = ub2.L0;

    public static void a(pe3 pe3Var, int i) {
        if (pe3Var == null) {
            return;
        }
        b(pe3Var, pe3Var.getContext().getString(i));
    }

    public static void b(pe3 pe3Var, String str) {
        if (pe3Var == null) {
            return;
        }
        pe3Var.setId(a);
        pe3Var.setTitle(str);
        pe3Var.q(mb2.u, dc2.W5);
    }
}
