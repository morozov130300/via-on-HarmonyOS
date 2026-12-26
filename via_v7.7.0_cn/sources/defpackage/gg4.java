package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class gg4 extends gt3 {
    public final /* synthetic */ wh4 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gg4(dh4 dh4Var, String str, wh4 wh4Var) {
        super("getValue");
        this.m = wh4Var;
    }

    @Override // defpackage.gt3
    public final xt3 a(f54 f54Var, List list) {
        c74.h("getValue", 2, list);
        xt3 xt3VarB = f54Var.b((xt3) list.get(0));
        xt3 xt3VarB2 = f54Var.b((xt3) list.get(1));
        String strB = this.m.b(xt3VarB.f());
        return strB != null ? new eu3(strB) : xt3VarB2;
    }
}
