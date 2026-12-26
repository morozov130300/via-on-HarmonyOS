package defpackage;

import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class eh4 implements Runnable {
    public final /* synthetic */ ay3 c;
    public final /* synthetic */ AppMeasurementDynamiteService e;

    public eh4(AppMeasurementDynamiteService appMeasurementDynamiteService, ay3 ay3Var) {
        this.e = appMeasurementDynamiteService;
        this.c = ay3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.e.d.N().E(this.c, this.e.d.n());
    }
}
