package defpackage;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class v implements ry0 {
    public final Map a;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static abstract class a {
        public final LinkedHashMap a;

        public a(int i) {
            this.a = pb0.b(i);
        }

        public a a(Object obj, p92 p92Var) {
            this.a.put(e82.b(obj, "key"), e82.b(p92Var, "provider"));
            return this;
        }
    }

    public v(Map map) {
        this.a = Collections.unmodifiableMap(map);
    }

    public final Map a() {
        return this.a;
    }
}
