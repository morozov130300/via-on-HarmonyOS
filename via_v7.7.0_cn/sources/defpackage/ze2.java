package defpackage;

import java.io.IOException;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import okhttp3.Protocol;
import okhttp3.a;
import okhttp3.internal.connection.RouteException;
import okhttp3.internal.http2.ErrorCode;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ze2 extends rd1.h implements a20 {
    public final c20 b;
    public final ei2 c;
    public Socket d;
    public Socket e;
    public za1 f;
    public Protocol g;
    public rd1 h;
    public ev i;
    public dv j;
    public boolean k;
    public int l;
    public int m = 1;
    public final List n = new ArrayList();
    public long o = Long.MAX_VALUE;

    public ze2(c20 c20Var, ei2 ei2Var) {
        this.b = c20Var;
        this.c = ei2Var;
    }

    @Override // rd1.h
    public void a(rd1 rd1Var) {
        synchronized (this.b) {
            this.m = rd1Var.j();
        }
    }

    @Override // rd1.h
    public void b(td1 td1Var) {
        td1Var.f(ErrorCode.REFUSED_STREAM);
    }

    public void c() {
        fl3.h(this.d);
    }

    /* JADX WARN: Code duplicated, block: B:60:0x012a  */
    /* JADX WARN: Code duplicated, block: B:61:0x0130  */
    /* JADX WARN: Code duplicated, block: B:63:0x0135  */
    /* JADX WARN: Code duplicated, block: B:81:0x013d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x013d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:? A[LOOP:0: B:73:0x007f->B:85:?, LOOP_END, SYNTHETIC] */
    public void d(int i, int i2, int i3, int i4, boolean z, aw awVar, sw0 sw0Var) {
        aw awVar2;
        sw0 sw0Var2;
        IOException iOException;
        if (this.g != null) {
            xu.a("already connected");
            return;
        }
        List listB = this.c.a().b();
        d20 d20Var = new d20(listB);
        if (this.c.a().k() == null) {
            if (!listB.contains(a.j)) {
                throw new RouteException(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String strL = this.c.a().l().l();
            if (!r62.j().n(strL)) {
                throw new RouteException(new UnknownServiceException("CLEARTEXT communication to " + strL + " not permitted by network security policy"));
            }
        } else if (this.c.a().f().contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
            throw new RouteException(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        RouteException routeException = null;
        while (true) {
            try {
                if (this.c.c()) {
                    try {
                        g(i, i2, i3, awVar, sw0Var);
                        awVar2 = awVar;
                        sw0Var2 = sw0Var;
                        try {
                            if (this.d != null) {
                                break;
                            } else {
                                break;
                            }
                        } catch (IOException e) {
                            e = e;
                            iOException = e;
                            fl3.h(this.e);
                            fl3.h(this.d);
                            this.e = null;
                            this.d = null;
                            this.i = null;
                            this.j = null;
                            this.f = null;
                            this.g = null;
                            this.h = null;
                            sw0Var2.e(awVar2, this.c.d(), this.c.b(), null, iOException);
                            if (routeException == null) {
                                routeException = new RouteException(iOException);
                            } else {
                                routeException.addConnectException(iOException);
                            }
                            if (z) {
                                throw routeException;
                            }
                            if (d20Var.b(iOException)) {
                                throw routeException;
                            }
                        }
                    } catch (IOException e2) {
                        e = e2;
                        awVar2 = awVar;
                        sw0Var2 = sw0Var;
                    }
                } else {
                    awVar2 = awVar;
                    sw0Var2 = sw0Var;
                    e(i, i2, awVar2, sw0Var2);
                }
                try {
                    j(d20Var, i4, awVar2, sw0Var2);
                    sw0Var2.d(awVar2, this.c.d(), this.c.b(), this.g);
                    break;
                } catch (IOException e3) {
                    e = e3;
                    iOException = e;
                    fl3.h(this.e);
                    fl3.h(this.d);
                    this.e = null;
                    this.d = null;
                    this.i = null;
                    this.j = null;
                    this.f = null;
                    this.g = null;
                    this.h = null;
                    sw0Var2.e(awVar2, this.c.d(), this.c.b(), null, iOException);
                    if (routeException == null) {
                        routeException = new RouteException(iOException);
                    } else {
                        routeException.addConnectException(iOException);
                    }
                    if (z) {
                        throw routeException;
                    }
                    if (d20Var.b(iOException)) {
                        throw routeException;
                    }
                }
            } catch (IOException e4) {
                e = e4;
                awVar2 = awVar;
                sw0Var2 = sw0Var;
            }
        }
        if (this.c.c() && this.d == null) {
            throw new RouteException(new ProtocolException("Too many tunnel connections attempted: 21"));
        }
        if (this.h != null) {
            synchronized (this.b) {
                this.m = this.h.j();
            }
        }
    }

    public final void e(int i, int i2, aw awVar, sw0 sw0Var) throws IOException {
        Proxy proxyB = this.c.b();
        this.d = (proxyB.type() == Proxy.Type.DIRECT || proxyB.type() == Proxy.Type.HTTP) ? this.c.a().j().createSocket() : new Socket(proxyB);
        sw0Var.f(awVar, this.c.d(), proxyB);
        this.d.setSoTimeout(i2);
        try {
            r62.j().h(this.d, this.c.d(), i);
            try {
                this.i = ry1.c(ry1.l(this.d));
                this.j = ry1.b(ry1.h(this.d));
            } catch (NullPointerException e) {
                if ("throw with null exception".equals(e.getMessage())) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.c.d());
            connectException.initCause(e2);
            throw connectException;
        }
    }

    public final void f(d20 d20Var) throws Throwable {
        w2 w2VarA = this.c.a();
        SSLSocket sSLSocket = null;
        try {
            try {
                SSLSocket sSLSocket2 = (SSLSocket) w2VarA.k().createSocket(this.d, w2VarA.l().l(), w2VarA.l().y(), true);
                try {
                    a aVarA = d20Var.a(sSLSocket2);
                    if (aVarA.f()) {
                        r62.j().g(sSLSocket2, w2VarA.l().l(), w2VarA.f());
                    }
                    sSLSocket2.startHandshake();
                    SSLSession session = sSLSocket2.getSession();
                    za1 za1VarB = za1.b(session);
                    if (w2VarA.e().verify(w2VarA.l().l(), session)) {
                        w2VarA.a().a(w2VarA.l().l(), za1VarB.c());
                        String strL = aVarA.f() ? r62.j().l(sSLSocket2) : null;
                        this.e = sSLSocket2;
                        this.i = ry1.c(ry1.l(sSLSocket2));
                        this.j = ry1.b(ry1.h(this.e));
                        this.f = za1VarB;
                        this.g = strL != null ? Protocol.get(strL) : Protocol.HTTP_1_1;
                        r62.j().a(sSLSocket2);
                        return;
                    }
                    X509Certificate x509Certificate = (X509Certificate) za1VarB.c().get(0);
                    throw new SSLPeerUnverifiedException("Hostname " + w2VarA.l().l() + " not verified:\n    certificate: " + cx.c(x509Certificate) + "\n    DN: " + x509Certificate.getSubjectDN().getName() + "\n    subjectAltNames: " + my1.a(x509Certificate));
                } catch (AssertionError e) {
                    e = e;
                    if (!fl3.A(e)) {
                        throw e;
                    }
                    throw new IOException(e);
                } catch (Throwable th) {
                    th = th;
                    sSLSocket = sSLSocket2;
                    if (sSLSocket != null) {
                        r62.j().a(sSLSocket);
                    }
                    fl3.h(sSLSocket);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (AssertionError e2) {
            e = e2;
        }
    }

    public final void g(int i, int i2, int i3, aw awVar, sw0 sw0Var) throws IOException {
        yg2 yg2VarI = i();
        te1 te1VarH = yg2VarI.h();
        for (int i4 = 0; i4 < 21; i4++) {
            e(i, i2, awVar, sw0Var);
            yg2VarI = h(i2, i3, yg2VarI, te1VarH);
            if (yg2VarI == null) {
                return;
            }
            fl3.h(this.d);
            this.d = null;
            this.j = null;
            this.i = null;
            sw0Var.d(awVar, this.c.d(), this.c.b(), null);
        }
    }

    public final yg2 h(int i, int i2, yg2 yg2Var, te1 te1Var) throws IOException {
        String str = "CONNECT " + fl3.s(te1Var, true) + " HTTP/1.1";
        while (true) {
            od1 od1Var = new od1(null, null, this.i, this.j);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.i.i().g(i, timeUnit);
            this.j.i().g(i2, timeUnit);
            od1Var.o(yg2Var.d(), str);
            od1Var.a();
            oh2 oh2VarC = od1Var.c(false).p(yg2Var).c();
            long jB = le1.b(oh2VarC);
            if (jB == -1) {
                jB = 0;
            }
            w33 w33VarK = od1Var.k(jB);
            fl3.D(w33VarK, Integer.MAX_VALUE, timeUnit);
            w33VarK.close();
            int iD = oh2VarC.d();
            if (iD == 200) {
                if (this.i.c().D() && this.j.c().D()) {
                    return null;
                }
                qy1.a("TLS tunnel buffered too many bytes!");
                return null;
            }
            if (iD != 407) {
                hd1.a("Unexpected response code for CONNECT: ", oh2VarC.d());
                return null;
            }
            yg2 yg2VarA = this.c.a().h().a(this.c, oh2VarC);
            if (yg2VarA == null) {
                qy1.a("Failed to authenticate with proxy");
                return null;
            }
            if ("close".equalsIgnoreCase(oh2VarC.f("Connection"))) {
                return yg2VarA;
            }
            yg2Var = yg2VarA;
        }
    }

    public final yg2 i() {
        yg2 yg2VarB = new yg2.a().h(this.c.a().l()).e("CONNECT", null).c("Host", fl3.s(this.c.a().l(), true)).c("Proxy-Connection", "Keep-Alive").c("User-Agent", yl3.a()).b();
        yg2 yg2VarA = this.c.a().h().a(this.c, new oh2.a().p(yg2VarB).n(Protocol.HTTP_1_1).g(407).k("Preemptive Authenticate").b(fl3.c).q(-1L).o(-1L).i("Proxy-Authenticate", "OkHttp-Preemptive").c());
        return yg2VarA != null ? yg2VarA : yg2VarB;
    }

    public final void j(d20 d20Var, int i, aw awVar, sw0 sw0Var) throws Throwable {
        if (this.c.a().k() != null) {
            sw0Var.u(awVar);
            f(d20Var);
            sw0Var.t(awVar, this.f);
            if (this.g == Protocol.HTTP_2) {
                r(i);
                return;
            }
            return;
        }
        List listF = this.c.a().f();
        Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
        boolean zContains = listF.contains(protocol);
        Socket socket = this.d;
        if (!zContains) {
            this.e = socket;
            this.g = Protocol.HTTP_1_1;
        } else {
            this.e = socket;
            this.g = protocol;
            r(i);
        }
    }

    public za1 k() {
        return this.f;
    }

    public boolean l(w2 w2Var, ei2 ei2Var) {
        if (this.n.size() >= this.m || this.k || !th1.a.g(this.c.a(), w2Var)) {
            return false;
        }
        if (w2Var.l().l().equals(p().a().l().l())) {
            return true;
        }
        if (this.h == null || ei2Var == null) {
            return false;
        }
        Proxy.Type type = ei2Var.b().type();
        Proxy.Type type2 = Proxy.Type.DIRECT;
        if (type != type2 || this.c.b().type() != type2 || !this.c.d().equals(ei2Var.d()) || ei2Var.a().e() != my1.a || !s(w2Var.l())) {
            return false;
        }
        try {
            w2Var.a().a(w2Var.l().l(), k().c());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    public boolean m(boolean z) {
        if (this.e.isClosed() || this.e.isInputShutdown() || this.e.isOutputShutdown()) {
            return false;
        }
        rd1 rd1Var = this.h;
        if (rd1Var != null) {
            return !rd1Var.isShutdown();
        }
        if (z) {
            try {
                int soTimeout = this.e.getSoTimeout();
                try {
                    this.e.setSoTimeout(1);
                    boolean zD = this.i.D();
                    Socket socket = this.e;
                    if (zD) {
                        socket.setSoTimeout(soTimeout);
                        return false;
                    }
                    socket.setSoTimeout(soTimeout);
                    return true;
                } catch (Throwable th) {
                    this.e.setSoTimeout(soTimeout);
                    throw th;
                }
            } catch (SocketTimeoutException unused) {
            } catch (IOException unused2) {
                return false;
            }
        }
        return true;
    }

    public boolean n() {
        return this.h != null;
    }

    public ge1 o(oy1 oy1Var, sh1.a aVar, z43 z43Var) {
        if (this.h != null) {
            return new qd1(oy1Var, aVar, z43Var, this.h);
        }
        this.e.setSoTimeout(aVar.a());
        ne3 ne3VarI = this.i.i();
        long jA = aVar.a();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ne3VarI.g(jA, timeUnit);
        this.j.i().g(aVar.b(), timeUnit);
        return new od1(oy1Var, z43Var, this.i, this.j);
    }

    public ei2 p() {
        return this.c;
    }

    public Socket q() {
        return this.e;
    }

    public final void r(int i) throws SocketException {
        this.e.setSoTimeout(0);
        rd1 rd1VarA = new rd1.g(true).d(this.e, this.c.a().l().l(), this.i, this.j).b(this).c(i).a();
        this.h = rd1VarA;
        rd1VarA.u();
    }

    public boolean s(te1 te1Var) {
        if (te1Var.y() != this.c.a().l().y()) {
            return false;
        }
        if (te1Var.l().equals(this.c.a().l().l())) {
            return true;
        }
        return this.f != null && my1.a.c(te1Var.l(), (X509Certificate) this.f.c().get(0));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Connection{");
        sb.append(this.c.a().l().l());
        sb.append(":");
        sb.append(this.c.a().l().y());
        sb.append(", proxy=");
        sb.append(this.c.b());
        sb.append(" hostAddress=");
        sb.append(this.c.d());
        sb.append(" cipherSuite=");
        za1 za1Var = this.f;
        sb.append(za1Var != null ? za1Var.a() : "none");
        sb.append(" protocol=");
        sb.append(this.g);
        sb.append('}');
        return sb.toString();
    }
}
