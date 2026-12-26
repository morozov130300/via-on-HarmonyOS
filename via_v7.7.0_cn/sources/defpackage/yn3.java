package defpackage;

import com.tuyafeng.wormhole.DavTransport;
import com.tuyafeng.wormhole.WebDavException;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class yn3 {
    public final m71 a;
    public final String b;
    public final boolean c;
    public final List d;
    public final DavTransport e;

    public yn3(String str, String str2, String str3, boolean z, boolean z2, m71 m71Var) throws WebDavException {
        List listG;
        str.getClass();
        str2.getClass();
        str3.getClass();
        m71Var.getClass();
        this.a = m71Var;
        String strD = zn3.d(str, "", false, 4, null);
        this.b = strD;
        this.c = s53.v(w53.K0(w53.K0(w53.G0(strD, "://", null, 2, null), '/', null, 2, null), ':', null, 2, null), "dav.jianguoyun.com", true);
        List listG2 = ro3.g(strD, strD);
        if (listG2 == null || (listG = tz.G(listG2, 1)) == null) {
            throw new WebDavException("Invalid WebDAV base URL", 0, 2, null);
        }
        this.d = listG;
        this.e = new DavTransport(strD, str2, str3, z, z2);
    }

    public static /* synthetic */ io3 h(yn3 yn3Var, String str, String str2, boolean z, String str3, int i, Object obj) {
        if ((i & 8) != 0) {
            str3 = null;
        }
        return yn3Var.g(str, str2, z, str3);
    }

    public static final tc0 l(yn3 yn3Var, String str, Map map, String str2) {
        return DavTransport.e(yn3Var.e, "PUT", str, map, null, str2, null, 40, null);
    }

    public final Pair a(io3 io3Var) throws WebDavException {
        if (!io3Var.c()) {
            return zg3.a("If-None-Match", "*");
        }
        if (io3Var.b() != null) {
            return zg3.a("If-Match", io3Var.b());
        }
        String strD = io3Var.d();
        if (strD == null || strD.length() == 0) {
            throw new WebDavException("The server provides no file version for a safe update", 0, 2, null);
        }
        return zg3.a("If-Unmodified-Since", io3Var.d());
    }

    public final void b(String str) throws WebDavException {
        str.getClass();
        DavTransport.e(this.e, "MKCOL", q(w53.N0(str, '/') + '/'), null, null, null, null, 60, null).a();
    }

    public final boolean c(String str) throws WebDavException {
        String str2 = "";
        boolean z = false;
        for (String str3 : w53.x0(str, new char[]{'/'}, false, 0, 6, null)) {
            if (str3.length() != 0) {
                String str4 = str2 + str3 + '/';
                try {
                    if (i(str4)) {
                        str2 = str4;
                    } else {
                        b(str4);
                        str2 = str4;
                        z = true;
                    }
                } catch (WebDavException e) {
                    if (e.getStatus() != 405) {
                        throw e;
                    }
                }
            }
        }
        return z;
    }

    public final void d(String str) throws WebDavException {
        str.getClass();
        DavTransport.e(this.e, "DELETE", q(str), null, null, null, null, 60, null).a();
    }

    public final void e(String str, io3 io3Var) throws WebDavException {
        str.getClass();
        io3Var.getClass();
        DavTransport.e(this.e, "DELETE", q(str), nq1.f(a(io3Var)), null, null, null, 56, null).a();
    }

    public final io3 f(String str, String str2) {
        str.getClass();
        str2.getClass();
        return h(this, str, str2, true, null, 8, null);
    }

    public final io3 g(String str, String str2, boolean z, String str3) throws WebDavException {
        str.getClass();
        str2.getClass();
        String strP = p(str3);
        tc0 tc0VarE = DavTransport.e(this.e, "GET", q(str), strP == null ? a.h() : nq1.f(zg3.a("If-None-Match", strP)), null, null, str2, 24, null);
        if (strP != null) {
            if (tc0VarE.f() == 304 && (tc0VarE.b() == null || ai1.a(tc0VarE.b(), strP))) {
                return new io3(true, strP, tc0VarE.c(), true);
            }
            if (lz.k(304, 400, 405, 412, 501).contains(Integer.valueOf(tc0VarE.f()))) {
                tc0VarE = DavTransport.e(this.e, "GET", q(str), null, null, null, str2, 28, null);
            }
        }
        if (z && tc0VarE.f() == 409) {
            String strL0 = w53.L0(str, '/', "");
            if (strL0.length() > 0) {
                if (!i(strL0 + '/')) {
                    return new io3(false, null, null, false, 8, null);
                }
            }
        }
        if (z && tc0VarE.f() == 404) {
            return new io3(false, null, null, false, 8, null);
        }
        tc0VarE.a();
        return new io3(true, p(tc0VarE.b()), tc0VarE.c(), false, 8, null);
    }

    public final boolean i(String str) throws WebDavException {
        str.getClass();
        tc0 tc0VarE = DavTransport.e(this.e, "HEAD", q(str), null, null, null, null, 60, null);
        int iF = tc0VarE.f();
        if (iF == 403) {
            return true;
        }
        if (iF == 404) {
            return false;
        }
        tc0VarE.a();
        return true;
    }

    public final boolean j() {
        return this.c;
    }

    public final List k(String str, String str2) throws WebDavException {
        String strQ = q(str);
        tc0 tc0VarE = DavTransport.e(this.e, "PROPFIND", strQ, a.j(zg3.a("Depth", str2), zg3.a("Content-Type", "text/xml; charset=utf-8")), "<D:propfind xmlns:D=\"DAV:\"><D:allprop/></D:propfind>", null, null, 48, null);
        tc0VarE.a();
        byte[] bArrH = tc0VarE.h();
        if (bArrH == null) {
            throw new WebDavException("Missing WebDAV multistatus response", 0, 2, null);
        }
        String strG = tc0VarE.g();
        if (strG != null) {
            strQ = strG;
        }
        sc0 sc0Var = new sc0(strQ, this.d, ai1.a(str2, "0") ? ro3.g(strQ, strQ) : null);
        ro3.l(bArrH, sc0Var);
        return sc0Var.b();
    }

    public final String m(String str, String str2, String str3, io3 io3Var, boolean z) throws Exception {
        str.getClass();
        str2.getClass();
        str3.getClass();
        if (!this.c || io3Var == null || io3Var.c()) {
            Map mapL = a.l(zg3.a("Content-Type", str3));
            if (io3Var != null) {
                Pair pairA = a(io3Var);
                mapL.put(pairA.getFirst(), pairA.getSecond());
            }
            String strQ = q(str);
            tc0 tc0VarL = l(this, strQ, mapL, str2);
            if (z && ((tc0VarL.f() == 404 || tc0VarL.f() == 409) && c(w53.L0(str, '/', "")))) {
                tc0VarL = l(this, strQ, mapL, str2);
            }
            tc0VarL.a();
            return p(tc0VarL.b());
        }
        String str4 = str + '.' + w62.f() + ".tmp";
        try {
            m(str4, str2, str3, null, z);
            tc0 tc0VarE = DavTransport.e(this.e, "MOVE", q(str4), a.j(zg3.a("Destination", q(str)), zg3.a("Overwrite", "F")), null, null, null, 56, null);
            if (tc0VarE.f() == 409 && i(str)) {
                throw new WebDavException(tc0VarE, 412);
            }
            tc0VarE.a();
            return null;
        } catch (Exception e) {
            if ((e instanceof WebDavException) && zn3.f((WebDavException) e)) {
                throw e;
            }
            try {
                d(str4);
                throw e;
            } catch (Exception e2) {
                ix0.a(e, e2);
                throw e;
            }
        }
    }

    public final ho3 o(String str) {
        str.getClass();
        return (ho3) tz.J(k(str, "0"));
    }

    public final String p(String str) {
        if (str != null) {
            if (str.length() >= 2 && a63.U0(str) == '\"' && a63.W0(str) == '\"') {
                String strSubstring = str.substring(1, w53.Q(str));
                for (int i = 0; i < strSubstring.length(); i++) {
                    char cCharAt = strSubstring.charAt(i);
                    if (cCharAt == '!' || ('#' <= cCharAt && cCharAt < 127)) {
                    }
                }
                return str;
            }
            if (this.c && str.length() > 0 && !s53.E(str, "W/", true)) {
                for (int i2 = 0; i2 < str.length(); i2++) {
                    char cCharAt2 = str.charAt(i2);
                    if (('a' <= cCharAt2 && cCharAt2 < '{') || (('A' <= cCharAt2 && cCharAt2 < '[') || (('0' <= cCharAt2 && cCharAt2 < ':') || w53.K("_+/=-", cCharAt2, false, 2, null)))) {
                    }
                }
                return str;
            }
        }
        return null;
    }

    public final String q(String str) {
        return (String) this.a.invoke(this.b, str);
    }
}
