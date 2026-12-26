package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class lh0 implements bc3 {
    public static final String v = "lh0";
    public final gu1 c;
    public final rl0 e;
    public final rn0 m;
    public final pz1 n;
    public final x01 o;
    public final mx0 p;
    public final boolean q;
    public List r;
    public volatile boolean s;
    public volatile he1 t;
    public List u;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements he1.b {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;
        public final /* synthetic */ yk0[] c;

        public a(String str, String str2, yk0[] yk0VarArr) {
            this.a = str;
            this.b = str2;
            this.c = yk0VarArr;
        }

        @Override // he1.b
        public void a() {
            this.c[0] = yk0.f(25);
        }

        @Override // he1.b
        public void b(String str, boolean z) {
            if (lh0.this.e.W()) {
                return;
            }
            lh0.this.e.T(str);
        }

        @Override // he1.b
        public void c(HttpURLConnection httpURLConnection, int i, String str) {
            if (lh0.this.o()) {
                this.c[0] = yk0.f(1);
            } else if (i == 200 || i == 206) {
                this.c[0] = lh0.this.q(httpURLConnection, this.a, this.b) ? null : yk0.f(20);
            } else {
                this.c[0] = yk0.i(i, str);
            }
        }

        @Override // he1.b
        public void d(HttpURLConnection httpURLConnection) {
            lh0.this.f(httpURLConnection, this.a, this.b);
        }

        @Override // he1.b
        public void e(IOException iOException) {
            if (lh0.this.o()) {
                this.c[0] = yk0.h(1, iOException);
                return;
            }
            if (iOException instanceof SocketTimeoutException) {
                this.c[0] = yk0.h(23, iOException);
                return;
            }
            if (iOException instanceof InterruptedIOException) {
                this.c[0] = yk0.h(1, iOException);
                return;
            }
            boolean z = iOException instanceof UnknownHostException;
            yk0[] yk0VarArr = this.c;
            if (z) {
                yk0VarArr[0] = yk0.h(21, iOException);
            } else {
                yk0VarArr[0] = yk0.h(20, iOException);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b implements Callable {
        public final zx c;
        public final CountDownLatch e = new CountDownLatch(1);
        public Future m;
        public boolean n;
        public boolean o;

        public b(zx zxVar) {
            this.c = zxVar;
        }

        public void b() {
            boolean z = false;
            while (true) {
                try {
                    this.e.await();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public vk0 call() {
            synchronized (this) {
                try {
                    if (this.o) {
                        return null;
                    }
                    this.n = true;
                    try {
                        return (vk0) this.c.call();
                    } finally {
                        this.e.countDown();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void d() {
            synchronized (this) {
                try {
                    this.o = true;
                    if (!this.n) {
                        this.e.countDown();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            Future future = this.m;
            if (future != null) {
                future.cancel(true);
            }
        }
    }

    public lh0(mx0 mx0Var, rl0 rl0Var, rn0 rn0Var, x01 x01Var, gu1 gu1Var, pz1 pz1Var, boolean z) {
        this.s = false;
        this.u = null;
        this.p = mx0Var;
        this.e = rl0Var;
        this.n = pz1Var;
        this.m = rn0Var;
        this.o = x01Var;
        this.c = gu1Var;
        this.q = z;
    }

    private void p(int i) {
        if (this.e.q() == i) {
            return;
        }
        int iQ = this.e.q();
        this.e.Q(i);
        this.n.b(this.e, iQ, i);
    }

    @Override // defpackage.bc3
    public synchronized void a() {
        try {
            this.s = true;
            he1 he1Var = this.t;
            if (he1Var != null) {
                he1Var.a();
            }
            List list = this.u;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((zx) it.next()).a();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void f(HttpURLConnection httpURLConnection, String str, String str2) {
        Map mapI = this.e.i();
        if (mapI != null && mapI.size() > 0) {
            for (Map.Entry entry : mapI.entrySet()) {
                if (!"Referer".equalsIgnoreCase((String) entry.getKey()) && !"User-Agent".equalsIgnoreCase((String) entry.getKey())) {
                    httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
            }
        }
        if (str != null) {
            httpURLConnection.setRequestProperty("Referer", str);
        }
        if (str2 != null) {
            httpURLConnection.setRequestProperty("User-Agent", str2);
        }
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public ol0 call() throws Throwable {
        yk0 yk0VarI;
        if (ql0.e(this.e.q())) {
            return ol0.d();
        }
        if (this.e.u()) {
            yk0VarI = null;
        } else {
            p(91);
            yk0VarI = j();
        }
        if (yk0VarI == null) {
            p(92);
            yk0VarI = i();
            if (yk0VarI != null) {
                gz2.a(v, "retry with 1 thread");
                if ((yk0VarI.a() == 24 || yk0VarI.a() == 416) && !(this.e.v() && this.e.a() == 1)) {
                    this.e.O(false);
                    this.e.x(1);
                } else if (yk0VarI.a() >= 400 && yk0VarI.a() < 500 && this.e.a() != 1) {
                    this.e.x(1);
                }
                if (this.q) {
                    this.r = null;
                } else {
                    this.m.m(this.e.j());
                }
                try {
                    TimeUnit.SECONDS.sleep(1L);
                    yk0VarI = i();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    yk0VarI = yk0.h(1, e);
                }
            }
        }
        if (yk0VarI == null) {
            p(100);
            return ol0.d();
        }
        if (yk0VarI.a() == 1) {
            p(80);
        } else if (yk0VarI.a() == 32) {
            p(95);
        } else {
            this.e.A(yk0VarI.c());
            this.e.B(yk0VarI.d());
            p(200);
        }
        return ol0.c(yk0VarI);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x02b7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.yk0 h(defpackage.rl0 r26, java.util.List r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 791
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lh0.h(rl0, java.util.List):yk0");
    }

    public final yk0 i() throws Throwable {
        if (o()) {
            return yk0.f(1);
        }
        List<uk0> listN = n(this.e);
        if (listN == null) {
            return yk0.f(12);
        }
        yk0 yk0VarR = r();
        if (yk0VarR != null) {
            return yk0VarR;
        }
        yk0 yk0VarH = h(this.e, listN);
        if (yk0VarH == null && this.q) {
            long jB = 0;
            for (uk0 uk0Var : listN) {
                if (uk0Var.b() <= 0 || (uk0Var.e() > 0 && uk0Var.b() != uk0Var.e())) {
                    return yk0.f(31);
                }
                jB += uk0Var.b();
            }
            if (this.e.r() > 0 && jB != this.e.r()) {
                return yk0.f(31);
            }
        }
        return yk0VarH;
    }

    public final yk0 j() {
        if (!this.c.a()) {
            return yk0.f(32);
        }
        String strT = this.e.t();
        yk0[] yk0VarArr = new yk0[1];
        String strO = this.e.o();
        String[] strArr = (strO == null || strO.isEmpty()) ? new String[]{this.e.t(), null} : strO.equals(this.e.t()) ? new String[]{null, strO} : new String[]{null, this.e.t(), strO};
        String str = this.e.i() == null ? null : (String) this.e.i().get("User-Agent");
        String[] strArr2 = str == null ? new String[]{null} : new String[]{null, str};
        for (int length = strArr2.length - 1; length >= 0; length--) {
            for (int length2 = strArr.length - 1; length2 >= 0; length2--) {
                if (o()) {
                    return yk0.f(1);
                }
                String str2 = strArr[length2];
                String str3 = strArr2[length];
                this.e.T(strT);
                try {
                    he1 he1Var = new he1(this.e.t(), this.p.b());
                    he1Var.c(new a(str2, str3, yk0VarArr));
                    this.t = he1Var;
                    try {
                        if (o()) {
                            he1Var.a();
                        }
                        he1Var.run();
                        this.t = null;
                        if (o()) {
                            return yk0.f(1);
                        }
                        if (this.e.u()) {
                            return null;
                        }
                        if (yk0VarArr[0].a() == 1 || yk0VarArr[0].a() == 21) {
                            return yk0VarArr[0];
                        }
                    } catch (Throwable th) {
                        this.t = null;
                        throw th;
                    }
                } catch (MalformedURLException e) {
                    return yk0.h(21, e);
                } catch (GeneralSecurityException e2) {
                    return yk0.h(22, e2);
                }
            }
        }
        return yk0VarArr[0];
    }

    public final uk0 k(long j, long j2, long j3) {
        uk0 uk0Var = new uk0();
        uk0Var.n(j);
        uk0Var.l(j2);
        uk0Var.k(j3);
        return uk0Var;
    }

    public final List l(rl0 rl0Var, List list) {
        int size = list.size();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < size; i++) {
            arrayList.add(new ue0(this.p.b(), rl0Var, (uk0) list.get(i), this.o, this.c, this.n));
        }
        return arrayList;
    }

    public final List m(rl0 rl0Var) {
        int i = 0;
        gz2.b(v, "generate chunks for task: %s", rl0Var.toString());
        ArrayList arrayList = new ArrayList();
        if (rl0Var.r() <= 0 || !rl0Var.v()) {
            arrayList.add(k(rl0Var.j(), 0L, 0L));
            return arrayList;
        }
        long jR = rl0Var.r() / ((long) rl0Var.a());
        while (i < rl0Var.a()) {
            long j = ((long) i) * jR;
            arrayList.add(k(rl0Var.j(), j, i == rl0Var.a() - 1 ? rl0Var.r() - j : jR));
            i++;
        }
        return arrayList;
    }

    public final List n(rl0 rl0Var) {
        if (this.q) {
            List list = this.r;
            if (list != null) {
                return list;
            }
            List listM = m(rl0Var);
            this.r = listM;
            return listM;
        }
        List listG = this.m.g(rl0Var.j());
        if (listG != null && !listG.isEmpty()) {
            return listG;
        }
        List listM2 = m(rl0Var);
        return this.m.j(listM2) ? this.m.g(rl0Var.j()) : listM2;
    }

    public final boolean o() {
        return this.s || Thread.currentThread().isInterrupted();
    }

    public final boolean q(HttpURLConnection httpURLConnection, String str, String str2) {
        String contentType = httpURLConnection.getContentType();
        int iIndexOf = contentType == null ? -1 : contentType.indexOf(59);
        if (contentType != null) {
            if (iIndexOf >= 0) {
                contentType = contentType.substring(0, iIndexOf);
            }
            contentType = contentType.trim().toLowerCase(Locale.ROOT);
        }
        String strB = et1.b(contentType);
        if (contentType == null || contentType.equals("application/octet-stream")) {
            String strB2 = pn0.b(httpURLConnection.getURL().toString(), httpURLConnection.getHeaderField("Content-Disposition"), null);
            int iLastIndexOf = strB2.lastIndexOf(46);
            if (iLastIndexOf >= 0) {
                strB = strB2.substring(iLastIndexOf + 1);
                contentType = et1.c(strB, contentType);
            }
        }
        boolean zD = pn0.d(contentType, strB);
        if (!this.e.X() && zD != "text/html".equals(this.e.k())) {
            return false;
        }
        if (this.e.V() && contentType != null && !contentType.equalsIgnoreCase(this.e.k())) {
            String strL = this.e.l();
            if (strB != null && !strB.isEmpty() && !"bin".equals(strB)) {
                int iLastIndexOf2 = strL.lastIndexOf(46);
                if (iLastIndexOf2 >= 0) {
                    strL = strL.substring(0, iLastIndexOf2 + 1).concat(strB);
                } else {
                    strL = strL + '.' + strB;
                }
            }
            this.e.K(strL);
            this.e.J(contentType);
        } else if (this.e.X()) {
            this.e.J(contentType != null ? contentType : "application/octet-stream");
        }
        String headerField = httpURLConnection.getHeaderField("Transfer-Encoding");
        rl0 rl0Var = this.e;
        if (headerField == null) {
            try {
                rl0Var.R(Long.parseLong(httpURLConnection.getHeaderField("Content-Length")));
            } catch (NumberFormatException unused) {
                this.e.R(-1L);
            }
        } else {
            rl0Var.R(-1L);
        }
        if (this.e.r() == -1) {
            this.e.R(pn0.f(httpURLConnection.getHeaderField("Content-Range")));
        }
        this.e.O("bytes".equalsIgnoreCase(httpURLConnection.getHeaderField("Accept-Ranges")) || httpURLConnection.getHeaderField("Content-Range") != null);
        if (zD) {
            this.e.R(-1L);
            this.e.O(false);
        }
        String headerField2 = httpURLConnection.getHeaderField("ETag");
        if (headerField2 != null && !headerField2.isEmpty()) {
            this.e.w("ETag", headerField2);
        }
        this.e.w("Referer", str);
        this.e.w("User-Agent", str2);
        this.e.F(true);
        if (this.e.r() <= 0 || !this.e.v()) {
            this.e.x(1);
            this.e.O(false);
        } else {
            this.e.x(Math.min(Math.max(1, this.e.a()), Math.max(1, (int) Math.ceil(this.e.r() / 1048576.0f))));
        }
        return true;
    }

    public final yk0 r() {
        long length;
        long jR = this.e.v() ? this.e.r() : 0L;
        try {
            r01 r01VarA = this.o.a(this.e.g());
            try {
                try {
                    length = r01VarA.getLength();
                    if (length == jR) {
                        return null;
                    }
                    if (length <= 0) {
                        try {
                            gz2.a(v, "reset chunks downloaded");
                            if (this.q) {
                                Iterator it = this.r.iterator();
                                while (it.hasNext()) {
                                    ((uk0) it.next()).i(0L);
                                }
                            } else {
                                this.m.c(this.e.j());
                            }
                        } catch (IOException e) {
                            e = e;
                            gz2.a(v, e.toString());
                            if (length >= 0) {
                                if (length > jR) {
                                }
                            }
                            return yk0.h(12, e);
                        }
                    }
                    r01VarA.a(jR);
                    r01VarA.b();
                    return null;
                } finally {
                    try {
                        r01VarA.close();
                    } catch (IOException unused) {
                    }
                }
            } catch (IOException e2) {
                e = e2;
                length = -1;
            }
        } catch (IOException | IllegalArgumentException e3) {
            return yk0.h(12, e3);
        }
    }

    public lh0(mx0 mx0Var, rl0 rl0Var, rn0 rn0Var, x01 x01Var, gu1 gu1Var, pz1 pz1Var) {
        this(mx0Var, rl0Var, rn0Var, x01Var, gu1Var, pz1Var, false);
    }
}
