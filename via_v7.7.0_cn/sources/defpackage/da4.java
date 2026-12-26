package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.measurement.internal.zzas;
import com.google.android.gms.measurement.internal.zzau;
import com.google.android.gms.measurement.internal.zzha;
import com.google.android.gms.measurement.internal.zzlk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class da4 extends l34 {
    public ba4 c;
    public q74 d;
    public final Set e;
    public boolean f;
    public final AtomicReference g;
    public final Object h;
    public i74 i;
    public final AtomicLong j;
    public long k;
    public final hm4 l;
    public boolean m;
    public final rf4 n;

    public da4(p54 p54Var) {
        super(p54Var);
        this.e = new CopyOnWriteArraySet();
        this.h = new Object();
        this.m = true;
        this.n = new d94(this);
        this.g = new AtomicReference();
        this.i = i74.c;
        this.k = -1L;
        this.j = new AtomicLong(0L);
        this.l = new hm4(p54Var);
    }

    public static /* bridge */ /* synthetic */ void b0(da4 da4Var, i74 i74Var, i74 i74Var2) {
        boolean z;
        zzha[] zzhaVarArr = {zzha.ANALYTICS_STORAGE, zzha.AD_STORAGE};
        int i = 0;
        while (true) {
            if (i >= 2) {
                z = false;
                break;
            }
            zzha zzhaVar = zzhaVarArr[i];
            if (!i74Var2.j(zzhaVar) && i74Var.j(zzhaVar)) {
                z = true;
                break;
            }
            i++;
        }
        boolean zN = i74Var.n(i74Var2, zzha.ANALYTICS_STORAGE, zzha.AD_STORAGE);
        if (z || zN) {
            da4Var.a.B().v();
        }
    }

    public static /* synthetic */ void c0(da4 da4Var, i74 i74Var, long j, boolean z, boolean z2) {
        da4Var.h();
        da4Var.i();
        i74 i74VarQ = da4Var.a.F().q();
        if (j <= da4Var.k && i74.k(i74VarQ.a(), i74Var.a())) {
            da4Var.a.d().u().b("Dropped out-of-date consent setting, proposed settings", i74Var);
            return;
        }
        b44 b44VarF = da4Var.a.F();
        p54 p54Var = b44VarF.a;
        b44VarF.h();
        int iA = i74Var.a();
        if (!b44VarF.w(iA)) {
            da4Var.a.d().u().b("Lower precedence consent source ignored, proposed source", Integer.valueOf(i74Var.a()));
            return;
        }
        SharedPreferences.Editor editorEdit = b44VarF.o().edit();
        editorEdit.putString("consent_settings", i74Var.i());
        editorEdit.putInt("consent_source", iA);
        editorEdit.apply();
        da4Var.k = j;
        da4Var.a.L().t(z);
        if (z2) {
            da4Var.a.L().S(new AtomicReference());
        }
    }

    public final void A(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        Bundle bundle2 = new Bundle(bundle);
        for (String str4 : bundle2.keySet()) {
            Object obj = bundle2.get(str4);
            if (obj instanceof Bundle) {
                bundle2.putBundle(str4, new Bundle((Bundle) obj));
            } else {
                int i = 0;
                if (obj instanceof Parcelable[]) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    while (i < parcelableArr.length) {
                        Parcelable parcelable = parcelableArr[i];
                        if (parcelable instanceof Bundle) {
                            parcelableArr[i] = new Bundle((Bundle) parcelable);
                        }
                        i++;
                    }
                } else if (obj instanceof List) {
                    List list = (List) obj;
                    while (i < list.size()) {
                        Object obj2 = list.get(i);
                        if (obj2 instanceof Bundle) {
                            list.set(i, new Bundle((Bundle) obj2));
                        }
                        i++;
                    }
                }
            }
        }
        this.a.f().z(new k84(this, str, str2, j, bundle2, z, z2, z3, str3));
    }

    public final void B(String str, String str2, long j, Object obj) {
        this.a.f().z(new m84(this, str, str2, obj, j));
    }

    public final void C(String str) {
        this.g.set(str);
    }

    public final void D(Bundle bundle) {
        E(bundle, this.a.a().a());
    }

    public final void E(Bundle bundle, long j) {
        c82.h(bundle);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            this.a.d().w().a("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        c82.h(bundle2);
        y64.a(bundle2, "app_id", String.class, null);
        y64.a(bundle2, "origin", String.class, null);
        y64.a(bundle2, "name", String.class, null);
        y64.a(bundle2, "value", Object.class, null);
        y64.a(bundle2, "trigger_event_name", String.class, null);
        y64.a(bundle2, "trigger_timeout", Long.class, 0L);
        y64.a(bundle2, "timed_out_event_name", String.class, null);
        y64.a(bundle2, "timed_out_event_params", Bundle.class, null);
        y64.a(bundle2, "triggered_event_name", String.class, null);
        y64.a(bundle2, "triggered_event_params", Bundle.class, null);
        y64.a(bundle2, "time_to_live", Long.class, 0L);
        y64.a(bundle2, "expired_event_name", String.class, null);
        y64.a(bundle2, "expired_event_params", Bundle.class, null);
        c82.d(bundle2.getString("name"));
        c82.d(bundle2.getString("origin"));
        c82.h(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j);
        String string = bundle2.getString("name");
        Object obj = bundle2.get("value");
        int iP0 = this.a.N().p0(string);
        p54 p54Var = this.a;
        if (iP0 != 0) {
            p54Var.d().r().b("Invalid conditional user property name", this.a.D().f(string));
            return;
        }
        int iL0 = p54Var.N().l0(string, obj);
        p54 p54Var2 = this.a;
        if (iL0 != 0) {
            p54Var2.d().r().c("Invalid conditional user property value", this.a.D().f(string), obj);
            return;
        }
        Object objP = p54Var2.N().p(string, obj);
        if (objP == null) {
            this.a.d().r().c("Unable to normalize conditional user property value", this.a.D().f(string), obj);
            return;
        }
        y64.b(bundle2, objP);
        long j2 = bundle2.getLong("trigger_timeout");
        if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name"))) {
            this.a.z();
            if (j2 > 15552000000L || j2 < 1) {
                this.a.d().r().c("Invalid conditional user property timeout", this.a.D().f(string), Long.valueOf(j2));
                return;
            }
        }
        long j3 = bundle2.getLong("time_to_live");
        this.a.z();
        if (j3 > 15552000000L || j3 < 1) {
            this.a.d().r().c("Invalid conditional user property time to live", this.a.D().f(string), Long.valueOf(j3));
        } else {
            this.a.f().z(new r84(this, bundle2));
        }
    }

    public final void F(i74 i74Var, long j) {
        i74 i74Var2;
        boolean z;
        boolean zM;
        boolean z2;
        i74 i74Var3;
        i();
        int iA = i74Var.a();
        if (iA != -10 && i74Var.f() == null && i74Var.g() == null) {
            this.a.d().x().a("Discarding empty consent settings");
            return;
        }
        synchronized (this.h) {
            try {
                i74Var2 = this.i;
                z = false;
                if (i74.k(iA, i74Var2.a())) {
                    zM = i74Var.m(this.i);
                    zzha zzhaVar = zzha.ANALYTICS_STORAGE;
                    if (i74Var.j(zzhaVar) && !this.i.j(zzhaVar)) {
                        z = true;
                    }
                    i74Var = i74Var.e(this.i);
                    this.i = i74Var;
                    z2 = z;
                    z = true;
                } else {
                    zM = false;
                    z2 = false;
                }
                i74Var3 = i74Var;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z) {
            this.a.d().u().b("Ignoring lower-priority consent settings, proposed settings", i74Var3);
            return;
        }
        long andIncrement = this.j.getAndIncrement();
        if (zM) {
            this.g.set(null);
            this.a.f().A(new u94(this, i74Var3, j, andIncrement, z2, i74Var2));
            return;
        }
        w94 w94Var = new w94(this, i74Var3, andIncrement, z2, i74Var2);
        if (iA == 30 || iA == -10) {
            this.a.f().A(w94Var);
        } else {
            this.a.f().z(w94Var);
        }
    }

    public final void G(Bundle bundle, int i, long j) {
        i();
        String strH = i74.h(bundle);
        if (strH != null) {
            this.a.d().x().b("Ignoring invalid consent setting", strH);
            this.a.d().x().a("Valid consent values are 'granted', 'denied'");
        }
        F(i74.b(bundle, i), j);
    }

    public final void H(q74 q74Var) {
        q74 q74Var2;
        h();
        i();
        if (q74Var != null && q74Var != (q74Var2 = this.d)) {
            c82.l(q74Var2 == null, "EventInterceptor already set.");
        }
        this.d = q74Var;
    }

    public final void I(Boolean bool) {
        i();
        this.a.f().z(new t94(this, bool));
    }

    public final void J(i74 i74Var) {
        h();
        boolean z = (i74Var.j(zzha.ANALYTICS_STORAGE) && i74Var.j(zzha.AD_STORAGE)) || this.a.L().A();
        if (z != this.a.p()) {
            this.a.l(z);
            b44 b44VarF = this.a.F();
            p54 p54Var = b44VarF.a;
            b44VarF.h();
            Boolean boolValueOf = b44VarF.o().contains("measurement_enabled_from_api") ? Boolean.valueOf(b44VarF.o().getBoolean("measurement_enabled_from_api", true)) : null;
            if (!z || boolValueOf == null || boolValueOf.booleanValue()) {
                O(Boolean.valueOf(z), false);
            }
        }
    }

    public final void K(String str, String str2, Object obj, boolean z) {
        L("auto", "_ldl", obj, true, this.a.a().a());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    public final void L(String str, String str2, Object obj, boolean z, long j) {
        int iP0;
        p54 p54Var = this.a;
        if (z) {
            iP0 = p54Var.N().p0(str2);
        } else {
            sf4 sf4VarN = p54Var.N();
            if (!sf4VarN.S("user property", str2)) {
                iP0 = 6;
            } else if (sf4VarN.P("user property", o74.a, null, str2)) {
                sf4VarN.a.z();
                if (sf4VarN.N("user property", 24, str2)) {
                    iP0 = 0;
                } else {
                    iP0 = 6;
                }
            } else {
                iP0 = 15;
            }
        }
        if (iP0 != 0) {
            sf4 sf4VarN2 = this.a.N();
            this.a.z();
            this.a.N().C(this.n, null, iP0, "_ev", sf4VarN2.r(str2, 24, true), str2 != null ? str2.length() : 0);
            return;
        }
        String str3 = str == null ? "app" : str;
        if (obj == null) {
            B(str3, str2, j, null);
            return;
        }
        int iL0 = this.a.N().l0(str2, obj);
        p54 p54Var2 = this.a;
        if (iL0 != 0) {
            sf4 sf4VarN3 = p54Var2.N();
            this.a.z();
            this.a.N().C(this.n, null, iL0, "_ev", sf4VarN3.r(str2, 24, true), ((obj instanceof String) || (obj instanceof CharSequence)) ? obj.toString().length() : 0);
        } else {
            Object objP = p54Var2.N().p(str2, obj);
            if (objP != null) {
                B(str3, str2, j, objP);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0050 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0052  */
    /* JADX WARN: Code duplicated, block: B:18:0x0062  */
    public final void M(String str, String str2, Object obj, long j) {
        String str3;
        Object obj2;
        c82.d(str);
        c82.d(str2);
        h();
        i();
        if (!"allow_personalized_ads".equals(str2)) {
            str3 = str2;
            obj2 = obj;
        } else if (obj instanceof String) {
            String str4 = (String) obj;
            if (!TextUtils.isEmpty(str4)) {
                long j2 = true != "false".equals(str4.toLowerCase(Locale.ENGLISH)) ? 0L : 1L;
                Long lValueOf = Long.valueOf(j2);
                this.a.F().m.b(j2 == 1 ? "true" : "false");
                str3 = "_npa";
                obj2 = lValueOf;
            } else if (obj == null) {
                this.a.F().m.b("unset");
                obj2 = obj;
                str3 = "_npa";
            } else {
                str3 = str2;
                obj2 = obj;
            }
        } else if (obj == null) {
            this.a.F().m.b("unset");
            obj2 = obj;
            str3 = "_npa";
        } else {
            str3 = str2;
            obj2 = obj;
        }
        boolean zO = this.a.o();
        p54 p54Var = this.a;
        if (!zO) {
            p54Var.d().v().a("User property not set since app measurement is disabled");
        } else if (p54Var.r()) {
            this.a.L().y(new zzlk(str3, j, obj2, str));
        }
    }

    public final void N(s74 s74Var) {
        i();
        c82.h(s74Var);
        if (this.e.remove(s74Var)) {
            return;
        }
        this.a.d().w().a("OnEventListener had not been registered");
    }

    public final void O(Boolean bool, boolean z) {
        h();
        i();
        this.a.d().q().b("Setting app measurement enabled (FE)", bool);
        this.a.F().s(bool);
        if (z) {
            b44 b44VarF = this.a.F();
            p54 p54Var = b44VarF.a;
            b44VarF.h();
            SharedPreferences.Editor editorEdit = b44VarF.o().edit();
            if (bool != null) {
                editorEdit.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                editorEdit.remove("measurement_enabled_from_api");
            }
            editorEdit.apply();
        }
        if (this.a.p() || !(bool == null || bool.booleanValue())) {
            P();
        }
    }

    public final void P() {
        h();
        String strA = this.a.F().m.a();
        if (strA != null) {
            if ("unset".equals(strA)) {
                M("app", "_npa", null, this.a.a().a());
            } else {
                M("app", "_npa", Long.valueOf(true != "true".equals(strA) ? 0L : 1L), this.a.a().a());
            }
        }
        if (!this.a.o() || !this.m) {
            this.a.d().q().a("Updating Scion state (FE)");
            this.a.L().w();
            return;
        }
        this.a.d().q().a("Recording app launch after enabling measurement for the first time (FE)");
        f0();
        lj4.b();
        if (this.a.z().B(null, a24.h0)) {
            this.a.M().e.a();
        }
        this.a.f().z(new f84(this));
    }

    public final int Q(String str) {
        c82.d(str);
        this.a.z();
        return 25;
    }

    public final Boolean R() {
        AtomicReference atomicReference = new AtomicReference();
        return (Boolean) this.a.f().r(atomicReference, 15000L, "boolean test flag value", new x84(this, atomicReference));
    }

    public final Double S() {
        AtomicReference atomicReference = new AtomicReference();
        return (Double) this.a.f().r(atomicReference, 15000L, "double test flag value", new r94(this, atomicReference));
    }

    public final Integer T() {
        AtomicReference atomicReference = new AtomicReference();
        return (Integer) this.a.f().r(atomicReference, 15000L, "int test flag value", new p94(this, atomicReference));
    }

    public final Long U() {
        AtomicReference atomicReference = new AtomicReference();
        return (Long) this.a.f().r(atomicReference, 15000L, "long test flag value", new n94(this, atomicReference));
    }

    public final String V() {
        return (String) this.g.get();
    }

    public final String W() {
        oa4 oa4VarR = this.a.K().r();
        if (oa4VarR != null) {
            return oa4VarR.b;
        }
        return null;
    }

    public final String X() {
        oa4 oa4VarR = this.a.K().r();
        if (oa4VarR != null) {
            return oa4VarR.a;
        }
        return null;
    }

    public final String Y() {
        AtomicReference atomicReference = new AtomicReference();
        return (String) this.a.f().r(atomicReference, 15000L, "String test flag value", new l94(this, atomicReference));
    }

    public final ArrayList Z(String str, String str2) {
        boolean zC = this.a.f().C();
        p54 p54Var = this.a;
        if (zC) {
            p54Var.d().r().a("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList(0);
        }
        p54Var.b();
        if (is3.a()) {
            this.a.d().r().a("Cannot get conditional user properties from main thread");
            return new ArrayList(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        this.a.f().r(atomicReference, 5000L, "get conditional user properties", new v84(this, atomicReference, null, str, str2));
        List list = (List) atomicReference.get();
        if (list != null) {
            return sf4.v(list);
        }
        this.a.d().r().b("Timed out waiting for get conditional user properties", null);
        return new ArrayList();
    }

    public final Map a0(String str, String str2, boolean z) {
        boolean zC = this.a.f().C();
        p54 p54Var = this.a;
        if (zC) {
            p54Var.d().r().a("Cannot get user properties from analytics worker thread");
            return Collections.EMPTY_MAP;
        }
        p54Var.b();
        if (is3.a()) {
            this.a.d().r().a("Cannot get user properties from main thread");
            return Collections.EMPTY_MAP;
        }
        AtomicReference atomicReference = new AtomicReference();
        this.a.f().r(atomicReference, 5000L, "get user properties", new z84(this, atomicReference, null, str, str2, z));
        List<zzlk> list = (List) atomicReference.get();
        if (list == null) {
            this.a.d().r().b("Timed out waiting for handle get user properties, includeInternal", Boolean.valueOf(z));
            return Collections.EMPTY_MAP;
        }
        w6 w6Var = new w6(list.size());
        for (zzlk zzlkVar : list) {
            Object objC = zzlkVar.c();
            if (objC != null) {
                w6Var.put(zzlkVar.e, objC);
            }
        }
        return w6Var;
    }

    public final void f0() {
        h();
        i();
        if (this.a.r()) {
            if (this.a.z().B(null, a24.b0)) {
                at3 at3VarZ = this.a.z();
                at3VarZ.a.b();
                Boolean boolT = at3VarZ.t("google_analytics_deferred_deep_link_enabled");
                if (boolT != null && boolT.booleanValue()) {
                    this.a.d().q().a("Deferred Deep Link feature enabled.");
                    this.a.f().z(new Runnable() { // from class: d84
                        @Override // java.lang.Runnable
                        public final void run() {
                            da4 da4Var = this.c;
                            da4Var.h();
                            boolean zB = da4Var.a.F().s.b();
                            p54 p54Var = da4Var.a;
                            if (zB) {
                                p54Var.d().q().a("Deferred Deep Link already retrieved. Not fetching again.");
                                return;
                            }
                            long jA = p54Var.F().t.a();
                            da4Var.a.F().t.b(1 + jA);
                            da4Var.a.z();
                            p54 p54Var2 = da4Var.a;
                            if (jA < 5) {
                                p54Var2.j();
                            } else {
                                p54Var2.d().w().a("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                                da4Var.a.F().s.a(true);
                            }
                        }
                    });
                }
            }
            this.a.L().O();
            this.m = false;
            b44 b44VarF = this.a.F();
            b44VarF.h();
            String string = b44VarF.o().getString("previous_os_version", null);
            b44VarF.a.A().k();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor editorEdit = b44VarF.o().edit();
                editorEdit.putString("previous_os_version", str);
                editorEdit.apply();
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            this.a.A().k();
            if (string.equals(str)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", string);
            u("auto", "_ou", bundle);
        }
    }

    @Override // defpackage.l34
    public final boolean n() {
        return false;
    }

    public final void o(String str, String str2, Bundle bundle) {
        long jA = this.a.a().a();
        c82.d(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong("creation_timestamp", jA);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        this.a.f().z(new t84(this, bundle2));
    }

    public final void p() {
        if (!(this.a.c().getApplicationContext() instanceof Application) || this.c == null) {
            return;
        }
        ((Application) this.a.c().getApplicationContext()).unregisterActivityLifecycleCallbacks(this.c);
    }

    public final /* synthetic */ void q(Bundle bundle) {
        p54 p54Var = this.a;
        if (bundle == null) {
            p54Var.F().x.b(new Bundle());
            return;
        }
        Bundle bundleA = p54Var.F().x.a();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                if (this.a.N().V(obj)) {
                    this.a.N().C(this.n, null, 27, null, null, 0);
                }
                this.a.d().x().c("Invalid default event parameter type. Name, value", str, obj);
            } else if (sf4.Y(str)) {
                this.a.d().x().b("Invalid default event parameter name. Name", str);
            } else if (obj == null) {
                bundleA.remove(str);
            } else {
                sf4 sf4VarN = this.a.N();
                this.a.z();
                if (sf4VarN.Q("param", str, 100, obj)) {
                    this.a.N().D(bundleA, str, obj);
                }
            }
        }
        this.a.N();
        int iM = this.a.z().m();
        if (bundleA.size() > iM) {
            int i = 0;
            for (String str2 : new TreeSet(bundleA.keySet())) {
                i++;
                if (i > iM) {
                    bundleA.remove(str2);
                }
            }
            this.a.N().C(this.n, null, 26, null, null, 0);
            this.a.d().x().a("Too many default event parameters set. Discarding beyond event parameter limit");
        }
        this.a.F().x.b(bundleA);
        this.a.L().v(bundleA);
    }

    public final void r(String str, String str2, Bundle bundle) {
        s(str, str2, bundle, true, true, this.a.a().a());
    }

    public final void s(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        Bundle bundle2 = bundle;
        if (str2 == "screen_view" || (str2 != null && str2.equals("screen_view"))) {
            this.a.K().E(bundle2, j);
            return;
        }
        boolean z3 = !z2 || this.d == null || sf4.Y(str2);
        if (str == null) {
            str = "app";
        }
        A(str, str2, j, bundle2, z2, z3, z, null);
    }

    public final void t(String str, String str2, Bundle bundle, String str3) {
        p54.t();
        A("auto", str2, this.a.a().a(), bundle, false, true, true, str3);
    }

    public final void u(String str, String str2, Bundle bundle) {
        h();
        v(str, str2, this.a.a().a(), bundle);
    }

    public final void v(String str, String str2, long j, Bundle bundle) {
        h();
        w(str, str2, j, bundle, true, this.d == null || sf4.Y(str2), true, null);
    }

    public final void w(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        boolean z4;
        long j2;
        char c;
        long j3;
        String str4;
        Bundle[] bundleArr;
        String str5 = str;
        c82.d(str5);
        c82.h(bundle);
        h();
        i();
        boolean zO = this.a.o();
        p54 p54Var = this.a;
        if (!zO) {
            p54Var.d().q().a("Event not sent since app measurement is disabled");
            return;
        }
        List listU = p54Var.B().u();
        if (listU != null && !listU.contains(str2)) {
            this.a.d().q().c("Dropping non-safelisted event. event name, origin", str2, str5);
            return;
        }
        if (!this.f) {
            this.f = true;
            try {
                try {
                    (!this.a.s() ? Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, this.a.c().getClassLoader()) : Class.forName("com.google.android.gms.tagmanager.TagManagerService")).getDeclaredMethod("initialize", Context.class).invoke(null, this.a.c());
                } catch (Exception e) {
                    this.a.d().w().b("Failed to invoke Tag Manager's initialize() method", e);
                }
            } catch (ClassNotFoundException unused) {
                this.a.d().u().a("Tag Manager is not found and thus will not be used");
            }
        }
        if ("_cmp".equals(str2) && bundle.containsKey("gclid")) {
            this.a.b();
            M("auto", "_lgclid", bundle.getString("gclid"), this.a.a().a());
        }
        da4 da4Var = this;
        da4Var.a.b();
        if (z && sf4.c0(str2)) {
            da4Var.a.N().z(bundle, da4Var.a.F().x.a());
        }
        if (!z3) {
            da4Var.a.b();
            if (!"_iap".equals(str2)) {
                sf4 sf4VarN = da4Var.a.N();
                int i = 2;
                if (sf4VarN.S("event", str2)) {
                    if (sf4VarN.P("event", k74.a, k74.b, str2)) {
                        sf4VarN.a.z();
                        if (sf4VarN.N("event", 40, str2)) {
                            i = 0;
                        }
                    } else {
                        i = 13;
                    }
                }
                if (i != 0) {
                    da4Var.a.d().s().b("Invalid public event name. Event will not be logged (FE)", da4Var.a.D().d(str2));
                    sf4 sf4VarN2 = da4Var.a.N();
                    da4Var.a.z();
                    da4Var.a.N().C(da4Var.n, null, i, "_ev", sf4VarN2.r(str2, 40, true), str2 != null ? str2.length() : 0);
                    return;
                }
            }
        }
        da4Var.a.b();
        oa4 oa4VarS = da4Var.a.K().s(false);
        if (oa4VarS != null && !bundle.containsKey("_sc")) {
            oa4VarS.d = true;
        }
        sf4.y(oa4VarS, bundle, z && !z3);
        boolean zEquals = "am".equals(str5);
        boolean zY = sf4.Y(str2);
        if (!z || da4Var.d == null || zY) {
            z4 = zEquals;
        } else {
            if (!zEquals) {
                da4Var.a.d().q().c("Passing event to registered event handler (FE)", da4Var.a.D().d(str2), da4Var.a.D().b(bundle));
                c82.h(da4Var.d);
                da4Var.d.a(str5, str2, bundle, j);
                return;
            }
            z4 = true;
        }
        if (da4Var.a.r()) {
            int iM0 = da4Var.a.N().m0(str2);
            if (iM0 != 0) {
                da4Var.a.d().s().b("Invalid event name. Event will not be logged (FE)", da4Var.a.D().d(str2));
                sf4 sf4VarN3 = da4Var.a.N();
                da4Var.a.z();
                da4Var.a.N().C(da4Var.n, str3, iM0, "_ev", sf4VarN3.r(str2, 40, true), str2 != null ? str2.length() : 0);
                return;
            }
            Bundle bundleX0 = da4Var.a.N().x0(str3, str2, bundle, jz.c("_o", "_sn", "_sc", "_si"), z3);
            c82.h(bundleX0);
            da4Var.a.b();
            if (da4Var.a.K().s(false) == null || !"_ae".equals(str2)) {
                j2 = 0;
                c = 0;
            } else {
                vd4 vd4Var = da4Var.a.M().f;
                j2 = 0;
                long jB = vd4Var.d.a.a().b();
                c = 0;
                long j4 = jB - vd4Var.b;
                vd4Var.b = jB;
                if (j4 > 0) {
                    da4Var.a.N().w(bundleX0, j4);
                }
            }
            qi4.b();
            if (da4Var.a.z().B(null, a24.g0)) {
                if (!"auto".equals(str5) && "_ssr".equals(str2)) {
                    sf4 sf4VarN4 = da4Var.a.N();
                    String string = bundleX0.getString("_ffr");
                    if (h53.a(string)) {
                        string = null;
                    } else if (string != null) {
                        string = string.trim();
                    }
                    boolean zA = qf4.a(string, sf4VarN4.a.F().u.a());
                    p54 p54Var2 = sf4VarN4.a;
                    if (zA) {
                        p54Var2.d().q().a("Not logging duplicate session_start_with_rollout event");
                        return;
                    }
                    p54Var2.F().u.b(string);
                } else if ("_ae".equals(str2)) {
                    String strA = da4Var.a.N().a.F().u.a();
                    if (!TextUtils.isEmpty(strA)) {
                        bundleX0.putString("_ffr", strA);
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(bundleX0);
            boolean zB = da4Var.a.z().B(null, a24.I0);
            p54 p54Var3 = da4Var.a;
            boolean zT = zB ? p54Var3.M().t() : p54Var3.F().r.b();
            if (da4Var.a.F().o.a() > j2 && da4Var.a.F().v(j) && zT) {
                da4Var.a.d().v().a("Current session is expired, remove the session number, ID, and engagement time");
                j3 = j2;
                str4 = "_ae";
                M("auto", "_sid", null, da4Var.a.a().a());
                M("auto", "_sno", null, this.a.a().a());
                M("auto", "_se", null, this.a.a().a());
                da4Var = this;
                da4Var.a.F().p.b(j3);
            } else {
                j3 = j2;
                str4 = "_ae";
            }
            if (bundleX0.getLong("extend_session", j3) == 1) {
                da4Var.a.d().v().a("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                da4Var.a.M().e.b(j, true);
            }
            ArrayList arrayList2 = new ArrayList(bundleX0.keySet());
            Collections.sort(arrayList2);
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                String str6 = (String) arrayList2.get(i2);
                if (str6 != null) {
                    da4Var.a.N();
                    Object obj = bundleX0.get(str6);
                    if (obj instanceof Bundle) {
                        bundleArr = new Bundle[1];
                        bundleArr[c] = (Bundle) obj;
                    } else if (obj instanceof Parcelable[]) {
                        Parcelable[] parcelableArr = (Parcelable[]) obj;
                        bundleArr = (Bundle[]) Arrays.copyOf(parcelableArr, parcelableArr.length, Bundle[].class);
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList3 = (ArrayList) obj;
                        bundleArr = (Bundle[]) arrayList3.toArray(new Bundle[arrayList3.size()]);
                    } else {
                        bundleArr = null;
                    }
                    if (bundleArr != null) {
                        bundleX0.putParcelableArray(str6, bundleArr);
                    }
                }
            }
            int i3 = 0;
            while (i3 < arrayList.size()) {
                ArrayList arrayList4 = arrayList;
                Bundle bundleW0 = (Bundle) arrayList4.get(i3);
                String str7 = i3 != 0 ? "_ep" : str2;
                bundleW0.putString("_o", str5);
                if (z2) {
                    bundleW0 = da4Var.a.N().w0(bundleW0);
                }
                String str8 = str5;
                Bundle bundle2 = bundleW0;
                da4Var.a.L().o(new zzau(str7, new zzas(bundleW0), str8, j), str3);
                if (!z4) {
                    Iterator it = da4Var.e.iterator();
                    while (it.hasNext()) {
                        ((s74) it.next()).a(str, str2, new Bundle(bundle2), j);
                    }
                }
                i3++;
                str5 = str;
                j = j;
                arrayList = arrayList4;
            }
            da4Var.a.b();
            if (da4Var.a.K().s(false) == null || !str4.equals(str2)) {
                return;
            }
            da4Var.a.M().f.d(true, true, da4Var.a.a().b());
        }
    }

    public final void x(s74 s74Var) {
        i();
        c82.h(s74Var);
        if (this.e.add(s74Var)) {
            return;
        }
        this.a.d().w().a("OnEventListener already registered");
    }

    public final void y(long j) {
        this.g.set(null);
        this.a.f().z(new p84(this, j));
    }

    public final void z(long j, boolean z) {
        h();
        i();
        this.a.d().q().a("Resetting analytics data (FE)");
        zd4 zd4VarM = this.a.M();
        zd4VarM.h();
        zd4VarM.f.a();
        cl4.b();
        if (this.a.z().B(null, a24.p0)) {
            this.a.B().v();
        }
        boolean zO = this.a.o();
        b44 b44VarF = this.a.F();
        b44VarF.e.b(j);
        if (!TextUtils.isEmpty(b44VarF.a.F().u.a())) {
            b44VarF.u.b(null);
        }
        lj4.b();
        at3 at3VarZ = b44VarF.a.z();
        y14 y14Var = a24.h0;
        if (at3VarZ.B(null, y14Var)) {
            b44VarF.o.b(0L);
        }
        b44VarF.p.b(0L);
        if (!b44VarF.a.z().E()) {
            b44VarF.t(!zO);
        }
        b44VarF.v.b(null);
        b44VarF.w.b(0L);
        b44VarF.x.b(null);
        if (z) {
            this.a.L().q();
        }
        lj4.b();
        if (this.a.z().B(null, y14Var)) {
            this.a.M().e.a();
        }
        this.m = !zO;
    }
}
