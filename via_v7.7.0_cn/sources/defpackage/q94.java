package defpackage;

import android.content.Context;
import android.os.StrictMode;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class q94 implements a84 {
    public static final Map a = new w6();

    public static q94 b(Context context, String str, Runnable runnable) {
        if (j74.b()) {
            throw null;
        }
        synchronized (q94.class) {
            su1.a(a.get(null));
            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
            try {
                throw null;
            } catch (Throwable th) {
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                throw th;
            }
        }
    }

    public static synchronized void c() {
        Map map = a;
        Iterator it = map.values().iterator();
        if (it.hasNext()) {
            su1.a(it.next());
            throw null;
        }
        map.clear();
    }
}
