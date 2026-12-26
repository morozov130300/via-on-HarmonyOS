package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class td1 {
    public long a = 0;
    public long b;
    public final int c;
    public final rd1 d;
    public final Deque e;
    public boolean f;
    public final b g;
    public final a h;
    public final c i;
    public final c j;
    public ErrorCode k;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public final class a implements d03 {
        public final okio.a c = new okio.a();
        public boolean e;
        public boolean m;

        public a() {
        }

        @Override // defpackage.d03
        public void M(okio.a aVar, long j) throws IOException {
            this.c.M(aVar, j);
            while (this.c.size() >= 16384) {
                a(false);
            }
        }

        public final void a(boolean z) throws IOException {
            td1 td1Var;
            long jMin;
            td1 td1Var2;
            synchronized (td1.this) {
                td1.this.j.k();
                while (true) {
                    try {
                        td1Var = td1.this;
                        if (td1Var.b > 0 || this.m || this.e || td1Var.k != null) {
                            break;
                        } else {
                            td1Var.t();
                        }
                    } catch (Throwable th) {
                        td1.this.j.u();
                        throw th;
                    }
                }
                td1Var.j.u();
                td1.this.e();
                jMin = Math.min(td1.this.b, this.c.size());
                td1Var2 = td1.this;
                td1Var2.b -= jMin;
            }
            td1Var2.j.k();
            try {
                td1 td1Var3 = td1.this;
                td1Var3.d.x(td1Var3.c, z && jMin == this.c.size(), this.c, jMin);
            } finally {
                td1.this.j.u();
            }
        }

        @Override // defpackage.d03, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            synchronized (td1.this) {
                try {
                    if (this.e) {
                        return;
                    }
                    if (!td1.this.h.m) {
                        if (this.c.size() > 0) {
                            while (this.c.size() > 0) {
                                a(true);
                            }
                        } else {
                            td1 td1Var = td1.this;
                            td1Var.d.x(td1Var.c, true, null, 0L);
                        }
                    }
                    synchronized (td1.this) {
                        this.e = true;
                    }
                    td1.this.d.flush();
                    td1.this.d();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // defpackage.d03, java.io.Flushable
        public void flush() throws IOException {
            synchronized (td1.this) {
                td1.this.e();
            }
            while (this.c.size() > 0) {
                a(false);
                td1.this.d.flush();
            }
        }

        @Override // defpackage.d03
        public ne3 i() {
            return td1.this.j;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public final class b implements w33 {
        public final okio.a c = new okio.a();
        public final okio.a e = new okio.a();
        public final long m;
        public boolean n;
        public boolean o;

        public b(long j) {
            this.m = j;
        }

        /* JADX WARN: Code duplicated, block: B:39:0x0094  */
        /* JADX WARN: Code duplicated, block: B:41:0x0098 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:42:0x009a A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:43:0x009b  */
        @Override // defpackage.w33
        public long V(okio.a aVar, long j) throws StreamResetException {
            ErrorCode errorCode;
            long jV;
            if (j < 0) {
                cv.a("byteCount < 0: ", j);
                return 0L;
            }
            while (true) {
                synchronized (td1.this) {
                    try {
                        td1.this.i.k();
                        try {
                            td1 td1Var = td1.this;
                            errorCode = td1Var.k;
                            if (errorCode == null) {
                                errorCode = null;
                            }
                            if (this.n) {
                                throw new IOException("stream closed");
                            }
                            if (!td1Var.e.isEmpty()) {
                                td1.b(td1.this);
                            }
                            if (this.e.size() > 0) {
                                okio.a aVar2 = this.e;
                                jV = aVar2.V(aVar, Math.min(j, aVar2.size()));
                                td1 td1Var2 = td1.this;
                                long j2 = td1Var2.a + jV;
                                td1Var2.a = j2;
                                if (errorCode != null || j2 < td1Var2.d.x.d() / 2) {
                                    break;
                                    break;
                                }
                                td1 td1Var3 = td1.this;
                                td1Var3.d.f0(td1Var3.c, td1Var3.a);
                                td1.this.a = 0L;
                                break;
                            }
                            if (this.o || errorCode != null) {
                                jV = -1;
                                break;
                            }
                            td1.this.t();
                            td1.this.i.u();
                        } catch (Throwable th) {
                            td1.this.i.u();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (jV != -1) {
                    b(jV);
                    return jV;
                }
                if (errorCode == null) {
                    return -1L;
                }
                throw new StreamResetException(errorCode);
            }
            td1.this.i.u();
            if (jV != -1) {
                b(jV);
                return jV;
            }
            if (errorCode == null) {
                return -1L;
            }
            throw new StreamResetException(errorCode);
        }

        public void a(ev evVar, long j) throws EOFException {
            boolean z;
            boolean z2;
            while (j > 0) {
                synchronized (td1.this) {
                    z = this.o;
                    z2 = this.e.size() + j > this.m;
                }
                if (z2) {
                    evVar.skip(j);
                    td1.this.h(ErrorCode.FLOW_CONTROL_ERROR);
                    return;
                }
                if (z) {
                    evVar.skip(j);
                    return;
                }
                long jV = evVar.V(this.c, j);
                if (jV == -1) {
                    throw new EOFException();
                }
                j -= jV;
                synchronized (td1.this) {
                    try {
                        boolean z3 = this.e.size() == 0;
                        this.e.G(this.c);
                        if (z3) {
                            td1.this.notifyAll();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public final void b(long j) {
            td1.this.d.w(j);
        }

        @Override // defpackage.w33, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            long size;
            synchronized (td1.this) {
                try {
                    this.n = true;
                    size = this.e.size();
                    this.e.f();
                    if (!td1.this.e.isEmpty()) {
                        td1.b(td1.this);
                    }
                    td1.this.notifyAll();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (size > 0) {
                b(size);
            }
            td1.this.d();
        }

        @Override // defpackage.w33
        public ne3 i() {
            return td1.this.i;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c extends j7 {
        public c() {
        }

        @Override // defpackage.j7
        public IOException o(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // defpackage.j7
        public void t() {
            td1.this.h(ErrorCode.CANCEL);
        }

        public void u() throws IOException {
            if (n()) {
                throw o(null);
            }
        }
    }

    public td1(int i, rd1 rd1Var, boolean z, boolean z2, hb1 hb1Var) {
        ArrayDeque arrayDeque = new ArrayDeque();
        this.e = arrayDeque;
        this.i = new c();
        this.j = new c();
        this.k = null;
        if (rd1Var == null) {
            di2.a("connection == null");
            throw null;
        }
        this.c = i;
        this.d = rd1Var;
        this.b = rd1Var.y.d();
        b bVar = new b(rd1Var.x.d());
        this.g = bVar;
        a aVar = new a();
        this.h = aVar;
        bVar.o = z2;
        aVar.m = z;
        if (hb1Var != null) {
            arrayDeque.add(hb1Var);
        }
        if (l() && hb1Var != null) {
            xu.a("locally-initiated streams shouldn't have headers yet");
            throw null;
        }
        if (l() || hb1Var != null) {
            return;
        }
        xu.a("remotely-initiated streams should have headers");
        throw null;
    }

    public static /* synthetic */ fb1.a b(td1 td1Var) {
        td1Var.getClass();
        return null;
    }

    public void c(long j) {
        this.b += j;
        if (j > 0) {
            notifyAll();
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x001a  */
    public void d() {
        boolean z;
        boolean zM;
        synchronized (this) {
            try {
                b bVar = this.g;
                if (bVar.o || !bVar.n) {
                    z = false;
                } else {
                    a aVar = this.h;
                    if (aVar.m || aVar.e) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                zM = m();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            f(ErrorCode.CANCEL);
        } else {
            if (zM) {
                return;
            }
            this.d.s(this.c);
        }
    }

    public void e() throws IOException {
        a aVar = this.h;
        if (aVar.e) {
            qy1.a("stream closed");
        } else {
            if (aVar.m) {
                qy1.a("stream finished");
                return;
            }
            ErrorCode errorCode = this.k;
            if (errorCode != null) {
                throw new StreamResetException(errorCode);
            }
        }
    }

    public void f(ErrorCode errorCode) {
        if (g(errorCode)) {
            this.d.d0(this.c, errorCode);
        }
    }

    public final boolean g(ErrorCode errorCode) {
        synchronized (this) {
            try {
                if (this.k != null) {
                    return false;
                }
                if (this.g.o && this.h.m) {
                    return false;
                }
                this.k = errorCode;
                notifyAll();
                this.d.s(this.c);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void h(ErrorCode errorCode) {
        if (g(errorCode)) {
            this.d.e0(this.c, errorCode);
        }
    }

    public int i() {
        return this.c;
    }

    public d03 j() {
        synchronized (this) {
            try {
                if (!this.f && !l()) {
                    throw new IllegalStateException("reply before requesting the sink");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.h;
    }

    public w33 k() {
        return this.g;
    }

    public boolean l() {
        return this.d.c == ((this.c & 1) == 1);
    }

    public synchronized boolean m() {
        try {
            if (this.k != null) {
                return false;
            }
            b bVar = this.g;
            if (bVar.o || bVar.n) {
                a aVar = this.h;
                if ((aVar.m || aVar.e) && this.f) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public ne3 n() {
        return this.i;
    }

    public void o(ev evVar, int i) throws EOFException {
        this.g.a(evVar, i);
    }

    public void p() {
        boolean zM;
        synchronized (this) {
            this.g.o = true;
            zM = m();
            notifyAll();
        }
        if (zM) {
            return;
        }
        this.d.s(this.c);
    }

    public void q(List list) {
        boolean zM;
        synchronized (this) {
            this.f = true;
            this.e.add(fl3.H(list));
            zM = m();
            notifyAll();
        }
        if (zM) {
            return;
        }
        this.d.s(this.c);
    }

    public synchronized void r(ErrorCode errorCode) {
        if (this.k == null) {
            this.k = errorCode;
            notifyAll();
        }
    }

    public synchronized hb1 s() {
        this.i.k();
        while (this.e.isEmpty() && this.k == null) {
            try {
                t();
            } catch (Throwable th) {
                this.i.u();
                throw th;
            }
        }
        this.i.u();
        if (this.e.isEmpty()) {
            throw new StreamResetException(this.k);
        }
        return (hb1) this.e.removeFirst();
    }

    public void t() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    public ne3 u() {
        return this.j;
    }
}
