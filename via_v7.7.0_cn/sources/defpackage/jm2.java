package defpackage;

import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.k;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import mark.via.common.widget.SizedLinearLayoutManager;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class jm2 extends pb {
    public bp2 o0;
    public TextView p0;
    public ImageView q0;
    public RecyclerView r0;
    public st1 s0;
    public List t0 = Collections.EMPTY_LIST;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends hc3 {
        public a() {
        }

        @Override // defpackage.hc3
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public void x(TextView textView, jc3 jc3Var, int i) {
            textView.setText(jc3Var.a());
        }
    }

    public static /* synthetic */ void R2(jm2 jm2Var, tq2 tq2Var) {
        jm2Var.p0.setText(tq2Var.g());
        jm2Var.V2(tq2Var, jm2Var.o0.t());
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
        this.q0.setOnClickListener(new View.OnClickListener() { // from class: em2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.o0.z(0);
            }
        });
        this.s0 = new st1(Collections.EMPTY_LIST);
        a aVar = new a();
        aVar.q(new gz1() { // from class: fm2
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                this.a.o0.x((jc3) obj);
            }
        });
        this.s0.L(jc3.class, aVar);
        this.r0.setAdapter(this.s0);
        this.o0.m.g(Y0(), new fx1() { // from class: gm2
            @Override // defpackage.fx1
            public final void a(Object obj) {
                jm2.R2(this.a, (tq2) obj);
            }
        });
        this.o0.q.g(Y0(), new fx1() { // from class: hm2
            @Override // defpackage.fx1
            public final void a(Object obj) {
                this.a.W2(((Boolean) obj).booleanValue());
            }
        });
        this.o0.q().g(Y0(), new fx1() { // from class: im2
            @Override // defpackage.fx1
            public final void a(Object obj) {
                jm2 jm2Var = this.a;
                jm2Var.V2(jm2Var.o0.u(), jm2Var.o0.t());
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0050  */
    public final void V2(tq2 tq2Var, List list) {
        String strG;
        ArrayList arrayList = new ArrayList();
        boolean z = tq2Var != null && tq2Var.j();
        arrayList.add(new jc3(2, U0(z ? dc2.r4 : dc2.t3)));
        arrayList.add(new jc3(1, U0(dc2.c4)));
        if (z) {
            sj3 sj3Var = sj3.a;
            if (sj3Var.u(this.o0.v())) {
                strG = sj3Var.g(this.o0.v());
            } else {
                strG = null;
            }
        } else {
            strG = null;
        }
        if (z && strG != null && strG.length() > 3) {
            arrayList.add(new jc3(4, V0(dc2.B4, strG)));
        }
        arrayList.add(new jc3(3, U0(dc2.bg)));
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new jc3(-1, (String) it.next()));
            }
        }
        this.t0 = arrayList;
        this.s0.M(arrayList);
        this.s0.l();
    }

    public final void W2(boolean z) {
        ((jc3) this.t0.get(0)).b(U0(z ? dc2.r4 : dc2.t3));
        this.s0.m(0);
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
        this.p0 = new TextView(F());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(17, ub2.d1);
        this.p0.setId(ub2.e1);
        int iF = sn3.f(F(), 16.0f);
        this.p0.setPaddingRelative(sn3.f(F(), 6.0f), iF, iF, iF);
        this.p0.setTextSize(0, xd3.x(F()));
        this.p0.setTextColor(e00.a(F(), fb2.m));
        this.p0.setText(dc2.Tc);
        od3.k(this.p0);
        ce3.o(this.p0);
        this.p0.setTypeface(Typeface.DEFAULT_BOLD);
        od3.d(this.p0);
        this.q0 = new ImageView(F());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(sn3.f(F(), 48.0f), -2);
        layoutParams2.addRule(6, ub2.e1);
        layoutParams2.addRule(8, ub2.e1);
        this.q0.setId(ub2.d1);
        this.q0.setBackground(s20.e(F(), mb2.c));
        int iF2 = sn3.f(F(), 13.0f);
        sn3.P(this.q0, iF2, iF2);
        ImageView imageView = this.q0;
        imageView.setImageDrawable(i33.a(imageView.getContext(), mb2.u));
        this.q0.setContentDescription(U0(dc2.W5));
        this.q0.setColorFilter(e00.a(F(), fb2.j));
        this.r0 = new xy0(F());
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams3.addRule(3, ub2.e1);
        SizedLinearLayoutManager sizedLinearLayoutManager = new SizedLinearLayoutManager(F());
        int iMin = Math.min(sn3.u(F()) / 2, sn3.f(F(), 600.0f));
        int iMin2 = Math.min(sn3.u(F()) / 4, sn3.f(F(), 200.0f));
        sizedLinearLayoutManager.N2(iMin);
        sizedLinearLayoutManager.O2(iMin2);
        this.r0.setLayoutManager(sizedLinearLayoutManager);
        ce3.e(this.r0);
        ce3.i(this.r0);
        RelativeLayout relativeLayout = new RelativeLayout(F());
        relativeLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        relativeLayout.addView(this.p0, layoutParams);
        relativeLayout.addView(this.r0, layoutParams3);
        relativeLayout.addView(this.q0, layoutParams2);
        return relativeLayout;
    }
}
