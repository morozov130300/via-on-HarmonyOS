package defpackage;

import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class hg4 implements Runnable {
    public final /* synthetic */ ay3 c;
    public final /* synthetic */ String e;
    public final /* synthetic */ String m;
    public final /* synthetic */ AppMeasurementDynamiteService n;

    public hg4(AppMeasurementDynamiteService appMeasurementDynamiteService, ay3 ay3Var, String str, String str2) {
        this.n = appMeasurementDynamiteService;
        this.c = ay3Var;
        this.e = str;
        this.m = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.n.d.L().T(this.c, this.e, this.m);
    }
}
