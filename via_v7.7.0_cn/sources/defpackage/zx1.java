package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.k;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tuyafeng.support.utils.FragmentUtils;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class zx1 extends Fragment implements hf2.c {
    public com.tuyafeng.support.dialog.a A0;
    public wn0 B0;
    public wf2 C0;
    public hy1 D0;
    public zz o0;
    public RecyclerView p0;
    public TextView q0;
    public EditText r0;
    public se3 s0;
    public TextView t0;
    public TextView u0;
    public TextView v0;
    public TextView w0;
    public st1 x0;
    public boolean y0 = false;
    public Uri z0 = null;
    public final nt2 E0 = new nt2();
    public final nt1 F0 = new nt1();
    public final ec0 G0 = new ec0(this, "application/pdf");
    public final ec0 H0 = new ec0(this, "multipart/related");
    public final ec0 I0 = new ec0(this, "application/zip");

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements nt1.a {
        public a() {
        }

        @Override // nt1.a
        public void a(int i) {
            zx1.this.t0.setText(i > 0 && zx1.this.x0.g() == i ? dc2.k3 : dc2.Fc);
            zx1.this.u0.setEnabled(i > 0);
            TextView textView = zx1.this.u0;
            zx1 zx1Var = zx1.this;
            textView.setText(i == 0 ? zx1Var.U0(dc2.d3) : zx1Var.V0(dc2.g3, Integer.valueOf(i)));
            zx1.this.w0.setEnabled(i > 0);
        }

        @Override // nt1.a
        public void b(boolean z) {
            zx1.this.x0.l();
            zx1.this.C3(z);
            if (z) {
                a(zx1.this.F0.a());
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b extends xu2 {
        public b(nt1 nt1Var) {
            super(nt1Var);
        }

        @Override // defpackage.bv2
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public void y(mz2 mz2Var, jy1 jy1Var) {
            mz2Var.Y(xu2.p, jy1Var.d());
            mz2Var.Y(xu2.q, uu.w(zx1.this.F(), jy1Var.e()));
            mz2Var.W(xu2.o, i33.a(mz2Var.P(), jy1Var.g() ? mb2.Q : mb2.n0));
        }

        @Override // defpackage.xu2, defpackage.fz2
        public View v(ViewGroup viewGroup) {
            View viewV = super.v(viewGroup);
            ImageView imageView = (ImageView) viewV.findViewById(xu2.o);
            int iD = s20.d(viewV.getContext(), kb2.A);
            imageView.getLayoutParams().width = iD;
            imageView.getLayoutParams().height = iD;
            imageView.setColorFilter(e00.a(viewV.getContext(), fb2.j));
            return viewV;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c implements vn0 {
        public c() {
        }

        @Override // defpackage.vn0
        public boolean a(int i) {
            return zx1.this.F0.d(i);
        }

        @Override // defpackage.vn0
        public void b(int i, boolean z) {
            if (zx1.this.F0.j(i, z)) {
                zx1.this.x0.n(i, Boolean.valueOf(z));
            }
        }

        @Override // defpackage.vn0
        public boolean c(int i) {
            return zx1.this.F0.c();
        }
    }

    private void B3() {
        RecyclerView recyclerView = this.p0;
        if (recyclerView == null || recyclerView.getLayoutManager() == null) {
            return;
        }
        xv.b bVarF = xv.a().e("OFFLINE_CACHE").f(180);
        EditText editText = this.r0;
        if (editText != null) {
            bVarF.d("query", editText.getText().toString());
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.p0.getLayoutManager();
        View viewJ = linearLayoutManager.J(0);
        if (viewJ != null) {
            bVarF.b("position", linearLayoutManager.i0(viewJ)).b("offset", viewJ.getTop());
        }
        bVarF.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C3(boolean z) {
        this.v0.setText(z ? dc2.A3 : dc2.c4);
        this.t0.setVisibility(z ? 0 : 8);
        this.u0.setVisibility(z ? 0 : 8);
        this.w0.setVisibility(z ? 0 : 8);
    }

    private void E3() {
        com.tuyafeng.support.dialog.a aVar = this.A0;
        if (aVar != null) {
            aVar.m0();
            return;
        }
        com.tuyafeng.support.dialog.a aVarW = com.tuyafeng.support.dialog.a.m(F()).f0(dc2.gg).v(false).w(false);
        this.A0 = aVarW;
        aVarW.m0();
    }

    public static /* synthetic */ void Q2(zx1 zx1Var, jy1 jy1Var, View view, int i, View view2, int i2, long j) {
        zx1Var.getClass();
        boolean zG = jy1Var.g();
        switch ((int) j) {
            case 1:
                zx1Var.y3(jy1Var, 2);
                break;
            case 2:
                try {
                    zx1Var.L2(Intent.createChooser(rh1.i(zx1Var.F(), jy1Var.a(), jy1Var.c()), zx1Var.U0(dc2.s9)));
                } catch (Exception e) {
                    he3.j(e);
                    return;
                }
                break;
            case 3:
                zx1Var.z0 = jy1Var.a();
                try {
                    if (!zG) {
                        zx1Var.H0.d(jy1Var.d() + ".mht", new ix1(zx1Var));
                    } else {
                        zx1Var.G0.d(jy1Var.d() + ".pdf", new ix1(zx1Var));
                    }
                } catch (Exception e2) {
                    he3.j(e2);
                    return;
                }
                break;
            case 4:
                zx1Var.o3(view, jy1Var, i);
                break;
            case 5:
            case 6:
                zx1Var.y3(jy1Var, j != 5 ? 1 : 2);
                break;
            case 7:
                rh1.m(zx1Var.F(), jy1Var.a(), jy1Var.c());
                break;
        }
    }

    public static /* synthetic */ boolean R2(zx1 zx1Var, View view, int i, jy1 jy1Var) {
        if (zx1Var.F0.c()) {
            zx1Var.B0.n(true, i);
            return true;
        }
        zx1Var.D3(view, jy1Var, i);
        return true;
    }

    public static /* synthetic */ void S2(zx1 zx1Var, List list) {
        RecyclerView recyclerView;
        zx1Var.E0.g(list, new pt2() { // from class: wx1
            @Override // defpackage.pt2
            public final long a(Object obj) {
                return ((jy1) obj).b();
            }
        });
        zx1Var.x0.M(list);
        zx1Var.x0.l();
        if (zx1Var.y0) {
            return;
        }
        zx1Var.y0 = true;
        Bundle bundleC = xv.d().c("OFFLINE_CACHE");
        if (bundleC == null || (recyclerView = zx1Var.p0) == null || recyclerView.getLayoutManager() == null) {
            return;
        }
        ((LinearLayoutManager) zx1Var.p0.getLayoutManager()).B2(bundleC.getInt("position", 0), bundleC.getInt("offset", 0));
    }

    public static /* synthetic */ void T2(zx1 zx1Var, int i) {
        if (zx1Var.D0.v(i) != null) {
            ot2 ot2VarC = zx1Var.E0.c(i);
            zx1Var.E0.f(i);
            zx1Var.x0.u(i);
            if (ot2VarC.c()) {
                zx1Var.x0.n(i - 1, 1);
            }
        }
    }

    public static /* synthetic */ void W2(zx1 zx1Var, Boolean bool) {
        zx1Var.o0.setSearchVisible(zx1Var.r0.length() > 0 || !bool.booleanValue());
        zx1Var.o0.setEmpty(bool.booleanValue());
        zx1Var.v0.setEnabled(!bool.booleanValue());
    }

    public static /* synthetic */ Boolean X2(zx1 zx1Var, String str, List list, Uri uri) {
        zx1Var.getClass();
        if (!pr3.c(str, list) || !q01.b(zx1Var.F(), Uri.fromFile(new File(str)), uri)) {
            return Boolean.FALSE;
        }
        t11.g(str);
        return Boolean.TRUE;
    }

    public static /* synthetic */ void Y2(zx1 zx1Var, String str, Boolean bool) {
        zx1Var.q3();
        if (bool.booleanValue()) {
            if (str != null) {
                ab2.l(zx1Var.F(), dc2.P8, zx1Var.F().getString(dc2.S4, str));
            } else {
                ab2.p(zx1Var.F(), dc2.V4, mb2.e0);
            }
        }
    }

    public static /* synthetic */ void Z2(zx1 zx1Var, Throwable th) {
        zx1Var.q3();
        he3.j(th);
    }

    public static /* synthetic */ void b3(zx1 zx1Var, String str, Boolean bool) {
        zx1Var.getClass();
        if (bool.booleanValue()) {
            if (str != null) {
                ab2.l(zx1Var.F(), dc2.P8, zx1Var.F().getString(dc2.S4, str));
            } else {
                ab2.p(zx1Var.F(), dc2.V4, mb2.e0);
            }
        }
    }

    public static /* synthetic */ void d3(final zx1 zx1Var, View view) {
        if (view == zx1Var.v0) {
            nt1 nt1Var = zx1Var.F0;
            nt1Var.k(!nt1Var.c());
            return;
        }
        if (view != zx1Var.t0) {
            if (view == zx1Var.u0) {
                mj0.f(view, zx1Var.F0, new m20() { // from class: yx1
                    @Override // defpackage.m20
                    public final void accept(Object obj) {
                        this.a.p3((int[]) obj);
                    }
                });
                return;
            } else {
                if (view == zx1Var.w0) {
                    zx1Var.t3();
                    return;
                }
                return;
            }
        }
        int iG = zx1Var.x0.g();
        if (iG == 0) {
            return;
        }
        int iA = zx1Var.F0.a();
        nt1 nt1Var2 = zx1Var.F0;
        if (iG == iA) {
            nt1Var2.l(0, iG);
        } else {
            nt1Var2.f(0, iG);
        }
        zx1Var.x0.q(0, iG);
    }

    public static /* synthetic */ void e3(zx1 zx1Var, View view, int i, jy1 jy1Var) {
        if (!zx1Var.F0.c()) {
            zx1Var.y3(jy1Var, 0);
        } else {
            zx1Var.F0.h(i);
            zx1Var.x0.n(i, Boolean.valueOf(zx1Var.F0.d(i)));
        }
    }

    public static /* synthetic */ Boolean f3(zx1 zx1Var, Uri uri) {
        zx1Var.getClass();
        boolean z = false;
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(q01.i(zx1Var.F(), zx1Var.z0));
            try {
                OutputStream outputStreamL = q01.l(zx1Var.F(), uri);
                if (outputStreamL != null) {
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i = bufferedInputStream.read(bArr);
                            if (i <= 0) {
                                break;
                            }
                            outputStreamL.write(bArr, 0, i);
                            outputStreamL.flush();
                            try {
                                bufferedInputStream.close();
                            } catch (Throwable th) {
                                th.addSuppressed(th);
                            }
                            throw th;
                        }
                        z = true;
                    } catch (Throwable th2) {
                        try {
                            outputStreamL.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                }
                if (outputStreamL != null) {
                    outputStreamL.close();
                }
                bufferedInputStream.close();
            } catch (Throwable th4) {
                bufferedInputStream.close();
                throw th4;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (z) {
            zx1Var.A3(zx1Var.z0, uri);
        }
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ void g3(zx1 zx1Var, CharSequence charSequence) {
        zx1Var.D0.w(charSequence.toString());
        zx1Var.F0.k(false);
    }

    private void q3() {
        com.tuyafeng.support.dialog.a aVar = this.A0;
        if (aVar == null) {
            return;
        }
        aVar.p();
        this.A0 = null;
    }

    private void v3() {
        this.F0.i(new a());
    }

    private void x3() {
        Bundle bundleC = xv.d().c("OFFLINE_CACHE");
        if (bundleC != null) {
            this.r0.setText(bundleC.getString("query", ""));
        }
        ((ax1) ki2.a(this.r0).n(new l20() { // from class: tx1
            @Override // defpackage.l20
            public final void accept(Object obj) {
                this.c.D0.s();
            }
        }).h(200L, TimeUnit.MILLISECONDS).E(j4.b()).N(ji2.a(Y0()))).a(new l20() { // from class: ux1
            @Override // defpackage.l20
            public final void accept(Object obj) {
                zx1.g3(this.c, (CharSequence) obj);
            }
        }, new qx2());
        this.s0.setOnMenuClickListener(new View.OnClickListener() { // from class: vx1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                zx1.d3(this.a, view);
            }
        });
    }

    public final void A3(Uri uri, Uri uri2) {
        if (q01.q(uri) && q01.q(uri2)) {
            String path = uri.getPath();
            String path2 = uri2.getPath();
            if (path == null || path2 == null) {
                return;
            }
            try {
                long jLastModified = new File(path).lastModified();
                if (jLastModified > 0) {
                    new File(path2).setLastModified(jLastModified);
                }
            } catch (Exception e) {
                he3.b(e);
            }
        }
    }

    public final void D3(final View view, final jy1 jy1Var, final int i) {
        ArrayList arrayList = new ArrayList();
        if (jy1Var.g()) {
            arrayList.add(new ds1(1, U0(dc2.Ja), mb2.h0));
            arrayList.add(new ds1(2, U0(dc2.s9), mb2.f0));
        } else {
            arrayList.add(new ds1(5, U0(dc2.k9), mb2.j1));
            arrayList.add(new ds1(6, U0(dc2.l9), mb2.k1));
        }
        arrayList.add(new ds1(7, U0(dc2.Vc), mb2.U1));
        arrayList.add(new ds1(3, U0(dc2.N4), mb2.R));
        arrayList.add(new ds1(4, U0(dc2.d3), mb2.N, true));
        com.tuyafeng.support.dialog.a.m(F()).I(arrayList, new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: xx1
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view2, int i2, long j) {
                zx1.Q2(this.a, jy1Var, view, i, view2, i2, j);
            }
        }).p0(view);
    }

    @Override // androidx.fragment.app.Fragment
    public void J1() {
        B3();
        super.J1();
    }

    @Override // hf2.c
    public boolean N() {
        if (this.F0.c()) {
            this.F0.k(false);
            return true;
        }
        if (this.r0.getText().length() <= 0) {
            return false;
        }
        this.r0.setText("");
        this.r0.clearFocus();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        v3();
        u3();
        x3();
        w3();
    }

    @Override // hf2.c
    public boolean l() {
        return !this.F0.c() && this.r0.getText().length() == 0;
    }

    public final void o3(View view, jy1 jy1Var, final int i) {
        if (jy1Var == null) {
            return;
        }
        mj0.e(view, jy1Var.d(), new Runnable() { // from class: nx1
            @Override // java.lang.Runnable
            public final void run() {
                zx1.T2(this.c, i);
            }
        });
    }

    public final void p3(int[] iArr) {
        for (int i : iArr) {
            if (this.D0.v(i) != null) {
                ot2 ot2VarC = this.E0.c(i);
                this.E0.f(i);
                this.x0.u(i);
                if (ot2VarC.c()) {
                    this.x0.n(i - 1, 1);
                }
            }
        }
        this.F0.k(false);
    }

    @Override // androidx.fragment.app.Fragment
    public void q1(Context context) {
        super.q1(context);
        sg1.b(context).c().a().a(this);
    }

    public final void r3(final Uri uri, final String str) {
        if (uri == null || this.z0 == null) {
            return;
        }
        ((ax1) iw1.x(new Callable() { // from class: ox1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return zx1.f3(this.c, uri);
            }
        }).I(tk2.c()).E(j4.b()).N(ji2.b(this, Lifecycle.Event.ON_DESTROY))).a(new l20() { // from class: px1
            @Override // defpackage.l20
            public final void accept(Object obj) {
                zx1.b3(this.c, str, (Boolean) obj);
            }
        }, new c73());
    }

    public final void s3(final Uri uri, final String str) {
        List list;
        final String strJ;
        jy1 jy1Var;
        String path;
        if (uri == null) {
            return;
        }
        int[] iArrB = this.F0.b(false);
        if (iArrB.length == 0 || (list = (List) this.D0.r().e()) == null || (strJ = t11.j(F(), "temp", UUID.randomUUID().toString())) == null) {
            return;
        }
        final ArrayList arrayList = new ArrayList();
        for (int i : iArrB) {
            if (i < list.size() && (jy1Var = (jy1) list.get(i)) != null && jy1Var.a() != null && (path = jy1Var.a().getPath()) != null && !path.isEmpty()) {
                arrayList.add(new File(path));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        E3();
        ((ax1) iw1.x(new Callable() { // from class: kx1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return zx1.X2(this.c, strJ, arrayList, uri);
            }
        }).I(tk2.c()).E(j4.b()).N(ji2.b(this, Lifecycle.Event.ON_DESTROY))).a(new l20() { // from class: lx1
            @Override // defpackage.l20
            public final void accept(Object obj) {
                zx1.Y2(this.c, str, (Boolean) obj);
            }
        }, new l20() { // from class: mx1
            @Override // defpackage.l20
            public final void accept(Object obj) {
                zx1.Z2(this.c, (Throwable) obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        this.C0 = (wf2) new k(x2(), sg1.n()).a(wf2.class);
    }

    public final void t3() {
        List list;
        int iA = this.F0.c() ? this.F0.a() : 0;
        if (iA <= 0) {
            return;
        }
        if (iA != 1) {
            this.I0.d(String.format(Locale.getDefault(), "%s_%s.zip", U0(dc2.Zb), ro1.d()), new ec0.a() { // from class: jx1
                @Override // ec0.a
                public final void a(Uri uri, String str) {
                    this.a.s3(uri, str);
                }
            });
            return;
        }
        int[] iArrB = this.F0.b(false);
        if (iArrB.length == 0 || (list = (List) this.D0.r().e()) == null || iArrB[0] >= list.size()) {
            return;
        }
        jy1 jy1Var = (jy1) list.get(iArrB[0]);
        this.z0 = jy1Var.a();
        try {
            if (jy1Var.g()) {
                this.G0.d(jy1Var.d() + ".pdf", new ix1(this));
                return;
            }
            this.H0.d(jy1Var.d() + ".mht", new ix1(this));
        } catch (Exception e) {
            he3.j(e);
        }
    }

    public final void u3() {
        this.x0 = new st1(new ArrayList());
        b bVar = new b(this.F0);
        bVar.q(new gz1() { // from class: rx1
            @Override // defpackage.gz1
            public final void a(View view, int i, Object obj) {
                zx1.e3(this.a, view, i, (jy1) obj);
            }
        });
        bVar.r(new hz1() { // from class: sx1
            @Override // defpackage.hz1
            public final boolean a(View view, int i, Object obj) {
                return zx1.R2(this.a, view, i, (jy1) obj);
            }
        });
        this.x0.L(jy1.class, bVar);
        this.p0.setAdapter(this.x0);
        wn0 wn0Var = new wn0(F(), new c());
        this.B0 = wn0Var;
        wn0Var.p(sn3.f(F(), so1.b(F()) ? 48.0f : -48.0f));
        this.B0.o(new d());
        this.p0.n(this.B0);
    }

    public final void w3() {
        this.D0.r().g(Y0(), new fx1() { // from class: hx1
            @Override // defpackage.fx1
            public final void a(Object obj) {
                zx1.S2(this.a, (List) obj);
            }
        });
        this.D0.t().g(Y0(), new fx1() { // from class: qx1
            @Override // defpackage.fx1
            public final void a(Object obj) {
                zx1.W2(this.a, (Boolean) obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View x1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        zz zzVar = new zz(F());
        zzVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        RecyclerView recyclerView = zzVar.c;
        this.p0 = recyclerView;
        recyclerView.setHasFixedSize(true);
        this.E0.h(new og0(F()));
        Context contextF = F();
        nt2 nt2Var = this.E0;
        Objects.requireNonNull(nt2Var);
        qt2 qt2Var = new qt2(contextF, new in0(nt2Var));
        qt2Var.n(e00.a(F(), fb2.b));
        this.p0.k(qt2Var);
        this.p0.n(qt2Var);
        this.r0 = zzVar.n;
        zzVar.setSearchVisible(false);
        this.q0 = zzVar.m;
        se3 se3Var = zzVar.o;
        this.s0 = se3Var;
        TextView textViewB = se3Var.b(ub2.z1, dc2.Fc);
        this.t0 = textViewB;
        textViewB.setVisibility(8);
        TextView textViewC = this.s0.c(new ds1(ub2.t1, U0(dc2.d3), true));
        this.u0 = textViewC;
        textViewC.setEnabled(false);
        this.u0.setVisibility(8);
        TextView textViewB2 = this.s0.b(ub2.v1, dc2.N4);
        this.w0 = textViewB2;
        textViewB2.setEnabled(false);
        this.w0.setVisibility(8);
        this.v0 = this.s0.e(ub2.u1, dc2.c4);
        this.o0 = zzVar;
        return zzVar;
    }

    public final void y3(jy1 jy1Var, int i) {
        if (jy1Var.g()) {
            z3(jy1Var.f());
        } else {
            this.C0.K(jy1Var.f(), i);
        }
    }

    public final void z3(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        FragmentUtils.j(H0(), k52.class, kv.b().e("pdfPath", str).a());
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class d implements wn0.b {
        public d() {
        }

        @Override // wn0.b
        public void a(boolean z) {
            zx1.this.C0.P(!z);
        }

        @Override // wn0.b
        public void b(boolean z) {
        }
    }
}
