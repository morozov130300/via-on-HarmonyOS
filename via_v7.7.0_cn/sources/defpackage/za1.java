package defpackage;

import java.io.IOException;
import java.security.cert.Certificate;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import okhttp3.TlsVersion;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class za1 {
    public final TlsVersion a;
    public final ay b;
    public final List c;
    public final List d;

    public za1(TlsVersion tlsVersion, ay ayVar, List list, List list2) {
        this.a = tlsVersion;
        this.b = ayVar;
        this.c = list;
        this.d = list2;
    }

    public static za1 b(SSLSession sSLSession) throws IOException {
        String cipherSuite = sSLSession.getCipherSuite();
        Certificate[] peerCertificates = null;
        if (cipherSuite == null) {
            xu.a("cipherSuite == null");
            return null;
        }
        if ("SSL_NULL_WITH_NULL_NULL".equals(cipherSuite)) {
            qy1.a("cipherSuite == SSL_NULL_WITH_NULL_NULL");
            return null;
        }
        ay ayVarA = ay.a(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            xu.a("tlsVersion == null");
            return null;
        }
        if ("NONE".equals(protocol)) {
            qy1.a("tlsVersion == NONE");
            return null;
        }
        TlsVersion tlsVersionForJavaName = TlsVersion.forJavaName(protocol);
        try {
            peerCertificates = sSLSession.getPeerCertificates();
        } catch (SSLPeerUnverifiedException unused) {
        }
        List listU = peerCertificates != null ? fl3.u(peerCertificates) : Collections.EMPTY_LIST;
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        return new za1(tlsVersionForJavaName, ayVarA, listU, localCertificates != null ? fl3.u(localCertificates) : Collections.EMPTY_LIST);
    }

    public ay a() {
        return this.b;
    }

    public List c() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof za1)) {
            return false;
        }
        za1 za1Var = (za1) obj;
        return this.a.equals(za1Var.a) && this.b.equals(za1Var.b) && this.c.equals(za1Var.c) && this.d.equals(za1Var.d);
    }

    public int hashCode() {
        return ((((((527 + this.a.hashCode()) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }
}
