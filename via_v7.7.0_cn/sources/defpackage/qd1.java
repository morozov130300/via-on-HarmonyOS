package defpackage;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import okhttp3.Protocol;
import okhttp3.internal.http2.ErrorCode;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class qd1 implements ge1 {
    public static final List f = fl3.u("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");
    public static final List g = fl3.u("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");
    public final sh1.a a;
    public final z43 b;
    public final rd1 c;
    public td1 d;
    public final Protocol e;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends w41 {
        public boolean e;
        public long m;

        public a(w33 w33Var) {
            super(w33Var);
            this.e = false;
            this.m = 0L;
        }

        @Override // defpackage.w41, defpackage.w33
        public long V(okio.a aVar, long j) throws IOException {
            try {
                long jV = a().V(aVar, j);
                if (jV <= 0) {
                    return jV;
                }
                this.m += jV;
                return jV;
            } catch (IOException e) {
                b(e);
                throw e;
            }
        }

        public final void b(IOException iOException) {
            if (this.e) {
                return;
            }
            this.e = true;
            qd1 qd1Var = qd1.this;
            qd1Var.b.r(false, qd1Var, this.m, iOException);
        }

        @Override // defpackage.w41, defpackage.w33, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            super.close();
            b(null);
        }
    }

    public qd1(oy1 oy1Var, sh1.a aVar, z43 z43Var, rd1 rd1Var) {
        this.a = aVar;
        this.b = z43Var;
        this.c = rd1Var;
        List listY = oy1Var.y();
        Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
        this.e = listY.contains(protocol) ? protocol : Protocol.HTTP_2;
    }

    public static List g(yg2 yg2Var) {
        hb1 hb1VarD = yg2Var.d();
        ArrayList arrayList = new ArrayList(hb1VarD.i() + 4);
        arrayList.add(new fb1(fb1.f, yg2Var.f()));
        arrayList.add(new fb1(fb1.g, gh2.c(yg2Var.h())));
        String strC = yg2Var.c("Host");
        if (strC != null) {
            arrayList.add(new fb1(fb1.i, strC));
        }
        arrayList.add(new fb1(fb1.h, yg2Var.h().C()));
        int i = hb1VarD.i();
        for (int i2 = 0; i2 < i; i2++) {
            ByteString byteStringEncodeUtf8 = ByteString.encodeUtf8(hb1VarD.e(i2).toLowerCase(Locale.US));
            if (!f.contains(byteStringEncodeUtf8.utf8())) {
                arrayList.add(new fb1(byteStringEncodeUtf8, hb1VarD.j(i2)));
            }
        }
        return arrayList;
    }

    public static oh2.a h(hb1 hb1Var, Protocol protocol) throws ProtocolException {
        hb1.a aVar = new hb1.a();
        int i = hb1Var.i();
        x43 x43VarA = null;
        for (int i2 = 0; i2 < i; i2++) {
            String strE = hb1Var.e(i2);
            String strJ = hb1Var.j(i2);
            if (strE.equals(":status")) {
                x43VarA = x43.a("HTTP/1.1 " + strJ);
            } else if (!g.contains(strE)) {
                th1.a.b(aVar, strE, strJ);
            }
        }
        if (x43VarA != null) {
            return new oh2.a().n(protocol).g(x43VarA.b).k(x43VarA.c).j(aVar.d());
        }
        throw new ProtocolException("Expected ':status' header not present");
    }

    @Override // defpackage.ge1
    public void a() {
        this.d.j().close();
    }

    @Override // defpackage.ge1
    public d03 b(yg2 yg2Var, long j) {
        return this.d.j();
    }

    @Override // defpackage.ge1
    public oh2.a c(boolean z) throws ProtocolException {
        oh2.a aVarH = h(this.d.s(), this.e);
        if (z && th1.a.d(aVarH) == 100) {
            return null;
        }
        return aVarH;
    }

    @Override // defpackage.ge1
    public void cancel() {
        td1 td1Var = this.d;
        if (td1Var != null) {
            td1Var.h(ErrorCode.CANCEL);
        }
    }

    @Override // defpackage.ge1
    public void d(yg2 yg2Var) {
        if (this.d != null) {
            return;
        }
        td1 td1VarL = this.c.l(g(yg2Var), yg2Var.a() != null);
        this.d = td1VarL;
        ne3 ne3VarN = td1VarL.n();
        long jA = this.a.a();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ne3VarN.g(jA, timeUnit);
        this.d.u().g(this.a.b(), timeUnit);
    }

    @Override // defpackage.ge1
    public void e() {
        this.c.flush();
    }

    @Override // defpackage.ge1
    public ph2 f(oh2 oh2Var) {
        z43 z43Var = this.b;
        z43Var.f.q(z43Var.e);
        return new bf2(oh2Var.f("Content-Type"), le1.b(oh2Var), ry1.c(new a(this.d.k())));
    }
}
