package defpackage;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tuyafeng.support.utils.FragmentUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class bj extends zf2 {
    public ni3 I0;
    public uf J0;
    public String K0;
    public boolean L0;
    public int M0;
    public int N0;
    public final uy1 O0 = new a(false);

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends uy1 {
        public a(boolean z) {
            super(z);
        }

        @Override // defpackage.uy1
        public void d() {
            bj.this.o3(((tf) bj.this.E0.H().get(0)).e());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b extends b13 {
        public Drawable n;
        public Drawable o;

        public b(boolean z) {
            super(z);
        }

        @Override // defpackage.b13
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public void x(wf1 wf1Var, tf tfVar) {
            if (tfVar.a() != null) {
                if (this.n == null) {
                    Drawable drawableB = i33.b(bj.this.F(), mb2.q0);
                    this.n = drawableB;
                    bo0.b(drawableB, e00.a(bj.this.F(), fb2.j));
                }
                cz0.e(wf1Var, null, this.n);
            } else if (tfVar.b() != null) {
                if (this.o == null) {
                    Drawable drawableB2 = i33.b(bj.this.F(), mb2.B);
                    this.o = drawableB2;
                    bo0.b(drawableB2, e00.a(bj.this.F(), fb2.j));
                }
                cz0.e(wf1Var, tfVar.b().g(), this.o);
            }
            wf1Var.setText(f53.j(tfVar.g(), 256));
        }
    }

    public static /* synthetic */ void i3(bj bjVar, String str, m22 m22Var) {
        String strE;
        int iG;
        String str2 = bjVar.K0;
        if (str2 != null && !str2.equals(((ni) m22Var.a).b())) {
            bjVar.O0.j(!ni.g(((ni) m22Var.a).b()));
        }
        bjVar.K0 = ((ni) m22Var.a).b();
        if (ni.g(((ni) m22Var.a).b())) {
            strE = bjVar.U0(dc2.L0);
        } else {
            strE = ((ni) m22Var.a).e();
            if (strE == null || strE.trim().isEmpty()) {
                strE = bjVar.U0(dc2.rf);
            }
        }
        bjVar.H0.setText(strE);
        bjVar.t3((List) m22Var.b);
        if (bjVar.L0) {
            bjVar.L0 = false;
            if (!str.equals(bjVar.K0) || (iG = bjVar.E0.g()) <= 0) {
                return;
            }
            ((LinearLayoutManager) bjVar.F0.getLayoutManager()).B2(Math.max(Math.min(bjVar.M0, iG - 1), 0), bjVar.N0);
        }
    }

    public static /* synthetic */ m22 j3(String str) {
        cj cjVarD = sg1.d();
        ni niVarD = cjVarD.d(str);
        if (niVarD == null) {
            niVarD = ni.r();
        }
        ArrayList arrayList = new ArrayList();
        if (!ni.g(niVarD.b())) {
            ni niVarK = ni.k(cjVarD.d(niVarD.d()));
            if (niVarK == null) {
                niVarK = ni.i("", null);
            }
            niVarK.p("..");
            tf tfVar = new tf(niVarK);
            tfVar.k(true);
            arrayList.add(tfVar);
        }
        Iterator it = cjVarD.v(niVarD.b()).iterator();
        while (it.hasNext()) {
            arrayList.add(new tf((ni) it.next()));
        }
        Iterator it2 = cjVarD.o(niVarD.b()).iterator();
        while (it2.hasNext()) {
            arrayList.add(new tf((wi) it2.next()));
        }
        return m22.a(niVarD, arrayList);
    }

    public static /* synthetic */ void k3(bj bjVar, View view, int i, tf tfVar) {
        bjVar.getClass();
        if (tfVar.a() != null) {
            bjVar.o3(tfVar.a().b());
        } else if (tfVar.b() != null) {
            bjVar.I0 = new ni3(tfVar.b().g(), 0);
            bjVar.T2();
        }
    }

    public static bj p3() {
        Bundle bundle = new Bundle();
        bj bjVar = new bj();
        bundle.putBoolean("restore_state", true);
        bjVar.D2(bundle);
        return bjVar;
    }

    public static bj q3(String str) {
        Bundle bundle = new Bundle();
        bj bjVar = new bj();
        bundle.putString("folder", str);
        bjVar.D2(bundle);
        return bjVar;
    }

    private void s3() {
        RecyclerView recyclerView;
        if (this.K0 == null || (recyclerView = this.F0) == null || recyclerView.getLayoutManager() == null) {
            return;
        }
        xv.b bVarD = xv.a().e("BOOKMARK_DIALOG_CACHE").f(180).d("folder", this.K0);
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.F0.getLayoutManager();
        View viewJ = linearLayoutManager.J(0);
        if (viewJ != null) {
            bVarD.b("position", linearLayoutManager.i0(viewJ)).b("offset", viewJ.getTop());
        }
        bVarD.a();
    }

    @Override // androidx.fragment.app.Fragment
    public void J1() {
        s3();
        super.J1();
    }

    @Override // defpackage.zf2, defpackage.ob, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        ((f10) c3()).g().h(Y0(), this.O0);
        ImageView imageView = (ImageView) view.findViewById(ub2.g0);
        imageView.setVisibility(0);
        imageView.setContentDescription(U0(dc2.G9));
        imageView.setImageDrawable(i33.a(F(), mb2.f0));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: xi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.r3();
            }
        });
        b bVar = new b(true);
        bVar.q(new gz1() { // from class: yi
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                bj.k3(this.a, view2, i, (tf) obj);
            }
        });
        this.E0.L(tf.class, bVar);
        this.J0 = uf.c(sg1.j().R0());
        String string = "";
        if (t0() != null && t0().getBoolean("restore_state", false)) {
            Bundle bundleC = xv.d().c("BOOKMARK_DIALOG_CACHE");
            if (bundleC != null) {
                string = bundleC.getString("folder", "");
                this.M0 = bundleC.getInt("position", 0);
                this.N0 = bundleC.getInt("offset", 0);
                this.L0 = true;
            }
        } else if (t0() != null) {
            string = t0().getString("folder", "");
        }
        o3(string);
    }

    public final void o3(final String str) {
        if (str == null) {
            str = "";
        }
        ((ax1) iw1.x(new Callable() { // from class: zi
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return bj.j3(str);
            }
        }).I(tk2.c()).E(j4.b()).N(ji2.a(Y0()))).a(new l20() { // from class: aj
            @Override // defpackage.l20
            public final void accept(Object obj) {
                bj.i3(this.c, str, (m22) obj);
            }
        }, new qx2());
    }

    @Override // defpackage.gj0, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.I0 != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.I0);
            f0().K().y1("result", oi3.b(arrayList));
        }
        super.onDismiss(dialogInterface);
    }

    public final void r3() {
        int top;
        LinearLayoutManager linearLayoutManager;
        View viewJ;
        if (this.K0 == null) {
            return;
        }
        RecyclerView recyclerView = this.F0;
        int iI0 = 0;
        if (recyclerView == null || !(recyclerView.getLayoutManager() instanceof LinearLayoutManager) || (viewJ = (linearLayoutManager = (LinearLayoutManager) this.F0.getLayoutManager()).J(0)) == null) {
            top = 0;
        } else {
            iI0 = linearLayoutManager.i0(viewJ);
            top = viewJ.getTop();
        }
        yg.P3(this.K0, iI0, top);
        Fragment fragmentH0 = H0();
        T2();
        FragmentUtils.k(fragmentH0, hf2.class, hf2.h3(true, 1), "RecordContainerFragment");
    }

    public final void t3(List list) {
        Collections.sort(list, this.J0);
        h3(list);
    }
}
