package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class p7 {

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements u7 {
        public final /* synthetic */ p00 a;

        /* JADX INFO: renamed from: p7$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class C0048a implements q00 {
            public final /* synthetic */ g00 a;

            public C0048a(g00 g00Var) {
                this.a = g00Var;
            }

            @Override // defpackage.q00
            public wj0 b(h1 h1Var, l20 l20Var) {
                return new t7(this.a, a.this.a).b(h1Var, l20Var);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class b implements as1 {
            public final /* synthetic */ pr1 c;

            public b(pr1 pr1Var) {
                this.c = pr1Var;
            }

            @Override // defpackage.as1
            public wj0 a(l20 l20Var, l20 l20Var2) {
                return new w7(this.c, a.this.a).a(l20Var, l20Var2);
            }

            @Override // defpackage.as1
            public wj0 b(l20 l20Var) {
                return new w7(this.c, a.this.a).b(l20Var);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class c implements ax1 {
            public final /* synthetic */ iw1 c;

            public c(iw1 iw1Var) {
                this.c = iw1Var;
            }

            @Override // defpackage.ax1
            public wj0 a(l20 l20Var, l20 l20Var2) {
                return new autodispose2.b(this.c, a.this.a).a(l20Var, l20Var2);
            }

            @Override // defpackage.ax1
            public wj0 c(l20 l20Var, l20 l20Var2, h1 h1Var) {
                return new autodispose2.b(this.c, a.this.a).c(l20Var, l20Var2, h1Var);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class d implements c03 {
            public final /* synthetic */ nz2 a;

            public d(nz2 nz2Var) {
                this.a = nz2Var;
            }

            @Override // defpackage.c03
            public wj0 a(l20 l20Var, l20 l20Var2) {
                return new y7(this.a, a.this.a).a(l20Var, l20Var2);
            }

            @Override // defpackage.c03
            public wj0 b(l20 l20Var) {
                return new y7(this.a, a.this.a).b(l20Var);
            }
        }

        public a(p00 p00Var) {
            this.a = p00Var;
        }

        @Override // defpackage.h00
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public q00 d(g00 g00Var) {
            return !x7.c ? new t7(g00Var, this.a) : new C0048a(g00Var);
        }

        @Override // defpackage.qr1
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public as1 c(pr1 pr1Var) {
            return !x7.c ? new w7(pr1Var, this.a) : new b(pr1Var);
        }

        @Override // defpackage.jw1
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public ax1 a(iw1 iw1Var) {
            return !x7.c ? new autodispose2.b(iw1Var, this.a) : new c(iw1Var);
        }

        @Override // defpackage.pz2
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public c03 b(nz2 nz2Var) {
            return !x7.c ? new y7(nz2Var, this.a) : new d(nz2Var);
        }
    }

    public static u7 a(p00 p00Var) {
        z7.a(p00Var, "scope == null");
        return new a(p00Var);
    }

    public static u7 b(fl2 fl2Var) {
        z7.a(fl2Var, "provider == null");
        return a(hl2.b(fl2Var));
    }
}
