package defpackage;

import android.app.Activity;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class wy3 extends x04 {
    public final /* synthetic */ Activity o;
    public final /* synthetic */ String p;
    public final /* synthetic */ String q;
    public final /* synthetic */ z14 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wy3(z14 z14Var, Activity activity, String str, String str2) {
        super(z14Var, true);
        this.r = z14Var;
        this.o = activity;
        this.p = str;
        this.q = str2;
    }

    @Override // defpackage.x04
    public final void a() {
        ((ux3) c82.h(this.r.i)).setCurrentScreen(ew1.Z(this.o), this.p, this.q, this.c);
    }
}
