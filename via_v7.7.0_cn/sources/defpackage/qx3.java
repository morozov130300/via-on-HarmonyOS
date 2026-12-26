package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.measurement.zzcl;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class qx3 extends cw3 implements ux3 {
    public qx3(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    @Override // defpackage.ux3
    public final void beginAdUnitExposure(String str, long j) {
        Parcel parcelW = W();
        parcelW.writeString(str);
        parcelW.writeLong(j);
        Y(23, parcelW);
    }

    @Override // defpackage.ux3
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        Parcel parcelW = W();
        parcelW.writeString(str);
        parcelW.writeString(str2);
        gw3.d(parcelW, bundle);
        Y(9, parcelW);
    }

    @Override // defpackage.ux3
    public final void endAdUnitExposure(String str, long j) {
        Parcel parcelW = W();
        parcelW.writeString(str);
        parcelW.writeLong(j);
        Y(24, parcelW);
    }

    @Override // defpackage.ux3
    public final void generateEventId(ay3 ay3Var) {
        Parcel parcelW = W();
        gw3.e(parcelW, ay3Var);
        Y(22, parcelW);
    }

    @Override // defpackage.ux3
    public final void getCachedAppInstanceId(ay3 ay3Var) {
        Parcel parcelW = W();
        gw3.e(parcelW, ay3Var);
        Y(19, parcelW);
    }

    @Override // defpackage.ux3
    public final void getConditionalUserProperties(String str, String str2, ay3 ay3Var) {
        Parcel parcelW = W();
        parcelW.writeString(str);
        parcelW.writeString(str2);
        gw3.e(parcelW, ay3Var);
        Y(10, parcelW);
    }

    @Override // defpackage.ux3
    public final void getCurrentScreenClass(ay3 ay3Var) {
        Parcel parcelW = W();
        gw3.e(parcelW, ay3Var);
        Y(17, parcelW);
    }

    @Override // defpackage.ux3
    public final void getCurrentScreenName(ay3 ay3Var) {
        Parcel parcelW = W();
        gw3.e(parcelW, ay3Var);
        Y(16, parcelW);
    }

    @Override // defpackage.ux3
    public final void getGmpAppId(ay3 ay3Var) {
        Parcel parcelW = W();
        gw3.e(parcelW, ay3Var);
        Y(21, parcelW);
    }

    @Override // defpackage.ux3
    public final void getMaxUserProperties(String str, ay3 ay3Var) {
        Parcel parcelW = W();
        parcelW.writeString(str);
        gw3.e(parcelW, ay3Var);
        Y(6, parcelW);
    }

    @Override // defpackage.ux3
    public final void getUserProperties(String str, String str2, boolean z, ay3 ay3Var) {
        Parcel parcelW = W();
        parcelW.writeString(str);
        parcelW.writeString(str2);
        ClassLoader classLoader = gw3.a;
        parcelW.writeInt(z ? 1 : 0);
        gw3.e(parcelW, ay3Var);
        Y(5, parcelW);
    }

    @Override // defpackage.ux3
    public final void initialize(ff1 ff1Var, zzcl zzclVar, long j) {
        Parcel parcelW = W();
        gw3.e(parcelW, ff1Var);
        gw3.d(parcelW, zzclVar);
        parcelW.writeLong(j);
        Y(1, parcelW);
    }

    @Override // defpackage.ux3
    public final void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) {
        Parcel parcelW = W();
        parcelW.writeString(str);
        parcelW.writeString(str2);
        gw3.d(parcelW, bundle);
        parcelW.writeInt(z ? 1 : 0);
        parcelW.writeInt(z2 ? 1 : 0);
        parcelW.writeLong(j);
        Y(2, parcelW);
    }

    @Override // defpackage.ux3
    public final void logHealthData(int i, String str, ff1 ff1Var, ff1 ff1Var2, ff1 ff1Var3) {
        Parcel parcelW = W();
        parcelW.writeInt(5);
        parcelW.writeString(str);
        gw3.e(parcelW, ff1Var);
        gw3.e(parcelW, ff1Var2);
        gw3.e(parcelW, ff1Var3);
        Y(33, parcelW);
    }

    @Override // defpackage.ux3
    public final void onActivityCreated(ff1 ff1Var, Bundle bundle, long j) {
        Parcel parcelW = W();
        gw3.e(parcelW, ff1Var);
        gw3.d(parcelW, bundle);
        parcelW.writeLong(j);
        Y(27, parcelW);
    }

    @Override // defpackage.ux3
    public final void onActivityDestroyed(ff1 ff1Var, long j) {
        Parcel parcelW = W();
        gw3.e(parcelW, ff1Var);
        parcelW.writeLong(j);
        Y(28, parcelW);
    }

    @Override // defpackage.ux3
    public final void onActivityPaused(ff1 ff1Var, long j) {
        Parcel parcelW = W();
        gw3.e(parcelW, ff1Var);
        parcelW.writeLong(j);
        Y(29, parcelW);
    }

    @Override // defpackage.ux3
    public final void onActivityResumed(ff1 ff1Var, long j) {
        Parcel parcelW = W();
        gw3.e(parcelW, ff1Var);
        parcelW.writeLong(j);
        Y(30, parcelW);
    }

    @Override // defpackage.ux3
    public final void onActivitySaveInstanceState(ff1 ff1Var, ay3 ay3Var, long j) {
        Parcel parcelW = W();
        gw3.e(parcelW, ff1Var);
        gw3.e(parcelW, ay3Var);
        parcelW.writeLong(j);
        Y(31, parcelW);
    }

    @Override // defpackage.ux3
    public final void onActivityStarted(ff1 ff1Var, long j) {
        Parcel parcelW = W();
        gw3.e(parcelW, ff1Var);
        parcelW.writeLong(j);
        Y(25, parcelW);
    }

    @Override // defpackage.ux3
    public final void onActivityStopped(ff1 ff1Var, long j) {
        Parcel parcelW = W();
        gw3.e(parcelW, ff1Var);
        parcelW.writeLong(j);
        Y(26, parcelW);
    }

    @Override // defpackage.ux3
    public final void registerOnMeasurementEventListener(gy3 gy3Var) {
        Parcel parcelW = W();
        gw3.e(parcelW, gy3Var);
        Y(35, parcelW);
    }

    @Override // defpackage.ux3
    public final void setConditionalUserProperty(Bundle bundle, long j) {
        Parcel parcelW = W();
        gw3.d(parcelW, bundle);
        parcelW.writeLong(j);
        Y(8, parcelW);
    }

    @Override // defpackage.ux3
    public final void setCurrentScreen(ff1 ff1Var, String str, String str2, long j) {
        Parcel parcelW = W();
        gw3.e(parcelW, ff1Var);
        parcelW.writeString(str);
        parcelW.writeString(str2);
        parcelW.writeLong(j);
        Y(15, parcelW);
    }

    @Override // defpackage.ux3
    public final void setDataCollectionEnabled(boolean z) {
        Parcel parcelW = W();
        ClassLoader classLoader = gw3.a;
        parcelW.writeInt(z ? 1 : 0);
        Y(39, parcelW);
    }
}
