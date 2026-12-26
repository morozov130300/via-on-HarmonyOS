package mark.via.syncing;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.e;
import com.tuyafeng.support.dialog.a;
import com.tuyafeng.support.utils.FragmentUtils;
import defpackage.ab2;
import defpackage.ag2;
import defpackage.ao3;
import defpackage.ax1;
import defpackage.bo3;
import defpackage.d93;
import defpackage.dc2;
import defpackage.ds1;
import defpackage.dt1;
import defpackage.ex2;
import defpackage.gz1;
import defpackage.i33;
import defpackage.j1;
import defpackage.jc3;
import defpackage.ji2;
import defpackage.k82;
import defpackage.l1;
import defpackage.l20;
import defpackage.l82;
import defpackage.lc3;
import defpackage.le3;
import defpackage.m82;
import defpackage.mb2;
import defpackage.o83;
import defpackage.p83;
import defpackage.pe3;
import defpackage.qe3;
import defpackage.qx2;
import defpackage.sf;
import defpackage.sg1;
import defpackage.st1;
import defpackage.u73;
import defpackage.v51;
import defpackage.w73;
import defpackage.z73;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Random;
import mark.via.common.util.LocalNetworkPermission;
import mark.via.settings.search.SettingsSearchLocator;
import mark.via.syncing.manager.SyncingManager;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class a extends ag2 {
    public SyncingManager w0;
    public st1 x0;
    public final BroadcastReceiver u0 = new C0044a();
    public final LocalNetworkPermission v0 = new LocalNetworkPermission(this);
    public final sf y0 = new sf();

    /* JADX INFO: renamed from: mark.via.syncing.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class C0044a extends BroadcastReceiver {
        public C0044a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            a.this.s3();
        }
    }

    public static /* synthetic */ void d3(a aVar, View view, com.tuyafeng.support.dialog.a.d dVar) {
        aVar.getClass();
        aVar.A3(SyncingManager.Mode.PUSH);
    }

    public static /* synthetic */ void f3(a aVar, z73 z73Var, SyncingManager.Mode mode, View view, com.tuyafeng.support.dialog.a.d dVar) {
        if (aVar.w0.g()) {
            return;
        }
        int[] iArr = dVar.a;
        int i = 0;
        if (iArr != null && iArr.length > 0) {
            int length = iArr.length;
            int i2 = 0;
            while (i < length) {
                int i3 = iArr[i];
                if (i3 == 0) {
                    i2 |= 64;
                } else if (i3 == 1) {
                    i2 |= 16;
                } else if (i3 == 2) {
                    i2 |= 32;
                }
                i++;
            }
            i = i2;
        }
        z73 z73Var2 = new z73(z73Var);
        z73Var2.i(i);
        aVar.w0.d(z73Var2);
        aVar.s3();
        if (mode == null || i <= 0) {
            return;
        }
        aVar.A3(mode);
    }

    public static /* synthetic */ void h3(final a aVar, View view, int i, long j) {
        if (i == 0) {
            ab2.g(aVar.F(), dc2.hg, dc2.fe, new com.tuyafeng.support.dialog.a.c() { // from class: c83
                @Override // com.tuyafeng.support.dialog.a.c
                public final void a(View view2, a.d dVar) {
                    mark.via.syncing.a.d3(this.a, view2, dVar);
                }
            });
        } else if (i != 1) {
            aVar.getClass();
        } else {
            ab2.g(aVar.F(), dc2.hg, dc2.de, new com.tuyafeng.support.dialog.a.c() { // from class: d83
                @Override // com.tuyafeng.support.dialog.a.c
                public final void a(View view2, a.d dVar) {
                    mark.via.syncing.a.n3(this.a, view2, dVar);
                }
            });
        }
    }

    public static /* synthetic */ void i3(a aVar, ao3 ao3Var, z73 z73Var, String str, Bundle bundle) {
        aVar.getClass();
        ao3 ao3VarA = bo3.a(bundle);
        if (ao3VarA != null) {
            boolean z = ao3Var == null || !ao3Var.i(ao3VarA);
            if (!z) {
                ao3VarA = ao3Var.m(ao3VarA);
            }
            String strQ3 = (z73Var == null || z) ? aVar.q3() : z73Var.d();
            if (z && z73Var != null) {
                while (z73Var.d().equals(strQ3)) {
                    strQ3 = aVar.q3();
                }
            }
            aVar.w0.d(new z73(strQ3, 1, z73Var == null ? 81 : z73Var.c(), ao3VarA));
            aVar.z3(aVar.p3());
        }
        aVar.I0().x("syncingDialogResult");
    }

    public static /* synthetic */ boolean j3(a aVar, View view, int i, j1 j1Var) {
        aVar.y3();
        return true;
    }

    public static /* synthetic */ void k3(a aVar, View view, int i, j1 j1Var) {
        aVar.getClass();
        aVar.A3(SyncingManager.Mode.SYNC);
    }

    public static /* synthetic */ void l3(a aVar, z73 z73Var, SyncingManager.Mode mode) {
        if (z73Var == aVar.w0.a()) {
            aVar.w0.c(mode);
        }
    }

    public static /* synthetic */ void m3(a aVar, Boolean bool) {
        o83 o83VarE;
        aVar.s3();
        if (bool.booleanValue() || (o83VarE = aVar.w0.e(false)) == null || aVar.y0.g(aVar.F(), aVar.Y0(), aVar.w0, o83VarE, false)) {
            return;
        }
        if (o83VarE.f().isEmpty()) {
            ab2.p(aVar.F(), dc2.Yd, mb2.C1);
        } else {
            ab2.m(aVar.F(), aVar.U0(o83VarE.h()), o83VarE.g(aVar.F()));
        }
    }

    public static /* synthetic */ void n3(a aVar, View view, com.tuyafeng.support.dialog.a.d dVar) {
        aVar.getClass();
        aVar.A3(SyncingManager.Mode.PULL);
    }

    private List p3() {
        String strU0;
        int i;
        z73 z73VarA = this.w0.a();
        ao3 ao3Var = (z73VarA == null || !(z73VarA.e() instanceof ao3)) ? null : (ao3) z73VarA.e();
        ArrayList arrayList = new ArrayList();
        boolean z = true;
        boolean z2 = ao3Var == null || ao3Var.a();
        boolean zG = this.w0.g();
        if (z2) {
            arrayList.add(new j1(2, U0(dc2.je), U0(dc2.F8), i33.a(F(), mb2.C1), U0(dc2.Xd), false, false));
        } else {
            long jF = this.w0.f();
            if (ao3Var.f() == null || ao3Var.f().isEmpty()) {
                strU0 = U0(dc2.je);
            } else {
                int iMax = Math.max(0, ao3Var.f().length() - 3);
                if (iMax > 0) {
                    StringBuilder sb = new StringBuilder(ao3Var.f().substring(0, ao3Var.f().length() - iMax));
                    while (iMax > 0) {
                        sb.append('*');
                        iMax--;
                    }
                    strU0 = V0(dc2.ke, sb.toString());
                } else {
                    strU0 = V0(dc2.ke, ao3Var.f());
                }
            }
            arrayList.add(new j1(2, strU0, jF == 0 ? U0(dc2.d6) : V0(dc2.le, le3.a(F(), jF)), i33.a(F(), mb2.C1), U0(dc2.Xd), !zG, zG));
        }
        arrayList.add(new l82(U0(dc2.g0)));
        arrayList.add(new u73(3, U0(dc2.g0), (String) null, z73VarA != null && z73VarA.g(), z2 || zG));
        int iB = z73VarA == null ? 0 : z73VarA.b();
        String[] strArr = new String[5];
        if (iB > 0) {
            if ((iB & 64) == 64) {
                strArr[0] = U0(dc2.f5);
                i = 1;
            } else {
                i = 0;
            }
            if ((iB & 16) == 16) {
                strArr[i] = U0(dc2.L0);
                i++;
            }
            if ((iB & 32) == 32) {
                strArr[i] = U0(dc2.Mc);
                i++;
            }
        } else {
            i = 0;
        }
        arrayList.add(new jc3(4, U0(dc2.Zd), i == 0 ? U0(dc2.N8) : TextUtils.join(U0(dc2.i3), Arrays.copyOf(strArr, i)), z2 || zG));
        String strU1 = U0(dc2.be);
        if (!z2 && !zG) {
            z = false;
        }
        arrayList.add(new jc3(5, strU1, null, z));
        if (x3()) {
            arrayList.add(new l82(U0(dc2.Pc)));
            arrayList.add(new jc3(6, mb2.r2, U0(dc2.h8)));
        }
        return arrayList;
    }

    public static List r3(Context context) {
        ex2 ex2Var = new ex2(context, a.class, dc2.Qc, dc2.Xd);
        ex2Var.b(2, dc2.je, new String[0]);
        ex2Var.b(3, dc2.g0, new String[0]);
        ex2Var.b(4, dc2.Zd, new String[0]);
        ex2Var.b(5, dc2.be, new String[0]);
        if (x3()) {
            ex2Var.b(6, dc2.h8, context.getString(dc2.Pc));
        }
        return ex2Var.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s3() {
        z3(p3());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t3(View view, int i, u73 u73Var) {
        z73 z73VarA;
        if (u73Var.d() != 3 || (z73VarA = this.w0.a()) == null || this.w0.g()) {
            return;
        }
        u73Var.k(!u73Var.j());
        z73VarA.h(u73Var.j());
        this.w0.d(z73VarA);
        this.x0.m(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u3(View view, int i, jc3 jc3Var) {
        if (jc3Var.d() == 4) {
            v3(null);
            return;
        }
        if (jc3Var.d() == 5) {
            y3();
        } else if (jc3Var.d() == 6 && x3()) {
            FragmentUtils.i(this, dt1.class);
        }
    }

    public static boolean x3() {
        return System.currentTimeMillis() < new GregorianCalendar(2027, 1, 1).getTimeInMillis();
    }

    private void z3(List list) {
        e.C0016e c0016eB = e.b(new k82(this.x0.H(), list));
        this.x0.M(list);
        c0016eB.c(this.x0);
    }

    public final void A3(final SyncingManager.Mode mode) {
        final z73 z73VarA = this.w0.a();
        if (z73VarA == null || this.w0.g()) {
            return;
        }
        if (z73VarA.b() == 0) {
            v3(mode);
        } else {
            p83 p83VarE = z73VarA.e();
            this.v0.g(p83VarE instanceof ao3 ? ((ao3) p83VarE).c() : null, new Runnable() { // from class: l83
                @Override // java.lang.Runnable
                public final void run() {
                    mark.via.syncing.a.l3(this.c, z73VarA, mode);
                }
            });
        }
    }

    @Override // defpackage.pb, androidx.fragment.app.Fragment
    public void O1() {
        super.O1();
        ((ax1) this.w0.b().N(ji2.b(Y0(), Lifecycle.Event.ON_PAUSE))).a(new l20() { // from class: b83
            @Override // defpackage.l20
            public final void accept(Object obj) {
                mark.via.syncing.a.m3(this.c, (Boolean) obj);
            }
        }, new qx2());
    }

    @Override // androidx.fragment.app.Fragment
    public void Q1() {
        super.Q1();
        IntentFilter intentFilter = new IntentFilter("android.intent.action.DATE_CHANGED");
        intentFilter.addAction("android.intent.action.TIME_SET");
        intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
        F().registerReceiver(this.u0, intentFilter);
    }

    @Override // androidx.fragment.app.Fragment
    public void R1() {
        F().unregisterReceiver(this.u0);
        super.R1();
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.t0.setLayoutManager(new LinearLayoutManager(F()));
        this.t0.setItemAnimator(null);
        this.x0 = new st1(Collections.EMPTY_LIST);
        SyncActionDelegate syncActionDelegate = new SyncActionDelegate();
        Y0().e0().a(syncActionDelegate);
        syncActionDelegate.q(new gz1() { // from class: e83
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                this.a.w3();
            }
        });
        syncActionDelegate.x(new l1.c() { // from class: f83
            @Override // l1.c
            public final void a(View view2, int i, j1 j1Var) {
                mark.via.syncing.a.k3(this.a, view2, i, j1Var);
            }
        });
        syncActionDelegate.y(new l1.d() { // from class: g83
            @Override // l1.d
            public final boolean a(View view2, int i, j1 j1Var) {
                return mark.via.syncing.a.j3(this.a, view2, i, j1Var);
            }
        });
        this.x0.L(j1.class, syncActionDelegate);
        w73 w73Var = new w73();
        w73Var.q(new gz1() { // from class: h83
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                this.a.t3(view2, i, (u73) obj);
            }
        });
        this.x0.L(u73.class, w73Var);
        lc3 lc3Var = new lc3();
        lc3Var.q(new gz1() { // from class: i83
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                this.a.u3(view2, i, (jc3) obj);
            }
        });
        this.x0.L(jc3.class, lc3Var);
        this.x0.L(l82.class, new m82());
        this.t0.setAdapter(this.x0);
        SettingsSearchLocator.b(this, this.t0);
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        qe3.a(pe3Var, dc2.Xd);
    }

    @Override // androidx.fragment.app.Fragment
    public void q1(Context context) {
        super.q1(context);
        sg1.b(context).q(this);
    }

    public final String q3() {
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < 4; i++) {
            sb.append("abcdefghijklmnopqrstuvwxyz".charAt(random.nextInt(26)));
        }
        return sb.toString();
    }

    public final void v3(final SyncingManager.Mode mode) {
        final z73 z73VarA = this.w0.a();
        if (z73VarA == null || this.w0.g()) {
            return;
        }
        int iB = z73VarA.b();
        int[] iArr = new int[3];
        int i = 0;
        if ((iB & 64) == 64) {
            iArr[0] = 0;
            i = 1;
        }
        if ((iB & 16) == 16) {
            iArr[i] = 1;
            i++;
        }
        if ((iB & 32) == 32) {
            iArr[i] = 2;
            i++;
        }
        com.tuyafeng.support.dialog.a.m(F()).l0(U0(dc2.Zd)).S(new String[]{U0(dc2.f5), U0(dc2.L0), U0(dc2.Mc)}, Arrays.copyOf(iArr, i)).d0(dc2.U8, new com.tuyafeng.support.dialog.a.c() { // from class: m83
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                mark.via.syncing.a.f3(this.a, z73VarA, mode, view, dVar);
            }
        }).V(dc2.U0, null).m0();
    }

    public final void w3() {
        if (this.w0.g()) {
            return;
        }
        final z73 z73VarA = this.w0.a();
        p83 p83VarE = z73VarA == null ? null : z73VarA.e();
        final ao3 ao3Var = p83VarE instanceof ao3 ? (ao3) p83VarE : null;
        f0().K().z1("syncingDialogResult", this, new v51() { // from class: k83
            @Override // defpackage.v51
            public final void a(String str, Bundle bundle) {
                mark.via.syncing.a.i3(this.a, ao3Var, z73VarA, str, bundle);
            }
        });
        d93.j3(ao3Var).f3(u0(), d93.class.getSimpleName());
    }

    public final void y3() {
        com.tuyafeng.support.dialog.a.m(F()).k0(dc2.be).I(Arrays.asList(new ds1(0, U0(dc2.ge), mb2.m2, true), new ds1(1, U0(dc2.ee), mb2.R, true)), new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: j83
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i, long j) {
                mark.via.syncing.a.h3(this.a, view, i, j);
            }
        }).m0();
    }
}
