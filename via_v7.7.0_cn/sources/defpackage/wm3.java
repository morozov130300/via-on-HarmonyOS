package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class wm3 {
    public final Map a = new HashMap();
    public final Set b = new LinkedHashSet();
    public volatile boolean c = false;

    public static void f(Object obj) {
        if (obj instanceof Closeable) {
            try {
                ((Closeable) obj).close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public final void e() {
        this.c = true;
        Map map = this.a;
        if (map != null) {
            synchronized (map) {
                try {
                    Iterator it = this.a.values().iterator();
                    while (it.hasNext()) {
                        f(it.next());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        Set set = this.b;
        if (set != null) {
            synchronized (set) {
                try {
                    Iterator it2 = this.b.iterator();
                    while (it2.hasNext()) {
                        f((Closeable) it2.next());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        h();
    }

    public Object g(String str) {
        Object obj;
        Map map = this.a;
        if (map == null) {
            return null;
        }
        synchronized (map) {
            obj = this.a.get(str);
        }
        return obj;
    }

    public Object i(String str, Object obj) {
        Object obj2;
        synchronized (this.a) {
            try {
                obj2 = this.a.get(str);
                if (obj2 == null) {
                    this.a.put(str, obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (obj2 != null) {
            obj = obj2;
        }
        if (this.c) {
            f(obj);
        }
        return obj;
    }

    public void h() {
    }
}
