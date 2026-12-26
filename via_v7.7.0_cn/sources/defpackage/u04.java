package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class u04 extends x04 {
    public final /* synthetic */ Long o;
    public final /* synthetic */ String p;
    public final /* synthetic */ String q;
    public final /* synthetic */ Bundle r;
    public final /* synthetic */ boolean s;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ z14 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u04(z14 z14Var, Long l, String str, String str2, Bundle bundle, boolean z, boolean z2) {
        super(z14Var, true);
        this.u = z14Var;
        this.o = l;
        this.p = str;
        this.q = str2;
        this.r = bundle;
        this.s = z;
        this.t = z2;
    }

    @Override // defpackage.x04
    public final void a() {
        Long l = this.o;
        ((ux3) c82.h(this.u.i)).logEvent(this.p, this.q, this.r, this.s, this.t, l == null ? this.c : l.longValue());
    }
}
