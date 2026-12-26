package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.PersistableBundle;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ee4 extends he4 {
    public final AlarmManager d;
    public st3 e;
    public Integer f;

    public ee4(if4 if4Var) {
        super(if4Var);
        this.d = (AlarmManager) this.a.c().getSystemService("alarm");
    }

    private final void r() {
        JobScheduler jobScheduler = (JobScheduler) this.a.c().getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(o());
        }
    }

    @Override // defpackage.he4
    public final boolean l() {
        AlarmManager alarmManager = this.d;
        if (alarmManager != null) {
            alarmManager.cancel(p());
        }
        if (Build.VERSION.SDK_INT < 24) {
            return false;
        }
        r();
        return false;
    }

    public final void m() {
        i();
        this.a.d().v().a("Unscheduling upload");
        AlarmManager alarmManager = this.d;
        if (alarmManager != null) {
            alarmManager.cancel(p());
        }
        q().b();
        if (Build.VERSION.SDK_INT >= 24) {
            r();
        }
    }

    public final void n(long j) {
        i();
        this.a.b();
        Context contextC = this.a.c();
        if (!sf4.a0(contextC)) {
            this.a.d().q().a("Receiver not registered/enabled");
        }
        if (!sf4.b0(contextC, false)) {
            this.a.d().q().a("Service not registered/enabled");
        }
        m();
        this.a.d().v().b("Scheduling upload, millis", Long.valueOf(j));
        long jB = this.a.a().b() + j;
        this.a.z();
        if (j < Math.max(0L, ((Long) a24.z.a(null)).longValue()) && !q().e()) {
            q().d(j);
        }
        this.a.b();
        if (Build.VERSION.SDK_INT < 24) {
            AlarmManager alarmManager = this.d;
            if (alarmManager != null) {
                this.a.z();
                alarmManager.setInexactRepeating(2, jB, Math.max(((Long) a24.u.a(null)).longValue(), j), p());
                return;
            }
            return;
        }
        Context contextC2 = this.a.c();
        ComponentName componentName = new ComponentName(contextC2, "com.google.android.gms.measurement.AppMeasurementJobService");
        int iO = o();
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("action", "com.google.android.gms.measurement.UPLOAD");
        rw3.a(contextC2, new JobInfo.Builder(iO, componentName).setMinimumLatency(j).setOverrideDeadline(j + j).setExtras(persistableBundle).build(), "com.google.android.gms", "UploadAlarm");
    }

    public final int o() {
        Integer numValueOf = this.f;
        if (numValueOf == null) {
            numValueOf = Integer.valueOf("measurement".concat(String.valueOf(this.a.c().getPackageName())).hashCode());
            this.f = numValueOf;
        }
        return numValueOf.intValue();
    }

    public final PendingIntent p() {
        Context contextC = this.a.c();
        return PendingIntent.getBroadcast(contextC, 0, new Intent().setClassName(contextC, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), ow3.a);
    }

    public final st3 q() {
        st3 st3Var = this.e;
        if (st3Var != null) {
            return st3Var;
        }
        de4 de4Var = new de4(this, this.b.b0());
        this.e = de4Var;
        return de4Var;
    }
}
