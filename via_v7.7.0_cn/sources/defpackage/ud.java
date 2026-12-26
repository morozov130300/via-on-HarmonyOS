package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ud extends n {
    public final td a = new td();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class a extends o {
        @Override // defpackage.sd
        public yd a(r22 r22Var, hr1 hr1Var) {
            int iD = r22Var.d();
            if (!ud.k(r22Var, iD)) {
                return yd.c();
            }
            int iF = r22Var.f() + r22Var.b();
            int i = iF + 1;
            if (s22.i(r22Var.c(), iD + 1)) {
                i = iF + 2;
            }
            return yd.d(new ud()).a(i);
        }
    }

    public static boolean k(r22 r22Var, int i) {
        CharSequence charSequenceC = r22Var.c();
        return r22Var.b() < s22.a && i < charSequenceC.length() && charSequenceC.charAt(i) == '>';
    }

    @Override // defpackage.n, defpackage.rd
    public boolean a() {
        return true;
    }

    @Override // defpackage.rd
    public md b(r22 r22Var) {
        int iD = r22Var.d();
        if (!k(r22Var, iD)) {
            return md.d();
        }
        int iF = r22Var.f() + r22Var.b();
        int i = iF + 1;
        if (s22.i(r22Var.c(), iD + 1)) {
            i = iF + 2;
        }
        return md.a(i);
    }

    @Override // defpackage.n, defpackage.rd
    public boolean f(kd kdVar) {
        return true;
    }

    @Override // defpackage.rd
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public td g() {
        return this.a;
    }
}
