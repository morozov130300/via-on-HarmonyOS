package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.measurement.zzcl;
import com.google.android.gms.measurement.internal.zzha;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class p54 implements x64 {
    public static volatile p54 H;
    public volatile Boolean A;
    public Boolean B;
    public Boolean C;
    public volatile boolean D;
    public int E;
    public final long G;
    public final Context a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;
    public final is3 f;
    public final at3 g;
    public final b44 h;
    public final w24 i;
    public final k54 j;
    public final zd4 k;
    public final sf4 l;
    public final n24 m;
    public final sy n;
    public final cb4 o;
    public final da4 p;
    public final mz3 q;
    public final ja4 r;
    public final String s;
    public k24 t;
    public tc4 u;
    public ut3 v;
    public h24 w;
    public Boolean y;
    public long z;
    public boolean x = false;
    public final AtomicInteger F = new AtomicInteger(0);

    public p54(v74 v74Var) {
        Bundle bundle;
        c82.h(v74Var);
        Context context = v74Var.a;
        is3 is3Var = new is3(context);
        this.f = is3Var;
        u14.a = is3Var;
        this.a = context;
        this.b = v74Var.b;
        this.c = v74Var.c;
        this.d = v74Var.d;
        this.e = v74Var.h;
        this.A = v74Var.e;
        this.s = v74Var.j;
        this.D = true;
        zzcl zzclVar = v74Var.g;
        if (zzclVar != null && (bundle = zzclVar.q) != null) {
            Object obj = bundle.get("measurementEnabled");
            if (obj instanceof Boolean) {
                this.B = (Boolean) obj;
            }
            Object obj2 = zzclVar.q.get("measurementDeactivated");
            if (obj2 instanceof Boolean) {
                this.C = (Boolean) obj2;
            }
        }
        o94.d(context);
        sy syVarD = ve0.d();
        this.n = syVarD;
        Long l = v74Var.i;
        this.G = l != null ? l.longValue() : syVarD.a();
        this.g = new at3(this);
        b44 b44Var = new b44(this);
        b44Var.l();
        this.h = b44Var;
        w24 w24Var = new w24(this);
        w24Var.l();
        this.i = w24Var;
        sf4 sf4Var = new sf4(this);
        sf4Var.l();
        this.l = sf4Var;
        this.m = new n24(new t74(v74Var, this));
        this.q = new mz3(this);
        cb4 cb4Var = new cb4(this);
        cb4Var.j();
        this.o = cb4Var;
        da4 da4Var = new da4(this);
        da4Var.j();
        this.p = da4Var;
        zd4 zd4Var = new zd4(this);
        zd4Var.j();
        this.k = zd4Var;
        ja4 ja4Var = new ja4(this);
        ja4Var.l();
        this.r = ja4Var;
        k54 k54Var = new k54(this);
        k54Var.l();
        this.j = k54Var;
        zzcl zzclVar2 = v74Var.g;
        boolean z = zzclVar2 == null || zzclVar2.e == 0;
        if (context.getApplicationContext() instanceof Application) {
            da4 da4VarI = I();
            if (da4VarI.a.a.getApplicationContext() instanceof Application) {
                Application application = (Application) da4VarI.a.a.getApplicationContext();
                ba4 ba4Var = da4VarI.c;
                if (ba4Var == null) {
                    ba4Var = new ba4(da4VarI);
                    da4VarI.c = ba4Var;
                }
                if (z) {
                    application.unregisterActivityLifecycleCallbacks(ba4Var);
                    application.registerActivityLifecycleCallbacks(da4VarI.c);
                    da4VarI.a.d().v().a("Registered activity lifecycle callback");
                }
            }
        } else {
            d().w().a("Application context is not an Application");
        }
        k54Var.z(new n54(this, v74Var));
    }

    public static p54 H(Context context, zzcl zzclVar, Long l) {
        Bundle bundle;
        if (zzclVar != null && (zzclVar.o == null || zzclVar.p == null)) {
            zzclVar = new zzcl(zzclVar.c, zzclVar.e, zzclVar.m, zzclVar.n, null, null, zzclVar.q, null);
        }
        c82.h(context);
        c82.h(context.getApplicationContext());
        if (H == null) {
            synchronized (p54.class) {
                try {
                    if (H == null) {
                        H = new p54(new v74(context, zzclVar, l));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (zzclVar != null && (bundle = zzclVar.q) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            c82.h(H);
            H.A = Boolean.valueOf(zzclVar.q.getBoolean("dataCollectionDefaultEnabled"));
        }
        c82.h(H);
        return H;
    }

    public static /* bridge */ /* synthetic */ void e(p54 p54Var, v74 v74Var) {
        p54Var.f().h();
        p54Var.g.w();
        ut3 ut3Var = new ut3(p54Var);
        ut3Var.l();
        p54Var.v = ut3Var;
        h24 h24Var = new h24(p54Var, v74Var.f);
        h24Var.j();
        p54Var.w = h24Var;
        k24 k24Var = new k24(p54Var);
        k24Var.j();
        p54Var.t = k24Var;
        tc4 tc4Var = new tc4(p54Var);
        tc4Var.j();
        p54Var.u = tc4Var;
        p54Var.l.m();
        p54Var.h.m();
        p54Var.w.k();
        t24 t24VarU = p54Var.d().u();
        p54Var.g.q();
        t24VarU.b("App measurement initialized, version", 79000L);
        p54Var.d().u().a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
        String strS = h24Var.s();
        if (TextUtils.isEmpty(p54Var.b)) {
            if (p54Var.N().U(strS)) {
                p54Var.d().u().a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
            } else {
                p54Var.d().u().a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strS)));
            }
        }
        p54Var.d().q().a("Debug-level message logging enabled");
        if (p54Var.E != p54Var.F.get()) {
            p54Var.d().r().c("Not all components initialized", Integer.valueOf(p54Var.E), Integer.valueOf(p54Var.F.get()));
        }
        p54Var.x = true;
    }

    public static final void t() {
        throw new IllegalStateException("Unexpected call on client side");
    }

    public static final void u(t64 t64Var) {
        if (t64Var != null) {
            return;
        }
        xu.a("Component not created");
    }

    public static final void v(l34 l34Var) {
        if (l34Var == null) {
            xu.a("Component not created");
        } else {
            if (l34Var.m()) {
                return;
            }
            xu.a("Component not initialized: ".concat(String.valueOf(l34Var.getClass())));
        }
    }

    public static final void w(v64 v64Var) {
        if (v64Var == null) {
            xu.a("Component not created");
        } else {
            if (v64Var.n()) {
                return;
            }
            xu.a("Component not initialized: ".concat(String.valueOf(v64Var.getClass())));
        }
    }

    public final ut3 A() {
        w(this.v);
        return this.v;
    }

    public final h24 B() {
        v(this.w);
        return this.w;
    }

    public final k24 C() {
        v(this.t);
        return this.t;
    }

    public final n24 D() {
        return this.m;
    }

    public final w24 E() {
        w24 w24Var = this.i;
        if (w24Var == null || !w24Var.n()) {
            return null;
        }
        return w24Var;
    }

    public final b44 F() {
        u(this.h);
        return this.h;
    }

    public final k54 G() {
        return this.j;
    }

    public final da4 I() {
        v(this.p);
        return this.p;
    }

    public final ja4 J() {
        w(this.r);
        return this.r;
    }

    public final cb4 K() {
        v(this.o);
        return this.o;
    }

    public final tc4 L() {
        v(this.u);
        return this.u;
    }

    public final zd4 M() {
        v(this.k);
        return this.k;
    }

    public final sf4 N() {
        u(this.l);
        return this.l;
    }

    public final String O() {
        return this.b;
    }

    public final String P() {
        return this.c;
    }

    public final String Q() {
        return this.d;
    }

    public final String R() {
        return this.s;
    }

    @Override // defpackage.x64
    public final sy a() {
        return this.n;
    }

    @Override // defpackage.x64
    public final is3 b() {
        return this.f;
    }

    @Override // defpackage.x64
    public final Context c() {
        return this.a;
    }

    @Override // defpackage.x64
    public final w24 d() {
        w(this.i);
        return this.i;
    }

    @Override // defpackage.x64
    public final k54 f() {
        w(this.j);
        return this.j;
    }

    public final void g() {
        this.F.incrementAndGet();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0018  */
    public final /* synthetic */ void h(String str, int i, Throwable th, byte[] bArr, Map map) {
        List<ResolveInfo> listQueryIntentActivities;
        if (i == 200 || i == 204) {
            if (th == null) {
                F().s.a(true);
                if (bArr != null || bArr.length == 0) {
                    d().q().a("Deferred Deep Link response empty.");
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(new String(bArr));
                    String strOptString = jSONObject.optString("deeplink", "");
                    String strOptString2 = jSONObject.optString("gclid", "");
                    double dOptDouble = jSONObject.optDouble("timestamp", 0.0d);
                    if (TextUtils.isEmpty(strOptString)) {
                        d().q().a("Deferred Deep Link is empty.");
                        return;
                    }
                    sf4 sf4VarN = N();
                    p54 p54Var = sf4VarN.a;
                    if (!TextUtils.isEmpty(strOptString) && (listQueryIntentActivities = sf4VarN.a.a.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(strOptString)), 0)) != null && !listQueryIntentActivities.isEmpty()) {
                        Bundle bundle = new Bundle();
                        bundle.putString("gclid", strOptString2);
                        bundle.putString("_cis", "ddp");
                        this.p.u("auto", "_cmp", bundle);
                        sf4 sf4VarN2 = N();
                        if (TextUtils.isEmpty(strOptString)) {
                            return;
                        }
                        try {
                            SharedPreferences.Editor editorEdit = sf4VarN2.a.a.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
                            editorEdit.putString("deeplink", strOptString);
                            editorEdit.putLong("timestamp", Double.doubleToRawLongBits(dOptDouble));
                            if (editorEdit.commit()) {
                                sf4VarN2.a.a.sendBroadcast(new Intent("android.google.analytics.action.DEEPLINK_ACTION"));
                                return;
                            }
                            return;
                        } catch (RuntimeException e) {
                            sf4VarN2.a.d().r().b("Failed to persist Deferred Deep Link. exception", e);
                            return;
                        }
                    }
                    d().w().c("Deferred Deep Link validation failed. gclid, deep link", strOptString2, strOptString);
                    return;
                } catch (JSONException e2) {
                    d().r().b("Failed to parse the Deferred Deep Link response. exception", e2);
                    return;
                }
            }
        } else if (i == 304) {
            i = 304;
            if (th == null) {
                F().s.a(true);
                if (bArr != null) {
                }
                d().q().a("Deferred Deep Link response empty.");
                return;
            }
        }
        d().w().c("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i), th);
    }

    public final void i() {
        this.E++;
    }

    public final void j() {
        f().h();
        w(J());
        String strS = B().s();
        Pair pairP = F().p(strS);
        if (!this.g.A() || ((Boolean) pairP.second).booleanValue() || TextUtils.isEmpty((CharSequence) pairP.first)) {
            d().q().a("ADID unavailable to retrieve Deferred Deep Link. Skipping");
            return;
        }
        ja4 ja4VarJ = J();
        ja4VarJ.k();
        ConnectivityManager connectivityManager = (ConnectivityManager) ja4VarJ.a.a.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = null;
        if (connectivityManager != null) {
            try {
                activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            } catch (SecurityException unused) {
            }
        }
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            d().w().a("Network is not available for Deferred Deep Link request. Skipping");
            return;
        }
        sf4 sf4VarN = N();
        B().a.g.q();
        URL urlS = sf4VarN.s(79000L, strS, (String) pairP.first, F().t.a() - 1);
        if (urlS != null) {
            ja4 ja4VarJ2 = J();
            m54 m54Var = new m54(this);
            ja4VarJ2.h();
            ja4VarJ2.k();
            c82.h(urlS);
            c82.h(m54Var);
            ja4VarJ2.a.f().y(new ia4(ja4VarJ2, strS, urlS, null, null, m54Var));
        }
    }

    public final void k(boolean z) {
        this.A = Boolean.valueOf(z);
    }

    public final void l(boolean z) {
        f().h();
        this.D = z;
    }

    public final void m(zzcl zzclVar) {
        i74 i74Var;
        f().h();
        i74 i74VarQ = F().q();
        int iA = i74VarQ.a();
        at3 at3Var = this.g;
        p54 p54Var = at3Var.a;
        Boolean boolT = at3Var.t("google_analytics_default_allow_ad_storage");
        at3 at3Var2 = this.g;
        p54 p54Var2 = at3Var2.a;
        Boolean boolT2 = at3Var2.t("google_analytics_default_allow_analytics_storage");
        if (!(boolT == null && boolT2 == null) && F().w(-10)) {
            i74Var = new i74(boolT, boolT2, -10);
        } else {
            if (!TextUtils.isEmpty(B().t()) && (iA == 0 || iA == 30 || iA == 10 || iA == 30 || iA == 30 || iA == 40)) {
                I().F(new i74(null, null, -10), this.G);
            } else if (TextUtils.isEmpty(B().t()) && zzclVar != null && zzclVar.q != null && F().w(30)) {
                i74Var = i74.b(zzclVar.q, 30);
                if (!i74Var.l()) {
                }
            }
            i74Var = null;
        }
        if (i74Var != null) {
            I().F(i74Var, this.G);
            i74VarQ = i74Var;
        }
        I().J(i74VarQ);
        if (F().e.a() == 0) {
            d().v().b("Persisting first open", Long.valueOf(this.G));
            F().e.b(this.G);
        }
        I().l.c();
        if (r()) {
            if (!TextUtils.isEmpty(B().t()) || !TextUtils.isEmpty(B().r())) {
                sf4 sf4VarN = N();
                String strT = B().t();
                b44 b44VarF = F();
                b44VarF.h();
                String string = b44VarF.o().getString("gmp_app_id", null);
                String strR = B().r();
                b44 b44VarF2 = F();
                b44VarF2.h();
                if (sf4VarN.d0(strT, string, strR, b44VarF2.o().getString("admob_app_id", null))) {
                    d().u().a("Rechecking which service to use due to a GMP App Id change");
                    b44 b44VarF3 = F();
                    b44VarF3.h();
                    Boolean boolR = b44VarF3.r();
                    SharedPreferences.Editor editorEdit = b44VarF3.o().edit();
                    editorEdit.clear();
                    editorEdit.apply();
                    if (boolR != null) {
                        b44VarF3.s(boolR);
                    }
                    C().q();
                    this.u.Q();
                    this.u.P();
                    F().e.b(this.G);
                    F().g.b(null);
                }
                b44 b44VarF4 = F();
                String strT2 = B().t();
                b44VarF4.h();
                SharedPreferences.Editor editorEdit2 = b44VarF4.o().edit();
                editorEdit2.putString("gmp_app_id", strT2);
                editorEdit2.apply();
                b44 b44VarF5 = F();
                String strR2 = B().r();
                b44VarF5.h();
                SharedPreferences.Editor editorEdit3 = b44VarF5.o().edit();
                editorEdit3.putString("admob_app_id", strR2);
                editorEdit3.apply();
            }
            if (!F().q().j(zzha.ANALYTICS_STORAGE)) {
                F().g.b(null);
            }
            I().C(F().g.a());
            qi4.b();
            if (this.g.B(null, a24.g0)) {
                try {
                    N().a.a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                } catch (ClassNotFoundException unused) {
                    if (!TextUtils.isEmpty(F().u.a())) {
                        d().w().a("Remote config removed with active feature rollouts");
                        F().u.b(null);
                    }
                }
            }
            if (!TextUtils.isEmpty(B().t()) || !TextUtils.isEmpty(B().r())) {
                boolean zO = o();
                if (!F().u() && !this.g.E()) {
                    F().t(!zO);
                }
                if (zO) {
                    I().f0();
                }
                M().e.a();
                L().S(new AtomicReference());
                L().v(F().x.a());
            }
        } else if (o()) {
            if (!N().T("android.permission.INTERNET")) {
                d().r().a("App is missing INTERNET permission");
            }
            if (!N().T("android.permission.ACCESS_NETWORK_STATE")) {
                d().r().a("App is missing ACCESS_NETWORK_STATE permission");
            }
            if (!lr3.a(this.a).d() && !this.g.G()) {
                if (!sf4.a0(this.a)) {
                    d().r().a("AppMeasurementReceiver not registered/enabled");
                }
                if (!sf4.b0(this.a, false)) {
                    d().r().a("AppMeasurementService not registered/enabled");
                }
            }
            d().r().a("Uploading is not possible. App measurement disabled");
        }
        F().n.a(true);
    }

    public final boolean n() {
        return this.A != null && this.A.booleanValue();
    }

    public final boolean o() {
        return x() == 0;
    }

    public final boolean p() {
        f().h();
        return this.D;
    }

    public final boolean q() {
        return TextUtils.isEmpty(this.b);
    }

    public final boolean r() {
        if (!this.x) {
            xu.a("AppMeasurement is not initialized");
            return false;
        }
        f().h();
        Boolean bool = this.y;
        if (bool == null || this.z == 0 || (!bool.booleanValue() && Math.abs(this.n.b() - this.z) > 1000)) {
            this.z = this.n.b();
            Boolean boolValueOf = Boolean.valueOf(N().T("android.permission.INTERNET") && N().T("android.permission.ACCESS_NETWORK_STATE") && (lr3.a(this.a).d() || this.g.G() || (sf4.a0(this.a) && sf4.b0(this.a, false))));
            this.y = boolValueOf;
            if (boolValueOf.booleanValue()) {
                this.y = Boolean.valueOf(N().M(B().t(), B().r()) || !TextUtils.isEmpty(B().r()));
            }
        }
        return this.y.booleanValue();
    }

    public final boolean s() {
        return this.e;
    }

    public final int x() {
        f().h();
        if (this.g.E()) {
            return 1;
        }
        Boolean bool = this.C;
        if (bool != null && bool.booleanValue()) {
            return 2;
        }
        f().h();
        if (!this.D) {
            return 8;
        }
        Boolean boolR = F().r();
        if (boolR != null) {
            return boolR.booleanValue() ? 0 : 3;
        }
        at3 at3Var = this.g;
        is3 is3Var = at3Var.a.f;
        Boolean boolT = at3Var.t("firebase_analytics_collection_enabled");
        if (boolT != null) {
            return boolT.booleanValue() ? 0 : 4;
        }
        Boolean bool2 = this.B;
        if (bool2 != null) {
            return bool2.booleanValue() ? 0 : 5;
        }
        return (this.A == null || this.A.booleanValue()) ? 0 : 7;
    }

    public final mz3 y() {
        mz3 mz3Var = this.q;
        if (mz3Var != null) {
            return mz3Var;
        }
        xu.a("Component not created");
        return null;
    }

    public final at3 z() {
        return this.g;
    }
}
