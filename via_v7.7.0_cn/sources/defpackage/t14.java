package defpackage;

import android.app.Activity;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class t14 extends x04 {
    public final /* synthetic */ Activity o;
    public final /* synthetic */ dx3 p;
    public final /* synthetic */ x14 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t14(x14 x14Var, Activity activity, dx3 dx3Var) {
        super(x14Var.c, true);
        this.q = x14Var;
        this.o = activity;
        this.p = dx3Var;
    }

    @Override // defpackage.x04
    public final void a() {
        ((ux3) c82.h(this.q.c.i)).onActivitySaveInstanceState(ew1.Z(this.o), this.p, this.e);
    }
}
