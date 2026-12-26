package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class yf4 extends ag4 {
    public /* synthetic */ yf4(xf4 xf4Var) {
        super(null);
    }

    @Override // defpackage.ag4
    public final void a(Object obj, long j) {
        ((lf4) rh4.k(obj, j)).a();
    }

    @Override // defpackage.ag4
    public final void b(Object obj, Object obj2, long j) {
        lf4 lf4VarJ = (lf4) rh4.k(obj, j);
        lf4 lf4Var = (lf4) rh4.k(obj2, j);
        int size = lf4VarJ.size();
        int size2 = lf4Var.size();
        if (size > 0 && size2 > 0) {
            if (!lf4VarJ.b()) {
                lf4VarJ = lf4VarJ.j(size2 + size);
            }
            lf4VarJ.addAll(lf4Var);
        }
        if (size > 0) {
            lf4Var = lf4VarJ;
        }
        rh4.x(obj, j, lf4Var);
    }
}
