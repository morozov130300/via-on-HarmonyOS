package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tuyafeng.support.utils.FragmentUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class i42 extends zy2 {
    public se3 A0;
    public TextView B0;
    public TextView C0;
    public TextView D0;
    public wn0 E0;
    public l42 r0;
    public st1 s0;
    public zz t0;
    public EditText u0;
    public RecyclerView v0;
    public View w0;
    public boolean x0;
    public final qc y0 = new pe0(this);
    public final nt1 z0 = new nt1();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends az2 {
        public final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, String str) {
            super(context);
            this.b = str;
        }

        @Override // defpackage.rc
        public void onSuccess() {
            i42.this.v3(this.b);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b extends az2 {
        public final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, String str) {
            super(context);
            this.b = str;
        }

        @Override // defpackage.rc
        public void onSuccess() {
            final String str = this.b;
            ((as1) pr1.i(new Callable() { // from class: j42
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return i42.this.r0.f(str);
                }
            }).o(tk2.c()).l(j4.b()).q(ji2.a(i42.this.Y0()))).a(new l20() { // from class: k42
                @Override // defpackage.l20
                public final void accept(Object obj) {
                    i42.b bVar = this.c;
                    ab2.d(i42.this.F(), ((t22) obj).e(), true, i42.this.U0(dc2.D2));
                }
            }, new qx2());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c implements vn0 {
        public c() {
        }

        @Override // defpackage.vn0
        public boolean a(int i) {
            return i42.this.z0.d(i);
        }

        @Override // defpackage.vn0
        public void b(int i, boolean z) {
            if (i42.this.z0.j(i, z)) {
                i42.this.s0.n(i, Boolean.valueOf(z));
            }
        }

        @Override // defpackage.vn0
        public boolean c(int i) {
            return i42.this.z0.c() && (i42.this.s0.H().get(i) instanceof t22);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class e implements nt1.a {
        public e() {
        }

        @Override // nt1.a
        public void a(int i) {
            int iG = i42.this.s0.g();
            int i2 = 0;
            for (int i3 = 0; i3 < iG; i3++) {
                if (i42.this.s0.H().get(i3) instanceof t22) {
                    i2++;
                }
            }
            i42.this.C0.setText(i > 0 && i2 == i ? dc2.k3 : dc2.Fc);
            i42.this.D0.setEnabled(i > 0);
            TextView textView = i42.this.D0;
            i42 i42Var = i42.this;
            textView.setText(i == 0 ? i42Var.U0(dc2.d3) : i42Var.V0(dc2.g3, Integer.valueOf(i)));
        }

        @Override // nt1.a
        public void b(boolean z) {
            i42.this.s0.l();
            c(z);
            if (z) {
                a(i42.this.z0.a());
            }
        }

        public final void c(boolean z) {
            i42.this.B0.setText(z ? dc2.A3 : dc2.c4);
            i42.this.C0.setVisibility(z ? 0 : 8);
            i42.this.D0.setVisibility(z ? 0 : 8);
        }
    }

    public static /* synthetic */ void Y2(i42 i42Var, String str, Bundle bundle) {
        i42Var.getClass();
        if (bundle.getString("result", null) != null) {
            i42Var.w3();
        }
        i42Var.I0().x("result");
    }

    public static /* synthetic */ void Z2(i42 i42Var, CharSequence charSequence) {
        i42Var.getClass();
        i42Var.y3(charSequence.toString());
        i42Var.z0.k(false);
    }

    public static /* synthetic */ void a3(final i42 i42Var, View view) {
        if (view == i42Var.D0) {
            mj0.f(view, i42Var.z0, new m20() { // from class: g42
                @Override // defpackage.m20
                public final void accept(Object obj) {
                    this.a.u3((int[]) obj);
                }
            });
            return;
        }
        if (view == i42Var.B0) {
            nt1 nt1Var = i42Var.z0;
            nt1Var.k(!nt1Var.c());
            return;
        }
        if (view == i42Var.C0) {
            ArrayList arrayList = new ArrayList();
            int iG = i42Var.s0.g();
            for (int i = 0; i < iG; i++) {
                if (i42Var.s0.H().get(i) instanceof t22) {
                    arrayList.add(Integer.valueOf(i));
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            int[] iArrD = y6.d(arrayList);
            int length = iArrD.length;
            int iA = i42Var.z0.a();
            nt1 nt1Var2 = i42Var.z0;
            if (length == iA) {
                nt1Var2.m(iArrD);
            } else {
                nt1Var2.g(iArrD);
            }
            i42Var.s0.l();
        }
    }

    public static /* synthetic */ void d3(final i42 i42Var, final t22 t22Var, View view, View view2, int i, long j) {
        i42Var.getClass();
        if (i == 2) {
            mj0.g(view.getContext(), i42Var.V0(dc2.ma, t22Var.c(), TextUtils.isEmpty(t22Var.h()) ? i42Var.U0(dc2.M8) : t22Var.h()), dc2.d3, new Runnable() { // from class: x32
                @Override // java.lang.Runnable
                public final void run() {
                    i42.j3(this.c, t22Var);
                }
            }).p0(view);
        } else if (i == 0) {
            ab2.b(i42Var.F(), t22Var.h(), dc2.D2);
        } else if (i == 1) {
            i42Var.y0.a(i42Var.U0(dc2.B2), i42Var.U0(dc2.nf), i42Var.new b(i42Var.F(), t22Var.b()));
        }
    }

    public static /* synthetic */ void e3(i42 i42Var, List list) {
        i42Var.z3(i42Var.t3(list));
        i42Var.x3(list.isEmpty());
    }

    public static /* synthetic */ void g3(i42 i42Var, View view, int i, t22 t22Var) {
        if (i42Var.z0.c()) {
            i42Var.z0.h(i);
            i42Var.s0.n(i, Boolean.valueOf(i42Var.z0.d(i)));
        } else {
            i42Var.y0.a(i42Var.U0(dc2.cg), i42Var.U0(dc2.qf), i42Var.new a(i42Var.F(), t22Var.b()));
        }
    }

    public static /* synthetic */ void i3(i42 i42Var, List list) {
        i42Var.z3(i42Var.t3(list));
        i42Var.x3(list.isEmpty());
    }

    public static /* synthetic */ void j3(i42 i42Var, t22 t22Var) {
        if (i42Var.r0.a(t22Var.b())) {
            i42Var.w3();
        }
    }

    public static /* synthetic */ boolean k3(final i42 i42Var, final View view, int i, final t22 t22Var) {
        if (i42Var.z0.c()) {
            i42Var.E0.n(true, i);
            return true;
        }
        com.tuyafeng.support.dialog.a.m(i42Var.F()).I(Arrays.asList(new ds1(0, i42Var.U0(dc2.F2), mb2.K), new ds1(1, i42Var.U0(dc2.B2), mb2.n1), new ds1(2, i42Var.U0(dc2.d3), mb2.N, true)), new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: h42
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view2, int i2, long j) {
                i42.d3(this.a, t22Var, view, view2, i2, j);
            }
        }).p0(view);
        return false;
    }

    private List t3(List list) {
        if (list.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        final f03 f03Var = new f03();
        Collections.sort(list, new Comparator() { // from class: y32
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

    private void w3() {
        ((c03) nz2.k(new Callable() { // from class: e42
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.c.r0.g();
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: f42
            @Override // defpackage.l20
            public final void accept(Object obj) {
                i42.i3(this.c, (List) obj);
            }
        }, new qx2());
    }

    private void x3(boolean z) {
        this.t0.setSearchVisible(this.u0.length() > 0 || !z);
        if (z == this.x0) {
            return;
        }
        this.t0.setEmpty(z);
        this.x0 = z;
        this.B0.setEnabled(!z);
    }

    private void y3(final String str) {
        if (str == null || str.isEmpty()) {
            w3();
        } else {
            ((c03) nz2.k(new Callable() { // from class: v32
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.c.r0.d(str);
                }
            }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: w32
                @Override // defpackage.l20
                public final void accept(Object obj) {
                    i42.e3(this.c, (List) obj);
                }
            }, new qx2());
        }
    }

    private void z3(List list) {
        boolean zIsEmpty = list.isEmpty();
        boolean zIsEmpty2 = this.s0.H().isEmpty();
        st1 st1Var = this.s0;
        if (zIsEmpty != zIsEmpty2) {
            st1Var.M(list);
            this.s0.l();
        } else {
            androidx.recyclerview.widget.e.C0016e c0016eB = androidx.recyclerview.widget.e.b(new i32(st1Var.H(), list));
            this.s0.M(list);
            c0016eB.c(this.s0);
        }
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.r0 = sg1.i();
        ((ax1) ki2.a(this.u0).G(1L).h(100L, TimeUnit.MILLISECONDS).E(j4.b()).N(ji2.a(Y0()))).a(new l20() { // from class: a42
            @Override // defpackage.l20
            public final void accept(Object obj) {
                i42.Z2(this.c, (CharSequence) obj);
            }
        }, new qx2());
        this.v0.setLayoutManager(new LinearLayoutManager(F()));
        this.v0.setItemAnimator(new androidx.recyclerview.widget.d());
        st1 st1Var = new st1(Collections.EMPTY_LIST);
        this.s0 = st1Var;
        st1Var.L(l82.class, new m82());
        cv2 cv2Var = new cv2(this.z0);
        cv2Var.q(new gz1() { // from class: b42
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                i42.g3(this.a, view2, i, (t22) obj);
            }
        });
        cv2Var.r(new hz1() { // from class: c42
            @Override // defpackage.hz1
            public final boolean a(View view2, int i, Object obj) {
                return i42.k3(this.a, view2, i, (t22) obj);
            }
        });
        this.s0.L(t22.class, cv2Var);
        this.v0.setAdapter(this.s0);
        this.A0.setOnMenuClickListener(new View.OnClickListener() { // from class: d42
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                i42.a3(this.a, view2);
            }
        });
        wn0 wn0Var = new wn0(F(), new c());
        this.E0 = wn0Var;
        wn0Var.p(sn3.f(F(), so1.b(F()) ? 48.0f : -48.0f));
        this.E0.o(new d());
        this.v0.n(this.E0);
        this.z0.i(new e());
        w3();
    }

    @Override // defpackage.zy2
    public View V2(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        zz zzVar = new zz(F());
        zzVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        zzVar.setSearchVisible(false);
        RecyclerView recyclerView = zzVar.c;
        this.v0 = recyclerView;
        recyclerView.setHasFixedSize(true);
        this.w0 = zzVar.m;
        this.u0 = zzVar.n;
        se3 se3Var = zzVar.o;
        this.A0 = se3Var;
        this.B0 = se3Var.e(ub2.u1, dc2.c4);
        TextView textViewB = this.A0.b(ub2.z1, dc2.Fc);
        this.C0 = textViewB;
        textViewB.setVisibility(8);
        TextView textViewC = this.A0.c(new ds1(ub2.t1, U0(dc2.d3), true));
        this.D0 = textViewC;
        textViewC.setEnabled(false);
        this.D0.setVisibility(8);
        this.t0 = zzVar;
        Objects.requireNonNull(zzVar);
        U2(new t32(zzVar));
        return zzVar;
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        qe3.b(pe3Var, U0(dc2.na));
        pe3Var.d(dc2.x8, mb2.l, new View.OnClickListener() { // from class: z32
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.v3(null);
            }
        });
    }

    public final void u3(int[] iArr) {
        ArrayList arrayList = new ArrayList();
        int iG = this.s0.g();
        int i = 0;
        for (int i2 = 0; i2 < iG; i2++) {
            Object obj = this.s0.H().get(i2);
            if (obj instanceof t22) {
                if (!y6.b(iArr, i2)) {
                    arrayList.add((t22) obj);
                } else if (this.r0.a(((t22) obj).b())) {
                    i++;
                }
            }
        }
        if (i > 0) {
            x3(arrayList.isEmpty());
            z3(t3(arrayList));
        }
        this.z0.k(false);
    }

    public final void v3(String str) {
        I0().z1("result", this, new v51() { // from class: u32
            @Override // defpackage.v51
            public final void a(String str2, Bundle bundle) {
                i42.Y2(this.a, str2, bundle);
            }
        });
        FragmentUtils.k(this, h32.class, h32.m3(str), null);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class d implements wn0.b {
        public d() {
        }

        @Override // wn0.b
        public void a(boolean z) {
        }

        @Override // wn0.b
        public void b(boolean z) {
        }
    }
}
