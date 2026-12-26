package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class br1 {

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends br1 {
        public final /* synthetic */ ar1.b a;
        public final /* synthetic */ uq1 b;

        public a(ar1.b bVar, uq1 uq1Var) {
            this.a = bVar;
            this.b = uq1Var;
        }

        @Override // defpackage.br1
        public ar1 a() {
            return this.a.a(this.b, new og2());
        }
    }

    public static br1 b(ar1.b bVar, uq1 uq1Var) {
        return new a(bVar, uq1Var);
    }

    public abstract ar1 a();
}
