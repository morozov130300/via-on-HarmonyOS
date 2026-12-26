package defpackage;

import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.List;
import okhttp3.internal.connection.RouteException;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class z43 {
    public final w2 a;
    public gi2.a b;
    public ei2 c;
    public final c20 d;
    public final aw e;
    public final sw0 f;
    public final Object g;
    public final gi2 h;
    public int i;
    public ze2 j;
    public boolean k;
    public boolean l;
    public boolean m;
    public ge1 n;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a extends WeakReference {
        public final Object a;

        public a(z43 z43Var, Object obj) {
            super(z43Var);
            this.a = obj;
        }
    }

    public z43(c20 c20Var, w2 w2Var, aw awVar, sw0 sw0Var, Object obj) {
        this.d = c20Var;
        this.a = w2Var;
        this.e = awVar;
        this.f = sw0Var;
        this.h = new gi2(w2Var, p(), awVar, sw0Var);
        this.g = obj;
    }

    public void a(ze2 ze2Var, boolean z) {
        if (this.j != null) {
            throw new IllegalStateException();
        }
        this.j = ze2Var;
        this.k = z;
        ze2Var.n.add(new a(this, this.g));
    }

    public void b() {
        ge1 ge1Var;
        ze2 ze2Var;
        synchronized (this.d) {
            this.m = true;
            ge1Var = this.n;
            ze2Var = this.j;
        }
        if (ge1Var != null) {
            ge1Var.cancel();
        } else if (ze2Var != null) {
            ze2Var.c();
        }
    }

    public ge1 c() {
        ge1 ge1Var;
        synchronized (this.d) {
            ge1Var = this.n;
        }
        return ge1Var;
    }

    public synchronized ze2 d() {
        return this.j;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0046  */
    public final Socket e(boolean z, boolean z2, boolean z3) {
        Socket socketQ;
        if (z3) {
            this.n = null;
        }
        if (z2) {
            this.l = true;
        }
        ze2 ze2Var = this.j;
        if (ze2Var != null) {
            if (z) {
                ze2Var.k = true;
            }
            if (this.n == null && (this.l || ze2Var.k)) {
                l(ze2Var);
                if (this.j.n.isEmpty()) {
                    this.j.o = System.nanoTime();
                    if (th1.a.e(this.d, this.j)) {
                        socketQ = this.j.q();
                    } else {
                        socketQ = null;
                    }
                } else {
                    socketQ = null;
                }
                this.j = null;
                return socketQ;
            }
        }
        return null;
    }

    public final ze2 f(int i, int i2, int i3, int i4, boolean z) {
        ze2 ze2Var;
        Socket socketN;
        ze2 ze2Var2;
        Socket socketF;
        ei2 ei2VarC;
        boolean z2;
        boolean z3;
        ze2 ze2Var3;
        gi2.a aVar;
        synchronized (this.d) {
            try {
                if (this.l) {
                    throw new IllegalStateException("released");
                }
                if (this.n != null) {
                    throw new IllegalStateException("codec != null");
                }
                if (this.m) {
                    throw new IOException("Canceled");
                }
                ze2Var = this.j;
                socketN = n();
                ze2Var2 = this.j;
                socketF = null;
                if (ze2Var2 != null) {
                    ze2Var = null;
                } else {
                    ze2Var2 = null;
                }
                if (!this.k) {
                    ze2Var = null;
                }
                if (ze2Var2 == null) {
                    th1.a.h(this.d, this.a, this, null);
                    ze2 ze2Var4 = this.j;
                    if (ze2Var4 != null) {
                        ze2Var2 = ze2Var4;
                        z2 = true;
                        ei2VarC = null;
                    } else {
                        ei2VarC = this.c;
                    }
                } else {
                    ei2VarC = null;
                }
                z2 = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        fl3.h(socketN);
        if (ze2Var != null) {
            this.f.h(this.e, ze2Var);
        }
        if (z2) {
            this.f.g(this.e, ze2Var2);
        }
        if (ze2Var2 != null) {
            return ze2Var2;
        }
        if (ei2VarC != null || ((aVar = this.b) != null && aVar.b())) {
            z3 = false;
        } else {
            this.b = this.h.e();
            z3 = true;
        }
        synchronized (this.d) {
            try {
                if (this.m) {
                    throw new IOException("Canceled");
                }
                if (z3) {
                    List listA = this.b.a();
                    int size = listA.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        ei2 ei2Var = (ei2) listA.get(i5);
                        th1.a.h(this.d, this.a, this, ei2Var);
                        ze2 ze2Var5 = this.j;
                        if (ze2Var5 != null) {
                            this.c = ei2Var;
                            ze2Var2 = ze2Var5;
                            z2 = true;
                            break;
                        }
                    }
                }
                if (!z2) {
                    if (ei2VarC == null) {
                        ei2VarC = this.b.c();
                    }
                    this.c = ei2VarC;
                    this.i = 0;
                    ze2Var2 = new ze2(this.d, ei2VarC);
                    a(ze2Var2, false);
                }
                ze2Var3 = ze2Var2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z2) {
            this.f.g(this.e, ze2Var3);
            return ze2Var3;
        }
        ze2Var3.d(i, i2, i3, i4, z, this.e, this.f);
        p().a(ze2Var3.p());
        synchronized (this.d) {
            try {
                this.k = true;
                th1.a.i(this.d, ze2Var3);
                if (ze2Var3.n()) {
                    socketF = th1.a.f(this.d, this.a, this);
                    ze2Var3 = this.j;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        fl3.h(socketF);
        this.f.g(this.e, ze2Var3);
        return ze2Var3;
    }

    public final ze2 g(int i, int i2, int i3, int i4, boolean z, boolean z2) {
        while (true) {
            ze2 ze2VarF = f(i, i2, i3, i4, z);
            synchronized (this.d) {
                try {
                    if (ze2VarF.l == 0) {
                        return ze2VarF;
                    }
                    if (ze2VarF.m(z2)) {
                        return ze2VarF;
                    }
                    j();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public boolean h() {
        if (this.c != null) {
            return true;
        }
        gi2.a aVar = this.b;
        return (aVar != null && aVar.b()) || this.h.c();
    }

    public ge1 i(oy1 oy1Var, sh1.a aVar, boolean z) {
        try {
            ge1 ge1VarO = g(aVar.d(), aVar.a(), aVar.b(), oy1Var.x(), oy1Var.D(), z).o(oy1Var, aVar, this);
            synchronized (this.d) {
                this.n = ge1VarO;
            }
            return ge1VarO;
        } catch (IOException e) {
            throw new RouteException(e);
        }
    }

    public void j() {
        ze2 ze2Var;
        Socket socketE;
        synchronized (this.d) {
            ze2Var = this.j;
            socketE = e(true, false, false);
            if (this.j != null) {
                ze2Var = null;
            }
        }
        fl3.h(socketE);
        if (ze2Var != null) {
            this.f.h(this.e, ze2Var);
        }
    }

    public void k() {
        ze2 ze2Var;
        Socket socketE;
        synchronized (this.d) {
            ze2Var = this.j;
            socketE = e(false, true, false);
            if (this.j != null) {
                ze2Var = null;
            }
        }
        fl3.h(socketE);
        if (ze2Var != null) {
            th1.a.k(this.e, null);
            this.f.h(this.e, ze2Var);
            this.f.a(this.e);
        }
    }

    public final void l(ze2 ze2Var) {
        int size = ze2Var.n.size();
        for (int i = 0; i < size; i++) {
            if (((Reference) ze2Var.n.get(i)).get() == this) {
                ze2Var.n.remove(i);
                return;
            }
        }
        throw new IllegalStateException();
    }

    public Socket m(ze2 ze2Var) {
        if (this.n != null || this.j.n.size() != 1) {
            throw new IllegalStateException();
        }
        Reference reference = (Reference) this.j.n.get(0);
        Socket socketE = e(true, false, false);
        this.j = ze2Var;
        ze2Var.n.add(reference);
        return socketE;
    }

    public final Socket n() {
        ze2 ze2Var = this.j;
        if (ze2Var == null || !ze2Var.k) {
            return null;
        }
        return e(false, false, true);
    }

    public ei2 o() {
        return this.c;
    }

    public final fi2 p() {
        return th1.a.j(this.d);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0048  */
    public void q(IOException iOException) {
        ze2 ze2Var;
        boolean z;
        Socket socketE;
        synchronized (this.d) {
            try {
                ze2Var = null;
                if (iOException instanceof StreamResetException) {
                    ErrorCode errorCode = ((StreamResetException) iOException).errorCode;
                    if (errorCode == ErrorCode.REFUSED_STREAM) {
                        int i = this.i + 1;
                        this.i = i;
                        if (i > 1) {
                            this.c = null;
                            z = true;
                        } else {
                            z = false;
                        }
                    } else if (errorCode != ErrorCode.CANCEL) {
                        this.c = null;
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    ze2 ze2Var2 = this.j;
                    if (ze2Var2 == null || (ze2Var2.n() && !(iOException instanceof ConnectionShutdownException))) {
                        z = false;
                    } else {
                        if (this.j.l == 0) {
                            ei2 ei2Var = this.c;
                            if (ei2Var != null && iOException != null) {
                                this.h.a(ei2Var, iOException);
                            }
                            this.c = null;
                        }
                        z = true;
                    }
                }
                ze2 ze2Var3 = this.j;
                socketE = e(z, false, true);
                if (this.j == null && this.k) {
                    ze2Var = ze2Var3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        fl3.h(socketE);
        if (ze2Var != null) {
            this.f.h(this.e, ze2Var);
        }
    }

    public void r(boolean z, ge1 ge1Var, long j, IOException iOException) {
        ze2 ze2Var;
        Socket socketE;
        boolean z2;
        this.f.p(this.e, j);
        synchronized (this.d) {
            if (ge1Var != null) {
                try {
                    if (ge1Var == this.n) {
                        if (!z) {
                            this.j.l++;
                        }
                        ze2Var = this.j;
                        socketE = e(z, false, true);
                        if (this.j != null) {
                            ze2Var = null;
                        }
                        z2 = this.l;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            throw new IllegalStateException("expected " + this.n + " but was " + ge1Var);
        }
        fl3.h(socketE);
        if (ze2Var != null) {
            this.f.h(this.e, ze2Var);
        }
        if (iOException != null) {
            this.f.b(this.e, th1.a.k(this.e, iOException));
        } else if (z2) {
            th1.a.k(this.e, null);
            this.f.a(this.e);
        }
    }

    public String toString() {
        ze2 ze2VarD = d();
        return ze2VarD != null ? ze2VarD.toString() : this.a.toString();
    }
}
