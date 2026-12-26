package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class uq1 {
    public final zq1 a;
    public final f7 b;
    public final f93 c;
    public final cm1 d;
    public final rf1 e;
    public final uf1 f;
    public final xq1 g;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class b {
        public zq1 a;
        public f7 b;
        public f93 c;
        public cm1 d;
        public rf1 e;
        public uf1 f;
        public xq1 g;

        public uq1 h(zq1 zq1Var, xq1 xq1Var) {
            this.a = zq1Var;
            this.g = xq1Var;
            if (this.b == null) {
                this.b = f7.a();
            }
            if (this.c == null) {
                this.c = new g93();
            }
            if (this.d == null) {
                this.d = new dm1();
            }
            if (this.e == null) {
                this.e = rf1.a();
            }
            if (this.f == null) {
                this.f = new vf1();
            }
            return new uq1(this);
        }

        public b i(cm1 cm1Var) {
            this.d = cm1Var;
            return this;
        }
    }

    public uq1(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.d;
        this.e = bVar.e;
        this.f = bVar.f;
        this.g = bVar.g;
    }

    public rf1 a() {
        return this.e;
    }

    public cm1 b() {
        return this.d;
    }

    public xq1 c() {
        return this.g;
    }

    public f93 d() {
        return this.c;
    }

    public zq1 e() {
        return this.a;
    }
}
