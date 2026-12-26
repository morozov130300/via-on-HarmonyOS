package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ak implements sh1 {
    public final y20 a;

    public ak(y20 y20Var) {
        this.a = y20Var;
    }

    @Override // defpackage.sh1
    public oh2 a(sh1.a aVar) {
        yg2 yg2VarE = aVar.e();
        yg2.a aVarG = yg2VarE.g();
        zg2 zg2VarA = yg2VarE.a();
        if (zg2VarA != null) {
            bs1 bs1VarB = zg2VarA.b();
            if (bs1VarB != null) {
                aVarG.c("Content-Type", bs1VarB.toString());
            }
            long jA = zg2VarA.a();
            if (jA != -1) {
                aVarG.c("Content-Length", Long.toString(jA));
                aVarG.g("Transfer-Encoding");
            } else {
                aVarG.c("Transfer-Encoding", "chunked");
                aVarG.g("Content-Length");
            }
        }
        boolean z = false;
        if (yg2VarE.c("Host") == null) {
            aVarG.c("Host", fl3.s(yg2VarE.h(), false));
        }
        if (yg2VarE.c("Connection") == null) {
            aVarG.c("Connection", "Keep-Alive");
        }
        if (yg2VarE.c("Accept-Encoding") == null && yg2VarE.c("Range") == null) {
            aVarG.c("Accept-Encoding", "gzip");
            z = true;
        }
        List listB = this.a.b(yg2VarE.h());
        if (!listB.isEmpty()) {
            aVarG.c("Cookie", b(listB));
        }
        if (yg2VarE.c("User-Agent") == null) {
            aVarG.c("User-Agent", yl3.a());
        }
        oh2 oh2VarC = aVar.c(aVarG.b());
        le1.e(this.a, yg2VarE.h(), oh2VarC.h());
        oh2.a aVarP = oh2VarC.l().p(yg2VarE);
        if (z && "gzip".equalsIgnoreCase(oh2VarC.f("Content-Encoding")) && le1.c(oh2VarC)) {
            ua1 ua1Var = new ua1(oh2VarC.a().j());
            aVarP.j(oh2VarC.h().g().e("Content-Encoding").e("Content-Length").d());
            aVarP.b(new bf2(oh2VarC.f("Content-Type"), -1L, ry1.c(ua1Var)));
        }
        return aVarP.c();
    }

    public final String b(List list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append("; ");
            }
            x20 x20Var = (x20) list.get(i);
            sb.append(x20Var.c());
            sb.append('=');
            sb.append(x20Var.k());
        }
        return sb.toString();
    }
}
