package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.e;
import com.tuyafeng.support.dialog.a;
import com.tuyafeng.support.utils.FragmentUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import mark.via.settings.search.SettingsSearchLocator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ms2 extends ag2 {
    public r82 u0;
    public st1 v0;
    public String w0;

    public static /* synthetic */ void c3(ms2 ms2Var, View view, a.d dVar) {
        ms2Var.getClass();
        int[] iArr = dVar.a;
        int i = 0;
        if (iArr != null && iArr.length > 0) {
            int length = iArr.length;
            int i2 = 0;
            while (i < length) {
                i2 += 1 << iArr[i];
                i++;
            }
            i = i2;
        }
        ms2Var.u0.g(i);
        xh3.e().m(true);
        ms2Var.l3(ms2Var.g3());
    }

    public static /* synthetic */ void e3(ms2 ms2Var, String str) {
        ms2Var.w0 = str;
        ms2Var.l3(ms2Var.g3());
    }

    private List g3() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jc3(1, U0(dc2.pc), this.w0));
        StringBuilder sb = new StringBuilder();
        String[] strArr = {U0(dc2.f5), U0(dc2.L0), U0(dc2.q9), U0(dc2.n6), U0(dc2.pc), U0(dc2.sc)};
        int iO1 = this.u0.O1();
        for (int i = 0; i < 6; i++) {
            if (((1 << i) & iO1) != 0) {
                if (sb.length() > 0) {
                    sb.append('/');
                }
                sb.append(strArr[i]);
            }
        }
        arrayList.add(new jc3(2, U0(dc2.Bc), sb.length() > 0 ? sb.toString() : null));
        arrayList.add(new jc3(3, U0(dc2.Dc), U0(this.u0.u().r() ? dc2.r4 : dc2.t3)));
        return arrayList;
    }

    public static List h3(Context context) {
        ex2 ex2Var = new ex2(context, ms2.class, dc2.Qc, dc2.wc);
        ex2Var.b(1, dc2.pc, new String[0]);
        ex2Var.b(2, dc2.Bc, new String[0]);
        ex2Var.b(3, dc2.Dc, new String[0]);
        return ex2Var.f();
    }

    private void k3() {
        String[] strArr = {U0(dc2.f5), U0(dc2.L0), U0(dc2.q9), U0(dc2.n6), U0(dc2.pc), U0(dc2.sc)};
        int iO1 = this.u0.O1();
        int[] iArr = new int[10];
        int i = 0;
        for (int i2 = 0; i2 < 6; i2++) {
            if (((1 << i2) & iO1) != 0) {
                iArr[i] = i2;
                i++;
            }
        }
        a.m(F()).l0(U0(dc2.Bc)).P(U0(dc2.Cc)).S(strArr, Arrays.copyOf(iArr, i)).d0(dc2.U8, new a.c() { // from class: ls2
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                ms2.c3(this.a, view, dVar);
            }
        }).V(dc2.U0, null).m0();
    }

    private void l3(List list) {
        st1 st1Var = this.v0;
        if (st1Var == null) {
            return;
        }
        e.C0016e c0016eB = e.b(new k82(st1Var.H(), list));
        this.v0.M(list);
        c0016eB.c(this.v0);
    }

    @Override // androidx.fragment.app.Fragment
    public void D1(boolean z) {
        super.D1(z);
        if (z) {
            return;
        }
        i3();
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.u0 = sg1.j();
        this.t0.setLayoutManager(new LinearLayoutManager(F()));
        this.t0.setItemAnimator(new d());
        this.v0 = new st1(Collections.EMPTY_LIST);
        lc3 lc3Var = new lc3();
        lc3Var.q(new gz1() { // from class: is2
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                this.a.j3((jc3) obj);
            }
        });
        this.v0.L(jc3.class, lc3Var);
        this.t0.setAdapter(this.v0);
        SettingsSearchLocator.b(this, this.t0);
        i3();
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.b(pe3Var, U0(dc2.wc));
    }

    public final void i3() {
        ((c03) nz2.k(new Callable() { // from class: js2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                ms2 ms2Var = this.c;
                return hs2.d(ms2Var.F(), ms2Var.u0.C1());
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: ks2
            @Override // defpackage.l20
            public final void accept(Object obj) {
                ms2.e3(this.c, (String) obj);
            }
        }, new qx2());
    }

    public final void j3(jc3 jc3Var) {
        int iD = jc3Var.d();
        if (iD == 1) {
            FragmentUtils.i(this, fs2.class);
        } else if (iD == 2) {
            k3();
        } else {
            if (iD != 3) {
                return;
            }
            FragmentUtils.i(this, mt2.class);
        }
    }
}
