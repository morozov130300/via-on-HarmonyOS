package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ph2 implements Closeable {

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends ph2 {
        public final /* synthetic */ bs1 c;
        public final /* synthetic */ long e;
        public final /* synthetic */ ev m;

        public a(bs1 bs1Var, long j, ev evVar) {
            this.c = bs1Var;
            this.e = j;
            this.m = evVar;
        }

        @Override // defpackage.ph2
        public long e() {
            return this.e;
        }

        @Override // defpackage.ph2
        public bs1 f() {
            return this.c;
        }

        @Override // defpackage.ph2
        public ev j() {
            return this.m;
        }
    }

    public static ph2 g(bs1 bs1Var, long j, ev evVar) {
        if (evVar != null) {
            return new a(bs1Var, j, evVar);
        }
        di2.a("source == null");
        return null;
    }

    public static ph2 h(bs1 bs1Var, byte[] bArr) {
        return g(bs1Var, bArr.length, new okio.a().write(bArr));
    }

    public final InputStream a() {
        return j().c0();
    }

    public final byte[] b() throws IOException {
        long jE = e();
        if (jE > 2147483647L) {
            throw new IOException("Cannot buffer entire body for content length: " + jE);
        }
        ev evVarJ = j();
        try {
            byte[] bArrC = evVarJ.C();
            fl3.g(evVarJ);
            if (jE == -1 || jE == bArrC.length) {
                return bArrC;
            }
            throw new IOException("Content-Length (" + jE + ") and stream length (" + bArrC.length + ") disagree");
        } catch (Throwable th) {
            fl3.g(evVarJ);
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        fl3.g(j());
    }

    public final Charset d() {
        bs1 bs1VarF = f();
        return bs1VarF != null ? bs1VarF.b(fl3.j) : fl3.j;
    }

    public abstract long e();

    public abstract bs1 f();

    public abstract ev j();

    public final String k() {
        ev evVarJ = j();
        try {
            return evVarJ.L(fl3.c(evVarJ, d()));
        } finally {
            fl3.g(evVarJ);
        }
    }
}
