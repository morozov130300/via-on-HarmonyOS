package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class cn3 {
    public final Map a = new LinkedHashMap();

    public final void a() {
        Iterator it = this.a.values().iterator();
        while (it.hasNext()) {
            ((wm3) it.next()).e();
        }
        this.a.clear();
    }

    public final wm3 b(String str) {
        str.getClass();
        return (wm3) this.a.get(str);
    }

    public final Set c() {
        return new HashSet(this.a.keySet());
    }

    public final void d(String str, wm3 wm3Var) {
        str.getClass();
        wm3Var.getClass();
        wm3 wm3Var2 = (wm3) this.a.put(str, wm3Var);
        if (wm3Var2 != null) {
            wm3Var2.h();
        }
    }
}
