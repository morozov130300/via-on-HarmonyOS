package defpackage;

import android.os.SystemClock;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.security.GeneralSecurityException;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ue0 implements zx {
    public static final String x = "ue0";
    public final Executor c;
    public final rl0 e;
    public final uk0 m;
    public final pz1 n;
    public final x01 o;
    public final gu1 p;
    public volatile he1 r;
    public long t;
    public long u;
    public volatile boolean q = false;
    public HttpURLConnection s = null;
    public long v = 0;
    public long w = 0;

    public ue0(Executor executor, rl0 rl0Var, uk0 uk0Var, x01 x01Var, gu1 gu1Var, pz1 pz1Var) {
        this.c = executor;
        this.e = rl0Var;
        this.m = uk0Var;
        this.o = x01Var;
        this.p = gu1Var;
        this.n = pz1Var;
    }

    @Override // defpackage.zx
    public void a() {
        this.q = true;
        he1 he1Var = this.r;
        if (he1Var != null) {
            he1Var.a();
        }
    }

    public final void g(HttpURLConnection httpURLConnection, boolean z) {
        String str = null;
        if (this.e.i() != null && this.e.i().size() > 0) {
            for (Map.Entry entry : this.e.i().entrySet()) {
                if ("ETag".equalsIgnoreCase((String) entry.getKey())) {
                    str = (String) entry.getValue();
                } else if (!"Referer".equalsIgnoreCase((String) entry.getKey()) || entry.getValue() == null) {
                    httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                } else {
                    httpURLConnection.setRequestProperty("Referer", (String) entry.getValue());
                }
            }
        }
        httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
        httpURLConnection.setRequestProperty("Connection", "close");
        if (z && str != null) {
            httpURLConnection.addRequestProperty("If-Match", str);
        }
        if (this.m.e() > 0) {
            httpURLConnection.addRequestProperty("Range", "bytes=" + this.m.a() + "-" + this.m.c());
        }
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public vk0 call() throws Throwable {
        yk0 yk0VarI;
        if (this.m.e() > 0 && this.m.b() == this.m.e()) {
            return vk0.e(this.m);
        }
        this.m.m(0L);
        if (!this.e.v()) {
            this.m.i(0L);
        }
        this.w = SystemClock.elapsedRealtime();
        this.v = this.m.b();
        this.t = SystemClock.elapsedRealtime();
        this.u = this.m.b();
        HttpURLConnection httpURLConnection = this.s;
        if (httpURLConnection != null) {
            yk0VarI = n(httpURLConnection);
            this.s = null;
        } else {
            yk0VarI = i();
        }
        uk0 uk0Var = this.m;
        return yk0VarI != null ? vk0.d(uk0Var, yk0VarI) : vk0.e(uk0Var);
    }

    public final yk0 i() {
        if (!this.p.a()) {
            return yk0.f(32);
        }
        try {
            he1 he1Var = new he1(this.e.t(), this.c);
            yk0[] yk0VarArr = new yk0[1];
            he1Var.c(new a(this.m.b() > 0, yk0VarArr));
            this.r = he1Var;
            try {
                if (l()) {
                    he1Var.a();
                }
                he1Var.run();
                return yk0VarArr[0];
            } finally {
                this.r = null;
            }
        } catch (MalformedURLException e) {
            return yk0.h(21, e);
        } catch (GeneralSecurityException e2) {
            return yk0.h(22, e2);
        }
    }

    public final yk0 j(IOException iOException) {
        gz2.c(x, iOException.getMessage(), iOException);
        if (l()) {
            return yk0.h(1, iOException);
        }
        if (iOException instanceof SocketTimeoutException) {
            return yk0.h(23, iOException);
        }
        return iOException instanceof InterruptedIOException ? yk0.h(1, iOException) : yk0.h(20, iOException);
    }

    public final boolean k(String str) {
        char cCharAt;
        if (str != null && str.regionMatches(true, 0, "bytes ", 0, 6)) {
            int iIndexOf = str.indexOf(45, 6);
            int i = iIndexOf + 1;
            int iIndexOf2 = str.indexOf(47, i);
            if (iIndexOf > 6 && iIndexOf2 > i && iIndexOf2 != str.length() - 1) {
                int i2 = iIndexOf2 + 1;
                boolean zEquals = "*".equals(str.substring(i2));
                for (int i3 = 6; i3 < str.length(); i3++) {
                    if (i3 != iIndexOf && i3 != iIndexOf2 && ((!zEquals || i3 != i2) && ((cCharAt = str.charAt(i3)) < '0' || cCharAt > '9'))) {
                        return false;
                    }
                }
                try {
                    long j = Long.parseLong(str.substring(6, iIndexOf));
                    long j2 = Long.parseLong(str.substring(i, iIndexOf2));
                    if (j == this.m.a() && j2 >= j && ((this.m.e() <= 0 || j2 <= this.m.c()) && (zEquals || Long.parseLong(str.substring(i2)) > j2))) {
                        return true;
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        return false;
    }

    public final boolean l() {
        return this.q || Thread.currentThread().isInterrupted();
    }

    public final yk0 m(InputStream inputStream, r01 r01Var) {
        byte[] bArr = new byte[4096];
        try {
            r01Var.c(this.m.f() + this.m.b());
            while (!l()) {
                try {
                    int i = inputStream.read(bArr, 0, 4096);
                    if (i != -1) {
                        try {
                            r01Var.write(bArr, 0, i);
                            uk0 uk0Var = this.m;
                            uk0Var.i(uk0Var.b() + ((long) i));
                            yk0 yk0VarO = o(r01Var, false);
                            if (yk0VarO != null) {
                                return yk0VarO;
                            }
                            if (this.m.e() <= 0 || this.m.b() < this.m.e()) {
                            }
                        } catch (IOException e) {
                            gz2.c(x, e.getMessage(), e);
                            return yk0.h(12, e);
                        }
                    }
                    try {
                        o(r01Var, true);
                        if (this.m.e() <= 0 || Math.abs(this.m.b() - this.m.e()) <= 1) {
                            return null;
                        }
                        return yk0.f(31);
                    } catch (IOException e2) {
                        gz2.c(x, e2.getMessage(), e2);
                        return yk0.h(12, e2);
                    }
                } catch (IOException e3) {
                    return j(e3);
                }
            }
            return yk0.f(1);
        } catch (IOException | IllegalAccessException e4) {
            gz2.c(x, e4.getMessage(), e4);
            return yk0.f(12);
        }
    }

    /* JADX WARN: Code duplicated, block: B:86:0x0110 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0100 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.InputStream] */
    public final yk0 n(HttpURLConnection httpURLConnection) throws Throwable {
        r01 r01Var;
        if (l()) {
            return yk0.f(1);
        }
        boolean z = (((this.m.e() > 0L ? 1 : (this.m.e() == 0L ? 0 : -1)) > 0) || "close".equalsIgnoreCase(httpURLConnection.getHeaderField("Connection")) || "chunked".equalsIgnoreCase(httpURLConnection.getHeaderField("Transfer-Encoding"))) ? false : true;
        try {
            long j = Long.parseLong(httpURLConnection.getHeaderField("Content-Length"));
            if (this.m.e() > 0 && j > this.m.e()) {
                return yk0.f(24);
            }
            if (z && j > 0 && this.m.f() == 0) {
                this.m.k(j);
            } else if (z) {
                gz2.d(x, "Can not get content length");
                return yk0.f(24);
            }
            ?? r0 = 0;
            try {
                try {
                    try {
                        InputStream inputStream = httpURLConnection.getInputStream();
                        try {
                            r01 r01VarA = this.o.a(this.e.g());
                            yk0 yk0VarM = m(inputStream, r01VarA);
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException e) {
                                    gz2.c(x, e.getMessage(), e);
                                }
                            }
                            if (r01VarA != null) {
                                try {
                                    r01VarA.close();
                                } catch (IOException e2) {
                                    gz2.c(x, e2.getMessage(), e2);
                                }
                            }
                            return yk0VarM;
                        } catch (IOException | IllegalArgumentException e3) {
                            gz2.c(x, e3.getMessage(), e3);
                            yk0 yk0VarH = yk0.h(12, e3);
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException e4) {
                                    gz2.c(x, e4.getMessage(), e4);
                                }
                            }
                            return yk0VarH;
                        }
                    } catch (IOException e5) {
                        return j(e5);
                    }
                } catch (Throwable th) {
                    th = th;
                    r01Var = null;
                    if (r0 != 0) {
                        try {
                            r0.close();
                        } catch (IOException e6) {
                            gz2.c(x, e6.getMessage(), e6);
                        }
                    }
                    if (r01Var != null) {
                        throw th;
                    }
                    try {
                        r01Var.close();
                        throw th;
                    } catch (IOException e7) {
                        gz2.c(x, e7.getMessage(), e7);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                r0 = httpURLConnection;
                r01Var = null;
                if (r0 != 0) {
                    r0.close();
                }
                if (r01Var != null) {
                    throw th;
                }
                r01Var.close();
                throw th;
            }
        } catch (NumberFormatException e8) {
            if (z) {
                gz2.c(x, e8.getMessage(), e8);
                return yk0.f(24);
            }
        }
    }

    public final yk0 o(r01 r01Var, boolean z) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jB = this.m.b();
        long j = jElapsedRealtime - this.t;
        if (j > 500) {
            long jG = ((jB - this.u) * 1000) / j;
            uk0 uk0Var = this.m;
            if (uk0Var.g() != 0) {
                jG = ((this.m.g() * 3) + jG) / 4;
            }
            uk0Var.m(jG);
            this.t = jElapsedRealtime;
            this.u = jB;
        }
        if (jElapsedRealtime - this.w <= 1000 && !z) {
            return null;
        }
        if (jB != this.v) {
            r01Var.b();
        }
        this.v = jB;
        this.w = jElapsedRealtime;
        pz1 pz1Var = this.n;
        rl0 rl0Var = this.e;
        uk0 uk0Var2 = this.m;
        pz1Var.a(rl0Var, uk0Var2, uk0Var2.b(), this.m.e());
        return null;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements he1.b {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ yk0[] b;

        public a(boolean z, yk0[] yk0VarArr) {
            this.a = z;
            this.b = yk0VarArr;
        }

        @Override // he1.b
        public void a() {
            this.b[0] = yk0.f(25);
        }

        @Override // he1.b
        public void c(HttpURLConnection httpURLConnection, int i, String str) {
            if (i == 200) {
                if (!this.a) {
                    this.b[0] = ue0.this.n(httpURLConnection);
                    return;
                } else {
                    gz2.d(ue0.x, "Can not resume");
                    this.b[0] = yk0.f(24);
                    return;
                }
            }
            if (i != 206) {
                this.b[0] = yk0.i(i, str);
                return;
            }
            boolean zK = ue0.this.k(httpURLConnection.getHeaderField("Content-Range"));
            yk0[] yk0VarArr = this.b;
            if (zK) {
                yk0VarArr[0] = ue0.this.n(httpURLConnection);
            } else {
                yk0VarArr[0] = yk0.f(24);
            }
        }

        @Override // he1.b
        public void d(HttpURLConnection httpURLConnection) {
            ue0.this.g(httpURLConnection, this.a);
        }

        @Override // he1.b
        public void e(IOException iOException) {
            gz2.c(ue0.x, iOException.getMessage(), iOException);
            if (ue0.this.l()) {
                this.b[0] = yk0.h(1, iOException);
                return;
            }
            if (iOException instanceof SocketTimeoutException) {
                this.b[0] = yk0.h(23, iOException);
                return;
            }
            if (iOException instanceof InterruptedIOException) {
                this.b[0] = yk0.h(1, iOException);
                return;
            }
            boolean z = iOException instanceof UnknownHostException;
            yk0[] yk0VarArr = this.b;
            if (z) {
                yk0VarArr[0] = yk0.h(21, iOException);
            } else {
                yk0VarArr[0] = yk0.h(20, iOException);
            }
        }

        @Override // he1.b
        public void b(String str, boolean z) {
        }
    }
}
