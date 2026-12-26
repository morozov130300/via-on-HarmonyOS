package com.google.android.gms.measurement;

import android.content.Context;
import android.content.Intent;
import defpackage.i44;
import defpackage.j44;
import defpackage.wn3;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class AppMeasurementReceiver extends wn3 implements i44 {
    public j44 c;

    @Override // defpackage.i44
    public void a(Context context, Intent intent) {
        wn3.c(context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        j44 j44Var = this.c;
        if (j44Var == null) {
            j44Var = new j44(this);
            this.c = j44Var;
        }
        j44Var.a(context, intent);
    }
}
