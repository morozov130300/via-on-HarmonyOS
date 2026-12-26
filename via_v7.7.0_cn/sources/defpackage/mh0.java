package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class mh0 implements cc3 {
    @Override // defpackage.cc3
    public bc3 a(rl0 rl0Var) {
        we0 we0VarF = we0.f();
        if (rl0Var.t() != null && rl0Var.t().startsWith("file:")) {
            return new f11(rl0Var, we0VarF.a(), we0VarF.b(), we0VarF.c());
        }
        if (nc0.f(rl0Var.t())) {
            return new lh0(we0VarF.e(), rl0Var, we0VarF.a(), we0VarF.b(), we0VarF.d(), we0VarF.c());
        }
        return nc0.e(rl0Var.t()) ? new jc0(rl0Var, we0VarF.b(), we0VarF.c()) : new tv0();
    }

    @Override // defpackage.cc3
    public bc3 b(rl0 rl0Var) {
        we0 we0VarF = we0.f();
        if (rl0Var.t() != null && rl0Var.t().startsWith("file:")) {
            return new f11(rl0Var, null, we0VarF.b(), new rv0());
        }
        if (nc0.f(rl0Var.t())) {
            return new lh0(we0VarF.e(), rl0Var, null, we0VarF.b(), we0VarF.d(), new rv0(), true);
        }
        return nc0.e(rl0Var.t()) ? new jc0(rl0Var, we0VarF.b(), new rv0()) : new tv0();
    }
}
