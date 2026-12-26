package com.google.android.gms.measurement;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import defpackage.jd4;
import defpackage.kd4;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class AppMeasurementJobService extends JobService implements jd4 {
    public kd4 c;

    @Override // defpackage.jd4
    public final boolean a(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.jd4
    public final void c(JobParameters jobParameters, boolean z) {
        jobFinished(jobParameters, false);
    }

    public final kd4 d() {
        kd4 kd4Var = this.c;
        if (kd4Var != null) {
            return kd4Var;
        }
        kd4 kd4Var2 = new kd4(this);
        this.c = kd4Var2;
        return kd4Var2;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        d().e();
    }

    @Override // android.app.Service
    public void onDestroy() {
        d().f();
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        d().g(intent);
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        d().i(jobParameters);
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return false;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        d().j(intent);
        return true;
    }

    @Override // defpackage.jd4
    public final void b(Intent intent) {
    }
}
