package com.google.android.gms.measurement;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import defpackage.jd4;
import defpackage.kd4;
import defpackage.wn3;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class AppMeasurementService extends Service implements jd4 {
    public kd4 c;

    private final kd4 d() {
        kd4 kd4Var = this.c;
        if (kd4Var != null) {
            return kd4Var;
        }
        kd4 kd4Var2 = new kd4(this);
        this.c = kd4Var2;
        return kd4Var2;
    }

    @Override // defpackage.jd4
    public final boolean a(int i) {
        return stopSelfResult(i);
    }

    @Override // defpackage.jd4
    public final void b(Intent intent) {
        wn3.b(intent);
    }

    @Override // defpackage.jd4
    public final void c(JobParameters jobParameters, boolean z) {
        throw new UnsupportedOperationException();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return d().b(intent);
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

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        d().a(intent, i, i2);
        return 2;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        d().j(intent);
        return true;
    }
}
