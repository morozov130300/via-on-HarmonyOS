package defpackage;

import android.content.SharedPreferences;
import android.util.Pair;
import com.google.android.gms.measurement.internal.zzha;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class b44 extends v64 {
    public static final Pair y = new Pair("", 0L);
    public SharedPreferences c;
    public y34 d;
    public final v34 e;
    public final v34 f;
    public final a44 g;
    public String h;
    public boolean i;
    public long j;
    public final v34 k;
    public final s34 l;
    public final a44 m;
    public final s34 n;
    public final v34 o;
    public final v34 p;
    public boolean q;
    public final s34 r;
    public final s34 s;
    public final v34 t;
    public final a44 u;
    public final a44 v;
    public final v34 w;
    public final u34 x;

    public b44(p54 p54Var) {
        super(p54Var);
        this.k = new v34(this, "session_timeout", 1800000L);
        this.l = new s34(this, "start_new_session", true);
        this.o = new v34(this, "last_pause_time", 0L);
        this.p = new v34(this, "session_id", 0L);
        this.m = new a44(this, "non_personalized_ads", null);
        this.n = new s34(this, "allow_remote_dynamite", false);
        this.e = new v34(this, "first_open_time", 0L);
        this.f = new v34(this, "app_install_time", 0L);
        this.g = new a44(this, "app_instance_id", null);
        this.r = new s34(this, "app_backgrounded", false);
        this.s = new s34(this, "deep_link_retrieval_complete", false);
        this.t = new v34(this, "deep_link_retrieval_attempts", 0L);
        this.u = new a44(this, "firebase_feature_rollouts", null);
        this.v = new a44(this, "deferred_attribution_cache", null);
        this.w = new v34(this, "deferred_attribution_cache_timestamp", 0L);
        this.x = new u34(this, "default_event_parameters", null);
    }

    @Override // defpackage.v64
    public final void i() {
        SharedPreferences sharedPreferences = this.a.c().getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.c = sharedPreferences;
        boolean z = sharedPreferences.getBoolean("has_been_opened", false);
        this.q = z;
        if (!z) {
            SharedPreferences.Editor editorEdit = this.c.edit();
            editorEdit.putBoolean("has_been_opened", true);
            editorEdit.apply();
        }
        this.a.z();
        this.d = new y34(this, "health_monitor", Math.max(0L, ((Long) a24.e.a(null)).longValue()), null);
    }

    @Override // defpackage.v64
    public final boolean j() {
        return true;
    }

    public final SharedPreferences o() {
        h();
        k();
        c82.h(this.c);
        return this.c;
    }

    public final Pair p(String str) {
        h();
        ti4.b();
        if (this.a.z().B(null, a24.K0) && !q().j(zzha.AD_STORAGE)) {
            return new Pair("", Boolean.FALSE);
        }
        long jB = this.a.a().b();
        String str2 = this.h;
        if (str2 != null && jB < this.j) {
            return new Pair(str2, Boolean.valueOf(this.i));
        }
        this.j = jB + this.a.z().r(str, a24.c);
        b3.b(true);
        try {
            b3.a aVarA = b3.a(this.a.c());
            this.h = "";
            String strA = aVarA.a();
            if (strA != null) {
                this.h = strA;
            }
            this.i = aVarA.b();
        } catch (Exception e) {
            this.a.d().q().b("Unable to get advertising id", e);
            this.h = "";
        }
        b3.b(false);
        return new Pair(this.h, Boolean.valueOf(this.i));
    }

    public final i74 q() {
        h();
        return i74.c(o().getString("consent_settings", "G1"), o().getInt("consent_source", 100));
    }

    public final Boolean r() {
        h();
        if (o().contains("measurement_enabled")) {
            return Boolean.valueOf(o().getBoolean("measurement_enabled", true));
        }
        return null;
    }

    public final void s(Boolean bool) {
        h();
        SharedPreferences.Editor editorEdit = o().edit();
        if (bool != null) {
            editorEdit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("measurement_enabled");
        }
        editorEdit.apply();
    }

    public final void t(boolean z) {
        h();
        this.a.d().v().b("App measurement setting deferred collection", Boolean.valueOf(z));
        SharedPreferences.Editor editorEdit = o().edit();
        editorEdit.putBoolean("deferred_analytics_collection", z);
        editorEdit.apply();
    }

    public final boolean u() {
        SharedPreferences sharedPreferences = this.c;
        if (sharedPreferences == null) {
            return false;
        }
        return sharedPreferences.contains("deferred_analytics_collection");
    }

    public final boolean v(long j) {
        return j - this.k.a() > this.o.a();
    }

    public final boolean w(int i) {
        return i74.k(i, o().getInt("consent_source", 100));
    }
}
