package defpackage;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class w2 {
    public final te1 a;
    public final ck0 b;
    public final SocketFactory c;
    public final m7 d;
    public final List e;
    public final List f;
    public final ProxySelector g;
    public final Proxy h;
    public final SSLSocketFactory i;
    public final HostnameVerifier j;
    public final cx k;

    public w2(String str, int i, ck0 ck0Var, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, cx cxVar, m7 m7Var, Proxy proxy, List list, List list2, ProxySelector proxySelector) {
        this.a = new te1.a().u(sSLSocketFactory != null ? "https" : "http").h(str).n(i).b();
        if (ck0Var == null) {
            di2.a("dns == null");
            throw null;
        }
        this.b = ck0Var;
        if (socketFactory == null) {
            di2.a("socketFactory == null");
            throw null;
        }
        this.c = socketFactory;
        if (m7Var == null) {
            di2.a("proxyAuthenticator == null");
            throw null;
        }
        this.d = m7Var;
        if (list == null) {
            di2.a("protocols == null");
            throw null;
        }
        this.e = fl3.t(list);
        if (list2 == null) {
            di2.a("connectionSpecs == null");
            throw null;
        }
        this.f = fl3.t(list2);
        if (proxySelector == null) {
            di2.a("proxySelector == null");
            throw null;
        }
        this.g = proxySelector;
        this.h = proxy;
        this.i = sSLSocketFactory;
        this.j = hostnameVerifier;
        this.k = cxVar;
    }

    public cx a() {
        return this.k;
    }

    public List b() {
        return this.f;
    }

    public ck0 c() {
        return this.b;
    }

    public boolean d(w2 w2Var) {
        return this.b.equals(w2Var.b) && this.d.equals(w2Var.d) && this.e.equals(w2Var.e) && this.f.equals(w2Var.f) && this.g.equals(w2Var.g) && fl3.q(this.h, w2Var.h) && fl3.q(this.i, w2Var.i) && fl3.q(this.j, w2Var.j) && fl3.q(this.k, w2Var.k) && l().y() == w2Var.l().y();
    }

    public HostnameVerifier e() {
        return this.j;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof w2)) {
            return false;
        }
        w2 w2Var = (w2) obj;
        return this.a.equals(w2Var.a) && d(w2Var);
    }

    public List f() {
        return this.e;
    }

    public Proxy g() {
        return this.h;
    }

    public m7 h() {
        return this.d;
    }

    public int hashCode() {
        int iHashCode = (((((((((((527 + this.a.hashCode()) * 31) + this.b.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31;
        Proxy proxy = this.h;
        int iHashCode2 = (iHashCode + (proxy != null ? proxy.hashCode() : 0)) * 31;
        SSLSocketFactory sSLSocketFactory = this.i;
        int iHashCode3 = (iHashCode2 + (sSLSocketFactory != null ? sSLSocketFactory.hashCode() : 0)) * 31;
        HostnameVerifier hostnameVerifier = this.j;
        int iHashCode4 = (iHashCode3 + (hostnameVerifier != null ? hostnameVerifier.hashCode() : 0)) * 31;
        cx cxVar = this.k;
        return iHashCode4 + (cxVar != null ? cxVar.hashCode() : 0);
    }

    public ProxySelector i() {
        return this.g;
    }

    public SocketFactory j() {
        return this.c;
    }

    public SSLSocketFactory k() {
        return this.i;
    }

    public te1 l() {
        return this.a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Address{");
        sb.append(this.a.l());
        sb.append(":");
        sb.append(this.a.y());
        if (this.h != null) {
            sb.append(", proxy=");
            sb.append(this.h);
        } else {
            sb.append(", proxySelector=");
            sb.append(this.g);
        }
        sb.append("}");
        return sb.toString();
    }
}
