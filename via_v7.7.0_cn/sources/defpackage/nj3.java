package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.TextUtils;
import android.transition.ChangeBounds;
import android.transition.TransitionManager;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d;
import com.tuyafeng.support.dialog.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class nj3 extends pb {
    public ImageView A0;
    public RecyclerView B0;
    public st1 C0;
    public r82 E0;
    public String F0;
    public us2 H0;
    public boolean K0;
    public Map L0;
    public int N0;
    public FrameLayout q0;
    public LinearLayout r0;
    public si3 s0;
    public si3 t0;
    public wj0 u0;
    public ImageView w0;
    public ImageView x0;
    public ImageView y0;
    public TextView z0;
    public int o0 = 0;
    public int p0 = 0;
    public final uy1 v0 = new a(false);
    public final List D0 = new ArrayList();
    public boolean G0 = false;
    public List I0 = null;
    public boolean J0 = false;
    public final Map M0 = new LinkedHashMap();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends uy1 {
        public a(boolean z) {
            super(z);
        }

        @Override // defpackage.uy1
        public void d() {
            nj3.this.F3(false, false);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b extends ze {
        public final /* synthetic */ int e;
        public final /* synthetic */ int m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, int i, int i2) {
            super(context);
            this.e = i;
            this.m = i2;
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i, int i2) {
            int size = View.MeasureSpec.getSize(i2);
            if (nj3.this.t0.getVisibility() == 0) {
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
            } else {
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min(size, Math.max(this.e + nj3.this.r0.getPaddingTop() + nj3.this.r0.getPaddingBottom(), size - this.m)), Integer.MIN_VALUE));
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c extends fz2 {
        public c() {
        }

        public static /* synthetic */ void x(c cVar, os2 os2Var, View view) {
            cVar.getClass();
            String strB = os2Var.b();
            if (strB == null || strB.isEmpty()) {
                return;
            }
            nj3.this.s0.setText(strB);
            nj3.this.s0.setSelection(nj3.this.s0.length());
        }

        private TextView z(Context context, int i, int i2, int i3) {
            TextView textView = new TextView(context);
            textView.setId(i);
            textView.setTextColor(i2);
            textView.setTextSize(0, i3);
            textView.setMaxLines(1);
            ce3.q(textView);
            ce3.o(textView);
            od3.d(textView);
            return textView;
        }

        @Override // defpackage.fz2
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public void s(mz2 mz2Var, final os2 os2Var, int i) {
            int i2;
            mz2Var.Y(ub2.u2, f53.j(os2Var.c(), 256));
            mz2Var.Y(ub2.v2, f53.j(os2Var.e(), 256));
            mz2Var.Z(ub2.u2, !TextUtils.isEmpty(os2Var.c()));
            mz2Var.Z(ub2.v2, !TextUtils.isEmpty(os2Var.e()));
            int iD = os2Var.d();
            if (iD == 1) {
                i2 = mb2.m0;
            } else if (iD == 2) {
                i2 = mb2.B;
            } else if (iD != 4) {
                i2 = (iD == 8 || iD == 32) ? mb2.B0 : mb2.O1;
            } else {
                i2 = mb2.d2;
            }
            mz2Var.W(ub2.B0, i33.a(nj3.this.F(), i2));
            if (!nj3.this.K0) {
                mz2Var.Q(ub2.m0).setRotation(-90.0f);
            }
            mz2Var.Q(ub2.m0).setOnClickListener(new View.OnClickListener() { // from class: oj3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    nj3.c.x(this.a, os2Var, view);
                }
            });
        }

        @Override // defpackage.fz2
        public View v(ViewGroup viewGroup) {
            Context context = viewGroup.getContext();
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setLayoutParams(new RecyclerView.p(-1, -2));
            linearLayout.setGravity(16);
            linearLayout.setBackgroundResource(mb2.d);
            sn3.P(linearLayout, 0, sn3.f(context, 4.0f));
            int iD = s20.d(context, kb2.E);
            linearLayout.addView(y(context, ub2.B0, dc2.Ud), iD, iD);
            LinearLayout linearLayout2 = new LinearLayout(context);
            linearLayout2.setOrientation(1);
            linearLayout2.addView(z(context, ub2.u2, xd3.u(context), xd3.w(context)));
            linearLayout2.addView(z(context, ub2.v2, xd3.v(context), xd3.A(context)));
            linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(0, -2, 1.0f));
            ImageView imageViewY = y(context, ub2.m0, dc2.t5);
            imageViewY.setBackgroundResource(mb2.e);
            imageViewY.setImageDrawable(i33.a(context, mb2.o0));
            linearLayout.addView(imageViewY, iD, iD);
            return linearLayout;
        }

        public final ImageView y(Context context, int i, int i2) {
            ImageView imageView = new ImageView(context);
            imageView.setId(i);
            imageView.setContentDescription(context.getString(i2));
            imageView.setImageTintList(ColorStateList.valueOf(xd3.o(context)));
            int iD = s20.d(context, kb2.D);
            imageView.setPadding(iD, iD, iD, iD);
            return imageView;
        }
    }

    public static /* synthetic */ void T2(nj3 nj3Var, List list, int i, View view, int i2, long j) {
        nj3Var.getClass();
        rw2 rw2Var = (rw2) list.get(i2);
        if (rw2Var.d() == i) {
            return;
        }
        if (hs2.g(rw2Var.d())) {
            nj3Var.E0.g1(rw2Var.a());
        }
        nj3Var.E0.r(rw2Var.d());
        nj3Var.K3();
        nj3Var.G0 = true;
    }

    public static /* synthetic */ boolean U2(final nj3 nj3Var, View view, int i, os2 os2Var) {
        nj3Var.getClass();
        if (os2Var.d() != 32) {
            return false;
        }
        com.tuyafeng.support.dialog.a.m(nj3Var.F()).k0(dc2.q1).O(dc2.R1).d0(dc2.U8, new com.tuyafeng.support.dialog.a.c() { // from class: dj3
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view2, a.d dVar) {
                nj3.c3(this.a, view2, dVar);
            }
        }).V(dc2.U0, null).m0();
        return true;
    }

    public static /* synthetic */ void V2(nj3 nj3Var, List list) {
        int i = nj3Var.p0;
        if (i != nj3Var.o0) {
            nj3Var.o0 = i;
            if (list.isEmpty()) {
                nj3Var.J0 = true;
                return;
            } else {
                nj3Var.D0.clear();
                nj3Var.J0 = false;
            }
        }
        if (nj3Var.J0) {
            nj3Var.D0.clear();
        }
        nj3Var.D0.addAll(list);
        nj3Var.C0.l();
        nj3Var.B0.q1(0);
    }

    public static /* synthetic */ void Z2(nj3 nj3Var) {
        if (nj3Var.N0 != 0) {
            nj3Var.u3();
        }
    }

    public static /* synthetic */ boolean a3(nj3 nj3Var, si3 si3Var, View view, int i, KeyEvent keyEvent) {
        nj3Var.getClass();
        if (i != 67 || keyEvent.getAction() != 0 || nj3Var.N0 == 0 || si3Var.getSelectionStart() != 0 || si3Var.getSelectionEnd() != 0) {
            return false;
        }
        nj3Var.u3();
        return true;
    }

    public static /* synthetic */ boolean b3(nj3 nj3Var, CharSequence charSequence) {
        return nj3Var.q3() == nj3Var.t0;
    }

    public static /* synthetic */ void c3(nj3 nj3Var, View view, com.tuyafeng.support.dialog.a.d dVar) {
        nj3Var.H0.i(null);
        nj3Var.s0.setText((CharSequence) null);
    }

    public static /* synthetic */ void d3(nj3 nj3Var, View view) {
        nj3Var.w0.setVisibility(8);
        nj3Var.D0.clear();
        nj3Var.C0.l();
        nj3Var.q3().setText("");
    }

    public static /* synthetic */ eq3 e3(nj3 nj3Var, View view, eq3 eq3Var) {
        nj3Var.r3(view, eq3Var);
        t93.d(view, eq3Var);
        return eq3Var;
    }

    public static /* synthetic */ void f3(nj3 nj3Var, View view, int i, os2 os2Var) {
        nj3Var.getClass();
        if (os2Var.d() == 4) {
            nj3Var.G3("VIA-SWITCH-TAB:" + os2Var.a());
        } else if (os2Var.d() == 64) {
            nj3Var.s0.setText(os2Var.b());
            si3 si3Var = nj3Var.s0;
            si3Var.setSelection(si3Var.length());
        } else if (nj3Var.N0 == 0 || !(os2Var.d() == 16 || os2Var.d() == 32)) {
            nj3Var.G3(os2Var.b());
        } else {
            nj3Var.E3(nj3Var.N0, os2Var.b());
        }
    }

    public static /* synthetic */ zw1 g3(nj3 nj3Var, String str) {
        nj3Var.p0++;
        ri3 ri3VarX3 = nj3Var.x3(str.toString());
        if (ri3VarX3.d() == 2) {
            os2 os2Var = new os2(0, ri3VarX3.f(), null, 64);
            os2Var.h(ri3VarX3.f());
            return iw1.B(Collections.singletonList(os2Var));
        }
        int iS = nj3Var.E0.S();
        if (ri3VarX3.g()) {
            iS = hs2.f(ri3VarX3.c(), iS);
        }
        return nj3Var.H0.r(ri3VarX3.e(), nj3Var.E0.O1(), iS).I(tk2.c());
    }

    public static /* synthetic */ boolean h3(nj3 nj3Var, TextView textView, int i, KeyEvent keyEvent) {
        nj3Var.getClass();
        if (keyEvent == null && i != 2 && i != 0) {
            return false;
        }
        if (keyEvent != null && keyEvent.getAction() != 1) {
            return true;
        }
        nj3Var.J3();
        return true;
    }

    public static /* synthetic */ void i3(nj3 nj3Var, View view) {
        String string = nj3Var.q3().getText().toString();
        if (string.isEmpty() || string.equals(nj3Var.F0)) {
            string = null;
        }
        nj3Var.D3(string);
        nj3Var.I0().e1();
    }

    public static Bundle t3(String str, String str2, String str3, int i, boolean z, boolean z2) {
        Bundle bundle = new Bundle();
        bundle.putInt("uiflags", z ? 1 : 0);
        bundle.putString("keyword", str3);
        bundle.putString("title", str);
        bundle.putString("url", str2);
        bundle.putInt("search_engine", i);
        if (z2) {
            bundle.putBoolean("incognito", true);
        }
        return bundle;
    }

    private void y3() {
        nm3.e0(this.q0, new ty1() { // from class: cj3
            @Override // defpackage.ty1
            public final eq3 a(View view, eq3 eq3Var) {
                return nj3.e3(this.a, view, eq3Var);
            }
        });
    }

    public final void A3(View view) {
        Bundle bundle = t0() == null ? new Bundle() : t0();
        this.C0 = new st1(this.D0);
        c cVar = new c();
        this.C0.L(os2.class, cVar);
        this.B0.setAdapter(this.C0);
        cVar.q(new gz1() { // from class: ij3
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                nj3.f3(this.a, view2, i, (os2) obj);
            }
        });
        cVar.r(new hz1() { // from class: jj3
            @Override // defpackage.hz1
            public final boolean a(View view2, int i, Object obj) {
                return nj3.U2(this.a, view2, i, (os2) obj);
            }
        });
        String string = bundle.getString("title", "");
        String string2 = bundle.getString("url", "");
        String string3 = bundle.getString("keyword", "");
        int i = bundle.getInt("search_engine", 0);
        if (i != 0 && i != this.E0.C1()) {
            o3(i);
        }
        this.F0 = z3(string2, string3, string);
        String strC3 = C3();
        si3 si3Var = this.s0;
        if (strC3 == null || strC3.isEmpty()) {
            strC3 = this.F0;
        }
        si3Var.setText(strC3);
        this.w0.setVisibility(this.s0.length() == 0 ? 8 : 0);
        ((ax1) ki2.a(this.t0).G(1L).p(new g82() { // from class: kj3
            @Override // defpackage.g82
            public final boolean test(Object obj) {
                return nj3.b3(this.c, (CharSequence) obj);
            }
        }).N(ji2.a(Y0()))).a(new l20() { // from class: lj3
            @Override // defpackage.l20
            public final void accept(Object obj) {
                this.c.B3((CharSequence) obj);
            }
        }, new c73());
        this.w0.setOnClickListener(new View.OnClickListener() { // from class: mj3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                nj3.d3(this.a, view2);
            }
        });
        this.y0.setOnClickListener(new View.OnClickListener() { // from class: ui3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.H3(view2);
            }
        });
        this.A0.setOnClickListener(new View.OnClickListener() { // from class: vi3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.J3();
            }
        });
        this.x0.setOnClickListener(new View.OnClickListener() { // from class: wi3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                nj3 nj3Var = this.a;
                nj3Var.F3(nj3Var.q3() == nj3Var.s0, true);
            }
        });
        view.setOnClickListener(new View.OnClickListener() { // from class: xi3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                nj3.i3(this.a, view2);
            }
        });
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_enabled, R.attr.state_focused}, new ColorDrawable(1887469696));
        stateListDrawable.addState(new int[]{R.attr.state_enabled}, new ColorDrawable(s20.b(F(), ib2.l)));
        sn3.K(this.q0, stateListDrawable);
        y3();
    }

    public final String B3(CharSequence charSequence) {
        this.w0.setVisibility(charSequence.length() == 0 ? 8 : 0);
        return p3(charSequence.toString());
    }

    public final String C3() {
        String str;
        Bundle bundleC = xv.d().c("URL_INPUT_CACHE");
        if (bundleC == null) {
            return null;
        }
        String string = bundleC.getString("url");
        String string2 = bundleC.getString("title");
        if (!(TextUtils.isEmpty(string) && TextUtils.isEmpty(this.F0)) && ((str = this.F0) == null || !str.equals(string))) {
            return null;
        }
        o3(bundleC.getInt("active_search_engine", 0));
        return string2;
    }

    public final void D3(String str) {
        if (str == null || str.isEmpty()) {
            xv.d().b("URL_INPUT_CACHE");
        } else {
            xv.a().e("URL_INPUT_CACHE").f(180).d("url", this.F0).d("title", str).b("active_search_engine", this.N0).a();
        }
    }

    public final void E3(int i, String str) {
        FragmentManager fragmentManagerI0 = I0();
        m6.c(q3());
        fragmentManagerI0.e1();
        Bundle bundle = new Bundle();
        bundle.putInt("input_action", 2);
        bundle.putInt("input_engine", i);
        bundle.putString("input_query", str);
        bundle.putString("input", str);
        fragmentManagerI0.y1("input", bundle);
    }

    public final void F3(boolean z, boolean z2) {
        wj0 wj0Var;
        si3 si3VarQ3 = q3();
        si3 si3Var = z ? this.t0 : this.s0;
        if (this.q0.isLaidOut()) {
            ChangeBounds changeBounds = new ChangeBounds();
            changeBounds.addTarget((View) this.r0.getParent());
            changeBounds.addTarget(this.r0);
            changeBounds.setDuration(z ? 220L : 180L);
            changeBounds.setInterpolator(d52.a(0.2f, 0.0f, 0.0f, 1.0f));
            TransitionManager.beginDelayedTransition(this.q0, changeBounds);
            si3Var.setAlpha(0.0f);
            si3Var.animate().alpha(1.0f).setDuration(150L).start();
        }
        int selectionStart = si3VarQ3.getSelectionStart();
        int selectionEnd = si3VarQ3.getSelectionEnd();
        if (z && (wj0Var = this.u0) != null) {
            wj0Var.dispose();
            this.D0.clear();
            this.C0.l();
        }
        si3Var.setText(si3VarQ3.getText().toString());
        this.t0.setSaveEnabled(z);
        this.t0.setVisibility(z ? 0 : 8);
        this.s0.setVisibility(z ? 4 : 0);
        this.B0.setVisibility(z ? 8 : 0);
        this.x0.setImageDrawable(i33.a(F(), z ? mb2.G : mb2.d0));
        this.x0.setContentDescription(U0(z ? dc2.M1 : dc2.J4));
        this.v0.j(z);
        nm3.V(this.q0);
        si3Var.requestFocus();
        if (selectionStart < 0 || selectionEnd < 0) {
            si3Var.setSelection(si3Var.length());
        } else {
            si3Var.setSelection(selectionStart, selectionEnd);
        }
        if (z2) {
            m6.j(si3Var);
        }
        if (z) {
            return;
        }
        s3(false);
    }

    public final void G3(String str) {
        FragmentManager fragmentManagerI0 = I0();
        m6.c(q3());
        fragmentManagerI0.e1();
        if (this.G0 || !this.F0.equals(str)) {
            Bundle bundle = new Bundle();
            bundle.putString("input", str);
            fragmentManagerI0.y1("input", bundle);
        }
    }

    public final void H3(View view) {
        m6.c(q3());
        final List listE = hs2.e(F());
        int size = listE.size();
        String[] strArr = new String[size];
        final int iC1 = this.E0.C1();
        int i = -1;
        for (int i2 = 0; i2 < size; i2++) {
            strArr[i2] = ((rw2) listE.get(i2)).g();
            if (((rw2) listE.get(i2)).d() == iC1) {
                i = i2;
            }
        }
        com.tuyafeng.support.dialog.a.m(F()).k0(dc2.pc).j0(strArr, i, new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: bj3
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view2, int i3, long j) {
                nj3.T2(this.a, listE, iC1, view2, i3, j);
            }
        }).m0();
    }

    public void I3(List list) {
        this.I0 = list;
        us2 us2Var = this.H0;
        if (us2Var != null) {
            us2Var.t(list);
        }
    }

    @Override // defpackage.pb, androidx.fragment.app.Fragment
    public void J1() {
        m6.c(q3());
        super.J1();
    }

    public final void J3() {
        ri3 ri3VarX3 = x3(p3(q3().getText().toString()));
        D3(null);
        if (ri3VarX3.d() != 2) {
            if (ri3VarX3.g()) {
                E3(ri3VarX3.c(), ri3VarX3.e());
                return;
            } else {
                G3(ri3VarX3.e());
                return;
            }
        }
        int i = this.N0;
        if (i != 0) {
            E3(i, ri3VarX3.e());
        } else {
            G3(ri3VarX3.e());
        }
    }

    public final void K3() {
        this.H0.s(this.E0.S());
    }

    @Override // androidx.fragment.app.Fragment
    public void P1(Bundle bundle) {
        super.P1(bundle);
        if (X0() == null || q3() != this.t0) {
            return;
        }
        bundle.putInt("active_search_engine", this.N0);
    }

    @Override // androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        A3(view);
        f0().g().h(Y0(), this.v0);
        this.v0.j(false);
        if (bundle == null || !bundle.containsKey("active_search_engine")) {
            s3(true);
        } else {
            u3();
            o3(bundle.getInt("active_search_engine"));
            F3(true, false);
        }
        q3().post(new Runnable() { // from class: ej3
            @Override // java.lang.Runnable
            public final void run() {
                m6.j(this.c.q3());
            }
        });
    }

    public final void o3(int i) {
        String str = (String) this.M0.get(Integer.valueOf(i));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.N0 = i;
        this.z0.setText(f53.j(str, 16));
        this.z0.setVisibility(0);
    }

    public final String p3(String str) {
        int iB;
        if (this.N0 == 0 && (iB = ns2.b(this.L0, str)) != 0) {
            int iE = f53.e(str);
            o3(iB);
            if (this.N0 != 0) {
                String strTrim = str.substring(iE).trim();
                si3 si3VarQ3 = q3();
                int selectionStart = si3VarQ3.getSelectionStart();
                int selectionEnd = si3VarQ3.getSelectionEnd();
                int iIndexOf = str.indexOf(strTrim, iE);
                si3VarQ3.setText(strTrim);
                if (selectionStart < 0 || selectionEnd < 0) {
                    si3VarQ3.setSelection(strTrim.length());
                    return strTrim;
                }
                si3VarQ3.setSelection(nr1.a(selectionStart - iIndexOf, 0, strTrim.length()), nr1.a(selectionEnd - iIndexOf, 0, strTrim.length()));
                return strTrim;
            }
        }
        return str;
    }

    public final si3 q3() {
        return this.t0.getVisibility() == 0 ? this.t0 : this.s0;
    }

    public final void r3(View view, eq3 eq3Var) {
        int i;
        boolean zI = t93.i(eq3Var, view);
        View view2 = (View) this.r0.getParent();
        fh1 fh1VarF = eq3Var.f(eq3.m.b() | eq3.m.g());
        char c2 = 1;
        boolean z = zI && this.t0.getVisibility() == 0;
        view2.setPadding(0, (!z || this.K0) ? 0 : fh1VarF.b, 0, (z && this.K0 && !eq3Var.j(eq3.m.c())) ? fh1VarF.d : 0);
        if (!zI) {
            this.r0.setPadding(0, 0, 0, 0);
            t93.g(eq3Var, true, view, null, null);
            if (t93.a && eq3Var.j(eq3.m.c())) {
                view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), 0);
                return;
            }
            return;
        }
        if (fh1.e.equals(fh1VarF)) {
            boolean z2 = this.K0;
            t93.g(eq3Var, false, view, z2 ? this.r0 : null, z2 ? null : this.r0);
            return;
        }
        if (Resources.getSystem().getConfiguration().orientation == 2) {
            view.setPadding(fh1VarF.a, 0, fh1VarF.c, 0);
            this.r0.setPadding(0, 0, 0, 0);
            return;
        }
        vj0 vj0VarE = eq3Var.e();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (vj0VarE == null || measuredWidth <= 0 || measuredHeight <= 0) {
            view.setPadding(0, 0, 0, 0);
            return;
        }
        fh1 fh1VarF2 = eq3Var.f(eq3.m.c());
        List<Rect> listA = vj0VarE.a();
        int[] iArr = new int[4];
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
        int[] iArr2 = {0, 0, 0, 0};
        int iF = sn3.f(view.getContext(), 16.0f);
        for (Rect rect : listA) {
            int i2 = rect.top;
            if (i2 <= iF) {
                int i3 = rect.left;
                int i4 = iF * 2;
                int i5 = rect.right;
                if (i3 < i4) {
                    iArr[0] = Math.max(iArr[0], i5);
                } else if (i5 >= measuredWidth - i4) {
                    iArr[2] = Math.max(iArr[2], measuredWidth - i3);
                } else {
                    iArr[c2] = Math.max(iArr[c2], rect.bottom);
                }
            } else {
                if (fh1VarF2.d <= 0 && (i = rect.bottom) >= measuredHeight - iF) {
                    int i6 = rect.left;
                    int i7 = iF * 2;
                    int i8 = rect.right;
                    if (i6 < i7) {
                        iArr2[0] = Math.max(iArr2[0], i8);
                    } else if (i8 >= measuredWidth - i7) {
                        iArr2[2] = Math.max(iArr2[2], measuredWidth - i6);
                    } else {
                        iArr2[3] = Math.max(iArr2[3], i - i2);
                    }
                }
                c2 = 1;
            }
            c2 = 1;
        }
        boolean z3 = this.K0;
        LinearLayout linearLayout = this.r0;
        if (z3) {
            linearLayout.setPadding(iArr[0], iArr[1], iArr[2], iArr[3]);
        } else {
            linearLayout.setPadding(iArr2[0], iArr2[1], iArr2[2], iArr2[3]);
        }
        view.setPadding(0, 0, 0, 0);
    }

    public final void s3(boolean z) {
        this.u0 = ((ax1) ki2.a(this.s0).C(new n71() { // from class: fj3
            @Override // defpackage.n71
            public final Object apply(Object obj) {
                return this.c.B3((CharSequence) obj);
            }
        }).j().G(z ? 0L : 1L).h(200L, TimeUnit.MILLISECONDS).K(new n71() { // from class: gj3
            @Override // defpackage.n71
            public final Object apply(Object obj) {
                return nj3.g3(this.c, (String) obj);
            }
        }).E(j4.b()).N(ji2.b(Y0(), Lifecycle.Event.ON_DESTROY))).a(new l20() { // from class: hj3
            @Override // defpackage.l20
            public final void accept(Object obj) {
                nj3.V2(this.c, (List) obj);
            }
        }, new c73());
    }

    @Override // androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        sg1.b(F()).w(this);
        this.H0.t(this.I0);
        K3();
        for (rw2 rw2Var : hs2.e(F())) {
            this.M0.put(Integer.valueOf(rw2Var.d()), rw2Var.g());
        }
        this.L0 = ns2.f(this.E0, this.M0.keySet());
    }

    public final void u3() {
        this.N0 = 0;
        this.z0.setText((CharSequence) null);
        this.z0.setVisibility(8);
    }

    public final ImageView v3(int i, int i2, int i3) {
        ImageView imageView = new ImageView(F());
        sn3.P(imageView, i3, i3);
        imageView.setBackgroundResource(mb2.e);
        ce3.n(imageView);
        imageView.setImageDrawable(i33.a(F(), i));
        imageView.setContentDescription(U0(i2));
        return imageView;
    }

    public final si3 w3(boolean z) {
        final si3 si3Var = new si3(F());
        si3Var.setBackgroundColor(0);
        od3.h(si3Var);
        si3Var.setHint(dc2.rc);
        si3Var.setInputType((z ? 131072 : 0) | 524289);
        si3Var.setSingleLine(!z);
        si3Var.setImeOptions(268435458);
        si3Var.setTextColor(xd3.u(F()));
        si3Var.setHintTextColor(si3Var.getCurrentTextColor());
        si3Var.setTextSize(0, s20.d(F(), kb2.J));
        if (Build.VERSION.SDK_INT >= 26) {
            si3Var.setImportantForAutofill(2);
            if (t0() != null && t0().getBoolean("incognito")) {
                si3Var.setImeOptions(si3Var.getImeOptions() | 16777216);
            }
        }
        if (z) {
            int iF = sn3.f(F(), 16.0f);
            si3Var.setPadding(iF, sn3.f(F(), this.K0 ? 6.0f : 12.0f), iF, iF);
            si3Var.setGravity(8388659);
            si3Var.setLineSpacing(si3Var.getLineSpacingExtra(), 1.2f);
        } else {
            si3Var.setGravity(16);
            si3Var.setSelectAllOnFocus(true);
            si3Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Integer.MAX_VALUE)});
        }
        ce3.o(si3Var);
        od3.d(si3Var);
        si3Var.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: yi3
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return nj3.h3(this.a, textView, i, keyEvent);
            }
        });
        si3Var.setOnDeleteAtStart(new Runnable() { // from class: zi3
            @Override // java.lang.Runnable
            public final void run() {
                nj3.Z2(this.c);
            }
        });
        si3Var.setOnKeyListener(new View.OnKeyListener() { // from class: aj3
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                return nj3.a3(this.a, si3Var, view, i, keyEvent);
            }
        });
        return si3Var;
    }

    @Override // androidx.fragment.app.Fragment
    public View x1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.K0 = (t0() == null || (t0().getInt("uiflags") & 1) == 0) ? false : true;
        int iD = s20.d(F(), kb2.N);
        int iD2 = s20.d(F(), kb2.M);
        FrameLayout frameLayout = new FrameLayout(F());
        this.q0 = frameLayout;
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.q0.setContentDescription(U0(dc2.U0));
        this.r0 = new LinearLayout(F());
        this.y0 = v3(mb2.O1, dc2.pc, iD2);
        this.z0 = new TextView(F());
        int iF = sn3.f(F(), 4.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 16;
        layoutParams.setMargins(iF, 0, iF, 0);
        sn3.P(this.z0, sn3.f(F(), 6.0f), sn3.f(F(), 2.0f));
        this.z0.setBackground(new yn0().i(xd3.u(F())).j(sn3.f(F(), 1.0f)).c(sn3.f(F(), 4.0f)).a());
        this.z0.setTextColor(xd3.u(F()));
        this.z0.setTextSize(0, xd3.A(F()));
        this.z0.setGravity(17);
        od3.d(this.z0);
        this.z0.setVisibility(8);
        this.w0 = v3(mb2.F, dc2.r1, iD2);
        this.x0 = v3(mb2.d0, dc2.J4, iD2);
        this.A0 = v3(mb2.y0, dc2.rc, iD2);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(F());
        horizontalScrollView.setFillViewport(true);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setHorizontalFadingEdgeEnabled(true);
        horizontalScrollView.setFadingEdgeLength(sn3.f(F(), 12.0f));
        ce3.g(horizontalScrollView);
        si3 si3VarW3 = w3(false);
        this.s0 = si3VarW3;
        horizontalScrollView.addView(si3VarW3, new FrameLayout.LayoutParams(-2, iD));
        si3 si3VarW4 = w3(true);
        this.t0 = si3VarW4;
        si3VarW4.setId(ub2.E);
        this.t0.setSaveEnabled(false);
        this.t0.setVisibility(8);
        RecyclerView recyclerView = new RecyclerView(F());
        this.B0 = recyclerView;
        recyclerView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2, 1.0f));
        ce3.e(this.B0);
        this.B0.setScrollBarSize(s20.d(F(), kb2.l));
        this.B0.setVerticalScrollBarEnabled(true);
        RecyclerView recyclerView2 = this.B0;
        sn3.R(recyclerView2, s20.e(recyclerView2.getContext(), ib2.h));
        this.B0.setFadingEdgeLength(sn3.f(F(), 32.0f));
        this.B0.setVerticalFadingEdgeEnabled(true);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.B0.getContext());
        linearLayoutManager.E2(!this.K0);
        linearLayoutManager.D2(!this.K0);
        this.B0.setLayoutManager(linearLayoutManager);
        this.B0.setItemAnimator(new d());
        this.r0.addView(this.y0, iD, iD);
        this.r0.addView(this.z0, layoutParams);
        this.r0.addView(horizontalScrollView, new LinearLayout.LayoutParams(0, iD, 1.0f));
        this.r0.addView(this.w0, iD, iD);
        this.r0.addView(this.x0, iD, iD);
        this.r0.addView(this.A0, iD, iD);
        b bVar = new b(F(), iD, sn3.f(F(), 72.0f));
        bVar.setOrientation(1);
        bVar.addView(this.r0, -1, -2);
        bVar.addView(this.B0, this.K0 ? 1 : 0);
        bVar.addView(this.t0, this.K0 ? 1 : 0, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        int iF2 = sn3.f(F(), 16.0f);
        xd3.s(bVar, xd3.b(F()), iF2, iF2);
        if (Build.VERSION.SDK_INT < 31) {
            bVar.setClipToOutline(true);
        }
        bVar.setClickable(true);
        bVar.setImportantForAccessibility(2);
        this.q0.addView(bVar, new FrameLayout.LayoutParams(-1, -2, this.K0 ? 48 : 80));
        return this.q0;
    }

    public final ri3 x3(String str) {
        if (str == null) {
            str = "";
        }
        String strA = lr1.a(str);
        if (strA != null) {
            return ri3.a(str, strA);
        }
        return (this.N0 == 0 || str.isEmpty()) ? ri3.h(str) : ri3.b(str, this.N0);
    }

    public final String z3(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str3)) {
            this.G0 = true;
            return str3;
        }
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        if (TextUtils.isEmpty(str) || to3.k(F(), str)) {
            return "";
        }
        String strU0 = sg1.j().U0();
        pi3 pi3Var = pi3.a;
        String strH = pi3Var.h(str, strU0);
        return TextUtils.isEmpty(strH) ? pi3Var.g(str) : strH;
    }
}
