package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class od1 implements ge1 {
    public final oy1 a;
    public final z43 b;
    public final ev c;
    public final dv d;
    public int e = 0;
    public long f = 262144;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public abstract class b implements w33 {
        public final x41 c;
        public boolean e;
        public long m;

        public b() {
            this.c = new x41(od1.this.c.i());
            this.m = 0L;
        }

        @Override // defpackage.w33
        public long V(okio.a aVar, long j) throws IOException {
            try {
                long jV = od1.this.c.V(aVar, j);
                if (jV <= 0) {
                    return jV;
                }
                this.m += jV;
                return jV;
            } catch (IOException e) {
                a(false, e);
                throw e;
            }
        }

        public final void a(boolean z, IOException iOException) {
            od1 od1Var = od1.this;
            int i = od1Var.e;
            if (i == 6) {
                return;
            }
            if (i != 5) {
                nh2.a("state: ", od1.this.e);
                return;
            }
            od1Var.g(this.c);
            od1 od1Var2 = od1.this;
            od1Var2.e = 6;
            z43 z43Var = od1Var2.b;
            if (z43Var != null) {
                z43Var.r(!z, od1Var2, this.m, iOException);
            }
        }

        @Override // defpackage.w33
        public ne3 i() {
            return this.c;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public final class c implements d03 {
        public final x41 c;
        public boolean e;

        public c() {
            this.c = new x41(od1.this.d.i());
        }

        @Override // defpackage.d03
        public void M(okio.a aVar, long j) {
            if (this.e) {
                xu.a("closed");
            } else {
                if (j == 0) {
                    return;
                }
                od1.this.d.N(j);
                od1.this.d.I("\r\n");
                od1.this.d.M(aVar, j);
                od1.this.d.I("\r\n");
            }
        }

        @Override // defpackage.d03, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            if (this.e) {
                return;
            }
            this.e = true;
            od1.this.d.I("0\r\n\r\n");
            od1.this.g(this.c);
            od1.this.e = 3;
        }

        @Override // defpackage.d03, java.io.Flushable
        public synchronized void flush() {
            if (this.e) {
                return;
            }
            od1.this.d.flush();
        }

        @Override // defpackage.d03
        public ne3 i() {
            return this.c;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class d extends b {
        public final te1 o;
        public long p;
        public boolean q;

        public d(te1 te1Var) {
            super();
            this.p = -1L;
            this.q = true;
            this.o = te1Var;
        }

        @Override // od1.b, defpackage.w33
        public long V(okio.a aVar, long j) throws IOException {
            if (j < 0) {
                cv.a("byteCount < 0: ", j);
                return 0L;
            }
            if (this.e) {
                xu.a("closed");
                return 0L;
            }
            if (!this.q) {
                return -1L;
            }
            long j2 = this.p;
            if (j2 == 0 || j2 == -1) {
                b();
                if (!this.q) {
                    return -1L;
                }
            }
            long jV = super.V(aVar, Math.min(j, this.p));
            if (jV != -1) {
                this.p -= jV;
                return jV;
            }
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            a(false, protocolException);
            throw protocolException;
        }

        public final void b() throws ProtocolException {
            if (this.p != -1) {
                od1.this.c.P();
            }
            try {
                this.p = od1.this.c.b0();
                String strTrim = od1.this.c.P().trim();
                if (this.p < 0 || !(strTrim.isEmpty() || strTrim.startsWith(";"))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.p + strTrim + "\"");
                }
                if (this.p == 0) {
                    this.q = false;
                    le1.e(od1.this.a.k(), this.o, od1.this.n());
                    a(true, null);
                }
            } catch (NumberFormatException e) {
                throw new ProtocolException(e.getMessage());
            }
        }

        @Override // defpackage.w33, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.e) {
                return;
            }
            if (this.q && !fl3.p(this, 100, TimeUnit.MILLISECONDS)) {
                a(false, null);
            }
            this.e = true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public final class e implements d03 {
        public final x41 c;
        public boolean e;
        public long m;

        public e(long j) {
            this.c = new x41(od1.this.d.i());
            this.m = j;
        }

        @Override // defpackage.d03
        public void M(okio.a aVar, long j) throws ProtocolException {
            if (this.e) {
                xu.a("closed");
                return;
            }
            fl3.f(aVar.size(), 0L, j);
            if (j <= this.m) {
                od1.this.d.M(aVar, j);
                this.m -= j;
                return;
            }
            throw new ProtocolException("expected " + this.m + " bytes but received " + j);
        }

        @Override // defpackage.d03, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws ProtocolException {
            if (this.e) {
                return;
            }
            this.e = true;
            if (this.m > 0) {
                throw new ProtocolException("unexpected end of stream");
            }
            od1.this.g(this.c);
            od1.this.e = 3;
        }

        @Override // defpackage.d03, java.io.Flushable
        public void flush() {
            if (this.e) {
                return;
            }
            od1.this.d.flush();
        }

        @Override // defpackage.d03
        public ne3 i() {
            return this.c;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class f extends b {
        public long o;

        public f(long j) {
            super();
            this.o = j;
            if (j == 0) {
                a(true, null);
            }
        }

        @Override // od1.b, defpackage.w33
        public long V(okio.a aVar, long j) throws IOException {
            if (j < 0) {
                cv.a("byteCount < 0: ", j);
                return 0L;
            }
            if (this.e) {
                xu.a("closed");
                return 0L;
            }
            long j2 = this.o;
            if (j2 == 0) {
                return -1L;
            }
            long jV = super.V(aVar, Math.min(j2, j));
            if (jV == -1) {
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                a(false, protocolException);
                throw protocolException;
            }
            long j3 = this.o - jV;
            this.o = j3;
            if (j3 == 0) {
                a(true, null);
            }
            return jV;
        }

        @Override // defpackage.w33, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.e) {
                return;
            }
            if (this.o != 0 && !fl3.p(this, 100, TimeUnit.MILLISECONDS)) {
                a(false, null);
            }
            this.e = true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class g extends b {
        public boolean o;

        public g() {
            super();
        }

        @Override // od1.b, defpackage.w33
        public long V(okio.a aVar, long j) throws IOException {
            if (j < 0) {
                cv.a("byteCount < 0: ", j);
                return 0L;
            }
            if (this.e) {
                xu.a("closed");
                return 0L;
            }
            if (this.o) {
                return -1L;
            }
            long jV = super.V(aVar, j);
            if (jV != -1) {
                return jV;
            }
            this.o = true;
            a(true, null);
            return -1L;
        }

        @Override // defpackage.w33, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.e) {
                return;
            }
            if (!this.o) {
                a(false, null);
            }
            this.e = true;
        }
    }

    public od1(oy1 oy1Var, z43 z43Var, ev evVar, dv dvVar) {
        this.a = oy1Var;
        this.b = z43Var;
        this.c = evVar;
        this.d = dvVar;
    }

    @Override // defpackage.ge1
    public void a() {
        this.d.flush();
    }

    @Override // defpackage.ge1
    public d03 b(yg2 yg2Var, long j) {
        if ("chunked".equalsIgnoreCase(yg2Var.c("Transfer-Encoding"))) {
            return h();
        }
        if (j != -1) {
            return j(j);
        }
        xu.a("Cannot stream a request body without chunked encoding or a known content length!");
        return null;
    }

    @Override // defpackage.ge1
    public oh2.a c(boolean z) throws IOException {
        int i = this.e;
        if (i != 1 && i != 3) {
            nh2.a("state: ", this.e);
            return null;
        }
        try {
            x43 x43VarA = x43.a(m());
            oh2.a aVarJ = new oh2.a().n(x43VarA.a).g(x43VarA.b).k(x43VarA.c).j(n());
            if (z && x43VarA.b == 100) {
                return null;
            }
            if (x43VarA.b == 100) {
                this.e = 3;
                return aVarJ;
            }
            this.e = 4;
            return aVarJ;
        } catch (EOFException e2) {
            IOException iOException = new IOException("unexpected end of stream on " + this.b);
            iOException.initCause(e2);
            throw iOException;
        }
    }

    @Override // defpackage.ge1
    public void cancel() {
        ze2 ze2VarD = this.b.d();
        if (ze2VarD != null) {
            ze2VarD.c();
        }
    }

    @Override // defpackage.ge1
    public void d(yg2 yg2Var) {
        o(yg2Var.d(), gh2.a(yg2Var, this.b.d().p().b().type()));
    }

    @Override // defpackage.ge1
    public void e() {
        this.d.flush();
    }

    @Override // defpackage.ge1
    public ph2 f(oh2 oh2Var) {
        z43 z43Var = this.b;
        z43Var.f.q(z43Var.e);
        String strF = oh2Var.f("Content-Type");
        if (!le1.c(oh2Var)) {
            return new bf2(strF, 0L, ry1.c(k(0L)));
        }
        if ("chunked".equalsIgnoreCase(oh2Var.f("Transfer-Encoding"))) {
            return new bf2(strF, -1L, ry1.c(i(oh2Var.o().h())));
        }
        long jB = le1.b(oh2Var);
        return jB != -1 ? new bf2(strF, jB, ry1.c(k(jB))) : new bf2(strF, -1L, ry1.c(l()));
    }

    public void g(x41 x41Var) {
        ne3 ne3VarI = x41Var.i();
        x41Var.j(ne3.d);
        ne3VarI.a();
        ne3VarI.b();
    }

    public d03 h() {
        if (this.e == 1) {
            this.e = 2;
            return new c();
        }
        nh2.a("state: ", this.e);
        return null;
    }

    public w33 i(te1 te1Var) {
        if (this.e == 4) {
            this.e = 5;
            return new d(te1Var);
        }
        nh2.a("state: ", this.e);
        return null;
    }

    public d03 j(long j) {
        if (this.e == 1) {
            this.e = 2;
            return new e(j);
        }
        nh2.a("state: ", this.e);
        return null;
    }

    public w33 k(long j) {
        if (this.e == 4) {
            this.e = 5;
            return new f(j);
        }
        nh2.a("state: ", this.e);
        return null;
    }

    public w33 l() {
        if (this.e != 4) {
            nh2.a("state: ", this.e);
            return null;
        }
        z43 z43Var = this.b;
        if (z43Var == null) {
            xu.a("streamAllocation == null");
            return null;
        }
        this.e = 5;
        z43Var.j();
        return new g();
    }

    public final String m() {
        String strH = this.c.H(this.f);
        this.f -= (long) strH.length();
        return strH;
    }

    public hb1 n() {
        hb1.a aVar = new hb1.a();
        while (true) {
            String strM = m();
            if (strM.length() == 0) {
                return aVar.d();
            }
            th1.a.a(aVar, strM);
        }
    }

    public void o(hb1 hb1Var, String str) {
        if (this.e != 0) {
            nh2.a("state: ", this.e);
            return;
        }
        this.d.I(str).I("\r\n");
        int i = hb1Var.i();
        int i2 = 0;
        while (true) {
            dv dvVar = this.d;
            if (i2 >= i) {
                dvVar.I("\r\n");
                this.e = 1;
                return;
            } else {
                dvVar.I(hb1Var.e(i2)).I(": ").I(hb1Var.j(i2)).I("\r\n");
                i2++;
            }
        }
    }
}
