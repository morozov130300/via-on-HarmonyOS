package defpackage;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class q31 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b {
        public String a;
        public String b;
        public String c;
        public String d;
        public String e;
        public String f;
        public String g;

        public q31 a() {
            return new q31(this.b, this.a, this.c, this.d, this.e, this.f, this.g);
        }

        public b b(String str) {
            this.a = c82.e(str, "ApiKey must be set.");
            return this;
        }

        public b c(String str) {
            this.b = c82.e(str, "ApplicationId must be set.");
            return this;
        }

        public b d(String str) {
            this.e = str;
            return this;
        }

        public b e(String str) {
            this.g = str;
            return this;
        }

        public b f(String str) {
            this.f = str;
            return this;
        }
    }

    public q31(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        c82.l(!h53.a(str), "ApplicationId must be set.");
        this.b = str;
        this.a = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
    }

    public static q31 a(Context context) {
        e53 e53Var = new e53(context);
        String strA = e53Var.a("google_app_id");
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return new q31(strA, e53Var.a("google_api_key"), e53Var.a("firebase_database_url"), e53Var.a("ga_trackingId"), e53Var.a("gcm_defaultSenderId"), e53Var.a("google_storage_bucket"), e53Var.a("project_id"));
    }

    public String b() {
        return this.a;
    }

    public String c() {
        return this.b;
    }

    public String d() {
        return this.e;
    }

    public String e() {
        return this.g;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof q31)) {
            return false;
        }
        q31 q31Var = (q31) obj;
        return fw1.a(this.b, q31Var.b) && fw1.a(this.a, q31Var.a) && fw1.a(this.c, q31Var.c) && fw1.a(this.d, q31Var.d) && fw1.a(this.e, q31Var.e) && fw1.a(this.f, q31Var.f) && fw1.a(this.g, q31Var.g);
    }

    public int hashCode() {
        return fw1.b(this.b, this.a, this.c, this.d, this.e, this.f, this.g);
    }

    public String toString() {
        return fw1.c(this).a("applicationId", this.b).a("apiKey", this.a).a("databaseUrl", this.c).a("gcmSenderId", this.e).a("storageBucket", this.f).a("projectId", this.g).toString();
    }
}
