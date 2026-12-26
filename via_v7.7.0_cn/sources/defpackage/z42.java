package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class z42 extends b13 {
    public Drawable n;

    public z42() {
        super(false);
    }

    @Override // defpackage.b13
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public void x(wf1 wf1Var, t22 t22Var) {
        Context context = wf1Var.getContext();
        wf1Var.setText(t22Var.h());
        if (this.n == null) {
            this.n = e00.f(i33.b(context, mb2.s2), e00.a(context, fb2.j));
        }
        cz0.e(wf1Var, t22Var.c(), this.n);
    }

    @Override // defpackage.b13
    public int z(Context context) {
        return context.getResources().getDimensionPixelSize(kb2.f);
    }
}
