package com.google.firebase.analytics;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.google.firebase.installations.a;
import defpackage.c82;
import defpackage.dc3;
import defpackage.ea4;
import defpackage.oz3;
import defpackage.z14;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class FirebaseAnalytics {
    public static volatile FirebaseAnalytics b;
    public final z14 a;

    public FirebaseAnalytics(z14 z14Var) {
        c82.h(z14Var);
        this.a = z14Var;
    }

    public static FirebaseAnalytics getInstance(Context context) {
        if (b == null) {
            synchronized (FirebaseAnalytics.class) {
                try {
                    if (b == null) {
                        b = new FirebaseAnalytics(z14.q(context, null, null, null, null));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public static ea4 getScionFrontendApiImplementation(Context context, Bundle bundle) {
        z14 z14VarQ = z14.q(context, null, null, null, bundle);
        if (z14VarQ == null) {
            return null;
        }
        return new oz3(z14VarQ);
    }

    public void a(String str, Bundle bundle) {
        this.a.E(str, bundle);
    }

    public String getFirebaseInstanceId() {
        try {
            return (String) dc3.b(a.m().getId(), 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            throw new IllegalStateException(e);
        } catch (ExecutionException e2) {
            throw new IllegalStateException(e2.getCause());
        } catch (TimeoutException unused) {
            throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        }
    }

    @Deprecated
    public void setCurrentScreen(Activity activity, String str, String str2) {
        this.a.d(activity, str, str2);
    }
}
