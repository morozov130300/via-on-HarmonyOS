package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import androidx.lifecycle.k;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import mark.via.common.widget.LinearLayoutPagerManager;
import mark.via.settings.search.SettingsSearchLocator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class nb extends pb {
    public lb0 o0;
    public r82 p0;
    public RecyclerView q0;
    public st1 r0;
    public db0 s0;
    public SeekBar t0;

    public static /* synthetic */ void Q2(nb nbVar, View view, int i, cb0 cb0Var) {
        if (cb0Var instanceof zv1) {
            nbVar.T2((zv1) cb0Var, i);
            return;
        }
        if (cb0Var instanceof t73) {
            nbVar.V2((t73) cb0Var, i);
        } else if (cb0Var instanceof cz2) {
            nbVar.U2((cz2) cb0Var, i);
        } else {
            nbVar.getClass();
        }
    }

    public abstract List R2();

    @Override // androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.q0.setItemAnimator(null);
        this.q0.setLayoutManager(new LinearLayoutPagerManager(F(), 0, 5, false));
        ce3.e(this.q0);
        this.r0 = new st1(R2());
        db0 db0Var = new db0();
        this.s0 = db0Var;
        db0Var.q(new gz1() { // from class: mb
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                nb.Q2(this.a, view2, i, (cb0) obj);
            }
        });
        this.r0.L(cb0.class, this.s0);
        this.q0.setAdapter(this.r0);
        SettingsSearchLocator.b(this, this.q0);
        this.q0.requestFocus();
    }

    public void T2(zv1 zv1Var, int i) {
        if (this.s0.t() == i) {
            this.t0.setVisibility(8);
            this.s0.x(this.r0, -1);
            return;
        }
        this.s0.x(this.r0, i);
        this.t0.setVisibility(0);
        this.t0.setOnSeekBarChangeListener(null);
        this.t0.setMax(zv1Var.h() - zv1Var.i());
        this.t0.setProgress(zv1Var.j() - zv1Var.i());
        this.t0.setOnSeekBarChangeListener(new a(zv1Var, i));
        this.t0.requestFocus();
    }

    public void U2(cz2 cz2Var, int i) {
        if (this.s0.t() >= 0) {
            this.t0.setVisibility(8);
            this.s0.x(this.r0, -1);
        }
        S2(cz2Var, i);
    }

    public void V2(t73 t73Var, int i) {
        if (this.s0.t() >= 0) {
            this.t0.setVisibility(8);
            this.s0.x(this.r0, -1);
        }
        t73Var.i(!t73Var.h());
        this.r0.m(i);
        S2(t73Var, i);
    }

    public void W2() {
        this.r0.M(R2());
        this.r0.l();
    }

    @Override // androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        this.o0 = (lb0) new k(x2()).a(lb0.class);
        this.p0 = sg1.j();
    }

    @Override // androidx.fragment.app.Fragment
    public View x1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = layoutInflater.getContext();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(80);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        int iF = sn3.f(context, 12.0f);
        SeekBar seekBar = new SeekBar(new ContextThemeWrapper(context, fc2.j));
        this.t0 = seekBar;
        seekBar.setId(ub2.a1);
        this.t0.setVisibility(8);
        ce3.h(this.t0);
        this.t0.setPadding(0, sn3.f(context, 9.0f), 0, iF);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        int iF2 = sn3.f(context, 24.0f);
        layoutParams.rightMargin = iF2;
        layoutParams.leftMargin = iF2;
        linearLayout.addView(this.t0, layoutParams);
        RecyclerView recyclerView = new RecyclerView(context);
        this.q0 = recyclerView;
        recyclerView.setId(ub2.X0);
        this.q0.setPadding(0, 0, 0, iF);
        linearLayout.addView(this.q0, -1, sn3.f(context, 96.0f));
        return linearLayout;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements SeekBar.OnSeekBarChangeListener {
        public final /* synthetic */ zv1 a;
        public final /* synthetic */ int b;

        public a(zv1 zv1Var, int i) {
            this.a = zv1Var;
            this.b = i;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            zv1 zv1Var = this.a;
            zv1Var.l(i + zv1Var.i());
            nb.this.r0.m(this.b);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            nb.this.S2(this.a, this.b);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }
    }

    public void S2(cb0 cb0Var, int i) {
    }
}
