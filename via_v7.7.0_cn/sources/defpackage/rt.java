package defpackage;

import mark.via.syncing.manager.SyncingManager;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class rt implements ry0 {
    public final p92 a;
    public final p92 b;
    public final p92 c;
    public final p92 d;
    public final p92 e;
    public final p92 f;
    public final p92 g;
    public final p92 h;
    public final p92 i;

    public rt(p92 p92Var, p92 p92Var2, p92 p92Var3, p92 p92Var4, p92 p92Var5, p92 p92Var6, p92 p92Var7, p92 p92Var8, p92 p92Var9) {
        this.a = p92Var;
        this.b = p92Var2;
        this.c = p92Var3;
        this.d = p92Var4;
        this.e = p92Var5;
        this.f = p92Var6;
        this.g = p92Var7;
        this.h = p92Var8;
        this.i = p92Var9;
    }

    public static rt a(p92 p92Var, p92 p92Var2, p92 p92Var3, p92 p92Var4, p92 p92Var5, p92 p92Var6, p92 p92Var7, p92 p92Var8, p92 p92Var9) {
        return new rt(p92Var, p92Var2, p92Var3, p92Var4, p92Var5, p92Var6, p92Var7, p92Var8, p92Var9);
    }

    public static qt c(vu vuVar, r82 r82Var, lk lkVar, o03 o03Var, ae aeVar, SyncingManager syncingManager, cj cjVar, us2 us2Var, ca3 ca3Var) {
        return new qt(vuVar, r82Var, lkVar, o03Var, aeVar, syncingManager, cjVar, us2Var, ca3Var);
    }

    @Override // defpackage.p92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public qt get() {
        return c((vu) this.a.get(), (r82) this.b.get(), (lk) this.c.get(), (o03) this.d.get(), (ae) this.e.get(), (SyncingManager) this.f.get(), (cj) this.g.get(), (us2) this.h.get(), (ca3) this.i.get());
    }
}
