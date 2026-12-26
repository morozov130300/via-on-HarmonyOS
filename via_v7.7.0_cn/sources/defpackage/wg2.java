package defpackage;

import android.content.Context;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class wg2 {
    public static volatile wg2 b;
    public final vg2 a = new eg0();

    public static wg2 a() {
        if (b == null) {
            synchronized (wg2.class) {
                try {
                    if (b == null) {
                        b = new wg2();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public void b(boolean z) {
        StringBuilder sb = new StringBuilder("channel_");
        if (z) {
            sb.append("new_");
        }
        sb.append(gx.a());
        d(sb.toString());
    }

    public void c(String str, String str2, Throwable th) {
        if (str == null || str2 == null || th == null) {
            return;
        }
        this.a.b(str, str2, th);
    }

    public final void d(String str) {
        this.a.a(str, null);
    }

    public final void e(String str, Map map) {
        this.a.a(str, map);
    }

    public void f(int i) {
        HashMap map = new HashMap();
        map.put("id", String.valueOf(i));
        e("app_menu", map);
    }

    public void g(String str) {
        d("search_" + str);
    }

    public void h(Context context) {
        Iterator it = this.a.c().iterator();
        while (it.hasNext()) {
            if (((qg2) it.next()) instanceof r31) {
                return;
            }
        }
        r31 r31Var = new r31(context);
        r31Var.setEnabled(true);
        this.a.d(r31Var);
    }
}
