package defpackage;

import android.os.Bundle;
import android.os.IInterface;
import com.google.android.gms.internal.measurement.zzcl;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public interface ux3 extends IInterface {
    void beginAdUnitExposure(String str, long j);

    void clearConditionalUserProperty(String str, String str2, Bundle bundle);

    void clearMeasurementEnabled(long j);

    void endAdUnitExposure(String str, long j);

    void generateEventId(ay3 ay3Var);

    void getAppInstanceId(ay3 ay3Var);

    void getCachedAppInstanceId(ay3 ay3Var);

    void getConditionalUserProperties(String str, String str2, ay3 ay3Var);

    void getCurrentScreenClass(ay3 ay3Var);

    void getCurrentScreenName(ay3 ay3Var);

    void getGmpAppId(ay3 ay3Var);

    void getMaxUserProperties(String str, ay3 ay3Var);

    void getSessionId(ay3 ay3Var);

    void getTestFlag(ay3 ay3Var, int i);

    void getUserProperties(String str, String str2, boolean z, ay3 ay3Var);

    void initForTests(Map map);

    void initialize(ff1 ff1Var, zzcl zzclVar, long j);

    void isDataCollectionEnabled(ay3 ay3Var);

    void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j);

    void logEventAndBundle(String str, String str2, Bundle bundle, ay3 ay3Var, long j);

    void logHealthData(int i, String str, ff1 ff1Var, ff1 ff1Var2, ff1 ff1Var3);

    void onActivityCreated(ff1 ff1Var, Bundle bundle, long j);

    void onActivityDestroyed(ff1 ff1Var, long j);

    void onActivityPaused(ff1 ff1Var, long j);

    void onActivityResumed(ff1 ff1Var, long j);

    void onActivitySaveInstanceState(ff1 ff1Var, ay3 ay3Var, long j);

    void onActivityStarted(ff1 ff1Var, long j);

    void onActivityStopped(ff1 ff1Var, long j);

    void performAction(Bundle bundle, ay3 ay3Var, long j);

    void registerOnMeasurementEventListener(gy3 gy3Var);

    void resetAnalyticsData(long j);

    void setConditionalUserProperty(Bundle bundle, long j);

    void setConsent(Bundle bundle, long j);

    void setConsentThirdParty(Bundle bundle, long j);

    void setCurrentScreen(ff1 ff1Var, String str, String str2, long j);

    void setDataCollectionEnabled(boolean z);

    void setDefaultEventParameters(Bundle bundle);

    void setEventInterceptor(gy3 gy3Var);

    void setInstanceIdProvider(ky3 ky3Var);

    void setMeasurementEnabled(boolean z, long j);

    void setMinimumSessionDuration(long j);

    void setSessionTimeoutDuration(long j);

    void setUserId(String str, long j);

    void setUserProperty(String str, String str2, ff1 ff1Var, boolean z, long j);

    void unregisterOnMeasurementEventListener(gy3 gy3Var);
}
