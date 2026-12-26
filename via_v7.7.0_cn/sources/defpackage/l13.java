package defpackage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.e;
import com.tuyafeng.support.dialog.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class l13 extends zy2 {
    public st1 r0;
    public List s0;
    public zz u0;
    public TextView w0;
    public TextView x0;
    public TextView y0;
    public List t0 = Collections.EMPTY_LIST;
    public final nt1 v0 = new nt1();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements vn0 {
        public a() {
        }

        @Override // defpackage.vn0
        public boolean a(int i) {
            return l13.this.v0.d(i);
        }

        @Override // defpackage.vn0
        public void b(int i, boolean z) {
            if (l13.this.v0.j(i, z)) {
                l13.this.r0.n(i, Boolean.valueOf(z));
            }
        }

        @Override // defpackage.vn0
        public boolean c(int i) {
            return l13.this.v0.c() && i >= 0 && i < l13.this.r0.g();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements nt1.a {
        public b() {
        }

        @Override // nt1.a
        public void a(int i) {
            l13.this.u3();
        }

        @Override // nt1.a
        public void b(boolean z) {
            l13.this.r0.l();
            l13.this.u3();
        }
    }

    public static /* synthetic */ void Y2(l13 l13Var, String str, View view, com.tuyafeng.support.dialog.a.d dVar) {
        l13Var.getClass();
        if (e00.e(dVar.c, 1)) {
            return;
        }
        String strTrim = dVar.c[0].trim();
        if (strTrim.contains("://")) {
            strTrim = sj3.a.f(strTrim);
        }
        String strF = q03.f(strTrim);
        if (strF.isEmpty() || strF.equals(str)) {
            return;
        }
        l13Var.q3(str, strF);
    }

    public static /* synthetic */ boolean a3(l13 l13Var, wn0 wn0Var, View view, int i, String str) {
        if (l13Var.v0.c()) {
            wn0Var.n(true, i);
            return true;
        }
        l13Var.s3(str, view);
        return true;
    }

    public static /* synthetic */ void b3(l13 l13Var, View view, int i, String str) {
        if (!l13Var.v0.c()) {
            l13Var.o3(str);
        } else {
            l13Var.v0.h(i);
            l13Var.r0.n(i, Boolean.valueOf(l13Var.v0.d(i)));
        }
    }

    public static /* synthetic */ void c3(l13 l13Var, CharSequence charSequence) {
        l13Var.getClass();
        l13Var.m3(charSequence.toString());
    }

    public static /* synthetic */ void e3(final l13 l13Var, View view) {
        if (view == l13Var.w0) {
            nt1 nt1Var = l13Var.v0;
            nt1Var.k(!nt1Var.c());
            return;
        }
        if (view != l13Var.x0) {
            if (view == l13Var.y0) {
                mj0.f(view, l13Var.v0, new m20() { // from class: k13
                    @Override // defpackage.m20
                    public final void accept(Object obj) {
                        this.a.k3((int[]) obj);
                    }
                });
                return;
            }
            return;
        }
        int iA = l13Var.v0.a();
        int size = l13Var.t0.size();
        nt1 nt1Var2 = l13Var.v0;
        if (iA == size) {
            nt1Var2.n();
        } else {
            nt1Var2.f(0, l13Var.t0.size());
        }
        l13Var.r0.l();
    }

    public static /* synthetic */ void f3(l13 l13Var, String str, View view) {
        l13Var.getClass();
        l13Var.l3(Collections.singletonList(str));
    }

    public static /* synthetic */ void g3(l13 l13Var, String str, View view, int i, long j) {
        if (i == 0) {
            l13Var.t3(str, false);
        } else {
            l13Var.getClass();
            l13Var.l3(Collections.singletonList(str));
        }
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void A1() {
        this.v0.i(null);
        this.v0.k(false);
        this.t0 = Collections.EMPTY_LIST;
        super.A1();
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.r0 = new st1(Collections.EMPTY_LIST);
        final wn0 wn0Var = new wn0(F(), new a());
        wn0Var.p(sn3.f(F(), so1.b(F()) ? 48.0f : -48.0f));
        this.u0.c.n(wn0Var);
        u23 u23Var = new u23(this.v0);
        u23Var.q(new gz1() { // from class: c13
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                l13.b3(this.a, view2, i, (String) obj);
            }
        });
        u23Var.r(new hz1() { // from class: d13
            @Override // defpackage.hz1
            public final boolean a(View view2, int i, Object obj) {
                return l13.a3(this.a, wn0Var, view2, i, (String) obj);
            }
        });
        this.r0.L(String.class, u23Var);
        this.u0.c.setAdapter(this.r0);
        r3();
        p3();
        ((ax1) ki2.a(this.u0.n).G(1L).N(ji2.a(Y0()))).a(new l20() { // from class: e13
            @Override // defpackage.l20
            public final void accept(Object obj) {
                l13.c3(this.c, (CharSequence) obj);
            }
        }, new qx2());
    }

    @Override // defpackage.zy2
    public View V2(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        zz zzVar = new zz(F());
        this.u0 = zzVar;
        zzVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        zz zzVar2 = this.u0;
        Objects.requireNonNull(zzVar2);
        U2(new t32(zzVar2));
        return this.u0;
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        pe3Var.d(dc2.x8, mb2.l, new View.OnClickListener() { // from class: f13
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.t3(null, false);
            }
        });
    }

    public final void k3(int[] iArr) {
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add((String) this.t0.get(i));
        }
        l3(arrayList);
    }

    public abstract void l3(List list);

    public final void m3(String str) {
        this.v0.k(false);
        String lowerCase = str.trim().toLowerCase(Locale.ROOT);
        List arrayList = this.s0;
        if (!lowerCase.isEmpty()) {
            arrayList = new ArrayList();
            for (String str2 : this.s0) {
                if (q03.e(str2).toLowerCase(Locale.ROOT).contains(lowerCase)) {
                    arrayList.add(str2);
                }
            }
        }
        e.C0016e c0016eB = e.b(new c53(this.t0, arrayList));
        this.t0 = arrayList;
        this.r0.M(arrayList);
        c0016eB.c(this.r0);
        this.u0.setSearchVisible((str.isEmpty() && this.s0.isEmpty()) ? false : true);
        this.u0.setEmpty(arrayList.isEmpty());
        u3();
    }

    public abstract List n3();

    public abstract void o3(String str);

    public final void p3() {
        List listN3 = n3();
        this.s0 = listN3;
        Collections.sort(listN3, new f03());
        m3(this.u0.n.getText().toString());
    }

    public abstract void q3(String str, String str2);

    public final void r3() {
        this.w0 = this.u0.o.e(ub2.u1, dc2.c4);
        this.x0 = this.u0.o.b(ub2.z1, dc2.Fc);
        this.y0 = this.u0.o.c(new ds1(ub2.t1, U0(dc2.d3), true));
        this.u0.o.setOnMenuClickListener(new View.OnClickListener() { // from class: j13
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l13.e3(this.a, view);
            }
        });
        this.v0.i(new b());
    }

    public final void s3(final String str, View view) {
        com.tuyafeng.support.dialog.a.m(F()).I(Arrays.asList(new ds1(0, U0(dc2.c4), mb2.W), new ds1(1, U0(dc2.d3), mb2.N, true)), new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: g13
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view2, int i, long j) {
                l13.g3(this.a, str, view2, i, j);
            }
        }).p0(view);
    }

    public final void t3(final String str, boolean z) {
        com.tuyafeng.support.dialog.a aVarV = com.tuyafeng.support.dialog.a.m(F()).k0(str == null ? dc2.x8 : dc2.c4).w(false).j(str == null ? "" : str, "www.example.com", 1).d0(dc2.U8, new com.tuyafeng.support.dialog.a.c() { // from class: h13
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                l13.Y2(this.a, str, view, dVar);
            }
        }).V(dc2.U0, null);
        if (z) {
            aVarV.Z(dc2.d3, new View.OnClickListener() { // from class: i13
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    l13.f3(this.a, str, view);
                }
            });
        }
        aVarV.m0();
    }

    public final void u3() {
        boolean zC = this.v0.c();
        int iA = this.v0.a();
        this.w0.setText(zC ? dc2.A3 : dc2.c4);
        this.w0.setEnabled(!this.t0.isEmpty());
        this.x0.setVisibility(zC ? 0 : 8);
        this.x0.setText((iA <= 0 || iA != this.t0.size()) ? dc2.Fc : dc2.k3);
        this.y0.setVisibility(zC ? 0 : 8);
        this.y0.setEnabled(iA > 0);
        this.y0.setText(iA == 0 ? U0(dc2.d3) : V0(dc2.g3, Integer.valueOf(iA)));
    }
}
