package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class jm4 extends gt3 {
    public final kl4 m;

    public jm4(kl4 kl4Var) {
        super("internal.logger");
        this.m = kl4Var;
        this.e.put("log", new gm4(this, false, true));
        this.e.put("silent", new aj4(this, "silent"));
        ((gt3) this.e.get("silent")).p("log", new gm4(this, true, true));
        this.e.put("unmonitored", new fk4(this, "unmonitored"));
        ((gt3) this.e.get("unmonitored")).p("log", new gm4(this, false, false));
    }

    @Override // defpackage.gt3
    public final xt3 a(f54 f54Var, List list) {
        return xt3.d;
    }
}
