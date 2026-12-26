package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.k;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;
import java.util.List;
import mark.via.common.widget.SizedLinearLayoutManager;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class so2 extends pb {
    public bp2 o0;
    public RecyclerView p0;
    public ImageView q0;
    public TextView r0;
    public TextView s0;
    public st1 t0;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends fz2 {
        public a() {
        }

        @Override // defpackage.fz2
        public View v(ViewGroup viewGroup) {
            Context context = viewGroup.getContext();
            v73 v73Var = new v73(context);
            v73Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            int iF = sn3.f(context, 16.0f);
            v73Var.setPadding(iF, iF, iF, iF);
            TextView textView = (TextView) v73Var.findViewById(v73.c);
            textView.setTextSize(0, xd3.w(context));
            ce3.q(textView);
            v73Var.findViewById(v73.e).setVisibility(8);
            CheckBox checkBox = (CheckBox) v73Var.findViewById(v73.m);
            checkBox.setClickable(true);
            checkBox.setFocusable(true);
            sn3.g(checkBox, sn3.f(context, 24.0f));
            return v73Var;
        }

        @Override // defpackage.fz2
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public void s(mz2 mz2Var, final tq2 tq2Var, int i) {
            v73 v73Var = (v73) mz2Var.a;
            mz2Var.Y(v73.c, tq2Var.g());
            CheckBox checkBox = (CheckBox) v73Var.findViewById(v73.m);
            checkBox.setOnCheckedChangeListener(null);
            checkBox.setChecked(tq2Var.j());
            checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: ro2
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    so2.this.o0.B(tq2Var, z);
                }
            });
        }
    }

    public static /* synthetic */ void Q2(so2 so2Var, View view, int i, tq2 tq2Var) {
        so2Var.o0.y(tq2Var);
        so2Var.o0.z(1);
    }

    public static /* synthetic */ void T2(so2 so2Var, List list) {
        so2Var.t0.M(list);
        so2Var.t0.l();
        so2Var.s0.setVisibility(list.isEmpty() ? 0 : 8);
        so2Var.p0.setVisibility(list.isEmpty() ? 8 : 0);
    }

    @Override // defpackage.pb, androidx.fragment.app.Fragment
    public void O1() {
        super.O1();
        View viewX0 = X0();
        if (viewX0 != null) {
            viewX0.requestLayout();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.t0 = new st1(Collections.EMPTY_LIST);
        a aVar = new a();
        aVar.q(new gz1() { // from class: no2
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                so2.Q2(this.a, view2, i, (tq2) obj);
            }
        });
        this.t0.L(tq2.class, aVar);
        this.p0.setAdapter(this.t0);
        this.q0.setOnClickListener(new View.OnClickListener() { // from class: oo2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.o0.x(new jc3(0, null));
            }
        });
        String strG = sj3.a.g(this.o0.v());
        this.r0.setText(strG.isEmpty() ? U0(dc2.Tc) : V0(dc2.hc, strG));
        this.o0.k.g(Y0(), new fx1() { // from class: po2
            @Override // defpackage.fx1
            public final void a(Object obj) {
                so2.T2(this.a, (List) obj);
            }
        });
        this.o0.q.g(Y0(), new fx1() { // from class: qo2
            @Override // defpackage.fx1
            public final void a(Object obj) {
                so2 so2Var = this.a;
                so2Var.W2(so2Var.o0.r(), ((Boolean) obj).booleanValue());
            }
        });
    }

    public final int V2(int i) {
        List list = (List) this.o0.k.e();
        if (list == null) {
            return -1;
        }
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (((tq2) list.get(i2)).e() == i) {
                return i2;
            }
        }
        return -1;
    }

    public final void W2(int i, boolean z) {
        List list;
        int iV2 = V2(i);
        if (iV2 >= 0 && (list = (List) this.o0.k.e()) != null) {
            ((tq2) list.get(iV2)).n(z);
            this.t0.m(iV2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        if (H0() != null) {
            this.o0 = (bp2) new k(H0()).a(bp2.class);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View x1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.r0 = new TextView(F());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(16, ub2.c1);
        this.r0.setId(ub2.e1);
        int iF = sn3.f(F(), 16.0f);
        sn3.P(this.r0, iF, iF);
        this.r0.setTextSize(0, xd3.x(F()));
        this.r0.setTextColor(e00.a(F(), fb2.m));
        this.r0.setText(dc2.Tc);
        od3.k(this.r0);
        ce3.o(this.r0);
        this.r0.setTypeface(Typeface.DEFAULT_BOLD);
        od3.d(this.r0);
        this.q0 = new ImageView(F());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(sn3.f(F(), 48.0f), -2);
        layoutParams2.addRule(21);
        layoutParams2.addRule(6, ub2.e1);
        layoutParams2.addRule(8, ub2.e1);
        this.q0.setId(ub2.c1);
        this.q0.setBackground(s20.e(F(), mb2.c));
        int iF2 = sn3.f(F(), 13.0f);
        sn3.P(this.q0, iF2, iF2);
        this.q0.setImageDrawable(i33.a(F(), mb2.l));
        this.q0.setColorFilter(e00.a(F(), fb2.j));
        this.q0.setContentDescription(U0(dc2.n));
        this.p0 = new xy0(F());
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams3.addRule(3, ub2.e1);
        SizedLinearLayoutManager sizedLinearLayoutManager = new SizedLinearLayoutManager(F());
        int iMin = Math.min(sn3.u(F()) / 2, sn3.f(F(), 600.0f));
        int iMin2 = Math.min(sn3.u(F()) / 5, sn3.f(F(), 200.0f));
        sizedLinearLayoutManager.N2(iMin);
        sizedLinearLayoutManager.O2(iMin2);
        this.p0.setLayoutManager(sizedLinearLayoutManager);
        ce3.e(this.p0);
        ce3.i(this.p0);
        this.s0 = new TextView(F());
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, sn3.f(F(), 100.0f));
        layoutParams4.addRule(3, ub2.e1);
        ce3.f(this.s0);
        this.s0.setTextSize(0, xd3.y(F()));
        this.s0.setTextColor(e00.a(F(), fb2.m));
        this.s0.setVisibility(8);
        this.s0.setGravity(17);
        RelativeLayout relativeLayout = new RelativeLayout(F());
        relativeLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        relativeLayout.addView(this.r0, layoutParams);
        relativeLayout.addView(this.q0, layoutParams2);
        relativeLayout.addView(this.p0, layoutParams3);
        relativeLayout.addView(this.s0, layoutParams4);
        return relativeLayout;
    }
}
