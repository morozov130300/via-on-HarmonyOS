package defpackage;

import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class kd4 {
    public final Context a;

    public kd4(Context context) {
        c82.h(context);
        this.a = context;
    }

    public final int a(final Intent intent, int i, final int i2) {
        p54 p54VarH = p54.H(this.a, null, null);
        final w24 w24VarD = p54VarH.d();
        if (intent == null) {
            w24VarD.w().a("AppMeasurementService started with null intent");
            return 2;
        }
        String action = intent.getAction();
        p54VarH.b();
        w24VarD.v().c("Local AppMeasurementService called. startId, action", Integer.valueOf(i2), action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            h(new Runnable() { // from class: fd4
                @Override // java.lang.Runnable
                public final void run() {
                    this.c.c(i2, w24VarD, intent);
                }
            });
        }
        return 2;
    }

    public final IBinder b(Intent intent) {
        if (intent == null) {
            k().r().a("onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new r64(if4.f0(this.a), null);
        }
        k().w().b("onBind received unknown action", action);
        return null;
    }

    public final /* synthetic */ void c(int i, w24 w24Var, Intent intent) {
        if (((jd4) this.a).a(i)) {
            w24Var.v().b("Local AppMeasurementService processed last upload request. StartId", Integer.valueOf(i));
            k().v().a("Completed wakeful intent.");
            ((jd4) this.a).b(intent);
        }
    }

    public final /* synthetic */ void d(w24 w24Var, JobParameters jobParameters) {
        w24Var.v().a("AppMeasurementJobService processed last upload request.");
        ((jd4) this.a).c(jobParameters, false);
    }

    public final void e() {
        p54 p54VarH = p54.H(this.a, null, null);
        w24 w24VarD = p54VarH.d();
        p54VarH.b();
        w24VarD.v().a("Local AppMeasurementService is starting up");
    }

    public final void f() {
        p54 p54VarH = p54.H(this.a, null, null);
        w24 w24VarD = p54VarH.d();
        p54VarH.b();
        w24VarD.v().a("Local AppMeasurementService is shutting down");
    }

    public final void g(Intent intent) {
        if (intent == null) {
            k().r().a("onRebind called with null intent");
        } else {
            k().v().b("onRebind called. action", intent.getAction());
        }
    }

    public final void h(Runnable runnable) {
        if4 if4VarF0 = if4.f0(this.a);
        if4VarF0.f().z(new hd4(this, if4VarF0, runnable));
    }

    public final boolean i(final JobParameters jobParameters) {
        p54 p54VarH = p54.H(this.a, null, null);
        final w24 w24VarD = p54VarH.d();
        String string = jobParameters.getExtras().getString("action");
        p54VarH.b();
        w24VarD.v().b("Local AppMeasurementJobService called. action", string);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(string)) {
            return true;
        }
        h(new Runnable() { // from class: dd4
            @Override // java.lang.Runnable
            public final void run() {
                this.c.d(w24VarD, jobParameters);
            }
        });
        return true;
    }

    public final boolean j(Intent intent) {
        if (intent == null) {
            k().r().a("onUnbind called with null intent");
            return true;
        }
        k().v().b("onUnbind called for intent. action", intent.getAction());
        return true;
    }

    public final w24 k() {
        return p54.H(this.a, null, null).d();
    }
}
