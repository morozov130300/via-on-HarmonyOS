package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class kq1 extends v {
    public static b b(int i) {
        return new b(i);
    }

    @Override // defpackage.p92
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Map get() {
        return a();
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b extends v.a {
        public kq1 b() {
            return new kq1(this.a);
        }

        public b c(Object obj, p92 p92Var) {
            super.a(obj, p92Var);
            return this;
        }

        public b(int i) {
            super(i);
        }
    }

    public kq1(Map map) {
        super(map);
    }
}
