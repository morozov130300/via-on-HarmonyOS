package defpackage;

import android.os.Bundle;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class e80 implements k3.b {
    public r3 a;
    public r3 b;

    public static void b(r3 r3Var, String str, Bundle bundle) {
        if (r3Var == null) {
            return;
        }
        r3Var.onEvent(str, bundle);
    }

    @Override // k3.b
    public void a(int i, Bundle bundle) {
        String string;
        np1.f().i(String.format(Locale.US, "Analytics listener received message. ID: %d, Extras: %s", Integer.valueOf(i), bundle));
        if (bundle == null || (string = bundle.getString("name")) == null) {
            return;
        }
        Bundle bundle2 = bundle.getBundle("params");
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        c(string, bundle2);
    }

    public final void c(String str, Bundle bundle) {
        b("clx".equals(bundle.getString("_o")) ? this.a : this.b, str, bundle);
    }

    public void d(r3 r3Var) {
        this.b = r3Var;
    }

    public void e(r3 r3Var) {
        this.a = r3Var;
    }
}
