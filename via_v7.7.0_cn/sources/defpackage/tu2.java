package defpackage;

import android.R;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.k;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.e;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class tu2 extends pb {
    public np0 o0;
    public RecyclerView p0;
    public st1 q0;
    public TextView r0;
    public View s0;
    public ImageView t0;
    public EditText u0;
    public ImageView v0;
    public EditText w0;
    public TextView x0;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends xc0 {
        public a() {
        }

        @Override // defpackage.xc0
        public void a(View view) {
            tu2 tu2Var = tu2.this;
            tu2Var.k3(!tu2Var.j3());
        }
    }

    public static /* synthetic */ void T2(final tu2 tu2Var, av2 av2Var, final List list) {
        tu2Var.getClass();
        int size = list.size();
        tu2Var.x0.setVisibility(size == 0 ? 0 : 8);
        tu2Var.p0.setVisibility(size != 0 ? 0 : 8);
        final int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (((yu2) list.get(i)).c()) {
                break;
            } else {
                i++;
            }
        }
        e.C0016e c0016eB = e.b(new pi(tu2Var.q0.H(), list));
        tu2Var.q0.M(list);
        boolean zW = av2Var.w(!tu2Var.o0.L());
        av2Var.t(size);
        c0016eB.c(tu2Var.q0);
        if (zW) {
            tu2Var.q0.r(0, size, Boolean.TRUE);
        }
        if (!tu2Var.o0.y() || i < 0) {
            return;
        }
        tu2Var.p0.post(new Runnable() { // from class: gu2
            @Override // java.lang.Runnable
            public final void run() {
                tu2.X2(this.c, list, i);
            }
        });
    }

    public static /* synthetic */ boolean U2(tu2 tu2Var, View view, int i, KeyEvent keyEvent) {
        if (i == 66) {
            tu2Var.g3();
            return true;
        }
        tu2Var.getClass();
        return false;
    }

    public static /* synthetic */ void W2(tu2 tu2Var, View view) {
        if (tu2Var.s0.getVisibility() == 0) {
            tu2Var.h3();
        }
        tu2Var.o0.V(0);
    }

    public static /* synthetic */ void X2(tu2 tu2Var, List list, int i) {
        if (tu2Var.q0.H() == list) {
            tu2Var.p0.q1(i);
        }
    }

    public static /* synthetic */ void c3(tu2 tu2Var, Integer num) {
        tu2Var.getClass();
        if (num.intValue() == 0 && tu2Var.j3()) {
            tu2Var.k3(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j3() {
        return this.w0.getVisibility() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k3(boolean z) {
        if (i3()) {
            h3();
        }
        if (z) {
            nm3.c(this.r0).a(0.0f).d(100L).i(new Runnable() { // from class: hu2
                @Override // java.lang.Runnable
                public final void run() {
                    this.c.r0.setVisibility(8);
                }
            }).f();
            nm3.c(this.v0).a(0.0f).d(100L).i(new Runnable() { // from class: iu2
                @Override // java.lang.Runnable
                public final void run() {
                    this.c.v0.setVisibility(8);
                }
            }).f();
            this.w0.setAlpha(0.0f);
            this.w0.setVisibility(0);
            nm3.c(this.w0).a(1.0f).d(100L).f();
            nm3.c(this.t0).c(45.0f).d(80L).f();
            this.w0.requestFocus();
            m6.j(this.w0);
            return;
        }
        this.w0.setText("");
        m6.c(this.w0);
        this.r0.setVisibility(0);
        nm3.c(this.r0).a(1.0f).d(100L).f();
        this.v0.setVisibility(0);
        nm3.c(this.v0).a(1.0f).d(100L).f();
        nm3.c(this.w0).a(0.0f).d(100L).i(new Runnable() { // from class: ju2
            @Override // java.lang.Runnable
            public final void run() {
                this.c.w0.setVisibility(8);
            }
        }).f();
        nm3.c(this.t0).c(0.0f).d(80L).f();
    }

    @Override // androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        od3.f(view);
        this.x0 = (TextView) view.findViewById(ub2.Z1);
        ImageView imageView = (ImageView) view.findViewById(ub2.h0);
        imageView.setImageDrawable(i33.a(F(), mb2.u));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: eu2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                tu2.W2(this.a, view2);
            }
        });
        this.r0 = (TextView) view.findViewById(ub2.w2);
        ImageView imageView2 = (ImageView) view.findViewById(ub2.s0);
        this.t0 = imageView2;
        imageView2.setImageDrawable(i33.a(F(), mb2.l));
        this.t0.setOnClickListener(new View.OnClickListener() { // from class: ku2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.m3();
            }
        });
        EditText editText = (EditText) view.findViewById(ub2.x);
        this.u0 = editText;
        editText.setOnKeyListener(new View.OnKeyListener() { // from class: lu2
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                return tu2.U2(this.a, view2, i, keyEvent);
            }
        });
        this.s0 = view.findViewById(ub2.F1);
        ((ImageView) view.findViewById(ub2.t0)).setImageDrawable(i33.a(view.getContext(), mb2.r0));
        view.findViewById(ub2.l2).setOnClickListener(new View.OnClickListener() { // from class: mu2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.g3();
            }
        });
        this.w0 = (EditText) view.findViewById(ub2.A);
        ImageView imageView3 = (ImageView) view.findViewById(ub2.z0);
        this.v0 = imageView3;
        imageView3.setImageDrawable(i33.a(F(), mb2.O1));
        this.v0.setOnClickListener(new a());
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.list);
        this.p0 = recyclerView;
        recyclerView.setItemAnimator(new d());
        this.p0.setLayoutManager(new LinearLayoutManager(F()));
        ce3.e(this.p0);
        ce3.a(this.p0);
        this.q0 = new st1(Collections.EMPTY_LIST);
        final np0 np0Var = this.o0;
        Objects.requireNonNull(np0Var);
        final av2 av2Var = new av2(new av2.a() { // from class: nu2
            @Override // av2.a
            public final void a(String str) {
                np0Var.Y(str);
            }
        });
        av2Var.q(new gz1() { // from class: ou2
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                this.a.o0.T(((yu2) obj).a().b());
            }
        });
        this.q0.L(yu2.class, av2Var);
        this.p0.setAdapter(this.q0);
        this.o0.I().g(Y0(), new fx1() { // from class: pu2
            @Override // defpackage.fx1
            public final void a(Object obj) {
                tu2.c3(this.a, (Integer) obj);
            }
        });
        ((ax1) ki2.a(this.w0).N(ji2.a(Y0()))).a(new l20() { // from class: qu2
            @Override // defpackage.l20
            public final void accept(Object obj) {
                this.c.o0.B(((CharSequence) obj).toString());
            }
        }, new qx2());
        this.o0.D().g(Y0(), new fx1() { // from class: ru2
            @Override // defpackage.fx1
            public final void a(Object obj) {
                tu2.T2(this.a, av2Var, (List) obj);
            }
        });
    }

    public final void g3() {
        m6.c(this.t0);
        String string = this.u0.getText().toString();
        if (string.isEmpty()) {
            sn3.T(this.u0);
            ab2.i(this.u0);
        } else {
            this.o0.z(string);
            this.u0.setText("");
            h3();
        }
    }

    public final void h3() {
        nm3.c(this.t0).c(0.0f).d(80L).f();
        nm3.c(this.s0).a(0.0f).d(150L).e(xd3.c()).i(new Runnable() { // from class: su2
            @Override // java.lang.Runnable
            public final void run() {
                this.c.s0.setVisibility(8);
            }
        }).f();
        nm3.c(this.p0).h(-s20.d(F(), kb2.L)).e(xd3.c()).d(150L).i(new Runnable() { // from class: fu2
            @Override // java.lang.Runnable
            public final void run() {
                this.c.p0.setTranslationY(0.0f);
            }
        }).f();
    }

    public final boolean i3() {
        return this.s0.getVisibility() == 0;
    }

    public final void l3() {
        this.s0.setAlpha(0.0f);
        this.s0.setVisibility(0);
        this.p0.setTranslationY(-s20.d(F(), kb2.L));
        nm3.c(this.t0).c(45.0f).d(80L).f();
        nm3.c(this.s0).a(1.0f).d(150L).e(xd3.c()).f();
        nm3.c(this.p0).h(0.0f).e(xd3.c()).d(150L).f();
    }

    public final void m3() {
        if (j3()) {
            k3(false);
        } else if (this.s0.getVisibility() == 8) {
            l3();
        } else {
            h3();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        this.o0 = (np0) new k(x2(), sg1.n()).a(np0.class);
    }

    @Override // androidx.fragment.app.Fragment
    public View x1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(yb2.g, viewGroup, false);
    }
}
