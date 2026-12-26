package defpackage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentManager;
import mark.via.download.a;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class wa3 extends lb {
    public static final int t0 = ub2.g1;
    public FrameLayout s0;

    @Override // defpackage.lb, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.s0.setClickable(true);
        this.s0.setFocusable(false);
        FragmentManager fragmentManagerU0 = u0();
        int i = t0;
        if (fragmentManagerU0.m0(i) == null) {
            u0().q().c(i, a.class, a.m4(false), null).i();
        }
    }

    @Override // defpackage.lb
    public CharSequence S2() {
        return U0(dc2.Z3);
    }

    @Override // defpackage.lb
    public View T2(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        xe xeVar = new xe(F());
        this.s0 = xeVar;
        xeVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.s0.setId(t0);
        return this.s0;
    }
}
