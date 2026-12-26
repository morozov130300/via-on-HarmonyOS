package defpackage;

import android.R;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class s32 extends ob {
    public l42 E0;
    public st1 F0;
    public RecyclerView G0;
    public TextView H0;
    public TextView I0;
    public EditText J0;
    public ImageView K0;
    public boolean L0 = false;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends xc0 {
        public a() {
        }

        @Override // defpackage.xc0
        public void a(View view) {
            s32 s32Var = s32.this;
            s32Var.z3(!s32Var.t3());
        }
    }

    public static /* synthetic */ void j3(s32 s32Var, List list) {
        s32Var.A3(s32Var.s3(list));
        s32Var.w3(list.isEmpty());
    }

    public static /* synthetic */ void m3(s32 s32Var, View view, int i, t22 t22Var) {
        s32Var.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("id", t22Var.b());
        s32Var.I0().y1("passresult", bundle);
        s32Var.T2();
    }

    public static /* synthetic */ void n3(s32 s32Var, List list) {
        s32Var.A3(s32Var.s3(list));
        if (!s32Var.L0 && !list.isEmpty()) {
            s32Var.x3();
        }
        s32Var.w3(list.isEmpty());
        s32Var.L0 = true;
    }

    public static /* synthetic */ void p3(s32 s32Var, CharSequence charSequence) {
        s32Var.getClass();
        s32Var.y3(charSequence.toString());
    }

    private void u3() {
        ((c03) nz2.k(new Callable() { // from class: p32
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.c.E0.g();
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: q32
            @Override // defpackage.l20
            public final void accept(Object obj) {
                s32.n3(this.c, (List) obj);
            }
        }, new qx2());
    }

    public static s32 v3(String str) {
        Bundle bundle = new Bundle();
        s32 s32Var = new s32();
        bundle.putString("name", str);
        s32Var.D2(bundle);
        return s32Var;
    }

    private void w3(boolean z) {
        TextView textView = this.H0;
        if (z) {
            textView.setVisibility(0);
            this.G0.setVisibility(8);
        } else {
            textView.setVisibility(8);
            this.G0.setVisibility(0);
        }
    }

    public final void A3(List list) {
        boolean zIsEmpty = list.isEmpty();
        boolean zIsEmpty2 = this.F0.H().isEmpty();
        st1 st1Var = this.F0;
        if (zIsEmpty != zIsEmpty2) {
            st1Var.M(list);
            this.F0.l();
        } else {
            e.C0016e c0016eB = e.b(new i32(st1Var.H(), list));
            this.F0.M(list);
            c0016eB.c(this.F0);
        }
    }

    @Override // defpackage.ob, androidx.fragment.app.Fragment
    public void O1() {
        super.O1();
        int iMin = Math.min((sn3.l(F()) * 4) / 5, sn3.f(F(), 450.0f));
        int iMin2 = Math.min((sn3.l(F()) * 4) / 5, sn3.f(F(), 600.0f));
        if (W2() == null || W2().getWindow() == null) {
            return;
        }
        W2().getWindow().setLayout(iMin, iMin2);
    }

    @Override // defpackage.ob, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.E0 = sg1.i();
        this.J0 = (EditText) view.findViewById(ub2.A);
        ImageView imageView = (ImageView) view.findViewById(ub2.z0);
        this.K0 = imageView;
        imageView.setImageDrawable(i33.a(F(), mb2.O1));
        this.K0.setOnClickListener(new a());
        this.I0 = (TextView) view.findViewById(ub2.w2);
        String string = t0() == null ? null : t0().getString("name");
        this.I0.setText((string == null || string.isEmpty()) ? U0(dc2.na) : V0(dc2.v5, string));
        od3.d(this.I0);
        TextView textView = (TextView) view.findViewById(ub2.Z1);
        this.H0 = textView;
        ce3.f(textView);
        od3.d(this.H0);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.list);
        this.G0 = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(F()));
        this.G0.setItemAnimator(new d());
        ce3.e(this.G0);
        st1 st1Var = new st1(Collections.EMPTY_LIST);
        this.F0 = st1Var;
        st1Var.L(l82.class, new m82());
        z42 z42Var = new z42();
        z42Var.q(new gz1() { // from class: j32
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                s32.m3(this.a, view2, i, (t22) obj);
            }
        });
        this.F0.L(t22.class, z42Var);
        this.G0.setAdapter(this.F0);
        ((ax1) ki2.a(this.J0).G(1L).h(100L, TimeUnit.MILLISECONDS).E(j4.b()).N(ji2.a(Y0()))).a(new l20() { // from class: k32
            @Override // defpackage.l20
            public final void accept(Object obj) {
                s32.p3(this.c, (CharSequence) obj);
            }
        }, new qx2());
        u3();
    }

    public final List s3(List list) {
        if (list.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        final f03 f03Var = new f03();
        Collections.sort(list, new Comparator() { // from class: r32
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return f03Var.compare(((t22) obj).c(), ((t22) obj2).c());
            }
        });
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        String strC = null;
        while (it.hasNext()) {
            t22 t22Var = (t22) it.next();
            if (!t22Var.c().equals(strC)) {
                strC = t22Var.c();
                arrayList.add(new l82(strC));
            }
            arrayList.add(t22Var);
        }
        return arrayList;
    }

    public final boolean t3() {
        return this.J0.getVisibility() == 0;
    }

    @Override // androidx.fragment.app.Fragment
    public View x1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(yb2.e, viewGroup, false);
    }

    public final void x3() {
        if (this.L0) {
            return;
        }
        String string = t0() != null ? t0().getString("name", null) : null;
        if (string == null || string.isEmpty()) {
            return;
        }
        List listH = this.F0.H();
        int size = listH.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            }
            Object obj = listH.get(i);
            if ((obj instanceof l82) && string.equals(((l82) obj).a())) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            String strC = sj3.a.c("https://".concat(string));
            if (strC.equals(string)) {
                return;
            }
            int size2 = listH.size();
            for (int i2 = 0; i2 < size2; i2++) {
                Object obj2 = listH.get(i2);
                if ((obj2 instanceof l82) && ((l82) obj2).a().contains(strC)) {
                    i = i2;
                    break;
                }
            }
        }
        if (i >= 0) {
            this.G0.q1(i);
        }
    }

    public final void y3(final String str) {
        if (str == null || str.isEmpty()) {
            u3();
        } else {
            ((c03) nz2.k(new Callable() { // from class: n32
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.c.E0.d(str);
                }
            }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: o32
                @Override // defpackage.l20
                public final void accept(Object obj) {
                    s32.j3(this.c, (List) obj);
                }
            }, new qx2());
        }
    }

    public final void z3(boolean z) {
        if (z) {
            nm3.c(this.I0).a(0.0f).d(100L).i(new Runnable() { // from class: l32
                @Override // java.lang.Runnable
                public final void run() {
                    this.c.I0.setVisibility(4);
                }
            }).f();
            this.J0.setAlpha(0.0f);
            this.J0.setVisibility(0);
            nm3.c(this.J0).a(1.0f).d(100L).f();
            sn3.h(this.K0, true);
            this.K0.setImageDrawable(i33.a(F(), mb2.F));
            this.K0.setContentDescription(U0(dc2.U0));
            m6.j(this.J0);
            return;
        }
        this.J0.setText("");
        m6.c(this.J0);
        this.I0.setVisibility(0);
        nm3.c(this.I0).a(1.0f).d(100L).f();
        nm3.c(this.J0).a(0.0f).d(100L).i(new Runnable() { // from class: m32
            @Override // java.lang.Runnable
            public final void run() {
                this.c.J0.setVisibility(8);
            }
        }).f();
        sn3.h(this.K0, true);
        this.K0.setImageDrawable(i33.a(F(), mb2.O1));
        this.K0.setContentDescription(U0(dc2.ic));
    }
}
