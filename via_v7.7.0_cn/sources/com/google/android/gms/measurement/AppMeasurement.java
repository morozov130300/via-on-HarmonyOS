package com.google.android.gms.measurement;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzcl;
import com.google.firebase.analytics.FirebaseAnalytics;
import defpackage.c82;
import defpackage.ea4;
import defpackage.lz3;
import defpackage.p54;
import defpackage.qu3;
import defpackage.sr3;
import defpackage.y64;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class AppMeasurement {
    public static volatile AppMeasurement b;
    public final lz3 a;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class ConditionalUserProperty {
        public boolean mActive;
        public String mAppId;
        public long mCreationTimestamp;
        public String mExpiredEventName;
        public Bundle mExpiredEventParams;
        public String mName;
        public String mOrigin;
        public long mTimeToLive;
        public String mTimedOutEventName;
        public Bundle mTimedOutEventParams;
        public String mTriggerEventName;
        public long mTriggerTimeout;
        public String mTriggeredEventName;
        public Bundle mTriggeredEventParams;
        public long mTriggeredTimestamp;
        public Object mValue;

        public ConditionalUserProperty(Bundle bundle) {
            c82.h(bundle);
            this.mAppId = (String) y64.a(bundle, "app_id", String.class, null);
            this.mOrigin = (String) y64.a(bundle, "origin", String.class, null);
            this.mName = (String) y64.a(bundle, "name", String.class, null);
            this.mValue = y64.a(bundle, "value", Object.class, null);
            this.mTriggerEventName = (String) y64.a(bundle, "trigger_event_name", String.class, null);
            this.mTriggerTimeout = ((Long) y64.a(bundle, "trigger_timeout", Long.class, 0L)).longValue();
            this.mTimedOutEventName = (String) y64.a(bundle, "timed_out_event_name", String.class, null);
            this.mTimedOutEventParams = (Bundle) y64.a(bundle, "timed_out_event_params", Bundle.class, null);
            this.mTriggeredEventName = (String) y64.a(bundle, "triggered_event_name", String.class, null);
            this.mTriggeredEventParams = (Bundle) y64.a(bundle, "triggered_event_params", Bundle.class, null);
            this.mTimeToLive = ((Long) y64.a(bundle, "time_to_live", Long.class, 0L)).longValue();
            this.mExpiredEventName = (String) y64.a(bundle, "expired_event_name", String.class, null);
            this.mExpiredEventParams = (Bundle) y64.a(bundle, "expired_event_params", Bundle.class, null);
            this.mActive = ((Boolean) y64.a(bundle, "active", Boolean.class, Boolean.FALSE)).booleanValue();
            this.mCreationTimestamp = ((Long) y64.a(bundle, "creation_timestamp", Long.class, 0L)).longValue();
            this.mTriggeredTimestamp = ((Long) y64.a(bundle, "triggered_timestamp", Long.class, 0L)).longValue();
        }
    }

    public AppMeasurement(p54 p54Var) {
        this.a = new sr3(p54Var);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Deprecated
    public static AppMeasurement getInstance(Context context) {
        if (b == null) {
            synchronized (AppMeasurement.class) {
                if (b == null) {
                    ea4 ea4Var = (ea4) FirebaseAnalytics.class.getDeclaredMethod("getScionFrontendApiImplementation", Context.class, Bundle.class).invoke(null, context, null);
                    if (ea4Var != null) {
                        b = new AppMeasurement(ea4Var);
                    } else {
                        b = new AppMeasurement(p54.H(context, new zzcl(0L, 0L, true, null, null, null, null, null), null));
                    }
                }
            }
        }
        return b;
    }

    public void beginAdUnitExposure(String str) {
        this.a.o(str);
    }

    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        this.a.p(str, str2, bundle);
    }

    public void endAdUnitExposure(String str) {
        this.a.q(str);
    }

    public long generateEventId() {
        return this.a.a();
    }

    public String getAppInstanceId() {
        return this.a.e();
    }

    public List<ConditionalUserProperty> getConditionalUserProperties(String str, String str2) {
        List listK = this.a.k(str, str2);
        ArrayList arrayList = new ArrayList(listK == null ? 0 : listK.size());
        Iterator it = listK.iterator();
        while (it.hasNext()) {
            arrayList.add(new ConditionalUserProperty((Bundle) it.next()));
        }
        return arrayList;
    }

    public String getCurrentScreenClass() {
        return this.a.f();
    }

    public String getCurrentScreenName() {
        return this.a.i();
    }

    public String getGmpAppId() {
        return this.a.j();
    }

    public int getMaxUserProperties(String str) {
        return this.a.b(str);
    }

    public Map<String, Object> getUserProperties(String str, String str2, boolean z) {
        return this.a.l(str, str2, z);
    }

    public void logEventInternal(String str, String str2, Bundle bundle) {
        this.a.n(str, str2, bundle);
    }

    public void setConditionalUserProperty(ConditionalUserProperty conditionalUserProperty) {
        c82.h(conditionalUserProperty);
        lz3 lz3Var = this.a;
        Bundle bundle = new Bundle();
        String str = conditionalUserProperty.mAppId;
        if (str != null) {
            bundle.putString("app_id", str);
        }
        String str2 = conditionalUserProperty.mOrigin;
        if (str2 != null) {
            bundle.putString("origin", str2);
        }
        String str3 = conditionalUserProperty.mName;
        if (str3 != null) {
            bundle.putString("name", str3);
        }
        Object obj = conditionalUserProperty.mValue;
        if (obj != null) {
            y64.b(bundle, obj);
        }
        String str4 = conditionalUserProperty.mTriggerEventName;
        if (str4 != null) {
            bundle.putString("trigger_event_name", str4);
        }
        bundle.putLong("trigger_timeout", conditionalUserProperty.mTriggerTimeout);
        String str5 = conditionalUserProperty.mTimedOutEventName;
        if (str5 != null) {
            bundle.putString("timed_out_event_name", str5);
        }
        Bundle bundle2 = conditionalUserProperty.mTimedOutEventParams;
        if (bundle2 != null) {
            bundle.putBundle("timed_out_event_params", bundle2);
        }
        String str6 = conditionalUserProperty.mTriggeredEventName;
        if (str6 != null) {
            bundle.putString("triggered_event_name", str6);
        }
        Bundle bundle3 = conditionalUserProperty.mTriggeredEventParams;
        if (bundle3 != null) {
            bundle.putBundle("triggered_event_params", bundle3);
        }
        bundle.putLong("time_to_live", conditionalUserProperty.mTimeToLive);
        String str7 = conditionalUserProperty.mExpiredEventName;
        if (str7 != null) {
            bundle.putString("expired_event_name", str7);
        }
        Bundle bundle4 = conditionalUserProperty.mExpiredEventParams;
        if (bundle4 != null) {
            bundle.putBundle("expired_event_params", bundle4);
        }
        bundle.putLong("creation_timestamp", conditionalUserProperty.mCreationTimestamp);
        bundle.putBoolean("active", conditionalUserProperty.mActive);
        bundle.putLong("triggered_timestamp", conditionalUserProperty.mTriggeredTimestamp);
        lz3Var.m(bundle);
    }

    public AppMeasurement(ea4 ea4Var) {
        this.a = new qu3(ea4Var);
    }
}
