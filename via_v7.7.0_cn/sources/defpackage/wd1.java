package defpackage;

import android.os.Bundle;
import android.webkit.HttpAuthHandler;
import androidx.fragment.app.Fragment;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class wd1 extends g5 {
    public final Fragment a;
    public final a b;
    public final Map c = new HashMap();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {
        void a(String str, String str2, String str3);
    }

    public wd1(Fragment fragment, a aVar) {
        this.a = fragment;
        this.b = aVar;
    }

    public static /* synthetic */ void J(wd1 wd1Var, HttpAuthHandler httpAuthHandler, String str, String str2, String str3, Bundle bundle) {
        wd1Var.getClass();
        String string = bundle.getString("username");
        String string2 = bundle.getString("password");
        if (f53.f(string) || f53.f(string2)) {
            httpAuthHandler.cancel();
        } else {
            httpAuthHandler.proceed(string, string2);
            if (!f53.f(str)) {
                wd1Var.c.put(str, p90.a(string, string2));
            }
            wd1Var.b.a(str2, string, string2);
        }
        wd1Var.a.I0().x("url");
    }

    public String K(String str) {
        return (String) this.c.get(str);
    }

    @Override // defpackage.g5
    public boolean u(f5 f5Var, final HttpAuthHandler httpAuthHandler, final String str, String str2) {
        if (!f5Var.isShown()) {
            httpAuthHandler.cancel();
            return true;
        }
        final String str3 = "https://" + str;
        this.a.I0().z1("url", this.a, new v51() { // from class: vd1
            @Override // defpackage.v51
            public final void a(String str4, Bundle bundle) {
                wd1.J(this.a, httpAuthHandler, str, str3, str4, bundle);
            }
        });
        ce1.t3(str3).f3(this.a.I0(), null);
        return true;
    }
}
