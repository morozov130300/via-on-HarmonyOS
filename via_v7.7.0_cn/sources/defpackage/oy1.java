package defpackage;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import okhttp3.Protocol;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class oy1 implements Cloneable {
    public static final List K = fl3.u(Protocol.HTTP_2, Protocol.HTTP_1_1);
    public static final List L = fl3.u(okhttp3.a.h, okhttp3.a.j);
    public final c20 A;
    public final ck0 B;
    public final boolean C;
    public final boolean D;
    public final boolean E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public final int J;
    public final sj0 c;
    public final Proxy e;
    public final List m;
    public final List n;
    public final List o;
    public final List p;
    public final sw0.c q;
    public final ProxySelector r;
    public final y20 s;
    public final SocketFactory t;
    public final SSLSocketFactory u;
    public final bx v;
    public final HostnameVerifier w;
    public final cx x;
    public final m7 y;
    public final m7 z;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends th1 {
        @Override // defpackage.th1
        public void a(hb1.a aVar, String str) {
            aVar.b(str);
        }

        @Override // defpackage.th1
        public void b(hb1.a aVar, String str, String str2) {
            aVar.c(str, str2);
        }

        @Override // defpackage.th1
        public void c(okhttp3.a aVar, SSLSocket sSLSocket, boolean z) {
            aVar.a(sSLSocket, z);
        }

        @Override // defpackage.th1
        public int d(oh2.a aVar) {
            return aVar.c;
        }

        @Override // defpackage.th1
        public boolean e(c20 c20Var, ze2 ze2Var) {
            return c20Var.b(ze2Var);
        }

        @Override // defpackage.th1
        public Socket f(c20 c20Var, w2 w2Var, z43 z43Var) {
            return c20Var.c(w2Var, z43Var);
        }

        @Override // defpackage.th1
        public boolean g(w2 w2Var, w2 w2Var2) {
            return w2Var.d(w2Var2);
        }

        @Override // defpackage.th1
        public ze2 h(c20 c20Var, w2 w2Var, z43 z43Var, ei2 ei2Var) {
            return c20Var.e(w2Var, z43Var, ei2Var);
        }

        @Override // defpackage.th1
        public void i(c20 c20Var, ze2 ze2Var) {
            c20Var.g(ze2Var);
        }

        @Override // defpackage.th1
        public fi2 j(c20 c20Var) {
            return c20Var.e;
        }

        @Override // defpackage.th1
        public IOException k(aw awVar, IOException iOException) {
            return ((ye2) awVar).i(iOException);
        }
    }

    static {
        th1.a = new a();
    }

    public oy1(b bVar) {
        boolean z;
        bx bxVar;
        this.c = bVar.a;
        this.e = bVar.b;
        this.m = bVar.c;
        List list = bVar.d;
        this.n = list;
        this.o = fl3.t(bVar.e);
        this.p = fl3.t(bVar.f);
        this.q = bVar.g;
        this.r = bVar.h;
        this.s = bVar.i;
        this.t = bVar.j;
        Iterator it = list.iterator();
        loop0: while (true) {
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                } else {
                    z = z || ((okhttp3.a) it.next()).d();
                }
            }
        }
        SSLSocketFactory sSLSocketFactory = bVar.k;
        if (sSLSocketFactory == null && z) {
            X509TrustManager x509TrustManagerC = fl3.C();
            SSLSocketFactory sSLSocketFactoryW = w(x509TrustManagerC);
            this.u = sSLSocketFactoryW;
            bx bxVarB = bx.b(x509TrustManagerC);
            this.v = bxVarB;
            bxVar = bxVarB;
            sSLSocketFactory = sSLSocketFactoryW;
        } else {
            this.u = sSLSocketFactory;
            bxVar = bVar.l;
            this.v = bxVar;
        }
        if (sSLSocketFactory != null) {
            r62.j().f(sSLSocketFactory);
        }
        this.w = bVar.m;
        this.x = bVar.n.e(bxVar);
        this.y = bVar.o;
        this.z = bVar.p;
        this.A = bVar.q;
        this.B = bVar.r;
        this.C = bVar.s;
        this.D = bVar.t;
        this.E = bVar.u;
        this.F = bVar.v;
        this.G = bVar.w;
        this.H = bVar.x;
        this.I = bVar.y;
        this.J = bVar.z;
        if (this.o.contains(null)) {
            ny1.a("Null interceptor: ", this.o);
            throw null;
        }
        if (this.p.contains(null)) {
            ny1.a("Null network interceptor: ", this.p);
            throw null;
        }
    }

    public static SSLSocketFactory w(X509TrustManager x509TrustManager) {
        try {
            SSLContext sSLContextK = r62.j().k();
            sSLContextK.init(null, new TrustManager[]{x509TrustManager}, null);
            return sSLContextK.getSocketFactory();
        } catch (GeneralSecurityException e) {
            throw fl3.b("No System TLS", e);
        }
    }

    public m7 A() {
        return this.y;
    }

    public ProxySelector B() {
        return this.r;
    }

    public int C() {
        return this.H;
    }

    public boolean D() {
        return this.E;
    }

    public SocketFactory E() {
        return this.t;
    }

    public SSLSocketFactory F() {
        return this.u;
    }

    public int G() {
        return this.I;
    }

    public m7 c() {
        return this.z;
    }

    public int f() {
        return this.F;
    }

    public cx g() {
        return this.x;
    }

    public int h() {
        return this.G;
    }

    public c20 i() {
        return this.A;
    }

    public List j() {
        return this.n;
    }

    public y20 k() {
        return this.s;
    }

    public sj0 l() {
        return this.c;
    }

    public ck0 m() {
        return this.B;
    }

    public sw0.c n() {
        return this.q;
    }

    public boolean o() {
        return this.D;
    }

    public boolean p() {
        return this.C;
    }

    public HostnameVerifier q() {
        return this.w;
    }

    public List r() {
        return this.o;
    }

    public uh1 s() {
        return null;
    }

    public List t() {
        return this.p;
    }

    public b u() {
        return new b(this);
    }

    public aw v(yg2 yg2Var) {
        return ye2.h(this, yg2Var, false);
    }

    public int x() {
        return this.J;
    }

    public List y() {
        return this.m;
    }

    public Proxy z() {
        return this.e;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b {
        public sj0 a;
        public Proxy b;
        public List c;
        public List d;
        public final List e;
        public final List f;
        public sw0.c g;
        public ProxySelector h;
        public y20 i;
        public SocketFactory j;
        public SSLSocketFactory k;
        public bx l;
        public HostnameVerifier m;
        public cx n;
        public m7 o;
        public m7 p;
        public c20 q;
        public ck0 r;
        public boolean s;
        public boolean t;
        public boolean u;
        public int v;
        public int w;
        public int x;
        public int y;
        public int z;

        public b(oy1 oy1Var) {
            ArrayList arrayList = new ArrayList();
            this.e = arrayList;
            ArrayList arrayList2 = new ArrayList();
            this.f = arrayList2;
            this.a = oy1Var.c;
            this.b = oy1Var.e;
            this.c = oy1Var.m;
            this.d = oy1Var.n;
            arrayList.addAll(oy1Var.o);
            arrayList2.addAll(oy1Var.p);
            this.g = oy1Var.q;
            this.h = oy1Var.r;
            this.i = oy1Var.s;
            this.j = oy1Var.t;
            this.k = oy1Var.u;
            this.l = oy1Var.v;
            this.m = oy1Var.w;
            this.n = oy1Var.x;
            this.o = oy1Var.y;
            this.p = oy1Var.z;
            this.q = oy1Var.A;
            this.r = oy1Var.B;
            this.s = oy1Var.C;
            this.t = oy1Var.D;
            this.u = oy1Var.E;
            this.v = oy1Var.F;
            this.w = oy1Var.G;
            this.x = oy1Var.H;
            this.y = oy1Var.I;
            this.z = oy1Var.J;
        }

        public b a(sh1 sh1Var) {
            if (sh1Var != null) {
                this.e.add(sh1Var);
                return this;
            }
            py1.a("interceptor == null");
            return null;
        }

        public b b(sh1 sh1Var) {
            if (sh1Var != null) {
                this.f.add(sh1Var);
                return this;
            }
            py1.a("interceptor == null");
            return null;
        }

        public oy1 c() {
            return new oy1(this);
        }

        public b d(long j, TimeUnit timeUnit) {
            this.v = fl3.e("timeout", j, timeUnit);
            return this;
        }

        public b e(long j, TimeUnit timeUnit) {
            this.w = fl3.e("timeout", j, timeUnit);
            return this;
        }

        public b f(Duration duration) {
            this.w = fl3.e("timeout", duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        public b g(c20 c20Var) {
            if (c20Var != null) {
                this.q = c20Var;
                return this;
            }
            di2.a("connectionPool == null");
            return null;
        }

        public b h(boolean z) {
            this.t = z;
            return this;
        }

        public b i(HostnameVerifier hostnameVerifier) {
            if (hostnameVerifier != null) {
                this.m = hostnameVerifier;
                return this;
            }
            di2.a("hostnameVerifier == null");
            return null;
        }

        public b j(Proxy proxy) {
            this.b = proxy;
            return this;
        }

        public b k(m7 m7Var) {
            if (m7Var != null) {
                this.o = m7Var;
                return this;
            }
            di2.a("proxyAuthenticator == null");
            return null;
        }

        public b l(long j, TimeUnit timeUnit) {
            this.x = fl3.e("timeout", j, timeUnit);
            return this;
        }

        public b m(Duration duration) {
            this.x = fl3.e("timeout", duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        public b n(boolean z) {
            this.u = z;
            return this;
        }

        public b o(SSLSocketFactory sSLSocketFactory, X509TrustManager x509TrustManager) {
            if (sSLSocketFactory == null) {
                di2.a("sslSocketFactory == null");
                return null;
            }
            if (x509TrustManager == null) {
                di2.a("trustManager == null");
                return null;
            }
            this.k = sSLSocketFactory;
            this.l = bx.b(x509TrustManager);
            return this;
        }

        public b p(long j, TimeUnit timeUnit) {
            this.y = fl3.e("timeout", j, timeUnit);
            return this;
        }

        public b q(Duration duration) {
            this.y = fl3.e("timeout", duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        public b() {
            this.e = new ArrayList();
            this.f = new ArrayList();
            this.a = new sj0();
            this.c = oy1.K;
            this.d = oy1.L;
            this.g = sw0.k(sw0.a);
            ProxySelector proxySelector = ProxySelector.getDefault();
            this.h = proxySelector;
            if (proxySelector == null) {
                this.h = new xv1();
            }
            this.i = y20.a;
            this.j = SocketFactory.getDefault();
            this.m = my1.a;
            this.n = cx.c;
            m7 m7Var = m7.a;
            this.o = m7Var;
            this.p = m7Var;
            this.q = new c20();
            this.r = ck0.a;
            this.s = true;
            this.t = true;
            this.u = true;
            this.v = 0;
            this.w = 10000;
            this.x = 10000;
            this.y = 10000;
            this.z = 0;
        }
    }
}
