package defpackage;

import android.content.Context;
import android.os.Bundle;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class r31 implements qg2 {
    public boolean a = false;
    public final FirebaseAnalytics b;

    public r31(Context context) {
        if (!d31.k(context).isEmpty()) {
            this.b = FirebaseAnalytics.getInstance(context);
            return;
        }
        d31.r(context, t31.a(context.getString(dc2.Y5)));
        this.b = FirebaseAnalytics.getInstance(context);
        he3.a("init firebase", new Object[0]);
    }

    @Override // defpackage.qg2
    public void a(String str, Map map) {
        Bundle bundle;
        if (this.a) {
            if (map == null || map.isEmpty()) {
                bundle = null;
            } else {
                bundle = new Bundle();
                for (Map.Entry entry : map.entrySet()) {
                    bundle.putString((String) entry.getKey(), (String) entry.getValue());
                }
            }
            this.b.a(str, bundle);
            he3.a("log event: %s", str);
        }
    }

    @Override // defpackage.qg2
    public void b(String str, String str2, Throwable th) {
        if (this.a) {
            he3.a("log crash: %s", str);
        }
    }

    @Override // defpackage.qg2
    public void setEnabled(boolean z) {
        this.a = z;
    }
}
