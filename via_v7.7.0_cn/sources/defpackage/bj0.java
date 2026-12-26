package defpackage;

import android.content.Context;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class bj0 {
    public final Context a;
    public b b = null;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b {
        public final String a;
        public final String b;

        public b() {
            int iR = CommonUtils.r(bj0.this.a, "com.google.firebase.crashlytics.unity_version", "string");
            if (iR != 0) {
                this.a = "Unity";
                String string = bj0.this.a.getResources().getString(iR);
                this.b = string;
                np1.f().i("Unity Editor version is: " + string);
                return;
            }
            if (!bj0.this.c("flutter_assets/NOTICES.Z")) {
                this.a = null;
                this.b = null;
            } else {
                this.a = "Flutter";
                this.b = null;
                np1.f().i("Development platform is: Flutter");
            }
        }
    }

    public bj0(Context context) {
        this.a = context;
    }

    public final boolean c(String str) {
        if (this.a.getAssets() == null) {
            return false;
        }
        try {
            InputStream inputStreamOpen = this.a.getAssets().open(str);
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
            }
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    public String d() {
        return f().a;
    }

    public String e() {
        return f().b;
    }

    public final b f() {
        b bVar = this.b;
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b();
        this.b = bVar2;
        return bVar2;
    }
}
