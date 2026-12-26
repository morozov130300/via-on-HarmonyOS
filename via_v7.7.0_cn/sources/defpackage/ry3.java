package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ry3 extends x04 {
    public final /* synthetic */ String o;
    public final /* synthetic */ String p;
    public final /* synthetic */ Bundle q;
    public final /* synthetic */ z14 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ry3(z14 z14Var, String str, String str2, Bundle bundle) {
        super(z14Var, true);
        this.r = z14Var;
        this.o = str;
        this.p = str2;
        this.q = bundle;
    }

    @Override // defpackage.x04
    public final void a() {
        ((ux3) c82.h(this.r.i)).clearConditionalUserProperty(this.o, this.p, this.q);
    }
}
