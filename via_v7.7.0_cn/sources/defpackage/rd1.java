package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class rd1 implements Closeable {
    public static final ExecutorService E = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), fl3.G("OkHttp Http2Connection", true));
    public final Socket A;
    public final ud1 B;
    public final j C;
    public final Set D;
    public final boolean c;
    public final h e;
    public final String n;
    public int o;
    public int p;
    public boolean q;
    public final ScheduledExecutorService r;
    public final ExecutorService s;
    public final ia2 t;
    public boolean u;
    public long w;
    public final lw2 y;
    public boolean z;
    public final Map m = new LinkedHashMap();
    public long v = 0;
    public lw2 x = new lw2();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends zt1 {
        public final /* synthetic */ int e;
        public final /* synthetic */ ErrorCode m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Object[] objArr, int i, ErrorCode errorCode) {
            super(str, objArr);
            this.e = i;
            this.m = errorCode;
        }

        @Override // defpackage.zt1
        public void k() {
            try {
                rd1.this.d0(this.e, this.m);
            } catch (IOException unused) {
                rd1.this.g();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b extends zt1 {
        public final /* synthetic */ int e;
        public final /* synthetic */ long m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Object[] objArr, int i, long j) {
            super(str, objArr);
            this.e = i;
            this.m = j;
        }

        @Override // defpackage.zt1
        public void k() {
            try {
                rd1.this.B.p(this.e, this.m);
            } catch (IOException unused) {
                rd1.this.g();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c extends zt1 {
        public final /* synthetic */ int e;
        public final /* synthetic */ List m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, Object[] objArr, int i, List list) {
            super(str, objArr);
            this.e = i;
            this.m = list;
        }

        @Override // defpackage.zt1
        public void k() {
            if (rd1.this.t.a(this.e, this.m)) {
                try {
                    rd1.this.B.m(this.e, ErrorCode.CANCEL);
                    synchronized (rd1.this) {
                        try {
                            rd1.this.D.remove(Integer.valueOf(this.e));
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (IOException unused) {
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class d extends zt1 {
        public final /* synthetic */ int e;
        public final /* synthetic */ List m;
        public final /* synthetic */ boolean n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, Object[] objArr, int i, List list, boolean z) {
            super(str, objArr);
            this.e = i;
            this.m = list;
            this.n = z;
        }

        @Override // defpackage.zt1
        public void k() {
            boolean zB = rd1.this.t.b(this.e, this.m, this.n);
            if (zB) {
                try {
                    rd1.this.B.m(this.e, ErrorCode.CANCEL);
                } catch (IOException unused) {
                    return;
                }
            }
            if (zB || this.n) {
                synchronized (rd1.this) {
                    try {
                        rd1.this.D.remove(Integer.valueOf(this.e));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class e extends zt1 {
        public final /* synthetic */ int e;
        public final /* synthetic */ okio.a m;
        public final /* synthetic */ int n;
        public final /* synthetic */ boolean o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, Object[] objArr, int i, okio.a aVar, int i2, boolean z) {
            super(str, objArr);
            this.e = i;
            this.m = aVar;
            this.n = i2;
            this.o = z;
        }

        @Override // defpackage.zt1
        public void k() {
            try {
                boolean zC = rd1.this.t.c(this.e, this.m, this.n, this.o);
                if (zC) {
                    rd1.this.B.m(this.e, ErrorCode.CANCEL);
                }
                if (zC || this.o) {
                    synchronized (rd1.this) {
                        rd1.this.D.remove(Integer.valueOf(this.e));
                    }
                }
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class f extends zt1 {
        public final /* synthetic */ int e;
        public final /* synthetic */ ErrorCode m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, Object[] objArr, int i, ErrorCode errorCode) {
            super(str, objArr);
            this.e = i;
            this.m = errorCode;
        }

        @Override // defpackage.zt1
        public void k() {
            rd1.this.t.d(this.e, this.m);
            synchronized (rd1.this) {
                rd1.this.D.remove(Integer.valueOf(this.e));
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class g {
        public Socket a;
        public String b;
        public ev c;
        public dv d;
        public h e = h.a;
        public ia2 f = ia2.a;
        public boolean g;
        public int h;

        public g(boolean z) {
            this.g = z;
        }

        public rd1 a() {
            return new rd1(this);
        }

        public g b(h hVar) {
            this.e = hVar;
            return this;
        }

        public g c(int i) {
            this.h = i;
            return this;
        }

        public g d(Socket socket, String str, ev evVar, dv dvVar) {
            this.a = socket;
            this.b = str;
            this.c = evVar;
            this.d = dvVar;
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public final class i extends zt1 {
        public final boolean e;
        public final int m;
        public final int n;

        public i(boolean z, int i, int i2) {
            super("OkHttp %s ping %08x%08x", rd1.this.n, Integer.valueOf(i), Integer.valueOf(i2));
            this.e = z;
            this.m = i;
            this.n = i2;
        }

        @Override // defpackage.zt1
        public void k() {
            rd1.this.Y(this.e, this.m, this.n);
        }
    }

    public rd1(g gVar) {
        lw2 lw2Var = new lw2();
        this.y = lw2Var;
        this.z = false;
        this.D = new LinkedHashSet();
        this.t = gVar.f;
        boolean z = gVar.g;
        this.c = z;
        this.e = gVar.e;
        int i2 = z ? 1 : 2;
        this.p = i2;
        if (z) {
            this.p = i2 + 2;
        }
        if (z) {
            this.x.i(7, 16777216);
        }
        String str = gVar.b;
        this.n = str;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, fl3.G(fl3.r("OkHttp %s Writer", str), false));
        this.r = scheduledThreadPoolExecutor;
        if (gVar.h != 0) {
            i iVar = new i(false, 0, 0);
            int i3 = gVar.h;
            scheduledThreadPoolExecutor.scheduleAtFixedRate(iVar, i3, i3, TimeUnit.MILLISECONDS);
        }
        this.s = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), fl3.G(fl3.r("OkHttp %s Push Observer", str), true));
        lw2Var.i(7, 65535);
        lw2Var.i(5, 16384);
        this.w = lw2Var.d();
        this.A = gVar.a;
        this.B = new ud1(gVar.d, z);
        this.C = new j(new sd1(gVar.c, z));
    }

    public void Y(boolean z, int i2, int i3) {
        boolean z2;
        if (!z) {
            synchronized (this) {
                z2 = this.u;
                this.u = true;
            }
            if (z2) {
                g();
                return;
            }
        }
        try {
            this.B.k(z, i2, i3);
        } catch (IOException unused) {
            g();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        f(ErrorCode.NO_ERROR, ErrorCode.CANCEL);
    }

    public void d0(int i2, ErrorCode errorCode) {
        this.B.m(i2, errorCode);
    }

    public void e0(int i2, ErrorCode errorCode) {
        try {
            this.r.execute(new a("OkHttp %s stream %d", new Object[]{this.n, Integer.valueOf(i2)}, i2, errorCode));
        } catch (RejectedExecutionException unused) {
        }
    }

    public void f(ErrorCode errorCode, ErrorCode errorCode2) throws IOException {
        td1[] td1VarArr = null;
        try {
            t(errorCode);
            e = null;
        } catch (IOException e2) {
            e = e2;
        }
        synchronized (this) {
            try {
                if (!this.m.isEmpty()) {
                    td1VarArr = (td1[]) this.m.values().toArray(new td1[this.m.size()]);
                    this.m.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (td1VarArr != null) {
            for (td1 td1Var : td1VarArr) {
                try {
                    td1Var.f(errorCode2);
                } catch (IOException e3) {
                    if (e != null) {
                        e = e3;
                    }
                }
            }
        }
        try {
            this.B.close();
        } catch (IOException e4) {
            if (e == null) {
                e = e4;
            }
        }
        try {
            this.A.close();
        } catch (IOException e5) {
            e = e5;
        }
        this.r.shutdown();
        this.s.shutdown();
        if (e != null) {
            throw e;
        }
    }

    public void f0(int i2, long j2) {
        try {
            this.r.execute(new b("OkHttp Window Update %s stream %d", new Object[]{this.n, Integer.valueOf(i2)}, i2, j2));
        } catch (RejectedExecutionException unused) {
        }
    }

    public void flush() {
        this.B.flush();
    }

    public final void g() {
        try {
            ErrorCode errorCode = ErrorCode.PROTOCOL_ERROR;
            f(errorCode, errorCode);
        } catch (IOException unused) {
        }
    }

    public synchronized td1 h(int i2) {
        return (td1) this.m.get(Integer.valueOf(i2));
    }

    public synchronized boolean isShutdown() {
        return this.q;
    }

    public synchronized int j() {
        return this.y.e(Integer.MAX_VALUE);
    }

    public final td1 k(int i2, List list, boolean z) {
        int i3;
        td1 td1Var;
        boolean z2;
        boolean z3 = !z;
        synchronized (this.B) {
            try {
                synchronized (this) {
                    try {
                        if (this.p > 1073741823) {
                            t(ErrorCode.REFUSED_STREAM);
                        }
                        if (this.q) {
                            throw new ConnectionShutdownException();
                        }
                        i3 = this.p;
                        this.p = i3 + 2;
                        td1Var = new td1(i3, this, z3, false, null);
                        z2 = !z || this.w == 0 || td1Var.b == 0;
                        if (td1Var.m()) {
                            this.m.put(Integer.valueOf(i3), td1Var);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i2 == 0) {
                    this.B.o(z3, i3, i2, list);
                } else {
                    if (this.c) {
                        throw new IllegalArgumentException("client streams shouldn't have associated stream IDs");
                    }
                    this.B.l(i2, i3, list);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z2) {
            this.B.flush();
        }
        return td1Var;
    }

    public td1 l(List list, boolean z) {
        return k(0, list, z);
    }

    public void m(int i2, ev evVar, int i3, boolean z) throws IOException {
        okio.a aVar = new okio.a();
        long j2 = i3;
        evVar.Z(j2);
        evVar.V(aVar, j2);
        if (aVar.size() == j2) {
            n(new e("OkHttp %s Push Data[%s]", new Object[]{this.n, Integer.valueOf(i2)}, i2, aVar, i3, z));
            return;
        }
        throw new IOException(aVar.size() + " != " + i3);
    }

    public final synchronized void n(zt1 zt1Var) {
        if (!isShutdown()) {
            this.s.execute(zt1Var);
        }
    }

    public void o(int i2, List list, boolean z) {
        try {
            n(new d("OkHttp %s Push Headers[%s]", new Object[]{this.n, Integer.valueOf(i2)}, i2, list, z));
        } catch (RejectedExecutionException unused) {
        }
    }

    public void p(int i2, List list) {
        synchronized (this) {
            try {
                if (this.D.contains(Integer.valueOf(i2))) {
                    e0(i2, ErrorCode.PROTOCOL_ERROR);
                    return;
                }
                this.D.add(Integer.valueOf(i2));
                try {
                    n(new c("OkHttp %s Push Request[%s]", new Object[]{this.n, Integer.valueOf(i2)}, i2, list));
                } catch (RejectedExecutionException unused) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void q(int i2, ErrorCode errorCode) {
        n(new f("OkHttp %s Push Reset[%s]", new Object[]{this.n, Integer.valueOf(i2)}, i2, errorCode));
    }

    public boolean r(int i2) {
        return i2 != 0 && (i2 & 1) == 0;
    }

    public synchronized td1 s(int i2) {
        td1 td1Var;
        td1Var = (td1) this.m.remove(Integer.valueOf(i2));
        notifyAll();
        return td1Var;
    }

    public void t(ErrorCode errorCode) {
        synchronized (this.B) {
            synchronized (this) {
                if (this.q) {
                    return;
                }
                this.q = true;
                this.B.g(this.o, errorCode, fl3.a);
            }
        }
    }

    public void u() {
        v(true);
    }

    public void v(boolean z) {
        if (z) {
            this.B.b();
            this.B.n(this.x);
            int iD = this.x.d();
            if (iD != 65535) {
                this.B.p(0, iD - 65535);
            }
        }
        new Thread(this.C).start();
    }

    public synchronized void w(long j2) {
        long j3 = this.v + j2;
        this.v = j3;
        if (j3 >= this.x.d() / 2) {
            f0(0, this.v);
            this.v = 0L;
        }
    }

    public void x(int i2, boolean z, okio.a aVar, long j2) {
        long j3;
        int iMin;
        long j4;
        if (j2 == 0) {
            this.B.d(z, i2, aVar, 0);
            return;
        }
        while (j2 > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            j3 = this.w;
                            if (j3 <= 0) {
                                if (!this.m.containsKey(Integer.valueOf(i2))) {
                                    throw new IOException("stream closed");
                                }
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                iMin = Math.min((int) Math.min(j2, j3), this.B.j());
                j4 = iMin;
                this.w -= j4;
            }
            j2 -= j4;
            this.B.d(z && j2 == 0, i2, aVar, iMin);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static abstract class h {
        public static final h a = new a();

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class a extends h {
            @Override // rd1.h
            public void b(td1 td1Var) {
                td1Var.f(ErrorCode.REFUSED_STREAM);
            }
        }

        public abstract void b(td1 td1Var);

        public void a(rd1 rd1Var) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class j extends zt1 implements sd1.b {
        public final sd1 e;

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class a extends zt1 {
            public final /* synthetic */ td1 e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, Object[] objArr, td1 td1Var) {
                super(str, objArr);
                this.e = td1Var;
            }

            @Override // defpackage.zt1
            public void k() {
                try {
                    rd1.this.e.b(this.e);
                } catch (IOException e) {
                    r62.j().p(4, "Http2Connection.Listener failure for " + rd1.this.n, e);
                    try {
                        this.e.f(ErrorCode.PROTOCOL_ERROR);
                    } catch (IOException unused) {
                    }
                }
            }
        }

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class b extends zt1 {
            public b(String str, Object... objArr) {
                super(str, objArr);
            }

            @Override // defpackage.zt1
            public void k() {
                rd1 rd1Var = rd1.this;
                rd1Var.e.a(rd1Var);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class c extends zt1 {
            public final /* synthetic */ lw2 e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, Object[] objArr, lw2 lw2Var) {
                super(str, objArr);
                this.e = lw2Var;
            }

            @Override // defpackage.zt1
            public void k() {
                try {
                    rd1.this.B.a(this.e);
                } catch (IOException unused) {
                    rd1.this.g();
                }
            }
        }

        public j(sd1 sd1Var) {
            super("OkHttp %s", rd1.this.n);
            this.e = sd1Var;
        }

        @Override // sd1.b
        public void b(boolean z, int i, int i2, List list) {
            boolean zR = rd1.this.r(i);
            rd1 rd1Var = rd1.this;
            if (zR) {
                rd1Var.o(i, list, z);
                return;
            }
            synchronized (rd1Var) {
                try {
                    td1 td1VarH = rd1.this.h(i);
                    if (td1VarH != null) {
                        td1VarH.q(list);
                        if (z) {
                            td1VarH.p();
                            return;
                        }
                        return;
                    }
                    rd1 rd1Var2 = rd1.this;
                    if (rd1Var2.q) {
                        return;
                    }
                    if (i <= rd1Var2.o) {
                        return;
                    }
                    if (i % 2 == rd1Var2.p % 2) {
                        return;
                    }
                    td1 td1Var = new td1(i, rd1.this, false, z, fl3.H(list));
                    rd1 rd1Var3 = rd1.this;
                    rd1Var3.o = i;
                    rd1Var3.m.put(Integer.valueOf(i), td1Var);
                    rd1.E.execute(new a("OkHttp %s stream %d", new Object[]{rd1.this.n, Integer.valueOf(i)}, td1Var));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // sd1.b
        public void c(boolean z, int i, ev evVar, int i2) throws IOException {
            boolean zR = rd1.this.r(i);
            rd1 rd1Var = rd1.this;
            if (zR) {
                rd1Var.m(i, evVar, i2, z);
                return;
            }
            td1 td1VarH = rd1Var.h(i);
            if (td1VarH == null) {
                rd1.this.e0(i, ErrorCode.PROTOCOL_ERROR);
                long j = i2;
                rd1.this.w(j);
                evVar.skip(j);
                return;
            }
            td1VarH.o(evVar, i2);
            if (z) {
                td1VarH.p();
            }
        }

        @Override // sd1.b
        public void d(int i, long j) {
            rd1 rd1Var = rd1.this;
            if (i == 0) {
                synchronized (rd1Var) {
                    rd1 rd1Var2 = rd1.this;
                    rd1Var2.w += j;
                    rd1Var2.notifyAll();
                }
                return;
            }
            td1 td1VarH = rd1Var.h(i);
            if (td1VarH != null) {
                synchronized (td1VarH) {
                    td1VarH.c(j);
                }
            }
        }

        @Override // sd1.b
        public void e(boolean z, int i, int i2) {
            rd1 rd1Var = rd1.this;
            if (!z) {
                try {
                    rd1Var.r.execute(rd1.this.new i(true, i, i2));
                } catch (RejectedExecutionException unused) {
                }
            } else {
                synchronized (rd1Var) {
                    rd1.this.u = false;
                    rd1.this.notifyAll();
                }
            }
        }

        @Override // sd1.b
        public void g(int i, ErrorCode errorCode) {
            boolean zR = rd1.this.r(i);
            rd1 rd1Var = rd1.this;
            if (zR) {
                rd1Var.q(i, errorCode);
                return;
            }
            td1 td1VarS = rd1Var.s(i);
            if (td1VarS != null) {
                td1VarS.r(errorCode);
            }
        }

        @Override // sd1.b
        public void h(int i, int i2, List list) {
            rd1.this.p(i2, list);
        }

        @Override // sd1.b
        public void i(int i, ErrorCode errorCode, ByteString byteString) {
            td1[] td1VarArr;
            byteString.size();
            synchronized (rd1.this) {
                td1VarArr = (td1[]) rd1.this.m.values().toArray(new td1[rd1.this.m.size()]);
                rd1.this.q = true;
            }
            for (td1 td1Var : td1VarArr) {
                if (td1Var.i() > i && td1Var.l()) {
                    td1Var.r(ErrorCode.REFUSED_STREAM);
                    rd1.this.s(td1Var.i());
                }
            }
        }

        @Override // sd1.b
        public void j(boolean z, lw2 lw2Var) {
            td1[] td1VarArr;
            long j;
            int i;
            synchronized (rd1.this) {
                try {
                    int iD = rd1.this.y.d();
                    if (z) {
                        rd1.this.y.a();
                    }
                    rd1.this.y.h(lw2Var);
                    l(lw2Var);
                    int iD2 = rd1.this.y.d();
                    td1VarArr = null;
                    if (iD2 == -1 || iD2 == iD) {
                        j = 0;
                    } else {
                        j = iD2 - iD;
                        rd1 rd1Var = rd1.this;
                        if (!rd1Var.z) {
                            rd1Var.z = true;
                        }
                        if (!rd1Var.m.isEmpty()) {
                            td1VarArr = (td1[]) rd1.this.m.values().toArray(new td1[rd1.this.m.size()]);
                        }
                    }
                    rd1.E.execute(new b("OkHttp %s settings", rd1.this.n));
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (td1VarArr == null || j == 0) {
                return;
            }
            for (td1 td1Var : td1VarArr) {
                synchronized (td1Var) {
                    td1Var.c(j);
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // defpackage.zt1
        public void k() throws Throwable {
            ErrorCode errorCode;
            ErrorCode errorCode2 = ErrorCode.INTERNAL_ERROR;
            try {
                try {
                    try {
                        this.e.d(this);
                        while (this.e.b(false, this)) {
                        }
                        ErrorCode errorCode3 = ErrorCode.NO_ERROR;
                        try {
                            errorCode2 = ErrorCode.CANCEL;
                            rd1.this.f(errorCode3, errorCode2);
                            errorCode = errorCode3;
                        } catch (IOException unused) {
                            errorCode2 = ErrorCode.PROTOCOL_ERROR;
                            rd1 rd1Var = rd1.this;
                            rd1Var.f(errorCode2, errorCode2);
                            errorCode = rd1Var;
                        }
                    } catch (Throwable th) {
                        th = th;
                        try {
                            rd1.this.f(errorCode, errorCode2);
                        } catch (IOException unused2) {
                        }
                        fl3.g(this.e);
                        throw th;
                    }
                } catch (IOException unused3) {
                } catch (Throwable th2) {
                    th = th2;
                    errorCode = errorCode2;
                    rd1.this.f(errorCode, errorCode2);
                    fl3.g(this.e);
                    throw th;
                }
            } catch (IOException unused4) {
            }
            fl3.g(this.e);
        }

        public final void l(lw2 lw2Var) {
            try {
                rd1.this.r.execute(new c("OkHttp %s ACK Settings", new Object[]{rd1.this.n}, lw2Var));
            } catch (RejectedExecutionException unused) {
            }
        }

        @Override // sd1.b
        public void a() {
        }

        @Override // sd1.b
        public void f(int i, int i2, int i3, boolean z) {
        }
    }
}
