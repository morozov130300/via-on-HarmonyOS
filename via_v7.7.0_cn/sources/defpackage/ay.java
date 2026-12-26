package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ay {
    public final String a;
    public static final Comparator b = new a();
    public static final Map c = new LinkedHashMap();
    public static final ay d = c("SSL_RSA_WITH_NULL_MD5", 1);
    public static final ay e = c("SSL_RSA_WITH_NULL_SHA", 2);
    public static final ay f = c("SSL_RSA_EXPORT_WITH_RC4_40_MD5", 3);
    public static final ay g = c("SSL_RSA_WITH_RC4_128_MD5", 4);
    public static final ay h = c("SSL_RSA_WITH_RC4_128_SHA", 5);
    public static final ay i = c("SSL_RSA_EXPORT_WITH_DES40_CBC_SHA", 8);
    public static final ay j = c("SSL_RSA_WITH_DES_CBC_SHA", 9);
    public static final ay k = c("SSL_RSA_WITH_3DES_EDE_CBC_SHA", 10);
    public static final ay l = c("SSL_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA", 17);
    public static final ay m = c("SSL_DHE_DSS_WITH_DES_CBC_SHA", 18);
    public static final ay n = c("SSL_DHE_DSS_WITH_3DES_EDE_CBC_SHA", 19);
    public static final ay o = c("SSL_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA", 20);
    public static final ay p = c("SSL_DHE_RSA_WITH_DES_CBC_SHA", 21);
    public static final ay q = c("SSL_DHE_RSA_WITH_3DES_EDE_CBC_SHA", 22);
    public static final ay r = c("SSL_DH_anon_EXPORT_WITH_RC4_40_MD5", 23);
    public static final ay s = c("SSL_DH_anon_WITH_RC4_128_MD5", 24);
    public static final ay t = c("SSL_DH_anon_EXPORT_WITH_DES40_CBC_SHA", 25);
    public static final ay u = c("SSL_DH_anon_WITH_DES_CBC_SHA", 26);
    public static final ay v = c("SSL_DH_anon_WITH_3DES_EDE_CBC_SHA", 27);
    public static final ay w = c("TLS_KRB5_WITH_DES_CBC_SHA", 30);
    public static final ay x = c("TLS_KRB5_WITH_3DES_EDE_CBC_SHA", 31);
    public static final ay y = c("TLS_KRB5_WITH_RC4_128_SHA", 32);
    public static final ay z = c("TLS_KRB5_WITH_DES_CBC_MD5", 34);
    public static final ay A = c("TLS_KRB5_WITH_3DES_EDE_CBC_MD5", 35);
    public static final ay B = c("TLS_KRB5_WITH_RC4_128_MD5", 36);
    public static final ay C = c("TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA", 38);
    public static final ay D = c("TLS_KRB5_EXPORT_WITH_RC4_40_SHA", 40);
    public static final ay E = c("TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5", 41);
    public static final ay F = c("TLS_KRB5_EXPORT_WITH_RC4_40_MD5", 43);
    public static final ay G = c("TLS_RSA_WITH_AES_128_CBC_SHA", 47);
    public static final ay H = c("TLS_DHE_DSS_WITH_AES_128_CBC_SHA", 50);
    public static final ay I = c("TLS_DHE_RSA_WITH_AES_128_CBC_SHA", 51);
    public static final ay J = c("TLS_DH_anon_WITH_AES_128_CBC_SHA", 52);
    public static final ay K = c("TLS_RSA_WITH_AES_256_CBC_SHA", 53);
    public static final ay L = c("TLS_DHE_DSS_WITH_AES_256_CBC_SHA", 56);
    public static final ay M = c("TLS_DHE_RSA_WITH_AES_256_CBC_SHA", 57);
    public static final ay N = c("TLS_DH_anon_WITH_AES_256_CBC_SHA", 58);
    public static final ay O = c("TLS_RSA_WITH_NULL_SHA256", 59);
    public static final ay P = c("TLS_RSA_WITH_AES_128_CBC_SHA256", 60);
    public static final ay Q = c("TLS_RSA_WITH_AES_256_CBC_SHA256", 61);
    public static final ay R = c("TLS_DHE_DSS_WITH_AES_128_CBC_SHA256", 64);
    public static final ay S = c("TLS_RSA_WITH_CAMELLIA_128_CBC_SHA", 65);
    public static final ay T = c("TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA", 68);
    public static final ay U = c("TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA", 69);
    public static final ay V = c("TLS_DHE_RSA_WITH_AES_128_CBC_SHA256", 103);
    public static final ay W = c("TLS_DHE_DSS_WITH_AES_256_CBC_SHA256", 106);
    public static final ay X = c("TLS_DHE_RSA_WITH_AES_256_CBC_SHA256", 107);
    public static final ay Y = c("TLS_DH_anon_WITH_AES_128_CBC_SHA256", 108);
    public static final ay Z = c("TLS_DH_anon_WITH_AES_256_CBC_SHA256", 109);
    public static final ay a0 = c("TLS_RSA_WITH_CAMELLIA_256_CBC_SHA", 132);
    public static final ay b0 = c("TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA", 135);
    public static final ay c0 = c("TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA", 136);
    public static final ay d0 = c("TLS_PSK_WITH_RC4_128_SHA", 138);
    public static final ay e0 = c("TLS_PSK_WITH_3DES_EDE_CBC_SHA", 139);
    public static final ay f0 = c("TLS_PSK_WITH_AES_128_CBC_SHA", 140);
    public static final ay g0 = c("TLS_PSK_WITH_AES_256_CBC_SHA", 141);
    public static final ay h0 = c("TLS_RSA_WITH_SEED_CBC_SHA", 150);
    public static final ay i0 = c("TLS_RSA_WITH_AES_128_GCM_SHA256", 156);
    public static final ay j0 = c("TLS_RSA_WITH_AES_256_GCM_SHA384", 157);
    public static final ay k0 = c("TLS_DHE_RSA_WITH_AES_128_GCM_SHA256", 158);
    public static final ay l0 = c("TLS_DHE_RSA_WITH_AES_256_GCM_SHA384", 159);
    public static final ay m0 = c("TLS_DHE_DSS_WITH_AES_128_GCM_SHA256", 162);
    public static final ay n0 = c("TLS_DHE_DSS_WITH_AES_256_GCM_SHA384", 163);
    public static final ay o0 = c("TLS_DH_anon_WITH_AES_128_GCM_SHA256", 166);
    public static final ay p0 = c("TLS_DH_anon_WITH_AES_256_GCM_SHA384", 167);
    public static final ay q0 = c("TLS_EMPTY_RENEGOTIATION_INFO_SCSV", 255);
    public static final ay r0 = c("TLS_FALLBACK_SCSV", 22016);
    public static final ay s0 = c("TLS_ECDH_ECDSA_WITH_NULL_SHA", 49153);
    public static final ay t0 = c("TLS_ECDH_ECDSA_WITH_RC4_128_SHA", 49154);
    public static final ay u0 = c("TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA", 49155);
    public static final ay v0 = c("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA", 49156);
    public static final ay w0 = c("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA", 49157);
    public static final ay x0 = c("TLS_ECDHE_ECDSA_WITH_NULL_SHA", 49158);
    public static final ay y0 = c("TLS_ECDHE_ECDSA_WITH_RC4_128_SHA", 49159);
    public static final ay z0 = c("TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA", 49160);
    public static final ay A0 = c("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA", 49161);
    public static final ay B0 = c("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA", 49162);
    public static final ay C0 = c("TLS_ECDH_RSA_WITH_NULL_SHA", 49163);
    public static final ay D0 = c("TLS_ECDH_RSA_WITH_RC4_128_SHA", 49164);
    public static final ay E0 = c("TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA", 49165);
    public static final ay F0 = c("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA", 49166);
    public static final ay G0 = c("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA", 49167);
    public static final ay H0 = c("TLS_ECDHE_RSA_WITH_NULL_SHA", 49168);
    public static final ay I0 = c("TLS_ECDHE_RSA_WITH_RC4_128_SHA", 49169);
    public static final ay J0 = c("TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA", 49170);
    public static final ay K0 = c("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA", 49171);
    public static final ay L0 = c("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA", 49172);
    public static final ay M0 = c("TLS_ECDH_anon_WITH_NULL_SHA", 49173);
    public static final ay N0 = c("TLS_ECDH_anon_WITH_RC4_128_SHA", 49174);
    public static final ay O0 = c("TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA", 49175);
    public static final ay P0 = c("TLS_ECDH_anon_WITH_AES_128_CBC_SHA", 49176);
    public static final ay Q0 = c("TLS_ECDH_anon_WITH_AES_256_CBC_SHA", 49177);
    public static final ay R0 = c("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256", 49187);
    public static final ay S0 = c("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384", 49188);
    public static final ay T0 = c("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256", 49189);
    public static final ay U0 = c("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384", 49190);
    public static final ay V0 = c("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256", 49191);
    public static final ay W0 = c("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384", 49192);
    public static final ay X0 = c("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256", 49193);
    public static final ay Y0 = c("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384", 49194);
    public static final ay Z0 = c("TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256", 49195);
    public static final ay a1 = c("TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384", 49196);
    public static final ay b1 = c("TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256", 49197);
    public static final ay c1 = c("TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384", 49198);
    public static final ay d1 = c("TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256", 49199);
    public static final ay e1 = c("TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384", 49200);
    public static final ay f1 = c("TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256", 49201);
    public static final ay g1 = c("TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384", 49202);
    public static final ay h1 = c("TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA", 49205);
    public static final ay i1 = c("TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA", 49206);
    public static final ay j1 = c("TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52392);
    public static final ay k1 = c("TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256", 52393);
    public static final ay l1 = c("TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52394);
    public static final ay m1 = c("TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256", 52396);
    public static final ay n1 = c("TLS_AES_128_GCM_SHA256", 4865);
    public static final ay o1 = c("TLS_AES_256_GCM_SHA384", 4866);
    public static final ay p1 = c("TLS_CHACHA20_POLY1305_SHA256", 4867);
    public static final ay q1 = c("TLS_AES_128_CCM_SHA256", 4868);
    public static final ay r1 = c("TLS_AES_256_CCM_8_SHA256", 4869);

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements Comparator {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(String str, String str2) {
            int iMin = Math.min(str.length(), str2.length());
            for (int i = 4; i < iMin; i++) {
                char cCharAt = str.charAt(i);
                char cCharAt2 = str2.charAt(i);
                if (cCharAt != cCharAt2) {
                    return cCharAt < cCharAt2 ? -1 : 1;
                }
            }
            int length = str.length();
            int length2 = str2.length();
            if (length != length2) {
                return length < length2 ? -1 : 1;
            }
            return 0;
        }
    }

    public ay(String str) {
        str.getClass();
        this.a = str;
    }

    public static synchronized ay a(String str) {
        ay ayVar;
        try {
            Map map = c;
            ayVar = (ay) map.get(str);
            if (ayVar == null) {
                ayVar = (ay) map.get(d(str));
                if (ayVar == null) {
                    ayVar = new ay(str);
                }
                map.put(str, ayVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return ayVar;
    }

    public static List b(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(a(str));
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static ay c(String str, int i2) {
        ay ayVar = new ay(str);
        c.put(str, ayVar);
        return ayVar;
    }

    public static String d(String str) {
        if (str.startsWith("TLS_")) {
            return "SSL_".concat(str.substring(4));
        }
        return str.startsWith("SSL_") ? "TLS_".concat(str.substring(4)) : str;
    }

    public String toString() {
        return this.a;
    }
}
