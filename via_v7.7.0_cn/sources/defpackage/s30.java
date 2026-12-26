package defpackage;

import com.launchdarkly.eventsource.ReadyState;
import com.launchdarkly.eventsource.UnsuccessfulResponseException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class s30 {
    public static final bs1 d = bs1.d("application/json; charset=utf-8");
    public final oy1 a;
    public com.launchdarkly.eventsource.a b;
    public mp1 c = null;

    public s30() {
        oy1.b bVar = new oy1.b();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.a = bVar.e(30L, timeUnit).l(30L, timeUnit).p(60L, timeUnit).c();
    }

    public boolean c() {
        com.launchdarkly.eventsource.a aVar = this.b;
        boolean z = false;
        if (aVar != null) {
            z = aVar.m() == ReadyState.CONNECTING;
            this.b.close();
            this.b = null;
        }
        return z;
    }

    public nx d(g30 g30Var, String str, List list) {
        return e(g30Var, str, list, null);
    }

    public nx e(g30 g30Var, String str, List list, List list2) {
        String strK = null;
        if (i(g30Var)) {
            py1.a("Invalid backend");
            return null;
        }
        oh2 oh2VarA = this.a.v(g(g30Var, str, list, false, list2)).a();
        try {
            if (oh2VarA.d() == 200 && oh2VarA.a() != null) {
                nx nxVarA = nx.a(oh2VarA.a().k());
                oh2VarA.close();
                return nxVarA;
            }
            if (oh2VarA.a() != null) {
                strK = oh2VarA.a().k();
            }
            throw new UnsuccessfulResponseException(oh2VarA.d(), strK);
        } catch (Throwable th) {
            if (oh2VarA == null) {
                throw th;
            }
            try {
                oh2VarA.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public void f(g30 g30Var, String str, List list, List list2, sx sxVar) {
        j(g30Var, str, list, list2, sxVar);
    }

    public final yg2 g(g30 g30Var, String str, List list, boolean z, List list2) {
        String strA;
        String strI = g30Var.i();
        if (!strI.endsWith("/chat/completions")) {
            strI = strI.charAt(strI.length() + (-1)) == '/' ? strI.concat("chat/completions") : strI.concat("/chat/completions");
        }
        String str2 = strI;
        try {
            strA = new qx(str, list, z, 0.5d, list2).a();
        } catch (Exception e) {
            he3.j(e);
            strA = "";
        }
        return new yg2.a().i(str2).c("Authorization", "Bearer " + g30Var.e()).f(zg2.d(d, strA)).b();
    }

    public mp1 h() {
        mp1 mp1Var = this.c;
        if (mp1Var != null) {
            return mp1Var;
        }
        b bVar = new b();
        this.c = bVar;
        return bVar;
    }

    public final boolean i(g30 g30Var) {
        if (g30Var == null) {
            return true;
        }
        sj3 sj3Var = sj3.a;
        if ((!sj3Var.u(g30Var.i()) && !sj3Var.m(g30Var.i())) || g30Var.e() == null || g30Var.e().isEmpty()) {
            return true;
        }
        int length = g30Var.e().length();
        for (int i = 0; i < length; i++) {
            char cCharAt = g30Var.e().charAt(i);
            if ((cCharAt <= 31 && cCharAt != '\t') || cCharAt >= 127) {
                return true;
            }
        }
        return false;
    }

    public final void j(g30 g30Var, String str, List list, List list2, sx sxVar) {
        if (i(g30Var)) {
            sxVar.a(rx.a(104, new IllegalArgumentException("Invalid backend")));
            return;
        }
        yg2 yg2VarG = g(g30Var, str, list, true, list2);
        com.launchdarkly.eventsource.a aVar = this.b;
        if (aVar != null) {
            aVar.close();
        }
        com.launchdarkly.eventsource.a aVarR = new com.launchdarkly.eventsource.a.d(new a(sxVar), yg2VarG.h()).q(yg2VarG.a()).v(yg2VarG.d()).x(yg2VarG.f()).s(this.a).w(h()).r();
        this.b = aVarR;
        aVarR.u();
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements pw0 {
        public px a;
        public boolean b = false;
        public String c = null;
        public long d;
        public final /* synthetic */ sx e;

        public a(sx sxVar) {
            this.e = sxVar;
        }

        @Override // defpackage.pw0
        public void c(String str, is1 is1Var) {
            String strA = is1Var.a();
            if (strA.equals("[DONE]")) {
                this.b = true;
                this.e.a(rx.k(this.a, this.c));
                s30.this.b.close();
                s30.this.b = null;
                return;
            }
            if (strA.isEmpty()) {
                return;
            }
            try {
                ox oxVarA = ox.a(strA);
                if (oxVarA.c().isEmpty()) {
                    return;
                }
                px pxVarB = ((mx) oxVarA.c().get(0)).b();
                String strC = ((mx) oxVarA.c().get(0)).c();
                if (strC != null && !strC.isEmpty()) {
                    this.c = strC;
                }
                if (this.a == null) {
                    px pxVar = new px();
                    this.a = pxVar;
                    pxVar.h(pxVarB.d());
                }
                if (pxVarB.b() != null) {
                    if (this.a.b() == null) {
                        this.a.f("");
                    }
                    this.a.f(this.a.b() + pxVarB.b());
                }
                if (pxVarB.c() != null) {
                    if (this.a.c() == null) {
                        this.a.g("");
                    }
                    this.a.g(this.a.c() + pxVarB.c());
                }
                if (pxVarB.e() != null) {
                    if (this.a.e() == null) {
                        this.a.j(new ArrayList());
                    }
                    List listE = this.a.e();
                    for (tx txVar : pxVarB.e()) {
                        if (listE.size() <= txVar.d()) {
                            tx txVar2 = new tx();
                            txVar2.g(txVar.d());
                            txVar2.f("");
                            txVar2.h("function");
                            txVar2.e(new ux("", ""));
                            listE.add(txVar2);
                        }
                        tx txVar3 = (tx) listE.get(txVar.d());
                        if (txVar.c() != null) {
                            txVar3.f(txVar3.c() + txVar.c());
                        }
                        if (txVar.b() != null) {
                            if (txVar.b().c() != null) {
                                txVar3.b().e(txVar3.b().c() + txVar.b().c());
                            }
                            if (txVar.b().b() != null) {
                                txVar3.b().d(txVar3.b().b() + txVar.b().b());
                            }
                        }
                    }
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.d > 50) {
                    this.d = jCurrentTimeMillis;
                    this.e.a(rx.l(this.a));
                }
            } catch (Exception e) {
                he3.j(e);
                if (s30.this.b == null) {
                    return;
                }
                this.b = true;
                this.e.a(rx.b(this.a, this.c, e));
                s30.this.b.close();
                s30.this.b = null;
            }
        }

        @Override // defpackage.pw0
        public void d() {
            if (this.b) {
                return;
            }
            this.e.a(rx.b(this.a, this.c, null));
        }

        @Override // defpackage.pw0
        public void onError(Throwable th) {
            if (s30.this.b == null) {
                return;
            }
            this.b = true;
            he3.j(th);
            this.e.a(rx.b(this.a, this.c, th));
            s30.this.b.close();
            s30.this.b = null;
        }

        @Override // defpackage.pw0
        public void a(String str) {
        }

        @Override // defpackage.pw0
        public void b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements mp1 {
        public b() {
        }

        @Override // defpackage.mp1
        public void d(String str) {
            he3.i(str, new Object[0]);
        }

        @Override // defpackage.mp1
        public void c(String str) {
        }

        @Override // defpackage.mp1
        public void b(String str, Object obj) {
        }

        @Override // defpackage.mp1
        public void a(String str, Object obj, Object obj2) {
        }
    }
}
