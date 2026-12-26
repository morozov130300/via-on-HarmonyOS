package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzcl;
import defpackage.ay3;
import defpackage.b94;
import defpackage.ba4;
import defpackage.bj4;
import defpackage.c82;
import defpackage.da4;
import defpackage.eb4;
import defpackage.eh4;
import defpackage.ew1;
import defpackage.ff1;
import defpackage.gy3;
import defpackage.hg4;
import defpackage.i84;
import defpackage.j94;
import defpackage.ky3;
import defpackage.na4;
import defpackage.p54;
import defpackage.s74;
import defpackage.sf4;
import defpackage.sx3;
import defpackage.te4;
import defpackage.w6;
import defpackage.xc4;
import defpackage.xh4;
import defpackage.xu;
import defpackage.y94;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class AppMeasurementDynamiteService extends sx3 {
    public p54 d = null;
    public final Map e = new w6();

    public final void X() {
        if (this.d != null) {
            return;
        }
        xu.a("Attempting to perform action before initialize.");
    }

    public final void Y(ay3 ay3Var, String str) {
        X();
        this.d.N().K(ay3Var, str);
    }

    @Override // defpackage.ux3
    public void beginAdUnitExposure(String str, long j) {
        X();
        this.d.y().l(str, j);
    }

    @Override // defpackage.ux3
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        X();
        this.d.I().o(str, str2, bundle);
    }

    @Override // defpackage.ux3
    public void clearMeasurementEnabled(long j) {
        X();
        this.d.I().I(null);
    }

    @Override // defpackage.ux3
    public void endAdUnitExposure(String str, long j) {
        X();
        this.d.y().m(str, j);
    }

    @Override // defpackage.ux3
    public void generateEventId(ay3 ay3Var) {
        X();
        long jT0 = this.d.N().t0();
        X();
        this.d.N().J(ay3Var, jT0);
    }

    @Override // defpackage.ux3
    public void getAppInstanceId(ay3 ay3Var) {
        X();
        this.d.f().z(new j94(this, ay3Var));
    }

    @Override // defpackage.ux3
    public void getCachedAppInstanceId(ay3 ay3Var) {
        X();
        Y(ay3Var, this.d.I().V());
    }

    @Override // defpackage.ux3
    public void getConditionalUserProperties(String str, String str2, ay3 ay3Var) {
        X();
        this.d.f().z(new hg4(this, ay3Var, str, str2));
    }

    @Override // defpackage.ux3
    public void getCurrentScreenClass(ay3 ay3Var) {
        X();
        Y(ay3Var, this.d.I().W());
    }

    @Override // defpackage.ux3
    public void getCurrentScreenName(ay3 ay3Var) {
        X();
        Y(ay3Var, this.d.I().X());
    }

    @Override // defpackage.ux3
    public void getGmpAppId(ay3 ay3Var) {
        String strB;
        X();
        da4 da4VarI = this.d.I();
        String strO = da4VarI.a.O();
        p54 p54Var = da4VarI.a;
        if (strO != null) {
            strB = p54Var.O();
        } else {
            try {
                strB = na4.b(p54Var.c(), "google_app_id", da4VarI.a.R());
            } catch (IllegalStateException e) {
                da4VarI.a.d().r().b("getGoogleAppId failed with exception", e);
                strB = null;
            }
        }
        Y(ay3Var, strB);
    }

    @Override // defpackage.ux3
    public void getMaxUserProperties(String str, ay3 ay3Var) {
        X();
        this.d.I().Q(str);
        X();
        this.d.N().I(ay3Var, 25);
    }

    @Override // defpackage.ux3
    public void getSessionId(ay3 ay3Var) {
        X();
        da4 da4VarI = this.d.I();
        da4VarI.a.f().z(new b94(da4VarI, ay3Var));
    }

    @Override // defpackage.ux3
    public void getTestFlag(ay3 ay3Var, int i) {
        X();
        if (i == 0) {
            this.d.N().K(ay3Var, this.d.I().Y());
            return;
        }
        if (i == 1) {
            this.d.N().J(ay3Var, this.d.I().U().longValue());
            return;
        }
        if (i != 2) {
            if (i == 3) {
                this.d.N().I(ay3Var, this.d.I().T().intValue());
                return;
            } else {
                if (i != 4) {
                    return;
                }
                this.d.N().E(ay3Var, this.d.I().R().booleanValue());
                return;
            }
        }
        sf4 sf4VarN = this.d.N();
        double dDoubleValue = this.d.I().S().doubleValue();
        Bundle bundle = new Bundle();
        bundle.putDouble("r", dDoubleValue);
        try {
            ay3Var.v(bundle);
        } catch (RemoteException e) {
            sf4VarN.a.d().w().b("Error returning double value to wrapper", e);
        }
    }

    @Override // defpackage.ux3
    public void getUserProperties(String str, String str2, boolean z, ay3 ay3Var) {
        X();
        this.d.f().z(new xc4(this, ay3Var, str, str2, z));
    }

    @Override // defpackage.ux3
    public void initForTests(Map map) {
        X();
    }

    @Override // defpackage.ux3
    public void initialize(ff1 ff1Var, zzcl zzclVar, long j) {
        p54 p54Var = this.d;
        if (p54Var == null) {
            this.d = p54.H((Context) c82.h((Context) ew1.Y(ff1Var)), zzclVar, Long.valueOf(j));
        } else {
            p54Var.d().w().a("Attempting to initialize multiple times");
        }
    }

    @Override // defpackage.ux3
    public void isDataCollectionEnabled(ay3 ay3Var) {
        X();
        this.d.f().z(new eh4(this, ay3Var));
    }

    @Override // defpackage.ux3
    public void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) {
        X();
        this.d.I().s(str, str2, bundle, z, z2, j);
    }

    @Override // defpackage.ux3
    public void logEventAndBundle(String str, String str2, Bundle bundle, ay3 ay3Var, long j) {
        X();
        c82.d(str2);
        (bundle != null ? new Bundle(bundle) : new Bundle()).putString("_o", "app");
        this.d.f().z(new eb4(this, ay3Var, new zzau(str2, new zzas(bundle), "app", j), str));
    }

    @Override // defpackage.ux3
    public void logHealthData(int i, String str, ff1 ff1Var, ff1 ff1Var2, ff1 ff1Var3) {
        X();
        this.d.d().G(i, true, false, str, ff1Var == null ? null : ew1.Y(ff1Var), ff1Var2 == null ? null : ew1.Y(ff1Var2), ff1Var3 != null ? ew1.Y(ff1Var3) : null);
    }

    @Override // defpackage.ux3
    public void onActivityCreated(ff1 ff1Var, Bundle bundle, long j) {
        X();
        ba4 ba4Var = this.d.I().c;
        if (ba4Var != null) {
            this.d.I().p();
            ba4Var.onActivityCreated((Activity) ew1.Y(ff1Var), bundle);
        }
    }

    @Override // defpackage.ux3
    public void onActivityDestroyed(ff1 ff1Var, long j) {
        X();
        ba4 ba4Var = this.d.I().c;
        if (ba4Var != null) {
            this.d.I().p();
            ba4Var.onActivityDestroyed((Activity) ew1.Y(ff1Var));
        }
    }

    @Override // defpackage.ux3
    public void onActivityPaused(ff1 ff1Var, long j) {
        X();
        ba4 ba4Var = this.d.I().c;
        if (ba4Var != null) {
            this.d.I().p();
            ba4Var.onActivityPaused((Activity) ew1.Y(ff1Var));
        }
    }

    @Override // defpackage.ux3
    public void onActivityResumed(ff1 ff1Var, long j) {
        X();
        ba4 ba4Var = this.d.I().c;
        if (ba4Var != null) {
            this.d.I().p();
            ba4Var.onActivityResumed((Activity) ew1.Y(ff1Var));
        }
    }

    @Override // defpackage.ux3
    public void onActivitySaveInstanceState(ff1 ff1Var, ay3 ay3Var, long j) {
        X();
        ba4 ba4Var = this.d.I().c;
        Bundle bundle = new Bundle();
        if (ba4Var != null) {
            this.d.I().p();
            ba4Var.onActivitySaveInstanceState((Activity) ew1.Y(ff1Var), bundle);
        }
        try {
            ay3Var.v(bundle);
        } catch (RemoteException e) {
            this.d.d().w().b("Error returning bundle value to wrapper", e);
        }
    }

    @Override // defpackage.ux3
    public void onActivityStarted(ff1 ff1Var, long j) {
        X();
        if (this.d.I().c != null) {
            this.d.I().p();
        }
    }

    @Override // defpackage.ux3
    public void onActivityStopped(ff1 ff1Var, long j) {
        X();
        if (this.d.I().c != null) {
            this.d.I().p();
        }
    }

    @Override // defpackage.ux3
    public void performAction(Bundle bundle, ay3 ay3Var, long j) {
        X();
        ay3Var.v(null);
    }

    @Override // defpackage.ux3
    public void registerOnMeasurementEventListener(gy3 gy3Var) {
        s74 bj4Var;
        X();
        synchronized (this.e) {
            try {
                bj4Var = (s74) this.e.get(Integer.valueOf(gy3Var.c()));
                if (bj4Var == null) {
                    bj4Var = new bj4(this, gy3Var);
                    this.e.put(Integer.valueOf(gy3Var.c()), bj4Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.d.I().x(bj4Var);
    }

    @Override // defpackage.ux3
    public void resetAnalyticsData(long j) {
        X();
        this.d.I().y(j);
    }

    @Override // defpackage.ux3
    public void setConditionalUserProperty(Bundle bundle, long j) {
        X();
        p54 p54Var = this.d;
        if (bundle == null) {
            p54Var.d().r().a("Conditional user property must not be null");
        } else {
            p54Var.I().E(bundle, j);
        }
    }

    @Override // defpackage.ux3
    public void setConsent(final Bundle bundle, final long j) {
        X();
        final da4 da4VarI = this.d.I();
        da4VarI.a.f().A(new Runnable() { // from class: x74
            @Override // java.lang.Runnable
            public final void run() {
                da4 da4Var = da4VarI;
                Bundle bundle2 = bundle;
                long j2 = j;
                if (TextUtils.isEmpty(da4Var.a.B().t())) {
                    da4Var.G(bundle2, 0, j2);
                } else {
                    da4Var.a.d().x().a("Using developer consent only; google app id found");
                }
            }
        });
    }

    @Override // defpackage.ux3
    public void setConsentThirdParty(Bundle bundle, long j) {
        X();
        this.d.I().G(bundle, -20, j);
    }

    @Override // defpackage.ux3
    public void setCurrentScreen(ff1 ff1Var, String str, String str2, long j) {
        X();
        this.d.K().D((Activity) ew1.Y(ff1Var), str, str2);
    }

    @Override // defpackage.ux3
    public void setDataCollectionEnabled(boolean z) {
        X();
        da4 da4VarI = this.d.I();
        da4VarI.i();
        da4VarI.a.f().z(new y94(da4VarI, z));
    }

    @Override // defpackage.ux3
    public void setDefaultEventParameters(Bundle bundle) {
        X();
        final da4 da4VarI = this.d.I();
        final Bundle bundle2 = bundle == null ? null : new Bundle(bundle);
        da4VarI.a.f().z(new Runnable() { // from class: z74
            @Override // java.lang.Runnable
            public final void run() {
                da4VarI.q(bundle2);
            }
        });
    }

    @Override // defpackage.ux3
    public void setEventInterceptor(gy3 gy3Var) {
        X();
        xh4 xh4Var = new xh4(this, gy3Var);
        boolean zC = this.d.f().C();
        p54 p54Var = this.d;
        if (zC) {
            p54Var.I().H(xh4Var);
        } else {
            p54Var.f().z(new te4(this, xh4Var));
        }
    }

    @Override // defpackage.ux3
    public void setInstanceIdProvider(ky3 ky3Var) {
        X();
    }

    @Override // defpackage.ux3
    public void setMeasurementEnabled(boolean z, long j) {
        X();
        this.d.I().I(Boolean.valueOf(z));
    }

    @Override // defpackage.ux3
    public void setMinimumSessionDuration(long j) {
        X();
    }

    @Override // defpackage.ux3
    public void setSessionTimeoutDuration(long j) {
        X();
        da4 da4VarI = this.d.I();
        da4VarI.a.f().z(new i84(da4VarI, j));
    }

    @Override // defpackage.ux3
    public void setUserId(final String str, long j) {
        X();
        final da4 da4VarI = this.d.I();
        if (str != null && TextUtils.isEmpty(str)) {
            da4VarI.a.d().w().a("User ID must be non-empty or null");
        } else {
            da4VarI.a.f().z(new Runnable() { // from class: b84
                @Override // java.lang.Runnable
                public final void run() {
                    da4 da4Var = da4VarI;
                    if (da4Var.a.B().w(str)) {
                        da4Var.a.B().v();
                    }
                }
            });
            da4VarI.L(null, "_id", str, true, j);
        }
    }

    @Override // defpackage.ux3
    public void setUserProperty(String str, String str2, ff1 ff1Var, boolean z, long j) {
        X();
        this.d.I().L(str, str2, ew1.Y(ff1Var), z, j);
    }

    @Override // defpackage.ux3
    public void unregisterOnMeasurementEventListener(gy3 gy3Var) {
        s74 bj4Var;
        X();
        synchronized (this.e) {
            bj4Var = (s74) this.e.remove(Integer.valueOf(gy3Var.c()));
        }
        if (bj4Var == null) {
            bj4Var = new bj4(this, gy3Var);
        }
        this.d.I().N(bj4Var);
    }
}
