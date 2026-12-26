package defpackage;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.GetServiceRequest;
import com.google.android.gms.common.internal.zzj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class qb {
    public boolean A;
    public volatile zzj B;
    public AtomicInteger C;
    public int a;
    public long b;
    public long c;
    public int d;
    public long e;
    public volatile String f;
    public nm4 g;
    public final Context h;
    public final Looper i;
    public final da1 j;
    public final pa1 k;
    public final Handler l;
    public final Object m;
    public final Object n;
    public bf1 o;
    public c p;
    public IInterface q;
    public final ArrayList r;
    public h14 s;
    public int t;
    public final a u;
    public final b v;
    public final int w;
    public final String x;
    public volatile String y;
    public ConnectionResult z;
    public static final Feature[] E = new Feature[0];
    public static final String[] D = {"service_esmobile", "service_googleme"};

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {
        void a(int i);

        void c(Bundle bundle);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface b {
        void b(ConnectionResult connectionResult);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface c {
        void a(ConnectionResult connectionResult);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class d implements c {
        public d() {
        }

        @Override // qb.c
        public final void a(ConnectionResult connectionResult) {
            boolean zH = connectionResult.h();
            qb qbVar = qb.this;
            if (zH) {
                qbVar.o(null, qbVar.p());
            } else if (qbVar.v != null) {
                qb.this.v.b(connectionResult);
            }
        }
    }

    public qb(Context context, Looper looper, da1 da1Var, pa1 pa1Var, int i, a aVar, b bVar, String str) {
        this.f = null;
        this.m = new Object();
        this.n = new Object();
        this.r = new ArrayList();
        this.t = 1;
        this.z = null;
        this.A = false;
        this.B = null;
        this.C = new AtomicInteger(0);
        c82.i(context, "Context must not be null");
        this.h = context;
        c82.i(looper, "Looper must not be null");
        this.i = looper;
        c82.i(da1Var, "Supervisor must not be null");
        this.j = da1Var;
        c82.i(pa1Var, "API availability must not be null");
        this.k = pa1Var;
        this.l = new wu3(this, looper);
        this.w = i;
        this.u = aVar;
        this.v = bVar;
        this.x = str;
    }

    public static /* bridge */ /* synthetic */ void P(qb qbVar, zzj zzjVar) {
        qbVar.B = zzjVar;
        if (qbVar.F()) {
            ConnectionTelemetryConfiguration connectionTelemetryConfiguration = zzjVar.n;
            zh2.a().b(connectionTelemetryConfiguration == null ? null : connectionTelemetryConfiguration.n());
        }
    }

    public static /* bridge */ /* synthetic */ void Q(qb qbVar, int i) {
        int i2;
        int i3;
        synchronized (qbVar.m) {
            i2 = qbVar.t;
        }
        if (i2 == 3) {
            qbVar.A = true;
            i3 = 5;
        } else {
            i3 = 4;
        }
        Handler handler = qbVar.l;
        handler.sendMessage(handler.obtainMessage(i3, qbVar.C.get(), 16));
    }

    public static /* bridge */ /* synthetic */ boolean T(qb qbVar, int i, int i2, IInterface iInterface) {
        synchronized (qbVar.m) {
            try {
                if (qbVar.t != i) {
                    return false;
                }
                qbVar.V(i2, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* bridge */ /* synthetic */ boolean U(qb qbVar) {
        if (qbVar.A || TextUtils.isEmpty(qbVar.r()) || TextUtils.isEmpty(qbVar.m())) {
            return false;
        }
        try {
            Class.forName(qbVar.r());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public void A(int i, IBinder iBinder, Bundle bundle, int i2) {
        Handler handler = this.l;
        handler.sendMessage(handler.obtainMessage(1, i2, -1, new i34(this, i, iBinder, bundle)));
    }

    public boolean B() {
        return false;
    }

    public boolean C() {
        return false;
    }

    public void D(int i) {
        Handler handler = this.l;
        handler.sendMessage(handler.obtainMessage(6, this.C.get(), i));
    }

    public void E(c cVar, int i, PendingIntent pendingIntent) {
        c82.i(cVar, "Connection progress callbacks cannot be null.");
        this.p = cVar;
        Handler handler = this.l;
        handler.sendMessage(handler.obtainMessage(3, this.C.get(), i, pendingIntent));
    }

    public boolean F() {
        return false;
    }

    public final String K() {
        String str = this.x;
        return str == null ? this.h.getClass().getName() : str;
    }

    public final void R(int i, Bundle bundle, int i2) {
        Handler handler = this.l;
        handler.sendMessage(handler.obtainMessage(7, i2, -1, new d54(this, i, null)));
    }

    public final void V(int i, IInterface iInterface) {
        nm4 nm4Var;
        c82.a((i == 4) == (iInterface != null));
        synchronized (this.m) {
            try {
                this.t = i;
                this.q = iInterface;
                if (i == 1) {
                    h14 h14Var = this.s;
                    if (h14Var != null) {
                        da1 da1Var = this.j;
                        String strC = this.g.c();
                        c82.h(strC);
                        da1Var.e(strC, this.g.b(), this.g.a(), h14Var, K(), this.g.d());
                        this.s = null;
                    }
                } else if (i == 2 || i == 3) {
                    h14 h14Var2 = this.s;
                    if (h14Var2 != null && (nm4Var = this.g) != null) {
                        Log.e("GmsClient", "Calling connect() while still connected, missing disconnect() for " + nm4Var.c() + " on " + nm4Var.b());
                        da1 da1Var2 = this.j;
                        String strC2 = this.g.c();
                        c82.h(strC2);
                        da1Var2.e(strC2, this.g.b(), this.g.a(), h14Var2, K(), this.g.d());
                        this.C.incrementAndGet();
                    }
                    h14 h14Var3 = new h14(this, this.C.get());
                    this.s = h14Var3;
                    nm4 nm4Var2 = (this.t != 3 || m() == null) ? new nm4(t(), s(), false, da1.a(), u()) : new nm4(k().getPackageName(), m(), true, da1.a(), false);
                    this.g = nm4Var2;
                    if (nm4Var2.d() && n() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.g.c())));
                    }
                    da1 da1Var3 = this.j;
                    String strC3 = this.g.c();
                    c82.h(strC3);
                    if (!da1Var3.f(new bh4(strC3, this.g.b(), this.g.a(), this.g.d()), h14Var3, K(), i())) {
                        Log.w("GmsClient", "unable to connect to service: " + this.g.c() + " on " + this.g.b());
                        R(16, null, this.C.get());
                    }
                } else if (i == 4) {
                    c82.h(iInterface);
                    x(iInterface);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a() {
        int iC = this.k.c(this.h, n());
        if (iC == 0) {
            c(new d());
        } else {
            V(1, null);
            E(new d(), iC, null);
        }
    }

    public final void b() {
        if (v()) {
            return;
        }
        xu.a("Not connected. Call connect() and wait for onConnected() to be called.");
    }

    public void c(c cVar) {
        c82.i(cVar, "Connection progress callbacks cannot be null.");
        this.p = cVar;
        V(2, null);
    }

    public abstract IInterface d(IBinder iBinder);

    public void e() {
        this.C.incrementAndGet();
        synchronized (this.r) {
            try {
                int size = this.r.size();
                int i = 0;
                while (true) {
                    ArrayList arrayList = this.r;
                    if (i < size) {
                        ((gx3) arrayList.get(i)).d();
                        i++;
                    } else {
                        arrayList.clear();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.n) {
            this.o = null;
        }
        V(1, null);
    }

    public boolean f() {
        return false;
    }

    public Account g() {
        return null;
    }

    public Feature[] h() {
        return E;
    }

    public Executor i() {
        return null;
    }

    public Bundle j() {
        return null;
    }

    public final Context k() {
        return this.h;
    }

    public Bundle l() {
        return new Bundle();
    }

    public String m() {
        return null;
    }

    public abstract int n();

    public void o(com.google.android.gms.common.internal.b bVar, Set set) {
        Bundle bundleL = l();
        int i = this.w;
        String str = this.y;
        int i2 = pa1.a;
        Scope[] scopeArr = GetServiceRequest.y;
        Bundle bundle = new Bundle();
        Feature[] featureArr = GetServiceRequest.z;
        GetServiceRequest getServiceRequest = new GetServiceRequest(6, i, i2, null, null, scopeArr, bundle, null, featureArr, featureArr, true, 0, false, str);
        getServiceRequest.n = this.h.getPackageName();
        getServiceRequest.q = bundleL;
        if (set != null) {
            getServiceRequest.p = (Scope[]) set.toArray(new Scope[0]);
        }
        if (C()) {
            Account accountG = g();
            if (accountG == null) {
                accountG = new Account("<<default account>>", "com.google");
            }
            getServiceRequest.r = accountG;
            if (bVar != null) {
                getServiceRequest.o = bVar.asBinder();
            }
        } else if (B()) {
            getServiceRequest.r = g();
        }
        getServiceRequest.s = E;
        getServiceRequest.t = h();
        if (F()) {
            getServiceRequest.w = true;
        }
        try {
            synchronized (this.n) {
                try {
                    bf1 bf1Var = this.o;
                    if (bf1Var != null) {
                        bf1Var.w(new iz3(this, this.C.get()), getServiceRequest);
                    } else {
                        Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (DeadObjectException e) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            D(3);
        } catch (RemoteException e2) {
            e = e2;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            A(8, null, null, this.C.get());
        } catch (SecurityException e3) {
            throw e3;
        } catch (RuntimeException e4) {
            e = e4;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            A(8, null, null, this.C.get());
        }
    }

    public Set p() {
        return Collections.EMPTY_SET;
    }

    public final IInterface q() {
        IInterface iInterface;
        synchronized (this.m) {
            try {
                if (this.t == 5) {
                    throw new DeadObjectException();
                }
                b();
                iInterface = this.q;
                c82.i(iInterface, "Client is connected but service is null");
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    public abstract String r();

    public abstract String s();

    public String t() {
        return "com.google.android.gms";
    }

    public boolean u() {
        return n() >= 211700000;
    }

    public boolean v() {
        boolean z;
        synchronized (this.m) {
            z = this.t == 4;
        }
        return z;
    }

    public boolean w() {
        boolean z;
        synchronized (this.m) {
            int i = this.t;
            z = true;
            if (i != 2 && i != 3) {
                z = false;
            }
        }
        return z;
    }

    public void x(IInterface iInterface) {
        this.c = System.currentTimeMillis();
    }

    public void y(ConnectionResult connectionResult) {
        this.d = connectionResult.c();
        this.e = System.currentTimeMillis();
    }

    public void z(int i) {
        this.a = i;
        this.b = System.currentTimeMillis();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public qb(Context context, Looper looper, int i, a aVar, b bVar, String str) {
        da1 da1VarB = da1.b(context);
        pa1 pa1VarB = pa1.b();
        c82.h(aVar);
        c82.h(bVar);
        this(context, looper, da1VarB, pa1VarB, i, aVar, bVar, str);
    }
}
