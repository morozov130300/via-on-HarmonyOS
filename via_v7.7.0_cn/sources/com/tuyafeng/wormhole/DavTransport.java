package com.tuyafeng.wormhole;

import com.burgstaller.okhttp.digest.DigestAuthenticator;
import com.tuyafeng.wormhole.DavTransport;
import defpackage.ai1;
import defpackage.bs1;
import defpackage.oh2;
import defpackage.oy1;
import defpackage.p90;
import defpackage.ph2;
import defpackage.q90;
import defpackage.ro3;
import defpackage.s53;
import defpackage.sh1;
import defpackage.tc0;
import defpackage.te1;
import defpackage.uh3;
import defpackage.vy;
import defpackage.yg2;
import defpackage.zg2;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.ProtocolException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class DavTransport {
    public final oy1 a;
    public volatile DigestAuthenticator b;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class ProxyAuthenticationRequired extends ProtocolException {
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a implements X509TrustManager {
        @Override // javax.net.ssl.X509TrustManager
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            x509CertificateArr.getClass();
            str.getClass();
            throw new CertificateException();
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
            x509CertificateArr.getClass();
            str.getClass();
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }

    public DavTransport(String str, final String str2, final String str3, boolean z, boolean z2) throws WebDavException, NoSuchAlgorithmException, KeyManagementException {
        str.getClass();
        str2.getClass();
        str3.getClass();
        final te1 te1VarK = ro3.k(str);
        final String strA = z ? null : p90.a(str2, str3);
        oy1.b bVarH = new oy1.b().h(false);
        if (z2 && te1VarK.m()) {
            a aVar = new a();
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, new a[]{aVar}, null);
            bVarH.o(sSLContext.getSocketFactory(), aVar).i(new HostnameVerifier() { // from class: uc0
                @Override // javax.net.ssl.HostnameVerifier
                public final boolean verify(String str4, SSLSession sSLSession) {
                    return DavTransport.c(te1VarK, str4, sSLSession);
                }
            });
        }
        oy1 oy1VarC = bVarH.a(new sh1() { // from class: vc0
            @Override // defpackage.sh1
            public final oh2 a(sh1.a aVar2) {
                return DavTransport.a(te1VarK, strA, this, str2, str3, aVar2);
            }
        }).b(new sh1() { // from class: wc0
            @Override // defpackage.sh1
            public final oh2 a(sh1.a aVar2) {
                return DavTransport.b(aVar2);
            }
        }).c();
        oy1VarC.getClass();
        this.a = oy1VarC;
    }

    public static oh2 a(te1 te1Var, String str, DavTransport davTransport, String str2, String str3, sh1.a aVar) {
        yg2 yg2VarB;
        yg2 yg2VarE = aVar.e();
        te1 te1VarH = yg2VarE.h();
        te1VarH.getClass();
        if (ro3.j(te1Var, te1VarH)) {
            String strG = te1VarH.g();
            strG.getClass();
            String strG2 = te1Var.g();
            strG2.getClass();
            yg2 yg2VarA = null;
            if (s53.G(strG, strG2, false, 2, null)) {
                if (str != null) {
                    return aVar.c(yg2VarE.g().c("Authorization", str).b());
                }
                try {
                    DigestAuthenticator digestAuthenticator = davTransport.b;
                    yg2VarB = digestAuthenticator != null ? digestAuthenticator.b(null, yg2VarE) : null;
                } catch (IllegalArgumentException | IllegalStateException unused) {
                }
                if (yg2VarB == null) {
                    yg2VarB = yg2VarE;
                }
                oh2 oh2VarC = aVar.c(yg2VarB);
                if (oh2VarC.d() == 401) {
                    davTransport.b = null;
                    DigestAuthenticator digestAuthenticator2 = new DigestAuthenticator(new q90(str2, str3));
                    try {
                        yg2VarA = digestAuthenticator2.a(null, oh2VarC.l().p(yg2VarE).c());
                    } catch (IllegalArgumentException | IllegalStateException unused2) {
                    }
                    if (yg2VarA != null) {
                        oh2VarC.close();
                        oh2VarC = aVar.c(yg2VarA);
                        if (oh2VarC.d() != 401) {
                            davTransport.b = digestAuthenticator2;
                        }
                    }
                }
                return oh2VarC;
            }
        }
        return aVar.c(yg2VarE);
    }

    public static oh2 b(sh1.a aVar) throws ProxyAuthenticationRequired {
        oh2 oh2VarC = aVar.c(aVar.e());
        if (oh2VarC.d() != 407) {
            return oh2VarC;
        }
        oh2VarC.close();
        throw new ProxyAuthenticationRequired();
    }

    public static boolean c(te1 te1Var, String str, SSLSession sSLSession) {
        return ai1.a(str, te1Var.l());
    }

    public static /* synthetic */ tc0 e(DavTransport davTransport, String str, String str2, Map map, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 4) != 0) {
            map = kotlin.collections.a.h();
        }
        return davTransport.d(str, str2, map, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5);
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x0104 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c8 A[Catch: all -> 0x00b2, TryCatch #5 {all -> 0x00b2, blocks: (B:24:0x008f, B:32:0x00a5, B:34:0x00ab, B:39:0x00b6, B:41:0x00bc, B:43:0x00c2, B:74:0x014f, B:78:0x0158, B:80:0x015e, B:84:0x018c, B:85:0x019b, B:45:0x00c8, B:47:0x00d0, B:50:0x00dc, B:54:0x00ed), top: B:104:0x008f }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d0 A[Catch: all -> 0x00b2, TryCatch #5 {all -> 0x00b2, blocks: (B:24:0x008f, B:32:0x00a5, B:34:0x00ab, B:39:0x00b6, B:41:0x00bc, B:43:0x00c2, B:74:0x014f, B:78:0x0158, B:80:0x015e, B:84:0x018c, B:85:0x019b, B:45:0x00c8, B:47:0x00d0, B:50:0x00dc, B:54:0x00ed), top: B:104:0x008f }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00dc A[Catch: all -> 0x00b2, TryCatch #5 {all -> 0x00b2, blocks: (B:24:0x008f, B:32:0x00a5, B:34:0x00ab, B:39:0x00b6, B:41:0x00bc, B:43:0x00c2, B:74:0x014f, B:78:0x0158, B:80:0x015e, B:84:0x018c, B:85:0x019b, B:45:0x00c8, B:47:0x00d0, B:50:0x00dc, B:54:0x00ed), top: B:104:0x008f }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00e9  */
    /* JADX WARN: Switch 'out' block B:45:0x00c8 for B:30:0x00a1 already processed. Defaulting to fallback option. */
    public final tc0 d(String str, String str2, Map map, String str3, String str4, String str5) throws IllegalAccessException, WebDavException, InvocationTargetException {
        oh2 oh2VarA;
        int iD;
        String strF;
        te1 te1VarB;
        te1 te1VarH;
        String str6 = str;
        str6.getClass();
        str2.getClass();
        map.getClass();
        try {
            yg2.a aVarI = new yg2.a().i(str2);
            for (Map.Entry entry : map.entrySet()) {
                aVarI.c((String) entry.getKey(), (String) entry.getValue());
            }
            String str7 = (String) map.get("Content-Type");
            bs1 bs1VarD = str7 != null ? bs1.d(str7) : null;
            yg2 yg2VarB = aVarI.e(str6, str4 != null ? zg2.c(bs1VarD, new File(str4)) : str3 != null ? zg2.d(bs1VarD, str3) : null).b();
            int i = 0;
            while (true) {
                try {
                    try {
                        oh2VarA = this.a.v(yg2VarB).a();
                        try {
                            iD = oh2VarA.d();
                            if (iD != 307 && iD != 308) {
                                switch (iD) {
                                    case 301:
                                    case 302:
                                        if (ai1.a(str6, "GET") || ai1.a(str6, "HEAD") || ai1.a(str6, "PROPFIND")) {
                                            strF = oh2VarA.f("Location");
                                            if (strF != null) {
                                                te1VarB = yg2VarB.h().B(strF);
                                            } else {
                                                te1VarB = null;
                                            }
                                            if (te1VarB != null) {
                                                te1VarH = yg2VarB.h();
                                                te1VarH.getClass();
                                                if (!ro3.j(te1VarH, te1VarB)) {
                                                }
                                            }
                                        }
                                        break;
                                    case 303:
                                        if (ai1.a(str6, "GET") || ai1.a(str6, "HEAD")) {
                                            strF = oh2VarA.f("Location");
                                            if (strF != null) {
                                                te1VarB = yg2VarB.h().B(strF);
                                            } else {
                                                te1VarB = null;
                                            }
                                            if (te1VarB != null) {
                                                te1VarH = yg2VarB.h();
                                                te1VarH.getClass();
                                                if (!ro3.j(te1VarH, te1VarB)) {
                                                }
                                            }
                                        }
                                        break;
                                    default:
                                        break;
                                }
                            } else {
                                strF = oh2VarA.f("Location");
                                if (strF != null) {
                                    te1VarB = yg2VarB.h().B(strF);
                                } else {
                                    te1VarB = null;
                                }
                                if (te1VarB != null) {
                                    te1VarH = yg2VarB.h();
                                    te1VarH.getClass();
                                    if (!ro3.j(te1VarH, te1VarB) && i < 20) {
                                        i++;
                                        yg2VarB = yg2VarB.g().h(te1VarB).b();
                                        uh3 uh3Var = uh3.a;
                                        vy.a(oh2VarA, null);
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                        }
                    } catch (IllegalArgumentException unused) {
                        throw new WebDavException("Invalid WebDAV request", 0, 2, null);
                    } catch (SecurityException unused2) {
                        throw new WebDavException("WebDAV file access denied", 0, 2, null);
                    }
                } catch (ProxyAuthenticationRequired unused3) {
                } catch (IOException e) {
                    e = e;
                }
            }
            try {
                if (iD == 304) {
                    tc0 tc0Var = new tc0(iD, null, null, oh2VarA.f("ETag"), null, str6, null, 86, null);
                    try {
                        vy.a(oh2VarA, null);
                        return tc0Var;
                    } catch (ProxyAuthenticationRequired unused4) {
                        str6 = str;
                        return new tc0(407, null, null, null, null, str6, null, 94, null);
                    } catch (IOException e2) {
                        e = e2;
                        str6 = str;
                        throw new WebDavException(str6, e);
                    }
                }
                if (!oh2VarA.j()) {
                    String strK = oh2VarA.k();
                    strK.getClass();
                    tc0 tc0Var2 = new tc0(iD, null, null, null, null, str, ro3.n(strK), 30, null);
                    vy.a(oh2VarA, null);
                    return tc0Var2;
                }
                if (ai1.a(str, "PROPFIND")) {
                    ph2 ph2VarA = oh2VarA.a();
                    ph2VarA.getClass();
                    tc0 tc0Var3 = new tc0(iD, ph2VarA.b(), oh2VarA.o().h().toString(), null, null, null, null, 120, null);
                    vy.a(oh2VarA, null);
                    return tc0Var3;
                }
                if (str5 != null) {
                    File absoluteFile = new File(str5).getAbsoluteFile();
                    absoluteFile.getClass();
                    ro3.i(oh2VarA, absoluteFile);
                }
                tc0 tc0Var4 = new tc0(iD, null, null, oh2VarA.f("ETag"), oh2VarA.f("Last-Modified"), null, null, 102, null);
                vy.a(oh2VarA, null);
                return tc0Var4;
            } catch (Throwable th2) {
                th = th2;
                Throwable th3 = th;
                try {
                    throw th3;
                } catch (Throwable th4) {
                    vy.a(oh2VarA, th3);
                    throw th4;
                }
            }
        } catch (ProxyAuthenticationRequired unused5) {
        } catch (IOException e3) {
            e = e3;
        } catch (IllegalArgumentException unused6) {
        } catch (SecurityException unused7) {
        }
    }
}
