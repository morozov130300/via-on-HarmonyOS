package com.launchdarkly.eventsource;

import defpackage.aw;
import defpackage.b20;
import defpackage.c20;
import defpackage.ev;
import defpackage.gt1;
import defpackage.hb1;
import defpackage.i7;
import defpackage.li2;
import defpackage.m7;
import defpackage.mp1;
import defpackage.ny1;
import defpackage.oh2;
import defpackage.oy1;
import defpackage.pw0;
import defpackage.py1;
import defpackage.ry1;
import defpackage.te1;
import defpackage.uw0;
import defpackage.v7;
import defpackage.yg2;
import defpackage.zg2;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.net.Proxy;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.time.Duration;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class a implements Closeable {
    public static final Duration C = Duration.ofSeconds(1);
    public static final Duration D = Duration.ofSeconds(30);
    public static final Duration E = Duration.ofSeconds(10);
    public static final Duration F = Duration.ofSeconds(5);
    public static final Duration G = Duration.ofMinutes(5);
    public static final Duration H = Duration.ofSeconds(60);
    public static final hb1 I = new hb1.a().a("Accept", "text/event-stream").a("Cache-Control", "no-cache").d();
    public volatile aw A;
    public final Random B = new Random();
    public final mp1 c;
    public final String e;
    public volatile te1 m;
    public final hb1 n;
    public final String o;
    public final zg2 p;
    public final ExecutorService q;
    public final ExecutorService r;
    public volatile Duration s;
    public final Duration t;
    public final Duration u;
    public volatile String v;
    public final i7 w;
    public final ConnectionErrorHandler x;
    public final AtomicReference y;
    public final oy1 z;

    /* JADX INFO: renamed from: com.launchdarkly.eventsource.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class ThreadFactoryC0031a implements ThreadFactory {
        public final /* synthetic */ ThreadFactory c;
        public final /* synthetic */ String e;
        public final /* synthetic */ AtomicLong m;
        public final /* synthetic */ Integer n;

        public ThreadFactoryC0031a(ThreadFactory threadFactory, String str, AtomicLong atomicLong, Integer num) {
            this.c = threadFactory;
            this.e = str;
            this.m = atomicLong;
            this.n = num;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = this.c.newThread(runnable);
            threadNewThread.setName(String.format(Locale.ROOT, "%s-[%s]-%d", this.e, a.this.e, Long.valueOf(this.m.getAndIncrement())));
            threadNewThread.setDaemon(true);
            Integer num = this.n;
            if (num != null) {
                threadNewThread.setPriority(num.intValue());
            }
            return threadNewThread;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.r();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c implements b20 {
        public c() {
        }

        @Override // defpackage.b20
        public void a(Duration duration) {
            a.this.t(duration);
        }

        @Override // defpackage.b20
        public void b(String str) {
            a.this.s(str);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class d {
        public String a;
        public String e;
        public final te1 f;
        public final pw0 g;
        public Proxy k;
        public oy1.b o;
        public Duration b = a.C;
        public Duration c = a.D;
        public Duration d = a.H;
        public ConnectionErrorHandler h = ConnectionErrorHandler.a;
        public Integer i = null;
        public hb1 j = hb1.h(new String[0]);
        public m7 l = null;
        public String m = "GET";
        public zg2 n = null;
        public mp1 p = null;
        public String q = null;

        public d(pw0 pw0Var, te1 te1Var) {
            if (pw0Var == null) {
                py1.a("handler must not be null");
                throw null;
            }
            if (te1Var == null) {
                py1.a("URI/URL must not be null");
                throw null;
            }
            this.f = te1Var;
            this.g = pw0Var;
            this.o = t();
        }

        public static /* synthetic */ e n(d dVar) {
            dVar.getClass();
            return null;
        }

        public static oy1.b t() {
            oy1.b bVarN = new oy1.b().g(new c20(1, 1L, TimeUnit.SECONDS)).f(a.E).m(a.G).q(a.F).n(true);
            try {
                bVarN.o(new gt1(), u());
            } catch (GeneralSecurityException unused) {
            }
            return bVarN;
        }

        public static X509TrustManager u() throws NoSuchAlgorithmException, KeyStoreException {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init((KeyStore) null);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            if (trustManagers.length == 1) {
                TrustManager trustManager = trustManagers[0];
                if (trustManager instanceof X509TrustManager) {
                    return (X509TrustManager) trustManager;
                }
            }
            ny1.a("Unexpected default trust managers:", Arrays.toString(trustManagers));
            return null;
        }

        public d q(zg2 zg2Var) {
            this.n = zg2Var;
            return this;
        }

        public a r() {
            Proxy proxy = this.k;
            if (proxy != null) {
                this.o.j(proxy);
            }
            m7 m7Var = this.l;
            if (m7Var != null) {
                this.o.k(m7Var);
            }
            return new a(this);
        }

        public d s(oy1 oy1Var) {
            this.o = oy1Var.u();
            return this;
        }

        public d v(hb1 hb1Var) {
            this.j = hb1Var;
            return this;
        }

        public d w(mp1 mp1Var) {
            this.p = mp1Var;
            return this;
        }

        public d x(String str) {
            this.m = (str == null || str.length() <= 0) ? "GET" : str.toUpperCase();
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface e {
    }

    public a(d dVar) {
        mp1 li2Var;
        String str = "";
        String str2 = dVar.a == null ? "" : dVar.a;
        this.e = str2;
        if (dVar.p == null) {
            StringBuilder sb = new StringBuilder();
            sb.append(dVar.q == null ? a.class.getCanonicalName() : dVar.q);
            if (!str2.isEmpty()) {
                str = "." + str2;
            }
            sb.append(str);
            li2Var = new li2(sb.toString());
            this.c = li2Var;
        } else {
            li2Var = dVar.p;
            this.c = li2Var;
        }
        this.m = dVar.f;
        this.n = f(dVar.j);
        this.o = dVar.m;
        this.p = dVar.n;
        d.n(dVar);
        this.v = dVar.e;
        this.s = dVar.b;
        this.t = dVar.c;
        this.u = dVar.d;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(k("okhttp-eventsource-events", dVar.i));
        this.q = executorServiceNewSingleThreadExecutor;
        this.r = Executors.newSingleThreadExecutor(k("okhttp-eventsource-stream", dVar.i));
        this.w = new i7(executorServiceNewSingleThreadExecutor, dVar.g, li2Var);
        this.x = dVar.h == null ? ConnectionErrorHandler.a : dVar.h;
        this.y = new AtomicReference(ReadyState.RAW);
        this.z = dVar.o.c();
    }

    public static hb1 f(hb1 hb1Var) {
        hb1.a aVar = new hb1.a();
        for (String str : I.f()) {
            if (!hb1Var.f().contains(str)) {
                Iterator it = I.k(str).iterator();
                while (it.hasNext()) {
                    aVar.a(str, (String) it.next());
                }
            }
        }
        for (String str2 : hb1Var.f()) {
            Iterator it2 = hb1Var.k(str2).iterator();
            while (it2.hasNext()) {
                aVar.a(str2, (String) it2.next());
            }
        }
        return aVar.d();
    }

    public static int q(int i) {
        if (i < 31) {
            return 1 << i;
        }
        return Integer.MAX_VALUE;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        AtomicReference atomicReference = this.y;
        ReadyState readyState = ReadyState.SHUTDOWN;
        ReadyState readyState2 = (ReadyState) atomicReference.getAndSet(readyState);
        this.c.a("readyState change: {} -> {}", readyState2, readyState);
        if (readyState2 == readyState) {
            return;
        }
        j(readyState2);
        this.q.shutdown();
        this.r.shutdown();
        if (this.z.i() != null) {
            this.z.i().d();
        }
        if (this.z.l() != null) {
            this.z.l().a();
            if (this.z.l().c() != null) {
                this.z.l().c().shutdownNow();
            }
        }
    }

    public Duration g(int i) {
        long jMin = Math.min(this.t.toMillis(), this.s.toMillis() * ((long) q(i)));
        int i2 = jMin > 2147483647L ? Integer.MAX_VALUE : (int) jMin;
        return Duration.ofMillis((i2 / 2) + (this.B.nextInt(i2) / 2));
    }

    public yg2 h() {
        yg2.a aVarE = new yg2.a().d(this.n).h(this.m).e(this.o, this.p);
        if (this.v != null && !this.v.isEmpty()) {
            aVarE.a("Last-Event-ID", this.v);
        }
        return aVarE.b();
    }

    public final void j(ReadyState readyState) {
        if (readyState == ReadyState.OPEN) {
            this.w.d();
        }
        if (this.A != null) {
            this.A.cancel();
            this.c.b("call cancelled", null);
        }
    }

    public final ThreadFactory k(String str, Integer num) {
        return new ThreadFactoryC0031a(Executors.defaultThreadFactory(), str, new AtomicLong(0L), num);
    }

    public final ConnectionErrorHandler.Action l(Throwable th) {
        ConnectionErrorHandler.Action actionA = this.x.a(th);
        if (actionA != ConnectionErrorHandler.Action.SHUTDOWN) {
            this.w.onError(th);
        }
        return actionA;
    }

    public ReadyState m() {
        return (ReadyState) this.y.get();
    }

    public final void n(oh2 oh2Var) {
        String strP;
        c cVar = new c();
        AtomicReference atomicReference = this.y;
        ReadyState readyState = ReadyState.OPEN;
        ReadyState readyState2 = (ReadyState) atomicReference.getAndSet(readyState);
        ReadyState readyState3 = ReadyState.CONNECTING;
        mp1 mp1Var = this.c;
        if (readyState2 != readyState3) {
            mp1Var.d("Unexpected readyState change: " + readyState2 + " -> " + readyState);
        } else {
            mp1Var.a("readyState change: {} -> {}", readyState2, readyState);
        }
        this.c.c("Connected to EventSource stream.");
        this.w.b();
        try {
            ev evVarC = ry1.c(oh2Var.a().j());
            try {
                uw0 uw0Var = new uw0(this.m.E(), this.w, cVar, this.c);
                while (!Thread.currentThread().isInterrupted() && !evVarC.D() && (strP = evVarC.P()) != null) {
                    uw0Var.c(strP);
                }
                if (evVarC != null) {
                    evVarC.close();
                }
            } catch (Throwable th) {
                if (evVarC != null) {
                    try {
                        evVarC.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (EOFException unused) {
        }
    }

    public final int o(int i, long j) {
        if (this.s.isZero() || this.s.isNegative()) {
            return i;
        }
        if (j > 0 && System.currentTimeMillis() - j >= this.u.toMillis()) {
            i = 1;
        }
        try {
            Duration durationG = g(i);
            this.c.c("Waiting " + durationG.toMillis() + " milliseconds before reconnecting...");
            Thread.sleep(durationG.toMillis());
        } catch (InterruptedException unused) {
        }
        return i + 1;
    }

    public final void p(AtomicLong atomicLong) {
        ConnectionErrorHandler.Action actionL = ConnectionErrorHandler.Action.PROCEED;
        AtomicReference atomicReference = this.y;
        ReadyState readyState = ReadyState.CONNECTING;
        this.c.a("readyState change: {} -> {}", (ReadyState) atomicReference.getAndSet(readyState), readyState);
        atomicLong.set(0L);
        this.A = this.z.v(h());
        try {
            try {
                oh2 oh2VarA = this.A.a();
                try {
                    if (oh2VarA.j()) {
                        atomicLong.set(System.currentTimeMillis());
                        n(oh2VarA);
                    } else {
                        this.c.b("Unsuccessful response: {}", oh2VarA);
                        actionL = l(new UnsuccessfulResponseException(oh2VarA.d(), oh2VarA.a() == null ? null : oh2VarA.a().k()));
                    }
                    oh2VarA.close();
                    ReadyState readyState2 = (ReadyState) this.y.get();
                    if (readyState2 != ReadyState.SHUTDOWN && readyState2 != ReadyState.CLOSED) {
                        this.c.d("Connection unexpectedly closed");
                        actionL = this.x.a(new EOFException());
                    }
                    if (actionL == ConnectionErrorHandler.Action.SHUTDOWN) {
                        this.c.c("Connection has been explicitly shut down by error handler");
                        close();
                        return;
                    }
                    AtomicReference atomicReference2 = this.y;
                    ReadyState readyState3 = ReadyState.OPEN;
                    ReadyState readyState4 = ReadyState.CLOSED;
                    boolean zA = v7.a(atomicReference2, readyState3, readyState4);
                    boolean zA2 = v7.a(this.y, readyState, readyState4);
                    if (zA) {
                        this.c.a("readyState change: {} -> {}", readyState3, readyState4);
                        this.w.d();
                    } else if (zA2) {
                        this.c.a("readyState change: {} -> {}", readyState, readyState4);
                    }
                } catch (Throwable th) {
                    if (oh2VarA != null) {
                        try {
                            oh2VarA.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (IOException e2) {
                ReadyState readyState5 = (ReadyState) this.y.get();
                if (readyState5 != ReadyState.SHUTDOWN && readyState5 != ReadyState.CLOSED) {
                    this.c.b("Connection problem: {}", e2);
                    actionL = l(e2);
                }
                if (actionL == ConnectionErrorHandler.Action.SHUTDOWN) {
                    this.c.c("Connection has been explicitly shut down by error handler");
                    close();
                    return;
                }
                AtomicReference atomicReference3 = this.y;
                ReadyState readyState6 = ReadyState.OPEN;
                ReadyState readyState7 = ReadyState.CLOSED;
                boolean zA3 = v7.a(atomicReference3, readyState6, readyState7);
                AtomicReference atomicReference4 = this.y;
                ReadyState readyState8 = ReadyState.CONNECTING;
                boolean zA4 = v7.a(atomicReference4, readyState8, readyState7);
                if (zA3) {
                    this.c.a("readyState change: {} -> {}", readyState6, readyState7);
                    this.w.d();
                } else if (zA4) {
                    this.c.a("readyState change: {} -> {}", readyState8, readyState7);
                }
            }
        } catch (Throwable th3) {
            if (actionL != ConnectionErrorHandler.Action.SHUTDOWN) {
                AtomicReference atomicReference5 = this.y;
                ReadyState readyState9 = ReadyState.OPEN;
                ReadyState readyState10 = ReadyState.CLOSED;
                boolean zA5 = v7.a(atomicReference5, readyState9, readyState10);
                AtomicReference atomicReference6 = this.y;
                ReadyState readyState11 = ReadyState.CONNECTING;
                boolean zA6 = v7.a(atomicReference6, readyState11, readyState10);
                if (zA5) {
                    this.c.a("readyState change: {} -> {}", readyState9, readyState10);
                    this.w.d();
                } else if (zA6) {
                    this.c.a("readyState change: {} -> {}", readyState11, readyState10);
                }
            } else {
                this.c.c("Connection has been explicitly shut down by error handler");
                close();
            }
            throw th3;
        }
    }

    public final void r() {
        AtomicLong atomicLong = new AtomicLong();
        int iO = 0;
        while (!Thread.currentThread().isInterrupted() && this.y.get() != ReadyState.SHUTDOWN) {
            try {
                iO = iO == 0 ? iO + 1 : o(iO, atomicLong.get());
                p(atomicLong);
            } catch (RejectedExecutionException e2) {
                this.A = null;
                this.c.b("Rejected execution exception ignored: {}", e2);
                return;
            }
        }
    }

    public final void s(String str) {
        this.v = str;
    }

    public final void t(Duration duration) {
        this.s = duration;
    }

    public void u() {
        AtomicReference atomicReference = this.y;
        ReadyState readyState = ReadyState.RAW;
        ReadyState readyState2 = ReadyState.CONNECTING;
        boolean zA = v7.a(atomicReference, readyState, readyState2);
        mp1 mp1Var = this.c;
        if (!zA) {
            mp1Var.c("Start method called on this already-started EventSource object. Doing nothing");
            return;
        }
        mp1Var.a("readyState change: {} -> {}", readyState, readyState2);
        this.c.c("Starting EventSource client using URI: " + this.m);
        this.r.execute(new b());
    }
}
