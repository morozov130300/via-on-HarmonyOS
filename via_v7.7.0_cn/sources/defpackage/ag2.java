package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ag2 extends zy2 {
    public boolean r0 = false;
    public View s0;
    public RecyclerView t0;

    @Override // defpackage.zy2
    public void Q2() {
        this.t0.setClipToPadding(false);
        LinearLayout linearLayout = this.o0;
        t93.f(linearLayout, (View) sn3.i(linearLayout, pe3.class), this.t0);
    }

    @Override // defpackage.zy2
    public View V2(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        xy0 xy0Var = new xy0(F());
        this.t0 = xy0Var;
        ce3.e(xy0Var);
        ce3.i(this.t0);
        FrameLayout frameLayout = new FrameLayout(F());
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(this.t0, -1, -1);
        return frameLayout;
    }

    public View Y2() {
        return ce3.b(F());
    }

    public final View Z2() {
        if (this.s0 == null) {
            this.s0 = Y2();
            ((ViewGroup) this.t0.getParent()).addView(this.s0);
        }
        return this.s0;
    }

    public void a3(boolean z) {
        if (z == this.r0) {
            return;
        }
        if (z) {
            Z2().setVisibility(0);
            this.t0.setVisibility(8);
        } else {
            View view = this.s0;
            if (view != null) {
                view.setVisibility(8);
            }
            this.t0.setVisibility(0);
        }
        this.r0 = z;
        b3(z);
    }

    public void b3(boolean z) {
    }
}
