package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import okhttp3.internal.connection.RouteException;
import okhttp3.internal.http2.ConnectionShutdownException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class wh2 implements sh1 {
    public final oy1 a;
    public final boolean b;
    public volatile z43 c;
    public Object d;
    public volatile boolean e;

    public wh2(oy1 oy1Var, boolean z) {
        this.a = oy1Var;
        this.b = z;
    }

    @Override // defpackage.sh1
    public oh2 a(sh1.a aVar) throws IOException {
        yg2 yg2VarE = aVar.e();
        af2 af2Var = (af2) aVar;
        aw awVarF = af2Var.f();
        sw0 sw0VarH = af2Var.h();
        z43 z43Var = new z43(this.a.i(), c(yg2VarE.h()), awVarF, sw0VarH, this.d);
        this.c = z43Var;
        z43 z43Var2 = z43Var;
        oh2 oh2Var = null;
        int i = 0;
        yg2 yg2Var = yg2VarE;
        while (!this.e) {
            try {
                try {
                    try {
                        oh2 oh2VarJ = af2Var.j(yg2Var, z43Var2, null, null);
                        if (oh2Var != null) {
                            oh2VarJ = oh2VarJ.l().m(oh2Var.l().b(null).c()).c();
                        }
                        try {
                            yg2 yg2VarD = d(oh2VarJ, z43Var2.o());
                            if (yg2VarD == null) {
                                z43Var2.k();
                                return oh2VarJ;
                            }
                            fl3.g(oh2VarJ.a());
                            int i2 = i + 1;
                            if (i2 > 20) {
                                z43Var2.k();
                                throw new ProtocolException("Too many follow-up requests: " + i2);
                            }
                            yg2VarD.a();
                            if (!h(oh2VarJ, yg2VarD.h())) {
                                z43Var2.k();
                                z43 z43Var3 = new z43(this.a.i(), c(yg2VarD.h()), awVarF, sw0VarH, this.d);
                                this.c = z43Var3;
                                z43Var2 = z43Var3;
                            } else if (z43Var2.c() != null) {
                                qm1.a("Closing the body of ", oh2VarJ, " didn't close its backing stream. Bad interceptor?");
                                return null;
                            }
                            oh2Var = oh2VarJ;
                            yg2Var = yg2VarD;
                            i = i2;
                        } catch (IOException e) {
                            z43Var2.k();
                            throw e;
                        }
                    } catch (Throwable th) {
                        z43Var2.q(null);
                        z43Var2.k();
                        throw th;
                    }
                } catch (RouteException e2) {
                    if (!f(e2.getLastConnectException(), z43Var2, false, yg2Var)) {
                        throw e2.getFirstConnectException();
                    }
                }
            } catch (IOException e3) {
                if (!f(e3, z43Var2, !(e3 instanceof ConnectionShutdownException), yg2Var)) {
                    throw e3;
                }
            }
        }
        z43Var2.k();
        qy1.a("Canceled");
        return null;
    }

    public void b() {
        this.e = true;
        z43 z43Var = this.c;
        if (z43Var != null) {
            z43Var.b();
        }
    }

    public final w2 c(te1 te1Var) {
        SSLSocketFactory sSLSocketFactoryF;
        HostnameVerifier hostnameVerifierQ;
        cx cxVarG;
        if (te1Var.m()) {
            sSLSocketFactoryF = this.a.F();
            hostnameVerifierQ = this.a.q();
            cxVarG = this.a.g();
        } else {
            sSLSocketFactoryF = null;
            hostnameVerifierQ = null;
            cxVarG = null;
        }
        return new w2(te1Var.l(), te1Var.y(), this.a.m(), this.a.E(), sSLSocketFactoryF, hostnameVerifierQ, cxVarG, this.a.A(), this.a.z(), this.a.y(), this.a.j(), this.a.B());
    }

    public final yg2 d(oh2 oh2Var, ei2 ei2Var) throws ProtocolException {
        String strF;
        te1 te1VarB;
        if (oh2Var == null) {
            throw new IllegalStateException();
        }
        int iD = oh2Var.d();
        String strF2 = oh2Var.o().f();
        if (iD == 307 || iD == 308) {
            if (!strF2.equals("GET") && !strF2.equals("HEAD")) {
                return null;
            }
        } else {
            if (iD == 401) {
                return this.a.c().a(ei2Var, oh2Var);
            }
            if (iD == 503) {
                if ((oh2Var.m() == null || oh2Var.m().d() != 503) && g(oh2Var, Integer.MAX_VALUE) == 0) {
                    return oh2Var.o();
                }
                return null;
            }
            if (iD == 407) {
                if ((ei2Var != null ? ei2Var.b() : this.a.z()).type() == Proxy.Type.HTTP) {
                    return this.a.A().a(ei2Var, oh2Var);
                }
                throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
            }
            if (iD == 408) {
                if (!this.a.D()) {
                    return null;
                }
                oh2Var.o().a();
                if ((oh2Var.m() == null || oh2Var.m().d() != 408) && g(oh2Var, 0) <= 0) {
                    return oh2Var.o();
                }
                return null;
            }
            switch (iD) {
                case 300:
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    return null;
            }
        }
        if (!this.a.o() || (strF = oh2Var.f("Location")) == null || (te1VarB = oh2Var.o().h().B(strF)) == null) {
            return null;
        }
        if (!te1VarB.C().equals(oh2Var.o().h().C()) && !this.a.p()) {
            return null;
        }
        yg2.a aVarG = oh2Var.o().g();
        if (ne1.a(strF2)) {
            boolean zC = ne1.c(strF2);
            if (ne1.b(strF2)) {
                aVarG.e("GET", null);
            } else {
                aVarG.e(strF2, zC ? oh2Var.o().a() : null);
            }
            if (!zC) {
                aVarG.g("Transfer-Encoding");
                aVarG.g("Content-Length");
                aVarG.g("Content-Type");
            }
        }
        if (!h(oh2Var, te1VarB)) {
            aVarG.g("Authorization");
        }
        return aVarG.h(te1VarB).b();
    }

    public final boolean e(IOException iOException, boolean z) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        if (iOException instanceof InterruptedIOException) {
            return (iOException instanceof SocketTimeoutException) && !z;
        }
        return (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    public final boolean f(IOException iOException, z43 z43Var, boolean z, yg2 yg2Var) {
        z43Var.q(iOException);
        if (!this.a.D()) {
            return false;
        }
        if (z) {
            yg2Var.a();
        }
        return e(iOException, z) && z43Var.h();
    }

    public final int g(oh2 oh2Var, int i) {
        String strF = oh2Var.f("Retry-After");
        if (strF == null) {
            return i;
        }
        if (strF.matches("\\d+")) {
            return Integer.valueOf(strF).intValue();
        }
        return Integer.MAX_VALUE;
    }

    public final boolean h(oh2 oh2Var, te1 te1Var) {
        te1 te1VarH = oh2Var.o().h();
        return te1VarH.l().equals(te1Var.l()) && te1VarH.y() == te1Var.y() && te1VarH.C().equals(te1Var.C());
    }

    public void i(Object obj) {
        this.d = obj;
    }
}
