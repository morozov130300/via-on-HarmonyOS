package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.k;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.e;
import com.tuyafeng.support.utils.FragmentUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class aq0 extends zy2 {
    public static final String z0 = "aq0";
    public jq0 r0;
    public EditText s0;
    public TextView t0;
    public RecyclerView u0;
    public st1 v0;
    public pe3 w0;
    public ImageView x0;
    public boolean y0;

    public static /* synthetic */ void a3(aq0 aq0Var, String str, Bundle bundle) {
        aq0Var.getClass();
        String string = bundle.getString("id");
        if (string != null) {
            aq0Var.r0.C(string);
        }
        aq0Var.I0().x(z0);
    }

    public static /* synthetic */ void d3(aq0 aq0Var, List list) {
        aq0Var.getClass();
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            arrayList.addAll(list);
        }
        if (aq0Var.y0) {
            arrayList.add(new j90(i33.a(aq0Var.F(), mb2.r0), aq0Var.U0(dc2.w8)));
        }
        e.C0016e c0016eB = e.b(new pi(aq0Var.v0.H(), arrayList));
        aq0Var.v0.M(arrayList);
        c0016eB.c(aq0Var.v0);
    }

    public static /* synthetic */ void g3(aq0 aq0Var, ni niVar) {
        aq0Var.getClass();
        aq0Var.I0().y1(z0, kv.b().e("id", niVar.b()).a());
        aq0Var.f0().onBackPressed();
    }

    public static /* synthetic */ void h3(aq0 aq0Var, ni niVar) {
        if (aq0Var.r0.v()) {
            aq0Var.w0.setTitle(aq0Var.U0(dc2.w8));
        }
        aq0Var.s0.setText(niVar.e());
    }

    public static Bundle k3(String str, String str2, boolean z) {
        Bundle bundle = new Bundle();
        if (str != null) {
            bundle.putString("id", str);
        }
        if (str2 != null) {
            bundle.putString("parent_folder_id", str2);
        }
        if (z) {
            bundle.putBoolean("creation_enabled", true);
        }
        return bundle;
    }

    private void l3() {
        this.r0.t().g(Y0(), new fx1() { // from class: up0
            @Override // defpackage.fx1
            public final void a(Object obj) {
                aq0 aq0Var = this.a;
                ni niVar = (ni) obj;
                aq0Var.t0.setText(f53.f(niVar.b()) ? aq0Var.U0(dc2.Lb) : niVar.e());
            }
        });
        this.r0.r().g(Y0(), new fx1() { // from class: vp0
            @Override // defpackage.fx1
            public final void a(Object obj) {
                aq0.h3(this.a, (ni) obj);
            }
        });
        this.r0.s().g(Y0(), new fx1() { // from class: wp0
            @Override // defpackage.fx1
            public final void a(Object obj) {
                aq0.d3(this.a, (List) obj);
            }
        });
        this.r0.u().g(Y0(), new fx1() { // from class: xp0
            @Override // defpackage.fx1
            public final void a(Object obj) {
                aq0.g3(this.a, (ni) obj);
            }
        });
    }

    private void m3() {
        this.t0.setOnClickListener(new View.OnClickListener() { // from class: pp0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.p3();
            }
        });
        this.x0.setOnClickListener(new View.OnClickListener() { // from class: rp0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.p3();
            }
        });
        this.u0.setItemAnimator(new d());
        this.u0.setLayoutManager(new LinearLayoutManager(F()));
        this.u0.setAlpha(0.0f);
        this.v0 = new st1(Collections.EMPTY_LIST);
        si siVar = new si();
        siVar.v(true);
        siVar.q(new gz1() { // from class: sp0
            @Override // defpackage.gz1
            public final void a(View view, int i, Object obj) {
                this.a.r0.B(((oi) obj).a());
            }
        });
        this.v0.L(oi.class, siVar);
        k90 k90Var = new k90();
        k90Var.q(new gz1() { // from class: tp0
            @Override // defpackage.gz1
            public final void a(View view, int i, Object obj) {
                this.a.j3();
            }
        });
        this.v0.L(j90.class, k90Var);
        this.u0.setAdapter(this.v0);
    }

    private void n3() {
        String string = t0() == null ? null : t0().getString("id");
        String string2 = t0() != null ? t0().getString("parent_folder_id") : null;
        boolean z = false;
        if (t0() != null && t0().getBoolean("creation_enabled", false)) {
            z = true;
        }
        this.y0 = z;
        this.r0.x(string, string2);
    }

    @Override // defpackage.pb, androidx.fragment.app.Fragment
    public void J1() {
        m6.c(this.o0);
        super.J1();
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        m3();
        l3();
        n3();
    }

    @Override // defpackage.zy2
    public View V2(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        RelativeLayout relativeLayout = new RelativeLayout(F());
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        int iF = sn3.f(F(), 16.0f);
        relativeLayout.setPaddingRelative(iF, sn3.f(F(), 12.0f), iF, 0);
        rr2 rr2Var = new rr2(F());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = sn3.f(F(), 12.0f);
        rr2Var.setId(ub2.h);
        sn3.P(rr2Var, 0, sn3.f(F(), 10.0f));
        rr2Var.setBackgroundResource(mb2.g);
        EditText editText = rr2Var.getEditText();
        this.s0 = editText;
        editText.setImeOptions(5);
        this.s0.setInputType(524289);
        this.s0.setHint(dc2.Be);
        this.s0.setGravity(16);
        ce3.k(this.s0);
        od3.m(this.s0, xd3.w(F()));
        od3.d(this.s0);
        ImageView imageView = new ImageView(F());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(sn3.f(F(), 20.0f), -2);
        layoutParams2.addRule(6, ub2.g);
        layoutParams2.addRule(8, ub2.g);
        layoutParams2.setMarginEnd(sn3.f(F(), 16.0f));
        imageView.setId(ub2.f);
        ce3.n(imageView);
        imageView.setImageDrawable(i33.a(imageView.getContext(), mb2.q0));
        this.t0 = new TextView(F());
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams3.addRule(17, imageView.getId());
        layoutParams3.addRule(16, ub2.e);
        layoutParams3.addRule(3, rr2Var.getId());
        layoutParams3.bottomMargin = sn3.f(F(), 12.0f);
        this.t0.setId(ub2.g);
        sn3.P(this.t0, 0, sn3.f(F(), 10.0f));
        this.t0.setBackgroundResource(mb2.h);
        this.t0.setHint(dc2.E5);
        od3.k(this.t0);
        od3.l(this.t0);
        od3.m(this.t0, xd3.w(F()));
        ce3.o(this.t0);
        od3.d(this.t0);
        this.x0 = new ImageView(F());
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(sn3.f(F(), 42.0f), -2);
        layoutParams4.addRule(6, ub2.g);
        layoutParams4.addRule(8, ub2.g);
        layoutParams4.addRule(21);
        this.x0.setId(ub2.e);
        int iF2 = sn3.f(F(), 10.0f);
        sn3.P(this.x0, iF2, iF2);
        this.x0.setBackgroundResource(mb2.c);
        ce3.n(this.x0);
        ImageView imageView2 = this.x0;
        imageView2.setImageDrawable(i33.a(imageView2.getContext(), mb2.e1));
        this.u0 = new RecyclerView(F());
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams5.addRule(18, ub2.h);
        layoutParams5.addRule(19, ub2.h);
        layoutParams5.addRule(3, ub2.g);
        this.u0.setVisibility(8);
        this.u0.setAlpha(0.0f);
        ce3.e(this.u0);
        relativeLayout.addView(rr2Var, layoutParams);
        relativeLayout.addView(imageView, layoutParams2);
        relativeLayout.addView(this.t0, layoutParams3);
        relativeLayout.addView(this.x0, layoutParams4);
        relativeLayout.addView(this.u0, layoutParams5);
        return relativeLayout;
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.a(pe3Var, dc2.f4);
        pe3Var.e(dc2.A3, new View.OnClickListener() { // from class: yp0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.o3();
            }
        });
        this.w0 = pe3Var;
    }

    public final void j3() {
        I0().z1(z0, this, new v51() { // from class: zp0
            @Override // defpackage.v51
            public final void a(String str, Bundle bundle) {
                aq0.a3(this.a, str, bundle);
            }
        });
        ni niVar = (ni) this.r0.t().e();
        FragmentUtils.j(this, aq0.class, k3(null, niVar == null ? null : niVar.b(), true));
    }

    public final void o3() {
        String string = this.s0.getText().toString();
        if (!TextUtils.isEmpty(string)) {
            this.r0.A(string);
        } else {
            sn3.T(this.s0);
            ab2.i(this.s0);
        }
    }

    public final void p3() {
        boolean z = this.u0.getVisibility() == 8;
        AccelerateDecelerateInterpolator accelerateDecelerateInterpolator = new AccelerateDecelerateInterpolator();
        ImageView imageView = this.x0;
        if (!z) {
            imageView.animate().rotation(0.0f).setDuration(140L).setInterpolator(accelerateDecelerateInterpolator).start();
            nm3.c(this.u0).a(0.0f).d(140L).i(new Runnable() { // from class: qp0
                @Override // java.lang.Runnable
                public final void run() {
                    this.c.u0.setVisibility(8);
                }
            }).e(accelerateDecelerateInterpolator).f();
        } else {
            imageView.animate().rotationBy(180.0f).setDuration(140L).setInterpolator(accelerateDecelerateInterpolator).start();
            this.u0.setVisibility(0);
            this.u0.animate().alpha(1.0f).setDuration(140L).setInterpolator(accelerateDecelerateInterpolator).start();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        this.r0 = (jq0) new k(this, sg1.n()).a(jq0.class);
    }
}
