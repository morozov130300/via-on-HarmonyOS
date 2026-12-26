package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class xv {
    public static xv b;
    public final Map a = new HashMap();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class b {
        public String a;
        public final Bundle b;

        public b() {
            this.b = new Bundle();
        }

        public void a() {
            if (this.b.isEmpty()) {
                xv.d().b(this.a);
            } else {
                xv.d().e(this.a, this.b);
            }
        }

        public b b(String str, int i) {
            this.b.putInt(str, i);
            return this;
        }

        public b c(String str, long j) {
            this.b.putLong(str, j);
            return this;
        }

        public b d(String str, String str2) {
            this.b.putString(str, str2);
            return this;
        }

        public b e(String str) {
            this.a = str;
            return this;
        }

        public b f(int i) {
            c("expired_time", (SystemClock.elapsedRealtime() / 1000) + ((long) i));
            return this;
        }
    }

    public static b a() {
        return new b();
    }

    public static xv d() {
        xv xvVar = b;
        if (xvVar != null) {
            return xvVar;
        }
        xv xvVar2 = new xv();
        b = xvVar2;
        return xvVar2;
    }

    public void b(String str) {
        this.a.remove(str);
    }

    public Bundle c(String str) {
        Bundle bundle = (Bundle) this.a.get(str);
        if (bundle == null) {
            return null;
        }
        boolean z = bundle.getBoolean("throwaway", false);
        if (bundle.containsKey("expired_time") && bundle.getLong("expired_time") < SystemClock.elapsedRealtime() / 1000) {
            b(str);
            return null;
        }
        if (z) {
            b(str);
        }
        return bundle;
    }

    public void e(String str, Bundle bundle) {
        this.a.put(str, bundle);
    }
}
