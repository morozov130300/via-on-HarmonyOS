package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.h;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.k;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.io.BufferedWriter;
import java.io.OutputStreamWriter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class i60 extends pb {
    public static final int A0 = ub2.r;
    public x40 o0;
    public RecyclerView p0;
    public st1 q0;
    public RecyclerView r0;
    public st1 s0;
    public EditText t0;
    public ImageView u0;
    public TextView v0;
    public TextView w0;
    public int y0;
    public int x0 = 1;
    public final ec0 z0 = new ec0(this, "text/plain");

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends xc0 {
        public a() {
        }

        public static /* synthetic */ void b(a aVar, WeakReference weakReference) {
            aVar.getClass();
            View view = (View) weakReference.get();
            if (view == null) {
                return;
            }
            i60.this.z3(view);
        }

        @Override // defpackage.xc0
        public void a(View view) {
            m6.c(i60.this.t0);
            final WeakReference weakReference = new WeakReference(view);
            view.postDelayed(new Runnable() { // from class: h60
                @Override // java.lang.Runnable
                public final void run() {
                    i60.a.b(this.c, weakReference);
                }
            }, 30L);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b extends RecyclerView {
        public b(Context context) {
            super(context);
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            getParent().requestDisallowInterceptTouchEvent(true);
            return super.dispatchTouchEvent(motionEvent);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c extends LinearLayoutManager {
        public c(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o
        public boolean s1(RecyclerView recyclerView, View view, Rect rect, boolean z) {
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o
        public boolean t1(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class d extends xc0 {
        public d() {
        }

        @Override // defpackage.xc0
        public void a(View view) {
            boolean zR0 = i60.this.o0.r0();
            i60 i60Var = i60.this;
            if (zR0) {
                i60Var.o0.F0();
                return;
            }
            i60.this.o0.z0(i60Var.t0.getText().toString(), new WeakReference(i60.this.F()));
            i60.this.t0.setText("");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class e implements View.OnFocusChangeListener {
        public e() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z) {
            i60.this.u0.setVisibility((z || i60.this.o0.r0()) ? 0 : 8);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class f implements FragmentManager.m {
        public f() {
        }

        @Override // androidx.fragment.app.FragmentManager.m
        public /* synthetic */ void a(Fragment fragment, boolean z) {
            r51.b(this, fragment, z);
        }

        @Override // androidx.fragment.app.FragmentManager.m
        public /* synthetic */ void e(Fragment fragment, boolean z) {
            r51.d(this, fragment, z);
        }

        @Override // androidx.fragment.app.FragmentManager.m
        public /* synthetic */ void g() {
            r51.a(this);
        }

        @Override // androidx.fragment.app.FragmentManager.m
        public /* synthetic */ void h(v9 v9Var) {
            r51.c(this, v9Var);
        }

        @Override // androidx.fragment.app.FragmentManager.m
        public void onBackStackChanged() {
            i60.this.o0.D0(i60.this.u0().u0() == 0);
        }
    }

    public static /* synthetic */ void Q2(i60 i60Var, int i, List list, View view, int i2, long j) {
        i60Var.getClass();
        if (i2 == i) {
            return;
        }
        String str = (String) list.get(i2);
        i60Var.o0.B0(str);
        i60Var.o0.E0(str, mb2.H);
    }

    public static /* synthetic */ boolean R2(i60 i60Var, View view, int i, g50 g50Var) {
        i60Var.B3(g50Var, view);
        return true;
    }

    public static /* synthetic */ void T2(i60 i60Var, View view, View view2, int i, long j) {
        if (j == 1) {
            i60Var.s3(view);
            return;
        }
        if (j == 3) {
            i60Var.A3(view);
        } else if (j == 2) {
            i60Var.v3();
        } else {
            i60Var.getClass();
        }
    }

    public static /* synthetic */ void W2(i60 i60Var, Boolean bool) {
        if (bool == null) {
            i60Var.getClass();
        } else {
            i60Var.E3(bool.booleanValue());
            i60Var.u0.setVisibility((bool.booleanValue() || i60Var.t0.hasFocus()) ? 0 : 8);
        }
    }

    public static /* synthetic */ void Z2(i60 i60Var, Integer num) {
        i60Var.getClass();
        if (num.intValue() != 1) {
            return;
        }
        if (i60Var.u0().u0() > 0) {
            i60Var.u0().e1();
        } else {
            i60Var.o0.K();
        }
    }

    public static /* synthetic */ void b3(i60 i60Var, View view, d30 d30Var, int i) {
        i60Var.o0.A0(null);
        i60Var.o0.v0();
    }

    public static /* synthetic */ void c3(i60 i60Var, View view, l60.a aVar, CharSequence charSequence, js1 js1Var) {
        i60Var.getClass();
        int iA = aVar.a();
        if (iA == al3.n) {
            i60Var.t3(js1Var);
        } else if (iA == al3.o) {
            i60Var.y3(js1Var);
        } else if (iA == al3.p) {
            i60Var.u3(view, js1Var);
        }
    }

    public static /* synthetic */ void f3(i60 i60Var, String str, Boolean bool) {
        i60Var.getClass();
        if (bool.booleanValue()) {
            if (str != null) {
                ab2.l(i60Var.F(), dc2.P8, i60Var.V0(dc2.S4, str));
            } else {
                i60Var.o0.E0(i60Var.U0(dc2.V2), mb2.e0);
            }
        }
    }

    public static /* synthetic */ void g3(i60 i60Var, View view, l60.a aVar, CharSequence charSequence, js1 js1Var) {
        i60Var.getClass();
        int iA = aVar.a();
        if (iA == i50.n) {
            i60Var.t3(js1Var);
        } else if (iA == i50.o) {
            i60Var.y3(js1Var);
        } else if (iA == i50.p) {
            i60Var.u3(view, js1Var);
        }
    }

    public static /* synthetic */ void i3(final i60 i60Var, List list) {
        i60Var.C3(list);
        i60Var.p0.post(new Runnable() { // from class: p50
            @Override // java.lang.Runnable
            public final void run() {
                i60 i60Var2 = this.c;
                i60Var2.p0.q1(i60Var2.q0.g() - 1);
            }
        });
    }

    public static /* synthetic */ Boolean k3(i60 i60Var, Uri uri, String str) {
        i60Var.getClass();
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(q01.l(i60Var.F(), uri)));
            try {
                bufferedWriter.write(str);
                Boolean bool = Boolean.TRUE;
                bufferedWriter.close();
                return bool;
            } catch (Throwable th) {
                try {
                    bufferedWriter.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception e2) {
            he3.b(e2);
            return Boolean.FALSE;
        }
    }

    public static /* synthetic */ void m3(i60 i60Var, View view, int i, e70 e70Var) {
        i60Var.getClass();
        if (e70Var.b()) {
            return;
        }
        i60Var.o0.C0(e70Var.a().d());
    }

    public static /* synthetic */ void n3(i60 i60Var, Integer num) {
        if (num == null) {
            i60Var.getClass();
        } else {
            i60Var.q0.n(num.intValue(), "");
        }
    }

    private void x3() {
        this.o0.m0().g(Y0(), new fx1() { // from class: g60
            @Override // defpackage.fx1
            public final void a(Object obj) {
                i60.n3(this.a, (Integer) obj);
            }
        });
        this.o0.j0().g(Y0(), new fx1() { // from class: k50
            @Override // defpackage.fx1
            public final void a(Object obj) {
                i60 i60Var = this.a;
                g70 g70Var = (g70) obj;
                i60Var.v0.setText(g70Var == null ? i60Var.U0(dc2.z8) : f53.n(g70Var.d(), i60Var.U0(dc2.z8)));
            }
        });
        this.o0.c0().g(Y0(), new fx1() { // from class: l50
            @Override // defpackage.fx1
            public final void a(Object obj) {
                i60.i3(this.a, (List) obj);
            }
        });
        this.o0.b0().g(Y0(), new fx1() { // from class: m50
            @Override // defpackage.fx1
            public final void a(Object obj) {
                i60.W2(this.a, (Boolean) obj);
            }
        });
        this.o0.f0().g(Y0(), new fx1() { // from class: n50
            @Override // defpackage.fx1
            public final void a(Object obj) {
                this.a.D3((List) obj);
            }
        });
        this.o0.T().g(Y0(), new fx1() { // from class: o50
            @Override // defpackage.fx1
            public final void a(Object obj) {
                i60.Z2(this.a, (Integer) obj);
            }
        });
    }

    public final void A3(View view) {
        final List listS = this.o0.S();
        if (listS == null || listS.isEmpty()) {
            this.o0.L(1);
        } else {
            if (listS.size() == 1) {
                return;
            }
            String strU = this.o0.U();
            final int iIndexOf = strU == null ? -1 : listS.indexOf(strU);
            com.tuyafeng.support.dialog.a.m(F()).k0(dc2.Hc).j0((String[]) listS.toArray(new String[0]), iIndexOf, new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: v50
                @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
                public final void a(View view2, int i, long j) {
                    i60.Q2(this.a, iIndexOf, listS, view2, i, j);
                }
            }).r0(view);
        }
    }

    public final void B3(final js1 js1Var, final View view) {
        gs1.c(F()).b(new ds1(1, U0(dc2.v2)), new View.OnClickListener() { // from class: d60
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.t3(js1Var);
            }
        }).b(new ds1(2, U0(dc2.Ja)), new View.OnClickListener() { // from class: e60
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.y3(js1Var);
            }
        }).b(new ds1(3, U0(dc2.d3), true), new View.OnClickListener() { // from class: f60
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.u3(view, js1Var);
            }
        }).d(view);
    }

    public final void C3(List list) {
        boolean z = list.isEmpty() == (this.q0.g() > 0);
        if (!z && !list.isEmpty() && this.q0.g() > 0) {
            boolean zEquals = ((js1) list.get(0)).getId().equals(((js1) this.q0.H().get(0)).getId());
            boolean z2 = !zEquals;
            if (zEquals) {
                this.x0++;
            }
            z = z2;
        }
        st1 st1Var = this.q0;
        if (z) {
            st1Var.M(list);
            this.q0.l();
        } else {
            androidx.recyclerview.widget.e.C0016e c0016eB = androidx.recyclerview.widget.e.b(new ks1(st1Var.H(), list));
            this.q0.M(list);
            c0016eB.c(this.q0);
        }
        this.w0.setVisibility(list.isEmpty() ? 0 : 8);
    }

    public final void D3(List list) {
        ArrayList arrayList = new ArrayList();
        if (this.q0.g() <= 0 && this.o0.q0()) {
            arrayList.add(this.o0.R().e());
        }
        arrayList.addAll(list);
        boolean z = arrayList.isEmpty() != (this.s0.g() == 0);
        if (!z) {
            z = this.x0 == this.y0;
        }
        this.y0 = this.x0;
        st1 st1Var = this.s0;
        if (z) {
            st1Var.M(arrayList);
            this.s0.l();
        } else {
            androidx.recyclerview.widget.e.C0016e c0016eB = androidx.recyclerview.widget.e.b(new s60(st1Var.H(), arrayList));
            this.s0.M(arrayList);
            c0016eB.c(this.s0);
        }
        this.r0.setVisibility(arrayList.isEmpty() ? 8 : 0);
    }

    public final void E3(boolean z) {
        ImageView imageView = this.u0;
        if (!z) {
            imageView.setImageDrawable(i33.a(F(), mb2.Q1));
            this.u0.setContentDescription(U0(dc2.Jc));
            sn3.K(this.u0, new yn0().e(1).g(xd3.m(F())).h(xd3.n(F())).a());
        } else {
            imageView.setImageDrawable(i33.a(F(), mb2.a2));
            this.u0.setContentDescription(U0(dc2.Od));
            int iF = xd3.f(F());
            sn3.K(this.u0, new yn0().e(1).g(iF).h(iF).a());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        List list = Collections.EMPTY_LIST;
        this.s0 = new st1(list);
        e30 e30Var = new e30();
        e30Var.w(new e30.b() { // from class: j50
            @Override // e30.b
            public final void a(View view2, d30 d30Var, int i) {
                i60.b3(this.a, view2, d30Var, i);
            }
        });
        this.s0.L(d30.class, e30Var);
        f70 f70Var = new f70();
        f70Var.q(new gz1() { // from class: u50
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                i60.m3(this.a, view2, i, (e70) obj);
            }
        });
        this.s0.L(e70.class, f70Var);
        this.r0.setLayoutManager(new LinearLayoutManager(F(), 0, false));
        this.r0.setItemAnimator(new androidx.recyclerview.widget.d());
        ce3.e(this.r0);
        this.r0.k(new y33(0, sn3.f(F(), 4.0f)));
        this.r0.setAdapter(this.s0);
        this.q0 = new st1(list);
        al3 al3Var = new al3();
        al3Var.x(new bz1() { // from class: z50
            @Override // defpackage.bz1
            public final void a(View view2, l60.a aVar, CharSequence charSequence, js1 js1Var) {
                i60.c3(this.a, view2, aVar, charSequence, js1Var);
            }
        });
        this.q0.L(yk3.class, al3Var);
        i50 i50Var = new i50();
        i50Var.B(new bz1() { // from class: a60
            @Override // defpackage.bz1
            public final void a(View view2, l60.a aVar, CharSequence charSequence, js1 js1Var) {
                i60.g3(this.a, view2, aVar, charSequence, js1Var);
            }
        });
        i50Var.r(new hz1() { // from class: b60
            @Override // defpackage.hz1
            public final boolean a(View view2, int i, Object obj) {
                return i60.R2(this.a, view2, i, (g50) obj);
            }
        });
        this.q0.L(g50.class, i50Var);
        c cVar = new c(F());
        cVar.E2(true);
        this.p0.setLayoutManager(cVar);
        this.p0.setItemAnimator(new androidx.recyclerview.widget.d());
        this.p0.setAdapter(this.q0);
        this.u0.setOnClickListener(new d());
        this.t0.setOnFocusChangeListener(new e());
        u0().m(new f());
        x3();
    }

    public final void s3(View view) {
        com.tuyafeng.support.dialog.a.m(F()).k0(dc2.p1).I(Collections.singletonList(new ds1(0, U0(dc2.h2), true)), new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: t50
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view2, int i, long j) {
                this.a.o0.M();
            }
        }).r0(view);
    }

    @Override // androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        this.o0 = (x40) new k(x2(), sg1.n()).a(x40.class);
    }

    public final void t3(js1 js1Var) {
        ((as1) this.o0.a0(js1Var.getId()).l(tk2.c()).l(j4.b()).q(ji2.a(Y0()))).a(new l20() { // from class: s50
            @Override // defpackage.l20
            public final void accept(Object obj) {
                ab2.b(this.c.F(), (String) obj, dc2.D2);
            }
        }, new qx2());
    }

    public final void u3(View view, final js1 js1Var) {
        CharSequence charSequenceI = f53.i(js1Var.a(), 50);
        mj0.e(view, charSequenceI != null ? charSequenceI.toString().replace("\n", " ") : "", new Runnable() { // from class: q50
            @Override // java.lang.Runnable
            public final void run() {
                this.c.o0.N(js1Var.getId());
            }
        });
    }

    public final void v3() {
        this.z0.d(f53.n(this.v0.getText().toString(), U0(dc2.rf)) + "_" + ro1.d() + ".txt", new ec0.a() { // from class: w50
            @Override // ec0.a
            public final void a(Uri uri, String str) {
                this.a.w3(uri, str);
            }
        });
    }

    public final void w3(final Uri uri, final String str) {
        if (uri == null) {
            return;
        }
        ((as1) this.o0.Q().k(new n71() { // from class: x50
            @Override // defpackage.n71
            public final Object apply(Object obj) {
                return i60.k3(this.c, uri, (String) obj);
            }
        }).o(tk2.c()).l(j4.b()).q(ji2.b(this, Lifecycle.Event.ON_DESTROY))).a(new l20() { // from class: y50
            @Override // defpackage.l20
            public final void accept(Object obj) {
                i60.f3(this.c, str, (Boolean) obj);
            }
        }, new qx2());
    }

    @Override // androidx.fragment.app.Fragment
    public View x1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        RelativeLayout relativeLayout = new RelativeLayout(F());
        relativeLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        relativeLayout.setId(A0);
        int iD = s20.d(F(), kb2.e);
        int iD2 = s20.d(F(), kb2.d);
        int iD3 = s20.d(F(), kb2.c);
        LinearLayout linearLayout = new LinearLayout(F());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = sn3.f(F(), 7.0f);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setId(ub2.t);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(F());
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iD, iD2);
        layoutParams2.setMarginStart(sn3.f(F(), 3.0f));
        imageView.setLayoutParams(layoutParams2);
        sn3.P(imageView, 0, iD3);
        imageView.setBackgroundResource(mb2.c);
        imageView.setContentDescription(U0(dc2.ze));
        ce3.n(imageView);
        imageView.setImageDrawable(i33.a(F(), mb2.f2));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: c60
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.o0.y0(0);
            }
        });
        this.v0 = new TextView(F());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams3.gravity = 16;
        layoutParams3.setMarginEnd(sn3.f(F(), 16.0f));
        this.v0.setLayoutParams(layoutParams3);
        od3.l(this.v0);
        od3.m(this.v0, xd3.x(F()));
        this.v0.setSingleLine();
        this.v0.setEllipsize(TextUtils.TruncateAt.END);
        this.v0.setText(dc2.z8);
        this.v0.setTypeface(Typeface.DEFAULT_BOLD);
        od3.d(this.v0);
        ImageView imageView2 = new ImageView(F());
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(iD, iD2);
        layoutParams4.setMarginEnd(sn3.f(F(), 3.0f));
        imageView2.setLayoutParams(layoutParams4);
        sn3.P(imageView2, iD3, iD3);
        imageView2.setBackgroundResource(mb2.c);
        imageView2.setContentDescription(U0(dc2.m8));
        ce3.n(imageView2);
        imageView2.setImageDrawable(i33.a(F(), mb2.l1));
        imageView2.setOnClickListener(new a());
        this.p0 = new RecyclerView(F());
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams5.addRule(3, ub2.t);
        layoutParams5.addRule(2, ub2.s);
        this.p0.setLayoutParams(layoutParams5);
        ce3.g(this.p0);
        ce3.e(this.p0);
        this.w0 = new TextView(F());
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.addRule(13);
        this.w0.setLayoutParams(layoutParams6);
        this.w0.setTextColor(xd3.v(F()));
        od3.m(this.w0, xd3.y(F()));
        ce3.f(this.w0);
        od3.d(this.w0);
        this.r0 = new b(F());
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, sn3.f(F(), 32.0f));
        layoutParams7.addRule(2, ub2.q);
        layoutParams7.topMargin = sn3.f(F(), 8.0f);
        this.r0.setLayoutParams(layoutParams7);
        this.r0.setId(ub2.s);
        sn3.P(this.r0, sn3.f(F(), 12.0f), 0);
        this.r0.setClipToPadding(false);
        LinearLayout linearLayout2 = new LinearLayout(F());
        int iF = sn3.f(F(), 16.0f);
        int iF2 = sn3.f(F(), 8.0f);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams8.addRule(12);
        layoutParams8.setMargins(iF, iF2, iF, iF2);
        linearLayout2.setLayoutParams(layoutParams8);
        linearLayout2.setId(ub2.q);
        linearLayout2.setBackground(new yn0().j(sn3.f(F(), 2.0f)).i(s20.b(F(), ib2.e)).c(xd3.e(F())).a());
        linearLayout2.setOrientation(0);
        this.t0 = new EditText(F());
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams9.gravity = 16;
        this.t0.setLayoutParams(layoutParams9);
        this.t0.setBackgroundColor(0);
        sn3.P(this.t0, sn3.f(F(), 12.0f), sn3.f(F(), 9.0f));
        od3.h(this.t0);
        this.t0.setInputType(131073);
        this.t0.setMaxLines(5);
        this.t0.setMinLines(1);
        this.t0.setGravity(48);
        this.t0.setHint(dc2.Y7);
        od3.l(this.t0);
        od3.m(this.t0, xd3.w(F()));
        this.u0 = new ImageView(F());
        int iF3 = sn3.f(F(), 32.0f);
        int iF4 = sn3.f(F(), 4.0f);
        LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(iF3, iF3);
        layoutParams10.gravity = 80;
        layoutParams10.setMarginEnd(iF4);
        layoutParams10.topMargin = iF4;
        layoutParams10.bottomMargin = iF4;
        this.u0.setLayoutParams(layoutParams10);
        sn3.P(this.u0, sn3.f(F(), 6.0f), 0);
        this.u0.setVisibility(8);
        ce3.m(this.u0, -1);
        linearLayout.addView(imageView);
        linearLayout.addView(this.v0);
        linearLayout.addView(imageView2);
        linearLayout2.addView(this.t0);
        linearLayout2.addView(this.u0);
        relativeLayout.addView(linearLayout);
        relativeLayout.addView(this.p0);
        relativeLayout.addView(this.w0);
        relativeLayout.addView(this.r0);
        relativeLayout.addView(linearLayout2);
        E3(false);
        return relativeLayout;
    }

    public final void y3(js1 js1Var) {
        this.o0.D0(false);
        h hVarQ = u0().q();
        int i = bb2.c;
        int i2 = bb2.g;
        hVarQ.v(i, i2, i2, bb2.f).c(A0, f50.class, f50.W2(js1Var.getId()), null).g(null).i();
    }

    public final void z3(final View view) {
        if (this.q0.g() <= 0) {
            A3(view);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ds1(3, f53.n(this.o0.U(), U0(dc2.Hc))));
        arrayList.add(new ds1(2, U0(dc2.W4)));
        arrayList.add(new ds1(1, U0(dc2.p1), true));
        com.tuyafeng.support.dialog.a.m(F()).I(arrayList, new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: r50
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view2, int i, long j) {
                i60.T2(this.a, view, view2, i, j);
            }
        }).r0(view);
    }
}
