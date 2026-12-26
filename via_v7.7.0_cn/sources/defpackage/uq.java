package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tuyafeng.wormhole.UserAgentPreset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class uq extends ob {
    public RecyclerView J0;
    public z93 K0;
    public ImageView L0;
    public ImageView M0;
    public st1 N0;
    public r82 O0;
    public int R0;
    public boolean S0;
    public int E0 = -1;
    public int F0 = 80;
    public final List G0 = new ArrayList();
    public String H0 = null;
    public String I0 = null;
    public int P0 = 0;
    public int Q0 = 0;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements xd.d {
        public a() {
        }

        @Override // xd.d
        public void a(int i) {
            uq.this.K0.setCurrentIndex((int) Math.ceil(((double) i) / ((double) (uq.this.R0 * 5))));
        }

        @Override // xd.d
        public void b(int i) {
            uq.this.K0.setCurrentIndex((int) Math.ceil(((double) i) / ((double) (uq.this.R0 * 5))));
        }
    }

    public static /* synthetic */ boolean h3(uq uqVar, Dialog dialog, View view, int i, oq oqVar) {
        uqVar.getClass();
        uqVar.u3(dialog, oqVar.c(), (oqVar.e() ? 0 : 4) | 2);
        return true;
    }

    public static /* synthetic */ void i3(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int width = view.getWidth() % 5;
        if (view.getPaddingEnd() != width) {
            view.setPaddingRelative(view.getPaddingStart(), view.getPaddingTop(), width, view.getPaddingBottom());
        }
    }

    public static /* synthetic */ void j3(uq uqVar, Dialog dialog, View view, int i, oq oqVar) {
        uqVar.getClass();
        if (oqVar.c() != 9) {
            uqVar.u3(dialog, oqVar.c(), (oqVar.e() ? 0 : 4) | 1);
            return;
        }
        int iB2 = uqVar.J0.getLayoutManager() instanceof GridLayoutManager ? ((GridLayoutManager) uqVar.J0.getLayoutManager()).b2() : -1;
        if (iB2 == -1 || uqVar.N0.g() <= uqVar.R0 * 5) {
            return;
        }
        int currentIndex = uqVar.K0.getCurrentIndex() + 1;
        int i2 = iB2 + (uqVar.R0 * 5);
        if (i2 >= uqVar.N0.g()) {
            i2 = 0;
            currentIndex = 0;
        }
        uqVar.J0.q1(i2);
        uqVar.K0.setCurrentIndex(currentIndex);
        if (uqVar.W2() == null || uqVar.W2().getWindow() == null) {
            return;
        }
        sn3.x(uqVar.W2().getWindow().getDecorView(), (uqVar.F0 & 80) == 80);
    }

    public static uq s3(String str, String str2, int i, int i2) {
        Bundle bundle = new Bundle();
        uq uqVar = new uq();
        bundle.putString("title", str2);
        bundle.putString("url", str);
        bundle.putInt("width", i);
        bundle.putInt("gravity", i2);
        uqVar.D2(bundle);
        return uqVar;
    }

    @Override // defpackage.ob, androidx.fragment.app.Fragment
    public void O1() {
        Window window;
        super.O1();
        Dialog dialogW2 = W2();
        if (dialogW2 == null || (window = dialogW2.getWindow()) == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = this.E0;
        attributes.height = -2;
        int i = this.F0;
        attributes.gravity = i;
        attributes.windowAnimations = (i & 48) == 48 ? fc2.h : fc2.g;
        window.setAttributes(attributes);
    }

    @Override // defpackage.ob, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        final Dialog dialogC3 = c3();
        this.M0.setOnClickListener(new View.OnClickListener() { // from class: pq
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                dialogC3.cancel();
            }
        });
        this.L0.setOnClickListener(new View.OnClickListener() { // from class: qq
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.u3(dialogC3, 21, 1);
            }
        });
        this.O0 = sg1.j();
        r3(this.J0.getContext());
        int i = this.G0.size() > 5 ? 2 : 1;
        this.R0 = i;
        w3(5, i);
        this.J0.setLayoutManager(new GridLayoutManager(F(), this.R0, 0, false));
        this.J0.setItemAnimator(null);
        this.J0.setHasFixedSize(true);
        ce3.e(this.J0);
        this.N0 = new st1(this.G0);
        wq wqVar = new wq();
        wqVar.q(new gz1() { // from class: rq
            @Override // defpackage.gz1
            public final void a(View view2, int i2, Object obj) {
                uq.j3(this.a, dialogC3, view2, i2, (oq) obj);
            }
        });
        wqVar.r(new hz1() { // from class: sq
            @Override // defpackage.hz1
            public final boolean a(View view2, int i2, Object obj) {
                return uq.h3(this.a, dialogC3, view2, i2, (oq) obj);
            }
        });
        this.N0.L(oq.class, wqVar);
        this.J0.setAdapter(this.N0);
        this.J0.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: tq
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                uq.i3(view2, i2, i3, i4, i5, i6, i7, i8, i9);
            }
        });
        int iCeil = (int) Math.ceil(((double) this.G0.size()) / ((double) (this.R0 * 5)));
        this.K0.setIndicatorItemCount(iCeil);
        this.K0.setCurrentIndex(0);
        if (iCeil > 1) {
            xd xdVar = new xd(1);
            xdVar.b(this.J0);
            xdVar.z(new a());
        }
    }

    public final List o3(List list, int i, int i2) {
        if (list == null || list.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        int size = list.size();
        int i3 = i * i2;
        int iCeil = (int) Math.ceil(((double) size) / ((double) i3));
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < iCeil; i4++) {
            for (int i5 = 0; i5 < i; i5++) {
                for (int i6 = 0; i6 < i2; i6++) {
                    int i7 = (i4 * i3) + i5 + (i6 * i);
                    arrayList.add(i7 >= size ? oq.f() : (oq) list.get(i7));
                }
            }
        }
        return arrayList;
    }

    public final oq p3(int i) {
        for (oq oqVar : this.G0) {
            if (oqVar.c() == i) {
                return oqVar;
            }
        }
        return null;
    }

    public final int q3(int i) {
        int size = this.G0.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (((oq) this.G0.get(i2)).c() == i) {
                return i2;
            }
        }
        return -1;
    }

    public final void r3(Context context) {
        this.G0.clear();
        int[] iArrO0 = this.O0.o0();
        HashSet hashSet = new HashSet();
        boolean z = false;
        for (int i : iArrO0) {
            if (hashSet.contains(Integer.valueOf(i))) {
                return;
            }
            hashSet.add(Integer.valueOf(i));
            this.G0.add(vq.a(context, i));
        }
        oq oqVarP3 = p3(1);
        if (oqVarP3 != null && this.O0.e()) {
            oqVarP3.i(i33.a(context, mb2.M));
            oqVarP3.j(U0(dc2.X2));
        }
        oq oqVarP4 = p3(5);
        if (oqVarP4 != null && this.O0.f2().s()) {
            oqVarP4.i(i33.a(context, mb2.c0));
            oqVarP4.j(U0(dc2.G4));
        }
        oq oqVarP5 = p3(7);
        if (oqVarP5 != null && sg1.d().a(this.H0) != null) {
            oqVarP5.i(i33.a(context, mb2.X));
            oqVarP5.j(U0(dc2.D0));
        }
        oq oqVarP6 = p3(40);
        if (oqVarP6 != null && sg1.f().a(this.H0) != null) {
            oqVarP6.i(i33.a(context, mb2.Y));
            oqVarP6.j(U0(dc2.d5));
        }
        oq oqVarP7 = p3(8);
        if (oqVarP7 != null && this.O0.f2().l()) {
            oqVarP7.i(i33.a(context, mb2.q1));
            oqVarP7.j(U0(dc2.j8));
        }
        oq oqVarP8 = p3(12);
        if (oqVarP8 != null) {
            oqVarP8.h(!sj3.a.m(this.H0));
        }
        oq oqVarP9 = p3(14);
        if (oqVarP9 != null) {
            oqVarP9.h(sj3.a.u(this.H0));
        }
        oq oqVarP10 = p3(15);
        if (oqVarP10 != null) {
            sj3 sj3Var = sj3.a;
            oqVarP10.h(sj3Var.u(this.H0) || sj3Var.m(this.H0));
        }
        oq oqVarP11 = p3(16);
        if (oqVarP11 != null && this.O0.E1()) {
            oqVarP11.i(i33.a(context, mb2.b0));
            oqVarP11.j(U0(dc2.F4));
        }
        oq oqVarP12 = p3(17);
        if (oqVarP12 != null) {
            so3 so3VarF2 = this.O0.f2();
            oqVarP12.j(U0(so3VarF2.r() ? dc2.A6 : !so3VarF2.q() ? dc2.B6 : dc2.C6));
        }
        sj3 sj3Var2 = sj3.a;
        g03 g03VarF = !to3.k(F(), this.H0) ? sg1.k().f(sj3Var2.f(this.H0), true) : null;
        boolean z2 = g03VarF != null && g03VarF.s();
        oq oqVarP13 = p3(19);
        if (oqVarP13 != null) {
            int iJ = (z2 && sj3Var2.u(this.H0) && g03VarF.j() != -1000) ? g03VarF.j() : this.O0.h0();
            if (iJ != UserAgentPreset.DEFAULT.getPresetId()) {
                String strD = tk3.d(F(), iJ);
                if (strD.isEmpty()) {
                    strD = U0(dc2.A);
                }
                oqVarP13.g(V0(dc2.v7, oqVarP13.d(), strD));
                oqVarP13.j(strD);
            }
        }
        oq oqVarP14 = p3(26);
        if (oqVarP14 != null) {
            oqVarP14.g(V0(z2 ? dc2.i7 : dc2.h7, U0(dc2.hd)));
        }
        oq oqVarP15 = p3(27);
        if (oqVarP15 != null) {
            oqVarP15.g(V0((sj3Var2.u(this.H0) && this.O0.f2().A() && !p13.a.b(this.H0) && kb3.c().b().B(this.H0)) ? dc2.i7 : dc2.h7, U0(dc2.Tc)));
        }
        oq oqVarP16 = p3(29);
        if (oqVarP16 != null) {
            oqVarP16.h(!sj3Var2.m(this.H0));
            int iB0 = this.O0.B0();
            if (z2) {
                iB0 = g03VarF.i(iB0);
            }
            if (oqVarP16.e() && iB0 != 100) {
                String str = iB0 + "%";
                oqVarP16.g(V0(dc2.v7, oqVarP16.d(), str));
                oqVarP16.j(str);
            }
        }
        oq oqVarP17 = p3(30);
        if (oqVarP17 != null) {
            boolean zA = x93.a(F());
            int iE0 = zA ? this.O0.e0() - 1 : 0;
            oqVarP17.h(zA);
            if (iE0 != 0) {
                oqVarP17.j(e00.c(F(), db2.f, iE0));
            }
        }
        oq oqVarP18 = p3(28);
        if (oqVarP18 != null && this.O0.f2().g()) {
            oqVarP18.i(i33.a(context, mb2.P));
            oqVarP18.j(U0(dc2.o3));
        }
        oq oqVarP19 = p3(32);
        if (oqVarP19 != null) {
            oqVarP19.h(!to3.k(F(), this.H0));
        }
        oq oqVarP20 = p3(23);
        if (oqVarP20 != null) {
            if (this.O0.f2().g() && this.O0.f2().t() && sj3Var2.u(this.H0)) {
                z = true;
            }
            oqVarP20.h(z);
        }
        oq oqVarP21 = p3(33);
        if (oqVarP21 != null) {
            oqVarP21.h(!to3.k(F(), this.H0));
        }
        oq oqVarP22 = p3(36);
        if (oqVarP22 != null) {
            oqVarP22.h(!to3.k(F(), this.H0));
            if (this.S0 && oqVarP22.e()) {
                oqVarP22.j(U0(dc2.m6));
            }
        }
        oq oqVarP23 = p3(37);
        if (oqVarP23 != null) {
            oqVarP23.h(!to3.k(F(), this.H0));
        }
        oq oqVarP24 = p3(38);
        if (oqVarP24 != null) {
            oqVarP24.h(true ^ to3.k(F(), this.H0));
        }
        oq oqVarP25 = p3(41);
        if (oqVarP25 != null) {
            oqVarP25.h(sj3Var2.u(this.H0));
        }
    }

    @Override // defpackage.ob, defpackage.gj0, androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        if (t0() != null) {
            this.E0 = t0().getInt("width", this.E0);
            this.F0 = t0().getInt("gravity", this.F0);
            this.H0 = t0().getString("url", this.H0);
            this.I0 = t0().getString("title", this.I0);
        }
    }

    public final void t3() {
        Bundle bundle = new Bundle();
        bundle.putInt("id", this.P0);
        bundle.putInt("flags", this.Q0);
        I0().y1("menu_result", bundle);
    }

    public final void u3(Dialog dialog, int i, int i2) {
        if (dialog.isShowing()) {
            this.P0 = i;
            this.Q0 = ((i == 36 && this.S0) ? 8 : 0) | i2;
            dialog.cancel();
        }
    }

    public void v3(int i) {
        this.S0 = i == 3;
        int iQ3 = q3(36);
        if (iQ3 < 0) {
            return;
        }
        oq oqVar = (oq) this.G0.get(iQ3);
        if (oqVar.e()) {
            oqVar.j(U0(this.S0 ? dc2.m6 : dc2.ab));
            this.N0.m(iQ3);
        }
    }

    public final void w3(int i, int i2) {
        List listO3 = o3(this.G0, i, i2);
        this.G0.clear();
        this.G0.addAll(listO3);
    }

    @Override // androidx.fragment.app.Fragment
    public View x1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        boolean z = (this.F0 & 48) == 48;
        LinearLayout linearLayout = new LinearLayout(F());
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        linearLayout.setOrientation(1);
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(F(), fc2.c);
        this.J0 = new RecyclerView(contextThemeWrapper);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.topMargin = sn3.f(contextThemeWrapper, 12.0f);
        this.J0.setLayoutParams(layoutParams);
        this.K0 = new z93(F());
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 81;
        layoutParams2.topMargin = sn3.f(F(), z ? 4.0f : 2.0f);
        layoutParams2.bottomMargin = sn3.f(F(), z ? 2.0f : 4.0f);
        this.K0.setLayoutParams(layoutParams2);
        LinearLayout linearLayout2 = new LinearLayout(F());
        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, s20.d(F(), kb2.b)));
        linearLayout2.setOrientation(0);
        int iD = s20.d(F(), kb2.a);
        ImageView imageView = new ImageView(F());
        this.L0 = imageView;
        sn3.P(imageView, iD, iD);
        this.L0.setBackgroundResource(mb2.c);
        this.L0.setImageDrawable(i33.a(F(), mb2.a0));
        this.L0.setContentDescription(U0(dc2.E4));
        ce3.n(this.L0);
        ImageView imageView2 = new ImageView(F());
        this.M0 = imageView2;
        sn3.P(imageView2, iD, iD);
        this.M0.setBackgroundResource(mb2.c);
        this.M0.setImageDrawable(i33.a(F(), mb2.e1));
        this.M0.setContentDescription(U0(dc2.U0));
        ce3.n(this.M0);
        linearLayout2.addView(new Space(F()), new LinearLayout.LayoutParams(0, -2, 3.0f));
        linearLayout2.addView(this.L0, new LinearLayout.LayoutParams(0, -1, 1.0f));
        linearLayout2.addView(this.M0, new LinearLayout.LayoutParams(0, -1, 1.0f));
        if (!z) {
            linearLayout.addView(this.J0);
            linearLayout.addView(this.K0);
            linearLayout.addView(linearLayout2);
            return linearLayout;
        }
        linearLayout.addView(linearLayout2);
        linearLayout.addView(this.K0);
        linearLayout.addView(this.J0);
        this.M0.setRotation(180.0f);
        return linearLayout;
    }

    @Override // androidx.fragment.app.Fragment
    public void y1() {
        t3();
        super.y1();
    }
}
