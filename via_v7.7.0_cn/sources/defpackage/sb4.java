package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class sb4 extends st3 {
    public final /* synthetic */ tc4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sb4(tc4 tc4Var, x64 x64Var) {
        super(x64Var);
        this.e = tc4Var;
    }

    @Override // defpackage.st3
    public final void c() {
        tc4 tc4Var = this.e;
        tc4Var.h();
        if (tc4Var.z()) {
            tc4Var.a.d().v().a("Inactivity, disconnecting from the service");
            tc4Var.Q();
        }
    }
}
