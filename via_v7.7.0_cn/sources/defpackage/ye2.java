package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ye2 implements aw {
    public final oy1 c;
    public final wh2 e;
    public final j7 m;
    public sw0 n;
    public final yg2 o;
    public final boolean p;
    public boolean q;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends j7 {
        public a() {
        }

        @Override // defpackage.j7
        public void t() {
            ye2.this.cancel();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public final class b extends zt1 {
    }

    public ye2(oy1 oy1Var, yg2 yg2Var, boolean z) {
        this.c = oy1Var;
        this.o = yg2Var;
        this.p = z;
        this.e = new wh2(oy1Var, z);
        a aVar = new a();
        this.m = aVar;
        aVar.g(oy1Var.f(), TimeUnit.MILLISECONDS);
    }

    public static ye2 h(oy1 oy1Var, yg2 yg2Var, boolean z) {
        ye2 ye2Var = new ye2(oy1Var, yg2Var, z);
        ye2Var.n = oy1Var.n().a(ye2Var);
        return ye2Var;
    }

    @Override // defpackage.aw
    public oh2 a() {
        synchronized (this) {
            if (this.q) {
                throw new IllegalStateException("Already Executed");
            }
            this.q = true;
        }
        c();
        this.m.k();
        this.n.c(this);
        try {
            try {
                this.c.l().b(this);
                oh2 oh2VarG = g();
                if (oh2VarG == null) {
                    throw new IOException("Canceled");
                }
                this.c.l().d(this);
                return oh2VarG;
            } catch (IOException e) {
                IOException iOExceptionI = i(e);
                this.n.b(this, iOExceptionI);
                throw iOExceptionI;
            }
        } catch (Throwable th) {
            this.c.l().d(this);
            throw th;
        }
        this.c.l().d(this);
        throw th;
    }

    public final void c() {
        this.e.i(r62.j().m("response.body().close()"));
    }

    @Override // defpackage.aw
    public void cancel() {
        this.e.b();
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public ye2 clone() {
        return h(this.c, this.o, this.p);
    }

    public oh2 g() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.c.r());
        arrayList.add(this.e);
        arrayList.add(new ak(this.c.k()));
        this.c.s();
        arrayList.add(new wv(null));
        arrayList.add(new z10(this.c));
        if (!this.p) {
            arrayList.addAll(this.c.t());
        }
        arrayList.add(new bw(this.p));
        return new af2(arrayList, null, null, null, 0, this.o, this, this.n, this.c.h(), this.c.C(), this.c.G()).c(this.o);
    }

    public IOException i(IOException iOException) {
        if (!this.m.n()) {
            return iOException;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }
}
