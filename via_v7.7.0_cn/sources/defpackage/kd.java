package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class kd extends qu1 {
    @Override // defpackage.qu1
    public void j(qu1 qu1Var) {
        if (qu1Var instanceof kd) {
            super.j(qu1Var);
        } else {
            py1.a("Parent of block must also be block (can not be inline)");
        }
    }

    @Override // defpackage.qu1
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public kd f() {
        return (kd) super.f();
    }
}
