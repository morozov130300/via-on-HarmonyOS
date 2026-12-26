package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class vj {
    public final fc3 a;
    public final int b;
    public final boolean c;
    public final vj d;
    public final hi0 e;
    public boolean f = true;
    public boolean g = false;

    public vj(fc3 fc3Var, int i, vj vjVar, hi0 hi0Var, boolean z) {
        this.a = fc3Var;
        this.b = i;
        this.c = z;
        this.d = vjVar;
        this.e = hi0Var;
    }

    public static vj a(fc3 fc3Var, int i, vj vjVar, hi0 hi0Var) {
        return new vj(fc3Var, i, vjVar, hi0Var, true);
    }

    public static vj b(fc3 fc3Var, int i, vj vjVar, hi0 hi0Var) {
        return new vj(fc3Var, i, vjVar, hi0Var, false);
    }
}
