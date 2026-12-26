package defpackage;

import android.os.Bundle;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.CheckBox;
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
public class xq0 extends zy2 {
    public static final String B0 = "xq0";
    public boolean A0;
    public fr0 r0;
    public EditText s0;
    public EditText t0;
    public TextView u0;
    public CheckBox v0;
    public RecyclerView w0;
    public st1 x0;
    public pe3 y0;
    public ImageView z0;

    public static /* synthetic */ void Y2(xq0 xq0Var, wi wiVar) {
        if (xq0Var.r0.v()) {
            xq0Var.y0.setTitle(xq0Var.U0(dc2.g));
        }
        xq0Var.s0.setText(wiVar.e());
        xq0Var.t0.setText(wiVar.g());
    }

    public static /* synthetic */ void Z2(xq0 xq0Var, wi wiVar) {
        if (xq0Var.r0.v()) {
            ab2.p(xq0Var.F(), dc2.E0, mb2.m);
        }
        xq0Var.I0().y1(B0, kv.b().e("id", wiVar.c()).a());
        xq0Var.f0().onBackPressed();
    }

    public static /* synthetic */ void a3(xq0 xq0Var, String str, Bundle bundle) {
        xq0Var.getClass();
        String string = bundle.getString("id");
        if (string != null) {
            xq0Var.r0.D(string);
            xq0Var.r0.E(true);
        }
        xq0Var.I0().x(aq0.z0);
    }

    public static /* synthetic */ void d3(xq0 xq0Var, List list) {
        xq0Var.getClass();
        ArrayList arrayList = new ArrayList(list);
        arrayList.add(new j90(i33.a(xq0Var.F(), mb2.r0), xq0Var.U0(dc2.w8)));
        e.C0016e c0016eB = e.b(new pi(xq0Var.x0.H(), arrayList));
        xq0Var.x0.M(arrayList);
        c0016eB.c(xq0Var.x0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k3() {
        I0().z1(aq0.z0, this, new v51() { // from class: wq0
            @Override // defpackage.v51
            public final void a(String str, Bundle bundle) {
                xq0.a3(this.a, str, bundle);
            }
        });
        FragmentUtils.j(this, aq0.class, aq0.k3(null, this.r0.z().b(), true));
    }

    public static Bundle l3(String str, String str2, String str3, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putString("url", str);
        bundle.putString("title", str2);
        bundle.putString("folderId", str3);
        bundle.putBoolean("favorite_enabled", z);
        return bundle;
    }

    public static Bundle m3(String str, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putString("id", str);
        bundle.putBoolean("favorite_enabled", z);
        return bundle;
    }

    private void n3() {
        this.r0.r().g(Y0(), new fx1() { // from class: sq0
            @Override // defpackage.fx1
            public final void a(Object obj) {
                xq0 xq0Var = this.a;
                ni niVar = (ni) obj;
                xq0Var.u0.setText(f53.f(niVar.b()) ? xq0Var.U0(dc2.Lb) : niVar.e());
            }
        });
        this.r0.t().g(Y0(), new fx1() { // from class: tq0
            @Override // defpackage.fx1
            public final void a(Object obj) {
                xq0.Y2(this.a, (wi) obj);
            }
        });
        this.r0.s().g(Y0(), new fx1() { // from class: uq0
            @Override // defpackage.fx1
            public final void a(Object obj) {
                xq0.d3(this.a, (List) obj);
            }
        });
        this.r0.u().g(Y0(), new fx1() { // from class: vq0
            @Override // defpackage.fx1
            public final void a(Object obj) {
                xq0.Z2(this.a, (wi) obj);
            }
        });
    }

    private void o3() {
        this.u0.setOnClickListener(new View.OnClickListener() { // from class: oq0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.r3();
            }
        });
        this.z0.setOnClickListener(new View.OnClickListener() { // from class: pq0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.r3();
            }
        });
        this.w0.setItemAnimator(new d());
        this.w0.setLayoutManager(new LinearLayoutManager(F()));
        this.x0 = new st1(Collections.EMPTY_LIST);
        si siVar = new si();
        siVar.v(true);
        siVar.q(new gz1() { // from class: qq0
            @Override // defpackage.gz1
            public final void a(View view, int i, Object obj) {
                this.a.r0.C(((oi) obj).a());
            }
        });
        this.x0.L(oi.class, siVar);
        k90 k90Var = new k90();
        k90Var.q(new gz1() { // from class: rq0
            @Override // defpackage.gz1
            public final void a(View view, int i, Object obj) {
                this.a.k3();
            }
        });
        this.x0.L(j90.class, k90Var);
        this.w0.setAdapter(this.x0);
    }

    private void p3() {
        String string = t0() == null ? null : t0().getString("id");
        String string2 = t0() == null ? null : t0().getString("title");
        String string3 = t0() == null ? null : t0().getString("url");
        String string4 = t0() != null ? t0().getString("folderId") : null;
        this.A0 = t0() != null && t0().getBoolean("favorite_enabled");
        this.r0.y(string, string2, string3, string4);
        if (this.A0) {
            return;
        }
        this.v0.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q3() {
        String string = this.s0.getText().toString();
        String strTrim = this.t0.getText().toString().trim();
        if (TextUtils.isEmpty(string)) {
            sn3.T(this.s0);
            ab2.i(this.s0);
        } else if (TextUtils.isEmpty(strTrim)) {
            sn3.T(this.t0);
            ab2.i(this.t0);
        } else {
            this.r0.B(sj3.a.x(strTrim, sg1.j().U0()), string, this.A0 && this.v0.isChecked());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r3() {
        boolean z = this.w0.getVisibility() == 8;
        AccelerateDecelerateInterpolator accelerateDecelerateInterpolator = new AccelerateDecelerateInterpolator();
        ImageView imageView = this.z0;
        if (z) {
            imageView.animate().rotationBy(180.0f).setDuration(140L).setInterpolator(accelerateDecelerateInterpolator).start();
            this.w0.setVisibility(0);
            this.w0.animate().alpha(1.0f).setDuration(140L).setInterpolator(accelerateDecelerateInterpolator).start();
            if (this.A0) {
                nm3.c(this.v0).a(0.0f).d(140L).i(new Runnable() { // from class: mq0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.c.v0.setVisibility(8);
                    }
                }).e(accelerateDecelerateInterpolator).f();
                return;
            }
            return;
        }
        imageView.animate().rotation(0.0f).setDuration(140L).setInterpolator(accelerateDecelerateInterpolator).start();
        nm3.c(this.w0).a(0.0f).d(140L).i(new Runnable() { // from class: nq0
            @Override // java.lang.Runnable
            public final void run() {
                this.c.w0.setVisibility(8);
            }
        }).e(accelerateDecelerateInterpolator).f();
        if (this.A0) {
            this.v0.setVisibility(0);
            this.v0.animate().alpha(1.0f).setDuration(140L).setInterpolator(accelerateDecelerateInterpolator).start();
        }
    }

    @Override // defpackage.pb, androidx.fragment.app.Fragment
    public void J1() {
        m6.c(this.o0);
        super.J1();
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        o3();
        n3();
        p3();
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
        rr2 rr2Var2 = new rr2(F());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(18, ub2.h);
        layoutParams2.addRule(19, ub2.h);
        layoutParams2.addRule(3, ub2.h);
        layoutParams2.bottomMargin = sn3.f(F(), 12.0f);
        rr2Var2.setId(ub2.i);
        sn3.P(rr2Var2, 0, sn3.f(F(), 10.0f));
        rr2Var2.setBackgroundResource(mb2.g);
        EditText editText2 = rr2Var2.getEditText();
        this.t0 = editText2;
        editText2.setImeOptions(6);
        this.t0.setInputType(16);
        this.t0.setHint(dc2.Cf);
        this.t0.setGravity(16);
        ce3.k(this.t0);
        od3.m(this.t0, xd3.w(F()));
        this.t0.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Integer.MAX_VALUE)});
        od3.d(this.t0);
        ImageView imageView = new ImageView(F());
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(s20.d(F(), kb2.f), -2);
        layoutParams3.addRule(6, ub2.g);
        layoutParams3.addRule(8, ub2.g);
        layoutParams3.setMarginEnd(sn3.f(F(), 16.0f));
        imageView.setId(ub2.f);
        ce3.n(imageView);
        imageView.setImageDrawable(i33.a(imageView.getContext(), mb2.q0));
        this.u0 = new TextView(F());
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams4.addRule(17, imageView.getId());
        layoutParams4.addRule(16, ub2.e);
        layoutParams4.addRule(3, rr2Var2.getId());
        layoutParams4.bottomMargin = sn3.f(F(), 12.0f);
        this.u0.setId(ub2.g);
        sn3.P(this.u0, 0, sn3.f(F(), 10.0f));
        this.u0.setBackgroundResource(mb2.h);
        this.u0.setHint(dc2.E5);
        od3.k(this.u0);
        od3.l(this.u0);
        od3.m(this.u0, xd3.w(F()));
        od3.d(this.u0);
        this.v0 = new CheckBox(F());
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams5.addRule(3, ub2.g);
        layoutParams5.addRule(18, ub2.i);
        layoutParams5.addRule(19, ub2.i);
        layoutParams5.bottomMargin = sn3.f(F(), 12.0f);
        int iF2 = sn3.f(F(), 8.0f);
        sn3.P(this.v0, iF2, iF2);
        CheckBox checkBox = this.v0;
        checkBox.setButtonDrawable(xd3.d(checkBox.getContext()));
        this.v0.setText(dc2.r);
        CheckBox checkBox2 = this.v0;
        checkBox2.setTextColor(e00.a(checkBox2.getContext(), fb2.n));
        CheckBox checkBox3 = this.v0;
        checkBox3.setTextSize(0, xd3.z(checkBox3.getContext()));
        this.z0 = new ImageView(F());
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(s20.d(F(), kb2.d), -2);
        layoutParams6.addRule(6, ub2.g);
        layoutParams6.addRule(8, ub2.g);
        layoutParams6.addRule(21);
        this.z0.setId(ub2.e);
        sn3.P(this.z0, s20.d(F(), kb2.c), 0);
        this.z0.setBackgroundResource(mb2.c);
        ce3.n(this.z0);
        ImageView imageView2 = this.z0;
        imageView2.setImageDrawable(i33.a(imageView2.getContext(), mb2.e1));
        this.w0 = new RecyclerView(F());
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams7.addRule(18, ub2.h);
        layoutParams7.addRule(19, ub2.h);
        layoutParams7.addRule(3, ub2.g);
        this.w0.setVisibility(8);
        this.w0.setAlpha(0.0f);
        ce3.e(this.w0);
        relativeLayout.addView(rr2Var, layoutParams);
        relativeLayout.addView(rr2Var2, layoutParams2);
        relativeLayout.addView(imageView, layoutParams3);
        relativeLayout.addView(this.u0, layoutParams4);
        relativeLayout.addView(this.v0, layoutParams5);
        relativeLayout.addView(this.z0, layoutParams6);
        relativeLayout.addView(this.w0, layoutParams7);
        return relativeLayout;
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.a(pe3Var, dc2.d4);
        pe3Var.e(dc2.A3, new View.OnClickListener() { // from class: lq0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.q3();
            }
        });
        this.y0 = pe3Var;
    }

    @Override // androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        this.r0 = (fr0) new k(this, sg1.n()).a(fr0.class);
    }

    @Override // androidx.fragment.app.Fragment
    public void y1() {
        if (this.r0.w()) {
            I0().y1(B0, kv.b().c("folder_created", true).a());
        }
        super.y1();
    }
}
