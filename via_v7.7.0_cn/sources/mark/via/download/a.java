package mark.via.download;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tuyafeng.support.utils.FragmentUtils;
import defpackage.ab2;
import defpackage.as1;
import defpackage.ax1;
import defpackage.bo0;
import defpackage.c03;
import defpackage.c73;
import defpackage.ce3;
import defpackage.dc2;
import defpackage.dl0;
import defpackage.ds1;
import defpackage.e00;
import defpackage.ed;
import defpackage.et1;
import defpackage.f53;
import defpackage.fb2;
import defpackage.g82;
import defpackage.gz1;
import defpackage.he3;
import defpackage.i33;
import defpackage.in0;
import defpackage.j4;
import defpackage.ji2;
import defpackage.k52;
import defpackage.kb2;
import defpackage.ki2;
import defpackage.kv;
import defpackage.l02;
import defpackage.l20;
import defpackage.m02;
import defpackage.m6;
import defpackage.mb2;
import defpackage.mj0;
import defpackage.nt1;
import defpackage.nt2;
import defpackage.nz2;
import defpackage.o1;
import defpackage.o73;
import defpackage.od3;
import defpackage.og0;
import defpackage.om1;
import defpackage.ot2;
import defpackage.pe3;
import defpackage.pn0;
import defpackage.pr1;
import defpackage.pt2;
import defpackage.q01;
import defpackage.q52;
import defpackage.qe3;
import defpackage.ql0;
import defpackage.qn0;
import defpackage.qt2;
import defpackage.qx2;
import defpackage.qz1;
import defpackage.r02;
import defpackage.r73;
import defpackage.rh1;
import defpackage.rl0;
import defpackage.rr3;
import defpackage.se3;
import defpackage.sg1;
import defpackage.sj3;
import defpackage.sn3;
import defpackage.so1;
import defpackage.st1;
import defpackage.sz1;
import defpackage.tk0;
import defpackage.tk2;
import defpackage.ub2;
import defpackage.un0;
import defpackage.vn0;
import defpackage.vw1;
import defpackage.wa3;
import defpackage.wn0;
import defpackage.x1;
import defpackage.xd3;
import defpackage.xy0;
import defpackage.y11;
import defpackage.y93;
import defpackage.zy2;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import mark.via.common.util.LocalNetworkPermission;
import mark.via.download.a;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class a extends zy2 implements sz1, qz1 {
    public FrameLayout A0;
    public RecyclerView B0;
    public TextView C0;
    public EditText D0;
    public qn0 E0;
    public nt1 F0;
    public vw1 G0;
    public st1 H0;
    public DownloadTaskViewDelegate I0;
    public String J0;
    public wn0 K0;
    public r73 M0;
    public String[] Q0;
    public int R0;
    public Runnable T0;
    public y11 s0;
    public int t0;
    public long u0;
    public se3 v0;
    public TextView w0;
    public TextView x0;
    public TextView y0;
    public TextView z0;
    public int r0 = 0;
    public boolean L0 = true;
    public final nt2 N0 = new nt2();
    public final HashMap O0 = new HashMap();
    public final LocalNetworkPermission P0 = new LocalNetworkPermission(this);
    public WeakReference S0 = null;
    public final x1 U0 = q52.e(this, new Runnable() { // from class: an0
        @Override // java.lang.Runnable
        public final void run() {
            this.c.w4();
        }
    }, new Runnable() { // from class: en0
        @Override // java.lang.Runnable
        public final void run() {
            a.n3(this.c);
        }
    });
    public final x1 V0 = t2(new o73(), new o1() { // from class: fn0
        @Override // defpackage.o1
        public final void a(Object obj) {
            a.y3(this.a, (Uri) obj);
        }
    });

    /* JADX INFO: renamed from: mark.via.download.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class C0043a implements RadioGroup.OnCheckedChangeListener {
        public C0043a() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            int i2 = a.this.r0;
            if (i == ub2.I) {
                i2 = 0;
            } else if (i == ub2.J) {
                i2 = 3;
            } else if (i == ub2.K) {
                i2 = 5;
            } else if (i == ub2.M) {
                i2 = 6;
            } else if (i == ub2.N) {
                i2 = 7;
            } else if (i == ub2.P) {
                i2 = 2;
            } else if (i == ub2.O) {
                i2 = 8;
            } else if (i == ub2.L) {
                i2 = 1;
            }
            if (i2 != a.this.r0) {
                a.this.r0 = i2;
                a.this.k4(true);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements nt1.a {
        public b() {
        }

        @Override // nt1.a
        public void a(int i) {
            a.this.x0.setText(a.this.H0.g() > 0 && a.this.H0.g() == i ? dc2.k3 : dc2.Fc);
            a.this.y0.setEnabled(i > 0);
            TextView textView = a.this.y0;
            a aVar = a.this;
            textView.setText(i == 0 ? aVar.U0(dc2.d3) : aVar.V0(dc2.g3, Integer.valueOf(i)));
        }

        @Override // nt1.a
        public void b(boolean z) {
            a.this.I0.P(z);
            a.this.H0.l();
            a.this.x4(z);
            if (z) {
                a(a.this.F0.a());
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c implements vn0 {
        public c() {
        }

        @Override // defpackage.vn0
        public boolean a(int i) {
            return a.this.F0.d(i);
        }

        @Override // defpackage.vn0
        public void b(int i, boolean z) {
            if (a.this.F0.j(i, z)) {
                a.this.H0.m(i);
            }
        }

        @Override // defpackage.vn0
        public boolean c(int i) {
            return a.this.F0.c();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class e implements om1 {
        public e() {
        }

        public static /* synthetic */ long e(rl0 rl0Var) {
            return rl0Var.b() * 1000;
        }

        @Override // defpackage.om1
        public void c(List list) {
            a.this.N0.g(list, new pt2() { // from class: kn0
                @Override // defpackage.pt2
                public final long a(Object obj) {
                    return a.e.e((rl0) obj);
                }
            });
            a.this.H0.l();
            a.this.n4(list.isEmpty());
        }

        @Override // defpackage.om1
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void a(int i, rl0 rl0Var) {
            a.b4(a.this);
            a.this.N0.a(rl0Var.b() * 1000);
            a.this.H0.o(i);
            a.this.n4(false);
        }

        @Override // defpackage.om1
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void d(int i, rl0 rl0Var) {
            a.c4(a.this);
            ot2 ot2VarC = a.this.N0.c(i);
            a.this.N0.f(i);
            a.this.H0.u(i);
            if (ot2VarC.c()) {
                a.this.H0.n(i - 1, Boolean.FALSE);
            }
            a aVar = a.this;
            aVar.n4(aVar.G0.e());
        }

        @Override // defpackage.om1
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void b(int i, rl0 rl0Var, Object obj) {
            a.this.H0.n(i, obj);
        }
    }

    public static /* synthetic */ boolean A3(a aVar, long j, Pair pair) {
        return j == aVar.u0;
    }

    public static /* synthetic */ void B3(a aVar, int i, View view, rl0 rl0Var, View view2, int i2, long j) {
        aVar.getClass();
        switch ((int) j) {
            case 1:
                aVar.p4(i);
                break;
            case 2:
                aVar.v4(view, rl0Var);
                break;
            case 3:
                aVar.r4(i);
                break;
            case 4:
                aVar.d4(i);
                break;
            case 5:
                aVar.y4(i);
                break;
            case 6:
                aVar.o4((rl0) aVar.G0.c(i), true);
                break;
            case 7:
                aVar.A4(rl0Var.j(), rl0Var.l());
                break;
        }
    }

    public static /* synthetic */ void C3(final a aVar, View view, final com.tuyafeng.support.dialog.a.d dVar) {
        aVar.getClass();
        ((c03) nz2.k(new Callable() { // from class: km0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return a.c3(this.c, dVar);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(aVar.Y0()))).a(new l20() { // from class: lm0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                a.m3(this.c, (int[]) obj);
            }
        }, new c73());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D4(boolean z) {
        r73 r73Var;
        if (S2() && (r73Var = this.M0) != null) {
            r73Var.setGestureEnabled(z);
        }
    }

    public static /* synthetic */ boolean E3(a aVar, View view, int i, rl0 rl0Var) {
        if (aVar.F0.c()) {
            aVar.K0.n(true, i);
            return true;
        }
        aVar.B4(view, i);
        return true;
    }

    public static /* synthetic */ void F3(a aVar, boolean z, Pair pair) {
        aVar.getClass();
        List list = (List) pair.first;
        aVar.t0 = ((Integer) pair.second).intValue();
        nt1 nt1Var = aVar.F0;
        nt1Var.k(nt1Var.c() && !list.isEmpty());
        if (z && aVar.F0.c()) {
            aVar.F0.n();
        }
        aVar.G0.l(list);
    }

    public static /* synthetic */ void G3(a aVar, long j, int i, int i2, String str) {
        aVar.O0.put(Long.valueOf(j), str);
        WeakReference weakReference = aVar.S0;
        com.tuyafeng.support.dialog.a aVar2 = weakReference == null ? null : (com.tuyafeng.support.dialog.a) weakReference.get();
        if (str.isEmpty() || i != aVar.R0 || aVar2 == null || !aVar2.t()) {
            return;
        }
        RecyclerView.o layoutManager = aVar.B0.getLayoutManager();
        View viewD = layoutManager != null ? layoutManager.D(i2) : null;
        if (viewD == null) {
            return;
        }
        aVar.B4(viewD, i2);
    }

    public static /* synthetic */ void I3(a aVar, long j, Object obj) {
        int iI4 = aVar.i4(j);
        if (iI4 >= 0) {
            aVar.H0.n(iI4, obj);
        }
    }

    public static /* synthetic */ void K3(a aVar, rl0 rl0Var) {
        if (q01.p(aVar.F(), rl0Var.f()) && !q01.e(aVar.F(), rl0Var.f())) {
            if (aVar.J0.equals(rl0Var.m())) {
                return;
            } else {
                rl0Var.L(aVar.J0);
            }
        }
        aVar.C4(rl0Var, true);
    }

    public static /* synthetic */ void L3(final a aVar, View view, com.tuyafeng.support.dialog.a.d dVar) {
        aVar.getClass();
        String[] strArr = dVar.c;
        if (strArr == null || strArr.length < 2) {
            return;
        }
        String str = strArr[0];
        sj3 sj3Var = sj3.a;
        if (!sj3Var.u(str) || !sj3Var.v(str)) {
            ab2.p(aVar.F(), dc2.V0, mb2.r2);
            return;
        }
        String strB = pn0.b(Uri.parse(str).getEncodedPath(), null, null);
        String str2 = dVar.c[1];
        if (str2 == null || str2.isEmpty()) {
            str2 = strB;
        }
        String strL4 = l4(str2);
        if (strL4 == null && !str2.equals(strB)) {
            strL4 = l4(strB);
        }
        final rl0 rl0Var = new rl0();
        rl0Var.K(str2);
        rl0Var.L(aVar.J0);
        rl0Var.T(str);
        rl0Var.O(true);
        rl0Var.x(8);
        rl0Var.U(strL4 == null);
        if (strL4 == null) {
            strL4 = "application/octet-stream";
        }
        rl0Var.J(strL4);
        rl0Var.Q(90);
        aVar.Q0 = dVar.c;
        aVar.P0.g(str, new Runnable() { // from class: nm0
            @Override // java.lang.Runnable
            public final void run() {
                a.b3(this.c, rl0Var);
            }
        });
    }

    public static /* synthetic */ String N3(a aVar, rl0 rl0Var) throws IOException {
        InputStream inputStreamOpenInputStream = aVar.F().getContentResolver().openInputStream(rl0Var.f());
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream);
            if (bitmapDecodeStream == null) {
                if (inputStreamOpenInputStream != null) {
                    inputStreamOpenInputStream.close();
                }
                return "";
            }
            try {
                String strM = f53.m(rr3.d(bitmapDecodeStream));
                if (!bitmapDecodeStream.isRecycled()) {
                    bitmapDecodeStream.recycle();
                }
                if (inputStreamOpenInputStream != null) {
                    inputStreamOpenInputStream.close();
                }
                return strM;
            } catch (Throwable th) {
                if (!bitmapDecodeStream.isRecycled()) {
                    bitmapDecodeStream.recycle();
                }
                throw th;
            }
        } catch (Throwable th2) {
            if (inputStreamOpenInputStream != null) {
                try {
                    inputStreamOpenInputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    public static /* synthetic */ void Y2(a aVar, int i, Boolean bool) {
        aVar.getClass();
        if (bool.booleanValue()) {
            aVar.G0.j(i);
        }
    }

    public static /* synthetic */ Uri Z2(a aVar, rl0 rl0Var, String str, String str2) {
        if (q01.s(aVar.F(), rl0Var.f(), str)) {
            return rl0Var.f();
        }
        Uri uriC = q01.c(aVar.F(), rl0Var.m(), str, str2);
        if (q01.r(aVar.F(), rl0Var.f(), uriC)) {
            return uriC;
        }
        return null;
    }

    public static /* synthetic */ void a3(final a aVar, View view, int i) {
        final rl0 rl0Var = (rl0) aVar.G0.c(i);
        if (ql0.d(rl0Var.q())) {
            tk0.a(aVar.F(), rl0Var.j());
        } else {
            aVar.P0.g(rl0Var.t(), new Runnable() { // from class: dm0
                @Override // java.lang.Runnable
                public final void run() {
                    this.c.C4(rl0Var, false);
                }
            });
        }
    }

    public static /* synthetic */ void b3(a aVar, rl0 rl0Var) {
        aVar.Q0 = null;
        aVar.C4(rl0Var, false);
    }

    public static /* synthetic */ int b4(a aVar) {
        int i = aVar.t0;
        aVar.t0 = i + 1;
        return i;
    }

    public static /* synthetic */ int[] c3(a aVar, com.tuyafeng.support.dialog.a.d dVar) {
        int[] iArrB = aVar.F0.b(true);
        int[] iArr = new int[iArrB.length];
        int i = 0;
        for (int i2 : iArrB) {
            rl0 rl0Var = (rl0) aVar.G0.c(i2);
            if (aVar.e4(rl0Var, !ql0.e(rl0Var.q()) || dVar.b)) {
                iArr[i] = i2;
                i++;
            }
        }
        return iArr;
    }

    public static /* synthetic */ int c4(a aVar) {
        int i = aVar.t0;
        aVar.t0 = i - 1;
        return i;
    }

    public static /* synthetic */ void e3(a aVar, View view) {
        if (view == aVar.w0) {
            aVar.t4();
            return;
        }
        if (view == aVar.z0) {
            nt1 nt1Var = aVar.F0;
            nt1Var.k(!nt1Var.c());
            return;
        }
        if (view != aVar.x0) {
            if (view == aVar.y0) {
                aVar.q4();
                return;
            }
            return;
        }
        int iG = aVar.H0.g();
        if (iG == 0) {
            return;
        }
        int iA = aVar.F0.a();
        nt1 nt1Var2 = aVar.F0;
        if (iG == iA) {
            nt1Var2.l(0, iG);
        } else {
            nt1Var2.f(0, iG);
        }
        aVar.H0.q(0, iG);
    }

    public static /* synthetic */ void f3(a aVar, Runnable runnable, Uri uri, View view, com.tuyafeng.support.dialog.a.d dVar) {
        aVar.T0 = runnable;
        try {
            aVar.V0.a(uri);
        } catch (Exception e2) {
            aVar.T0 = null;
            he3.j(e2);
        }
    }

    public static /* synthetic */ void g3(a aVar, com.tuyafeng.support.dialog.a aVar2, String str, Context context, View view, int i, l02 l02Var) {
        aVar.getClass();
        aVar2.p();
        if (!aVar.d1() || aVar.k1() || r02.e(aVar, l02Var, str)) {
            return;
        }
        ab2.p(context, dc2.x9, mb2.r2);
    }

    public static /* synthetic */ void i3(a aVar, View view, int i, rl0 rl0Var) {
        if (!aVar.F0.c()) {
            aVar.o4((rl0) aVar.G0.c(i), false);
        } else {
            aVar.F0.h(i);
            aVar.H0.m(i);
        }
    }

    public static /* synthetic */ Pair k3(a aVar, int i, String str) {
        List<rl0> listA = aVar.E0.a();
        if (i == 0 && str.isEmpty()) {
            return Pair.create(listA, Integer.valueOf(listA.size()));
        }
        ArrayList arrayList = new ArrayList();
        for (rl0 rl0Var : listA) {
            if (aVar.g4(rl0Var, str, i)) {
                arrayList.add(rl0Var);
            }
        }
        return Pair.create(arrayList, Integer.valueOf(listA.size()));
    }

    public static /* synthetic */ void l3(final a aVar, boolean z, final rl0 rl0Var, final int i, View view, com.tuyafeng.support.dialog.a.d dVar) {
        aVar.getClass();
        final boolean z2 = !z || dVar.b;
        ((c03) nz2.k(new Callable() { // from class: zm0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Boolean.valueOf(this.c.e4(rl0Var, z2));
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(aVar.Y0()))).a(new l20() { // from class: bn0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                a.Y2(this.c, i, (Boolean) obj);
            }
        }, new c73());
    }

    public static String l4(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf > 0) {
            return et1.c(str.substring(iLastIndexOf + 1), null);
        }
        return null;
    }

    public static /* synthetic */ void m3(a aVar, int[] iArr) {
        aVar.getClass();
        for (int i : iArr) {
            aVar.G0.j(i);
        }
        aVar.F0.k(false);
    }

    public static Bundle m4(boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("draggable", z);
        return bundle;
    }

    public static /* synthetic */ void n3(a aVar) {
        aVar.T0 = null;
        q52.f(aVar.F(), dc2.xa);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n4(boolean z) {
        boolean z2 = this.D0.length() > 0 || this.t0 > 0;
        if (!z2 && this.D0.hasFocus()) {
            m6.c(this.D0);
            this.D0.clearFocus();
        }
        this.D0.setVisibility(z2 ? 0 : 8);
        ((View) this.s0.getParent()).setVisibility(z2 ? 0 : 8);
        if (z == (this.A0.getVisibility() == 8)) {
            return;
        }
        this.z0.setEnabled(!z);
        FrameLayout frameLayout = this.A0;
        if (z) {
            frameLayout.setVisibility(8);
            this.C0.setVisibility(0);
        } else {
            frameLayout.setVisibility(0);
            this.C0.setVisibility(8);
        }
    }

    public static /* synthetic */ void o3(a aVar, rl0 rl0Var, String str, Uri uri) {
        rl0Var.K(q01.k(aVar.F(), uri));
        if (str != null) {
            rl0Var.J(str);
        }
        rl0Var.C(uri);
        aVar.E0.b(rl0Var);
        aVar.E4(rl0Var, false);
    }

    public static /* synthetic */ void p3(final a aVar, final rl0 rl0Var, View view, com.tuyafeng.support.dialog.a.d dVar) {
        aVar.getClass();
        if (e00.e(dVar.c, 1)) {
            return;
        }
        final String str = dVar.c[0];
        if (rl0Var.l().equalsIgnoreCase(str)) {
            return;
        }
        int iLastIndexOf = str.lastIndexOf(46);
        final String strC = iLastIndexOf > 0 ? et1.c(str.substring(iLastIndexOf + 1), "application/octet-stream") : "application/octet-stream";
        ((as1) pr1.i(new Callable() { // from class: cn0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return a.Z2(this.c, rl0Var, str, strC);
            }
        }).o(tk2.c()).l(j4.b()).q(ji2.a(aVar.Y0()))).a(new l20() { // from class: dn0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                a.o3(this.c, rl0Var, strC, (Uri) obj);
            }
        }, new c73());
    }

    public static /* synthetic */ boolean r3(a aVar, int i, List list) {
        return i == aVar.R0;
    }

    public static /* synthetic */ void t3(a aVar, CharSequence charSequence) {
        aVar.u0++;
    }

    public static /* synthetic */ void v3(EditText editText, View view, boolean z) {
        if (z) {
            String string = editText.getText().toString();
            int iLastIndexOf = string.lastIndexOf(46);
            if (iLastIndexOf == -1 || string.length() - iLastIndexOf >= 7) {
                editText.selectAll();
            } else {
                editText.setSelection(0, iLastIndexOf);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x4(boolean z) {
        this.z0.setText(z ? dc2.A3 : dc2.c4);
        this.x0.setVisibility(z ? 0 : 8);
        this.y0.setVisibility(z ? 0 : 8);
        this.w0.setVisibility(z ? 8 : 0);
    }

    public static /* synthetic */ void y3(a aVar, Uri uri) {
        if (uri == null) {
            aVar.T0 = null;
            return;
        }
        aVar.F().getContentResolver().takePersistableUriPermission(uri, 3);
        sg1.j().q(uri.toString());
        aVar.J0 = sg1.j().v();
        aVar.w4();
    }

    public static /* synthetic */ void z3(a aVar, RecyclerView recyclerView, DownloadTaskViewDelegate downloadTaskViewDelegate) {
        if (aVar.B0 == recyclerView && aVar.I0 == downloadTaskViewDelegate && recyclerView.isAttachedToWindow()) {
            downloadTaskViewDelegate.U(true);
            RecyclerView.o layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                int iA2 = linearLayoutManager.a2();
                int iD2 = linearLayoutManager.d2();
                if (iA2 == -1 || iD2 < iA2) {
                    return;
                }
                aVar.H0.r(iA2, (iD2 - iA2) + 1, 2);
            }
        }
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void A1() {
        this.T0 = null;
        DownloadTaskViewDelegate downloadTaskViewDelegate = this.I0;
        if (downloadTaskViewDelegate != null) {
            downloadTaskViewDelegate.M();
        }
        super.A1();
    }

    public final void A4(long j, String str) {
        final String str2 = (String) this.O0.get(Long.valueOf(j));
        if (str2 == null || str2.isEmpty()) {
            return;
        }
        com.tuyafeng.support.dialog.a aVarD0 = com.tuyafeng.support.dialog.a.m(F()).l0(str).P(str2).d0(dc2.U8, null);
        if (sj3.a.u(str2)) {
            aVarD0.Z(dc2.a9, new View.OnClickListener() { // from class: sm0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    uu.P(this.a.F(), str2);
                }
            });
        } else {
            aVarD0.Z(dc2.C2, new View.OnClickListener() { // from class: tm0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ab2.b(this.a.F(), str2, dc2.D2);
                }
            });
        }
        aVarD0.m0();
    }

    public final void B4(final View view, final int i) {
        this.R0++;
        ArrayList arrayList = new ArrayList();
        final rl0 rl0Var = (rl0) this.G0.c(i);
        int iQ = rl0Var.q();
        if (ql0.e(iQ)) {
            arrayList.add(new ds1(6, U0(dc2.s9), mb2.f0));
            arrayList.add(new ds1(1, U0(dc2.ib), mb2.W));
        }
        if (!ql0.d(iQ) && rl0Var.t() != null && !rl0Var.t().isEmpty()) {
            arrayList.add(new ds1(2, U0(dc2.Ta), mb2.C1));
        }
        if (rl0Var.t() != null && !rl0Var.t().isEmpty()) {
            arrayList.add(new ds1(4, U0(dc2.w2), mb2.J));
        }
        String str = (String) this.O0.get(Long.valueOf(rl0Var.j()));
        if (str == null) {
            u4(i);
        } else if (!str.isEmpty()) {
            arrayList.add(new ds1(7, U0(dc2.ac), mb2.K1));
        }
        arrayList.add(new ds1(5, U0(dc2.Vc), mb2.U1));
        arrayList.add(new ds1(3, U0(dc2.d3), mb2.N, true));
        WeakReference weakReference = this.S0;
        com.tuyafeng.support.dialog.a aVar = weakReference == null ? null : (com.tuyafeng.support.dialog.a) weakReference.get();
        if (aVar != null && aVar.t()) {
            aVar.t0(arrayList);
            return;
        }
        com.tuyafeng.support.dialog.a aVarI = com.tuyafeng.support.dialog.a.m(F()).I(arrayList, new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: cm0
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view2, int i2, long j) {
                a.B3(this.a, i, view, rl0Var, view2, i2, j);
            }
        });
        this.S0 = new WeakReference(aVarI);
        aVarI.p0(view);
    }

    public final void C4(final rl0 rl0Var, final boolean z) {
        int i = un0.i(F(), rl0Var, this.J0);
        if (i == 2) {
            ab2.p(F(), dc2.H3, mb2.r2);
            return;
        }
        if (i == 3) {
            if (this.T0 == null) {
                s4(new Runnable() { // from class: um0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.c.C4(rl0Var, z);
                    }
                });
                return;
            }
            return;
        }
        if (rl0Var.j() != 0) {
            if (z || i == 1) {
                this.E0.b(rl0Var);
            }
            if (z) {
                tk0.b(F(), rl0Var.j());
                return;
            } else {
                tk0.c(F(), rl0Var.j());
                return;
            }
        }
        long jI = this.E0.i(rl0Var);
        if (jI <= 0) {
            return;
        }
        rl0Var.H(jI);
        tk0.c(F(), jI);
        int checkedRadioButtonId = this.s0.getCheckedRadioButtonId();
        int i2 = ub2.I;
        if (checkedRadioButtonId == i2) {
            this.G0.a(0, rl0Var);
        } else {
            this.s0.check(i2);
        }
        this.B0.q1(0);
    }

    public final void E4(rl0 rl0Var, boolean z) {
        int iI4;
        if (rl0Var == null || this.B0 == null || this.H0 == null || (iI4 = i4(rl0Var.j())) == -1) {
            return;
        }
        this.G0.k(iI4, rl0Var, z ? 1 : null);
    }

    @Override // defpackage.pb, androidx.fragment.app.Fragment
    public void J1() {
        this.E0.e(this);
        this.E0.f(this);
        super.J1();
    }

    @Override // defpackage.pb, androidx.fragment.app.Fragment
    public void O1() {
        super.O1();
        this.E0.c(this);
        this.E0.d(this);
        if (this.L0) {
            this.L0 = false;
        } else {
            k4(false);
        }
    }

    @Override // defpackage.zy2
    public void Q2() {
        if (S2()) {
            super.Q2();
        }
    }

    @Override // defpackage.zy2
    public void R2() {
        if (this.F0.c()) {
            this.F0.k(false);
        } else {
            super.R2();
        }
    }

    @Override // defpackage.qz1
    public void S(rl0 rl0Var, long j, long j2) {
        E4(rl0Var, true);
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.M0 = (r73) view.findViewById(sn3.a);
        ((ax1) ki2.a(this.D0).G(1L).n(new l20() { // from class: gn0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                a.t3(this.c, (CharSequence) obj);
            }
        }).h(100L, TimeUnit.MILLISECONDS).E(j4.b()).N(ji2.a(Y0()))).a(new l20() { // from class: hn0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                this.c.k4(true);
            }
        }, new qx2());
        this.s0.setOnCheckedChangeListener(new C0043a());
        this.E0 = y93.q(F());
        this.B0.setLayoutManager(new LinearLayoutManager(F()));
        androidx.recyclerview.widget.d dVar = new androidx.recyclerview.widget.d();
        dVar.V(false);
        this.B0.setItemAnimator(dVar);
        this.N0.h(new og0(F()));
        Context contextF = F();
        nt2 nt2Var = this.N0;
        Objects.requireNonNull(nt2Var);
        qt2 qt2Var = new qt2(contextF, new in0(nt2Var));
        qt2Var.n(e00.a(F(), fb2.b));
        this.B0.k(qt2Var);
        this.B0.n(qt2Var);
        this.G0 = new vw1();
        nt1 nt1Var = new nt1();
        this.F0 = nt1Var;
        nt1Var.i(new b());
        this.H0 = new st1(this.G0.d());
        DownloadTaskViewDelegate downloadTaskViewDelegate = new DownloadTaskViewDelegate();
        this.I0 = downloadTaskViewDelegate;
        downloadTaskViewDelegate.Q(new DownloadTaskViewDelegate.f() { // from class: jn0
            @Override // mark.via.download.DownloadTaskViewDelegate.f
            public final void a(View view2, int i, rl0 rl0Var) {
                a.i3(this.a, view2, i, rl0Var);
            }
        });
        this.I0.R(new DownloadTaskViewDelegate.g() { // from class: ul0
            @Override // mark.via.download.DownloadTaskViewDelegate.g
            public final boolean a(View view2, int i, rl0 rl0Var) {
                return a.E3(this.a, view2, i, rl0Var);
            }
        });
        this.I0.T(new DownloadTaskViewDelegate.h() { // from class: vl0
            @Override // mark.via.download.DownloadTaskViewDelegate.h
            public final void a(View view2, int i) {
                a.a3(this.a, view2, i);
            }
        });
        this.I0.O(new DownloadTaskViewDelegate.e() { // from class: wl0
            @Override // mark.via.download.DownloadTaskViewDelegate.e
            public final boolean a(int i, rl0 rl0Var) {
                return this.a.F0.d(i);
            }
        });
        this.I0.S(new DownloadTaskViewDelegate.i() { // from class: xl0
            @Override // mark.via.download.DownloadTaskViewDelegate.i
            public final void a(long j, Object obj) {
                a.I3(this.a, j, obj);
            }
        });
        this.H0.L(rl0.class, this.I0);
        this.B0.setAdapter(this.H0);
        f4();
        wn0 wn0Var = new wn0(F(), new c());
        this.K0 = wn0Var;
        wn0Var.p(sn3.f(F(), so1.b(F()) ? 48.0f : -48.0f));
        this.K0.o(new d());
        this.B0.n(this.K0);
        j4();
        this.J0 = sg1.j().v();
        this.L0 = true;
        k4(true);
        this.v0.setOnMenuClickListener(new View.OnClickListener() { // from class: yl0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                a.e3(this.a, view2);
            }
        });
    }

    @Override // defpackage.zy2
    public boolean S2() {
        return t0() == null || t0().getBoolean("draggable", true);
    }

    @Override // defpackage.zy2
    public View V2(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        this.D0 = new EditText(F());
        int dimensionPixelSize = O0().getDimensionPixelSize(kb2.x);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(dimensionPixelSize, sn3.f(F(), 10.0f), dimensionPixelSize, sn3.f(F(), 4.0f));
        sn3.P(this.D0, O0().getDimensionPixelSize(kb2.y), sn3.f(F(), 10.0f));
        this.D0.setBackgroundResource(e00.b(F(), fb2.a));
        od3.h(this.D0);
        this.D0.setTextSize(0, xd3.w(F()));
        this.D0.setTextColor(e00.a(F(), fb2.m));
        this.D0.setHintTextColor(e00.a(F(), fb2.l));
        this.D0.setCompoundDrawablePadding(sn3.f(F(), 12.0f));
        this.D0.setHint(dc2.rc);
        this.D0.setVisibility(8);
        this.D0.setInputType(1);
        this.D0.setImeOptions(6);
        Drawable drawableA = i33.a(F(), mb2.F);
        bo0.b(drawableA, e00.a(F(), fb2.j));
        sn3.L(this.D0, drawableA);
        ce3.o(this.D0);
        od3.d(this.D0);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(F());
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setVerticalScrollBarEnabled(false);
        horizontalScrollView.setVisibility(8);
        y11 y11Var = new y11(F());
        this.s0 = y11Var;
        sn3.P(y11Var, sn3.f(F(), 12.0f), sn3.f(F(), 2.0f));
        this.s0.setFilters(new ds1(ub2.I, U0(dc2.K3)), new ds1(ub2.M, U0(dc2.O3)), new ds1(ub2.K, U0(dc2.M3)), new ds1(ub2.J, U0(dc2.L3)), new ds1(ub2.N, U0(dc2.E6)), new ds1(ub2.P, U0(dc2.Q3)), new ds1(ub2.L, U0(dc2.N3)), new ds1(ub2.O, U0(dc2.P3)));
        this.s0.check(ub2.I);
        this.A0 = new FrameLayout(F());
        xy0 xy0Var = new xy0(F());
        this.B0 = xy0Var;
        xy0Var.setId(R.id.list);
        ce3.i(this.B0);
        ce3.e(this.B0);
        TextView textView = new TextView(F());
        this.C0 = textView;
        ce3.f(textView);
        this.C0.setTextSize(0, xd3.y(F()));
        this.C0.setTextColor(e00.a(F(), fb2.n));
        this.C0.setGravity(17);
        this.C0.setVisibility(8);
        se3 se3Var = new se3(F());
        this.v0 = se3Var;
        this.w0 = se3Var.b(ub2.s1, dc2.x8);
        TextView textViewB = this.v0.b(ub2.z1, dc2.Fc);
        this.x0 = textViewB;
        textViewB.setVisibility(8);
        TextView textViewC = this.v0.c(new ds1(ub2.t1, U0(dc2.d3), true));
        this.y0 = textViewC;
        textViewC.setEnabled(false);
        this.y0.setVisibility(8);
        this.z0 = this.v0.e(ub2.u1, dc2.c4);
        LinearLayout linearLayout = new LinearLayout(F());
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        linearLayout.setOrientation(1);
        linearLayout.addView(this.D0, layoutParams);
        horizontalScrollView.addView(this.s0, -1, -1);
        linearLayout.addView(horizontalScrollView, -1, sn3.f(F(), 36.0f));
        this.A0.addView(this.B0, -1, -1);
        linearLayout.addView(this.A0, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        linearLayout.addView(this.C0, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        linearLayout.addView(this.v0, -1, -2);
        return linearLayout;
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.b(pe3Var, U0(dc2.Z3));
    }

    @Override // defpackage.zy2
    public View X2(View view) {
        return (!(H0() instanceof wa3) || Build.VERSION.SDK_INT < 31) ? super.X2(view) : view;
    }

    public final void d4(int i) {
        rl0 rl0Var = (rl0) this.G0.c(i);
        if (rl0Var.t() == null || rl0Var.t().isEmpty()) {
            return;
        }
        ab2.a(F(), rl0Var.t());
    }

    public final boolean e4(final rl0 rl0Var, boolean z) {
        boolean zM = this.E0.m(rl0Var.j());
        if (zM) {
            ed.v(F()).z(rl0Var.t());
            if (z) {
                q01.e(F(), rl0Var.f());
            }
            final dl0 dl0VarE = dl0.e(F());
            this.B0.post(new Runnable() { // from class: ym0
                @Override // java.lang.Runnable
                public final void run() {
                    dl0VarE.b(rl0Var.j());
                }
            });
        }
        return zM;
    }

    public final void f4() {
        final RecyclerView recyclerView = this.B0;
        final DownloadTaskViewDelegate downloadTaskViewDelegate = this.I0;
        recyclerView.post(new Runnable() { // from class: am0
            @Override // java.lang.Runnable
            public final void run() {
                a.z3(this.c, recyclerView, downloadTaskViewDelegate);
            }
        });
    }

    public final boolean g4(rl0 rl0Var, String str, int i) {
        String strC;
        if (i != 0) {
            int iLastIndexOf = rl0Var.l().lastIndexOf(46);
            String str2 = "";
            if (iLastIndexOf > 0) {
                String lowerCase = rl0Var.l().substring(iLastIndexOf + 1).toLowerCase(Locale.ROOT);
                str2 = lowerCase;
                strC = et1.c(lowerCase, "");
            } else {
                strC = "";
            }
            if (i != h4(str2, strC)) {
                return false;
            }
        }
        return str == null || str.isEmpty() || rl0Var.l() == null || rl0Var.l().contains(str);
    }

    public final int h4(String str, String str2) {
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            return 8;
        }
        if (str2.startsWith("audio/")) {
            return 1;
        }
        if (str2.startsWith("video/")) {
            return 2;
        }
        if (str2.startsWith("image/")) {
            return 7;
        }
        if (str.equals("apk") || str.equals("xapk")) {
            return 3;
        }
        if (str2.startsWith("text/")) {
            return 6;
        }
        if (!str.isEmpty()) {
            if (",mht,docx,doc,xml,xul,xls,xlsx,json,jsonld,epub,js,pdf,ppt,pptx,ts,azw,rtf,odp,ods,odt,sh,php,py,".contains("," + str + ",")) {
                return 6;
            }
        }
        if (!str.isEmpty()) {
            if (",zip,rar,gz,7z,tar,gtar,bz,bz2,xz,lzma,z,arj,cab,lzh,iso,jar,ace,tgz,".contains("," + str + ",")) {
                return 5;
            }
        }
        return 8;
    }

    public final int i4(long j) {
        List listD = this.G0.d();
        int size = listD.size();
        for (int i = 0; i < size; i++) {
            if (((rl0) listD.get(i)).j() == j) {
                return i;
            }
        }
        return -1;
    }

    public final void j4() {
        this.G0.b(new e());
    }

    public final void k4(final boolean z) {
        final String strTrim = this.D0.getText().toString().trim();
        final int i = this.r0;
        final long j = this.u0 + 1;
        this.u0 = j;
        ((as1) nz2.k(new Callable() { // from class: tl0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return a.k3(this.c, i, strTrim);
            }
        }).r(tk2.c()).n(j4.b()).i(new g82() { // from class: em0
            @Override // defpackage.g82
            public final boolean test(Object obj) {
                return a.A3(this.c, j, (Pair) obj);
            }
        }).q(ji2.a(Y0()))).a(new l20() { // from class: pm0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                a.F3(this.c, z, (Pair) obj);
            }
        }, new c73());
    }

    @Override // defpackage.zy2
    public boolean l() {
        return !this.F0.c();
    }

    public final void o4(rl0 rl0Var, boolean z) {
        if ((Build.VERSION.SDK_INT >= 24 || m6.h(this, 0)) && rl0Var != null && ql0.e(rl0Var.q())) {
            if (!q01.p(F(), rl0Var.f())) {
                ab2.p(F(), dc2.n5, mb2.r2);
                return;
            }
            final int i = this.R0 + 1;
            this.R0 = i;
            if (z) {
                final Context contextF = F();
                final String strG = rl0Var.g();
                final String strK = rl0Var.k();
                ((as1) nz2.k(new Callable() { // from class: fm0
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return r02.g(contextF, strG, strK);
                    }
                }).r(tk2.c()).e(new qx2()).p(Collections.EMPTY_LIST).n(j4.b()).i(new g82() { // from class: gm0
                    @Override // defpackage.g82
                    public final boolean test(Object obj) {
                        return a.r3(this.c, i, (List) obj);
                    }
                }).q(ji2.a(Y0()))).a(new l20() { // from class: hm0
                    @Override // defpackage.l20
                    public final void accept(Object obj) {
                        this.c.z4(strG, (List) obj);
                    }
                }, new qx2());
                return;
            }
            boolean zJ = rh1.j(F(), rh1.b(rl0Var));
            if (!zJ) {
                zJ = rh1.j(F(), Intent.createChooser(rh1.b(rl0Var), rl0Var.l()));
            }
            if (zJ) {
                return;
            }
            if ("application/pdf".equals(rl0Var.k())) {
                FragmentUtils.j(this, k52.class, kv.b().e("pdfPath", rl0Var.f().toString()).e("pdfName", rl0Var.l()).a());
            } else {
                ab2.p(F(), dc2.j9, mb2.r2);
            }
        }
    }

    public final void p4(int i) {
        final rl0 rl0Var = (rl0) this.G0.c(i);
        if (ql0.e(rl0Var.q())) {
            com.tuyafeng.support.dialog.a aVarV = com.tuyafeng.support.dialog.a.m(F()).k0(dc2.ib).i(1, rl0Var.l(), rl0Var.l(), 1).d0(dc2.U8, new com.tuyafeng.support.dialog.a.c() { // from class: im0
                @Override // com.tuyafeng.support.dialog.a.c
                public final void a(View view, com.tuyafeng.support.dialog.a.d dVar) {
                    a.p3(this.a, rl0Var, view, dVar);
                }
            }).V(dc2.U0, null);
            final EditText editTextR = aVarV.r(1);
            editTextR.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: jm0
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    a.v3(editTextR, view, z);
                }
            });
            aVarV.m0();
        }
    }

    public final void q4() {
        if (!this.F0.c() || this.F0.a() <= 0) {
            return;
        }
        com.tuyafeng.support.dialog.a.m(F()).k0(dc2.d3).P(V0(dc2.W1, Integer.valueOf(this.F0.a()))).A(U0(dc2.f3), false).d0(dc2.U8, new com.tuyafeng.support.dialog.a.c() { // from class: bm0
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, com.tuyafeng.support.dialog.a.d dVar) {
                a.C3(this.a, view, dVar);
            }
        }).V(dc2.U0, null).m0();
    }

    public final void r4(final int i) {
        final rl0 rl0Var = (rl0) this.G0.c(i);
        final boolean zE = ql0.e(rl0Var.q());
        com.tuyafeng.support.dialog.a.m(F()).k0(dc2.d3).O(zE ? dc2.U1 : dc2.V1).A(zE ? U0(dc2.f3) : null, false).d0(dc2.U8, new com.tuyafeng.support.dialog.a.c() { // from class: om0
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, com.tuyafeng.support.dialog.a.d dVar) {
                a.l3(this.a, zE, rl0Var, i, view, dVar);
            }
        }).V(dc2.U0, null).m0();
    }

    public final void s4(final Runnable runnable) {
        this.T0 = null;
        if (this.J0.startsWith("content://")) {
            final Uri uri = Uri.parse(this.J0);
            com.tuyafeng.support.dialog.a.m(F()).l0(U0(dc2.ta)).P(U0(dc2.ub)).d0(dc2.U8, new com.tuyafeng.support.dialog.a.c() { // from class: xm0
                @Override // com.tuyafeng.support.dialog.a.c
                public final void a(View view, com.tuyafeng.support.dialog.a.d dVar) {
                    a.f3(this.a, runnable, uri, view, dVar);
                }
            }).V(dc2.U0, null).m0();
            return;
        }
        int i = Build.VERSION.SDK_INT;
        if (i < 23 || i >= 29) {
            return;
        }
        this.T0 = runnable;
        try {
            this.U0.a("android.permission.WRITE_EXTERNAL_STORAGE");
        } catch (Exception e2) {
            this.T0 = null;
            he3.j(e2);
        }
    }

    public final void t4() {
        String[] strArr = this.Q0;
        this.Q0 = null;
        com.tuyafeng.support.dialog.a.m(F()).k0(dc2.x8).h(0, strArr == null ? "https://" : strArr[0], dc2.Cf, 1).h(1, strArr == null ? "" : strArr[1], dc2.q5, 1).d0(dc2.J3, new com.tuyafeng.support.dialog.a.c() { // from class: zl0
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, com.tuyafeng.support.dialog.a.d dVar) {
                a.L3(this.a, view, dVar);
            }
        }).V(dc2.U0, null).m0();
    }

    public final void u4(final int i) {
        if (i < 0 || i >= this.G0.m()) {
            return;
        }
        final rl0 rl0Var = (rl0) this.G0.c(i);
        if (this.O0.get(Long.valueOf(rl0Var.j())) == null && ql0.e(rl0Var.q()) && rl0Var.k() != null && rl0Var.r() <= 204800 && rl0Var.k().startsWith("image/")) {
            final long j = rl0Var.j();
            final int i2 = this.R0;
            ((c03) nz2.k(new Callable() { // from class: qm0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return a.N3(this.c, rl0Var);
                }
            }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: rm0
                @Override // defpackage.l20
                public final void accept(Object obj) {
                    a.G3(this.c, j, i2, i, (String) obj);
                }
            }, new qx2());
        }
    }

    @Override // defpackage.sz1
    public void v(rl0 rl0Var, int i, int i2) {
        if (ql0.e(i2) && rl0Var.k() != null && rl0Var.k().startsWith("image/")) {
            un0.g(F(), rl0Var.f());
        }
        E4(rl0Var, false);
    }

    public final void v4(View view, final rl0 rl0Var) {
        mj0.g(view.getContext(), V0(dc2.Ua, rl0Var.l()), dc2.Ta, new Runnable() { // from class: vm0
            @Override // java.lang.Runnable
            public final void run() {
                a aVar = this.c;
                rl0 rl0Var2 = rl0Var;
                aVar.P0.g(rl0Var2.t(), new Runnable() { // from class: wm0
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.K3(aVar, rl0Var2);
                    }
                });
            }
        }).p0(view);
    }

    public final void w4() {
        Runnable runnable = this.T0;
        if (runnable != null) {
            runnable.run();
            this.T0 = null;
        }
    }

    public final void y4(int i) {
        rl0 rl0Var = (rl0) this.G0.c(i);
        if ((ql0.e(rl0Var.q()) && (!m6.h(this, 2) || rh1.m(F(), rl0Var.f(), rl0Var.k()))) || rl0Var.t() == null || rl0Var.t().isEmpty()) {
            return;
        }
        rh1.k(F(), rl0Var.t());
    }

    public final void z4(final String str, List list) {
        final Context contextF = F();
        if (list.isEmpty()) {
            ab2.p(contextF, dc2.j9, mb2.r2);
            return;
        }
        final com.tuyafeng.support.dialog.a aVarV = com.tuyafeng.support.dialog.a.m(contextF).k0(dc2.s9).D(Math.min(4, sn3.l(contextF) / sn3.f(contextF, 95.0f))).Q(sn3.f(contextF, 96.0f)).V(dc2.U0, null);
        aVarV.u(l02.class, new m02(new gz1() { // from class: mm0
            @Override // defpackage.gz1
            public final void a(View view, int i, Object obj) {
                a.g3(this.a, aVarV, str, contextF, view, i, (l02) obj);
            }
        }));
        aVarV.F(list).m0();
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class d implements wn0.b {
        public d() {
        }

        @Override // wn0.b
        public void a(boolean z) {
            a.this.D4(!z);
        }

        @Override // wn0.b
        public void b(boolean z) {
        }
    }
}
