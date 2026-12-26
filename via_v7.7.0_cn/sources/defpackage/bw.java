package defpackage;

import java.net.ProtocolException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class bw implements sh1 {
    public final boolean a;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a extends v41 {
        public long e;

        public a(d03 d03Var) {
            super(d03Var);
        }

        @Override // defpackage.v41, defpackage.d03
        public void M(okio.a aVar, long j) {
            super.M(aVar, j);
            this.e += j;
        }
    }

    public bw(boolean z) {
        this.a = z;
    }

    @Override // defpackage.sh1
    public oh2 a(sh1.a aVar) throws ProtocolException {
        af2 af2Var = (af2) aVar;
        ge1 ge1VarI = af2Var.i();
        z43 z43VarK = af2Var.k();
        ze2 ze2Var = (ze2) af2Var.g();
        yg2 yg2VarE = af2Var.e();
        long jCurrentTimeMillis = System.currentTimeMillis();
        af2Var.h().o(af2Var.f());
        ge1VarI.d(yg2VarE);
        af2Var.h().n(af2Var.f(), yg2VarE);
        oh2.a aVarC = null;
        if (ne1.a(yg2VarE.f()) && yg2VarE.a() != null) {
            if ("100-continue".equalsIgnoreCase(yg2VarE.c("Expect"))) {
                ge1VarI.e();
                af2Var.h().s(af2Var.f());
                aVarC = ge1VarI.c(true);
            }
            if (aVarC == null) {
                af2Var.h().m(af2Var.f());
                a aVar2 = new a(ge1VarI.b(yg2VarE, yg2VarE.a().a()));
                dv dvVarB = ry1.b(aVar2);
                yg2VarE.a().g(dvVarB);
                dvVarB.close();
                af2Var.h().l(af2Var.f(), aVar2.e);
            } else if (!ze2Var.n()) {
                z43VarK.j();
            }
        }
        ge1VarI.a();
        if (aVarC == null) {
            af2Var.h().s(af2Var.f());
            aVarC = ge1VarI.c(false);
        }
        oh2 oh2VarC = aVarC.p(yg2VarE).h(z43VarK.d().k()).q(jCurrentTimeMillis).o(System.currentTimeMillis()).c();
        int iD = oh2VarC.d();
        if (iD == 100) {
            oh2VarC = ge1VarI.c(false).p(yg2VarE).h(z43VarK.d().k()).q(jCurrentTimeMillis).o(System.currentTimeMillis()).c();
            iD = oh2VarC.d();
        }
        af2Var.h().r(af2Var.f(), oh2VarC);
        oh2 oh2VarC2 = (this.a && iD == 101) ? oh2VarC.l().b(fl3.c).c() : oh2VarC.l().b(ge1VarI.f(oh2VarC)).c();
        if ("close".equalsIgnoreCase(oh2VarC2.o().c("Connection")) || "close".equalsIgnoreCase(oh2VarC2.f("Connection"))) {
            z43VarK.j();
        }
        if ((iD != 204 && iD != 205) || oh2VarC2.a().e() <= 0) {
            return oh2VarC2;
        }
        throw new ProtocolException("HTTP " + iD + " had non-zero Content-Length: " + oh2VarC2.a().e());
    }
}
