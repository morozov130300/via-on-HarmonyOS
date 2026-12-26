package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class an3 implements ry0 {
    public final p92 a;

    public an3(p92 p92Var) {
        this.a = p92Var;
    }

    public static an3 a(p92 p92Var) {
        return new an3(p92Var);
    }

    public static zm3 c(Map map) {
        return new zm3(map);
    }

    @Override // defpackage.p92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public zm3 get() {
        return c((Map) this.a.get());
    }
}
