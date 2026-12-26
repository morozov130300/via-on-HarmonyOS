package com.google.firebase.crashlytics.internal.settings;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.common.DeliveryMechanism;
import defpackage.ax2;
import defpackage.dc3;
import defpackage.e11;
import defpackage.fx2;
import defpackage.if1;
import defpackage.j73;
import defpackage.kw2;
import defpackage.np1;
import defpackage.pe1;
import defpackage.pg0;
import defpackage.qg0;
import defpackage.s90;
import defpackage.v93;
import defpackage.xb0;
import defpackage.xb3;
import defpackage.xw2;
import defpackage.yb3;
import defpackage.zv;
import defpackage.zw2;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class a implements zw2 {
    public final Context a;
    public final ax2 b;
    public final xw2 c;
    public final s90 d;
    public final zv e;
    public final fx2 f;
    public final xb0 g;
    public final AtomicReference h;
    public final AtomicReference i;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.settings.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class C0024a implements j73 {
        public C0024a() {
        }

        @Override // defpackage.j73
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public xb3 a(Void r5) throws Throwable {
            JSONObject jSONObjectA = a.this.f.a(a.this.b, true);
            if (jSONObjectA != null) {
                kw2 kw2VarB = a.this.c.b(jSONObjectA);
                a.this.e.c(kw2VarB.c, jSONObjectA);
                a.this.q(jSONObjectA, "Loaded settings: ");
                a aVar = a.this;
                aVar.r(aVar.b.f);
                a.this.h.set(kw2VarB);
                ((yb3) a.this.i.get()).e(kw2VarB);
            }
            return dc3.e(null);
        }
    }

    public a(Context context, ax2 ax2Var, s90 s90Var, xw2 xw2Var, zv zvVar, fx2 fx2Var, xb0 xb0Var) {
        AtomicReference atomicReference = new AtomicReference();
        this.h = atomicReference;
        this.i = new AtomicReference(new yb3());
        this.a = context;
        this.b = ax2Var;
        this.d = s90Var;
        this.c = xw2Var;
        this.e = zvVar;
        this.f = fx2Var;
        this.g = xb0Var;
        atomicReference.set(pg0.b(s90Var));
    }

    public static a l(Context context, String str, if1 if1Var, pe1 pe1Var, String str2, String str3, e11 e11Var, xb0 xb0Var) {
        String strG = if1Var.g();
        v93 v93Var = new v93();
        return new a(context, new ax2(str, if1Var.h(), if1Var.i(), if1Var.j(), if1Var, CommonUtils.h(CommonUtils.o(context), str, str3, str2), str3, str2, DeliveryMechanism.determineFrom(strG).getId()), v93Var, new xw2(v93Var), new zv(e11Var), new qg0(String.format(Locale.US, "https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/%s/settings", str), pe1Var), xb0Var);
    }

    @Override // defpackage.zw2
    public xb3 a() {
        return ((yb3) this.i.get()).a();
    }

    @Override // defpackage.zw2
    public kw2 b() {
        return (kw2) this.h.get();
    }

    public boolean k() {
        return !n().equals(this.b.f);
    }

    public final kw2 m(SettingsCacheBehavior settingsCacheBehavior) throws Throwable {
        kw2 kw2Var = null;
        try {
            if (!SettingsCacheBehavior.SKIP_CACHE_LOOKUP.equals(settingsCacheBehavior)) {
                JSONObject jSONObjectB = this.e.b();
                if (jSONObjectB != null) {
                    kw2 kw2VarB = this.c.b(jSONObjectB);
                    if (kw2VarB == null) {
                        np1.f().e("Failed to parse cached settings data.", null);
                        return null;
                    }
                    q(jSONObjectB, "Loaded cached settings: ");
                    long jA = this.d.a();
                    if (!SettingsCacheBehavior.IGNORE_CACHE_EXPIRATION.equals(settingsCacheBehavior) && kw2VarB.a(jA)) {
                        np1.f().i("Cached settings have expired.");
                        return null;
                    }
                    try {
                        np1.f().i("Returning cached settings.");
                        return kw2VarB;
                    } catch (Exception e) {
                        e = e;
                        kw2Var = kw2VarB;
                        np1.f().e("Failed to get cached settings", e);
                        return kw2Var;
                    }
                }
                np1.f().b("No cached settings data found.");
            }
            return null;
        } catch (Exception e2) {
            e = e2;
        }
    }

    public final String n() {
        return CommonUtils.s(this.a).getString("existing_instance_identifier", "");
    }

    public xb3 o(SettingsCacheBehavior settingsCacheBehavior, Executor executor) throws Throwable {
        kw2 kw2VarM;
        if (!k() && (kw2VarM = m(settingsCacheBehavior)) != null) {
            this.h.set(kw2VarM);
            ((yb3) this.i.get()).e(kw2VarM);
            return dc3.e(null);
        }
        kw2 kw2VarM2 = m(SettingsCacheBehavior.IGNORE_CACHE_EXPIRATION);
        if (kw2VarM2 != null) {
            this.h.set(kw2VarM2);
            ((yb3) this.i.get()).e(kw2VarM2);
        }
        return this.g.h(executor).m(executor, new C0024a());
    }

    public xb3 p(Executor executor) {
        return o(SettingsCacheBehavior.USE_CACHE, executor);
    }

    public final void q(JSONObject jSONObject, String str) {
        np1.f().b(str + jSONObject.toString());
    }

    public final boolean r(String str) {
        SharedPreferences.Editor editorEdit = CommonUtils.s(this.a).edit();
        editorEdit.putString("existing_instance_identifier", str);
        editorEdit.apply();
        return true;
    }
}
