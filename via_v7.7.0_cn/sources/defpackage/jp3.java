package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class jp3 implements p82 {
    public final s82 a;
    public final r82 b;

    public jp3(s82 s82Var, r82 r82Var) {
        this.a = s82Var;
        this.b = r82Var;
    }

    @Override // defpackage.p82
    public void a() {
        so3 so3Var = new so3(0);
        so3 so3Var2 = new so3(96495257);
        so3Var.E(this.a.getBoolean("adblockplus", so3Var2.g()));
        so3Var.T(this.a.getBoolean("locationaccess", so3Var2.u()));
        so3Var.S(this.a.getBoolean("java", so3Var2.t()));
        so3Var.P(!this.a.getBoolean("blockimages", !so3Var2.q()));
        so3Var.Q(this.a.getBoolean("imageswitch", so3Var2.r()));
        so3Var.R(this.a.getBoolean("incognitoMode", so3Var2.s()));
        so3Var.L(this.a.getBoolean("donottrack", so3Var2.m()));
        so3Var.O(this.a.getBoolean("smartback", so3Var2.p()));
        so3Var.N(!this.a.getBoolean("ignoresecondarysslerror", !so3Var2.o()));
        so3Var.K(this.a.getBoolean("requestdesktopsite", so3Var2.l()));
        so3Var.d0(this.a.getBoolean("webpagedebug", so3Var2.C()));
        so3Var.I(true);
        so3Var.a0(!this.a.getBoolean("3rdcookies", so3Var2.z()));
        so3Var.F(this.a.getBoolean("blockpopup", so3Var2.h()));
        this.b.T1(so3Var);
        he3.a("upgrade web settings flag done, result: %s", Long.toBinaryString(so3Var.a()));
    }

    @Override // defpackage.p82
    public int b() {
        return 3;
    }
}
