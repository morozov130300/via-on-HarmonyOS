package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class dg4 implements og4 {
    public final og4[] a;

    public dg4(og4... og4VarArr) {
        this.a = og4VarArr;
    }

    @Override // defpackage.og4
    public final ng4 a(Class cls) {
        og4[] og4VarArr = this.a;
        for (int i = 0; i < 2; i++) {
            og4 og4Var = og4VarArr[i];
            if (og4Var.b(cls)) {
                return og4Var.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // defpackage.og4
    public final boolean b(Class cls) {
        og4[] og4VarArr = this.a;
        for (int i = 0; i < 2; i++) {
            if (og4VarArr[i].b(cls)) {
                return true;
            }
        }
        return false;
    }
}
