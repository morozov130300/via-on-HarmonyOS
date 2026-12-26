package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ba4 implements Application.ActivityLifecycleCallbacks {
    public final /* synthetic */ da4 c;

    public ba4(da4 da4Var) {
        this.c = da4Var;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00c3  */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        p54 p54Var;
        Uri uri;
        try {
            try {
                this.c.a.d().v().a("onActivityCreated");
                Intent intent = activity.getIntent();
                if (intent == null) {
                    p54Var = this.c.a;
                } else {
                    fj4.b();
                    Uri data = null;
                    if (this.c.a.z().B(null, a24.H0)) {
                        Uri data2 = intent.getData();
                        if (data2 == null || !data2.isHierarchical()) {
                            Bundle extras = intent.getExtras();
                            if (extras != null) {
                                String string = extras.getString("com.android.vending.referral_url");
                                if (!TextUtils.isEmpty(string)) {
                                    data = Uri.parse(string);
                                }
                            }
                        } else {
                            uri = data2;
                        }
                        if (uri == null && uri.isHierarchical()) {
                            this.c.a.N();
                            String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
                            this.c.a.f().z(new aa4(this, bundle == null, uri, ("android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra) || "https://www.google.com".equals(stringExtra) || "android-app://com.google.appcrawler".equals(stringExtra)) ? "gs" : "auto", uri.getQueryParameter("referrer")));
                            p54Var = this.c.a;
                        } else {
                            p54Var = this.c.a;
                        }
                    } else {
                        data = intent.getData();
                    }
                    uri = data;
                    if (uri == null) {
                        p54Var = this.c.a;
                    } else {
                        p54Var = this.c.a;
                    }
                }
            } catch (RuntimeException e) {
                this.c.a.d().r().b("Throwable caught in onActivityCreated", e);
                p54Var = this.c.a;
            }
            cb4 cb4VarK = p54Var.K();
        } finally {
            this.c.a.K().y(activity, bundle);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        this.c.a.K().z(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        this.c.a.K().A(activity);
        zd4 zd4VarM = this.c.a.M();
        zd4VarM.a.f().z(new nd4(zd4VarM, zd4VarM.a.a().b()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        zd4 zd4VarM = this.c.a.M();
        zd4VarM.a.f().z(new ld4(zd4VarM, zd4VarM.a.a().b()));
        this.c.a.K().B(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        this.c.a.K().C(activity, bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
