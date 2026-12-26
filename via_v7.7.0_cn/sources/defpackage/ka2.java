package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ka2 {
    public final boolean a;

    public ka2(boolean z) {
        this.a = z;
    }

    public void a(th2[] th2VarArr) {
        if (!this.a || th2VarArr == null || th2VarArr.length < 3) {
            return;
        }
        th2 th2Var = th2VarArr[0];
        th2VarArr[0] = th2VarArr[2];
        th2VarArr[2] = th2Var;
    }
}
