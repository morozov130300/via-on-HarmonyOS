package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class py3 extends x04 {
    public final /* synthetic */ Bundle o;
    public final /* synthetic */ z14 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public py3(z14 z14Var, Bundle bundle) {
        super(z14Var, true);
        this.p = z14Var;
        this.o = bundle;
    }

    @Override // defpackage.x04
    public final void a() {
        ((ux3) c82.h(this.p.i)).setConditionalUserProperty(this.o, this.c);
    }
}
