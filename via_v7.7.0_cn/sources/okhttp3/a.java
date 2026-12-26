package okhttp3;

import defpackage.ay;
import defpackage.fl3;
import defpackage.py1;
import defpackage.xu;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final ay[] e;
    public static final ay[] f;
    public static final a g;
    public static final a h;
    public static final a i;
    public static final a j;
    public final boolean a;
    public final boolean b;
    public final String[] c;
    public final String[] d;

    static {
        ay ayVar = ay.n1;
        ay ayVar2 = ay.o1;
        ay ayVar3 = ay.p1;
        ay ayVar4 = ay.q1;
        ay ayVar5 = ay.r1;
        ay ayVar6 = ay.Z0;
        ay ayVar7 = ay.d1;
        ay ayVar8 = ay.a1;
        ay ayVar9 = ay.e1;
        ay ayVar10 = ay.k1;
        ay ayVar11 = ay.j1;
        ay[] ayVarArr = {ayVar, ayVar2, ayVar3, ayVar4, ayVar5, ayVar6, ayVar7, ayVar8, ayVar9, ayVar10, ayVar11};
        e = ayVarArr;
        ay[] ayVarArr2 = {ayVar, ayVar2, ayVar3, ayVar4, ayVar5, ayVar6, ayVar7, ayVar8, ayVar9, ayVar10, ayVar11, ay.K0, ay.L0, ay.i0, ay.j0, ay.G, ay.K, ay.k};
        f = ayVarArr2;
        C0046a c0046aB = new C0046a(true).b(ayVarArr);
        TlsVersion tlsVersion = TlsVersion.TLS_1_3;
        TlsVersion tlsVersion2 = TlsVersion.TLS_1_2;
        g = c0046aB.f(tlsVersion, tlsVersion2).d(true).a();
        C0046a c0046aB2 = new C0046a(true).b(ayVarArr2);
        TlsVersion tlsVersion3 = TlsVersion.TLS_1_0;
        h = c0046aB2.f(tlsVersion, tlsVersion2, TlsVersion.TLS_1_1, tlsVersion3).d(true).a();
        i = new C0046a(true).b(ayVarArr2).f(tlsVersion3).d(true).a();
        j = new C0046a(false).a();
    }

    public a(C0046a c0046a) {
        this.a = c0046a.a;
        this.c = c0046a.b;
        this.d = c0046a.c;
        this.b = c0046a.d;
    }

    public void a(SSLSocket sSLSocket, boolean z) {
        a aVarE = e(sSLSocket, z);
        String[] strArr = aVarE.d;
        if (strArr != null) {
            sSLSocket.setEnabledProtocols(strArr);
        }
        String[] strArr2 = aVarE.c;
        if (strArr2 != null) {
            sSLSocket.setEnabledCipherSuites(strArr2);
        }
    }

    public List b() {
        String[] strArr = this.c;
        if (strArr != null) {
            return ay.b(strArr);
        }
        return null;
    }

    public boolean c(SSLSocket sSLSocket) {
        if (!this.a) {
            return false;
        }
        String[] strArr = this.d;
        if (strArr != null && !fl3.B(fl3.q, strArr, sSLSocket.getEnabledProtocols())) {
            return false;
        }
        String[] strArr2 = this.c;
        return strArr2 == null || fl3.B(ay.b, strArr2, sSLSocket.getEnabledCipherSuites());
    }

    public boolean d() {
        return this.a;
    }

    public final a e(SSLSocket sSLSocket, boolean z) {
        String[] strArrZ = this.c != null ? fl3.z(ay.b, sSLSocket.getEnabledCipherSuites(), this.c) : sSLSocket.getEnabledCipherSuites();
        String[] strArrZ2 = this.d != null ? fl3.z(fl3.q, sSLSocket.getEnabledProtocols(), this.d) : sSLSocket.getEnabledProtocols();
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        int iW = fl3.w(ay.b, supportedCipherSuites, "TLS_FALLBACK_SCSV");
        if (z && iW != -1) {
            strArrZ = fl3.i(strArrZ, supportedCipherSuites[iW]);
        }
        return new C0046a(this).c(strArrZ).e(strArrZ2).a();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        a aVar = (a) obj;
        boolean z = this.a;
        if (z != aVar.a) {
            return false;
        }
        return !z || (Arrays.equals(this.c, aVar.c) && Arrays.equals(this.d, aVar.d) && this.b == aVar.b);
    }

    public boolean f() {
        return this.b;
    }

    public List g() {
        String[] strArr = this.d;
        if (strArr != null) {
            return TlsVersion.forJavaNames(strArr);
        }
        return null;
    }

    public int hashCode() {
        if (this.a) {
            return ((((527 + Arrays.hashCode(this.c)) * 31) + Arrays.hashCode(this.d)) * 31) + (!this.b ? 1 : 0);
        }
        return 17;
    }

    public String toString() {
        if (!this.a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + (this.c != null ? b().toString() : "[all enabled]") + ", tlsVersions=" + (this.d != null ? g().toString() : "[all enabled]") + ", supportsTlsExtensions=" + this.b + ")";
    }

    /* JADX INFO: renamed from: okhttp3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class C0046a {
        public boolean a;
        public String[] b;
        public String[] c;
        public boolean d;

        public C0046a(a aVar) {
            this.a = aVar.a;
            this.b = aVar.c;
            this.c = aVar.d;
            this.d = aVar.b;
        }

        public a a() {
            return new a(this);
        }

        public C0046a b(ay... ayVarArr) {
            if (!this.a) {
                xu.a("no cipher suites for cleartext connections");
                return null;
            }
            String[] strArr = new String[ayVarArr.length];
            for (int i = 0; i < ayVarArr.length; i++) {
                strArr[i] = ayVarArr[i].a;
            }
            return c(strArr);
        }

        public C0046a c(String... strArr) {
            if (!this.a) {
                xu.a("no cipher suites for cleartext connections");
                return null;
            }
            if (strArr.length != 0) {
                this.b = (String[]) strArr.clone();
                return this;
            }
            py1.a("At least one cipher suite is required");
            return null;
        }

        public C0046a d(boolean z) {
            if (this.a) {
                this.d = z;
                return this;
            }
            xu.a("no TLS extensions for cleartext connections");
            return null;
        }

        public C0046a e(String... strArr) {
            if (!this.a) {
                xu.a("no TLS versions for cleartext connections");
                return null;
            }
            if (strArr.length != 0) {
                this.c = (String[]) strArr.clone();
                return this;
            }
            py1.a("At least one TLS version is required");
            return null;
        }

        public C0046a f(TlsVersion... tlsVersionArr) {
            if (!this.a) {
                xu.a("no TLS versions for cleartext connections");
                return null;
            }
            String[] strArr = new String[tlsVersionArr.length];
            for (int i = 0; i < tlsVersionArr.length; i++) {
                strArr[i] = tlsVersionArr[i].javaName;
            }
            return e(strArr);
        }

        public C0046a(boolean z) {
            this.a = z;
        }
    }
}
