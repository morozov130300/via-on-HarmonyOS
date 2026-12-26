package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class yq1 implements xq1 {
    public final Map a;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class a implements xq1.a {
        public final Map a = new HashMap(3);

        @Override // xq1.a
        public xq1.a a(Class cls, z33 z33Var) {
            Map map = this.a;
            if (z33Var == null) {
                map.remove(cls);
                return this;
            }
            map.put(cls, z33Var);
            return this;
        }

        @Override // xq1.a
        public xq1 build() {
            return new yq1(Collections.unmodifiableMap(this.a));
        }
    }

    public yq1(Map map) {
        this.a = map;
    }

    @Override // defpackage.xq1
    public z33 a(Class cls) {
        return (z33) this.a.get(cls);
    }
}
