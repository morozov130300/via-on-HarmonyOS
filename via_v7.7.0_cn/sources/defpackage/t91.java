package defpackage;

import android.app.role.RoleManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tuyafeng.support.dialog.a;
import com.tuyafeng.support.utils.FragmentUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import mark.via.data.backup2.ZipBackupManager;
import mark.via.settings.search.SettingsSearchLocator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class t91 extends ag2 {
    public String J0;
    public r82 u0;
    public ae v0;
    public cj w0;
    public st1 y0;
    public String x0 = "";
    public ZipBackupManager z0 = null;
    public int A0 = 0;
    public com.tuyafeng.support.dialog.a B0 = null;
    public final x1 C0 = t2(new o73(), new o1() { // from class: p91
        @Override // defpackage.o1
        public final void a(Object obj) {
            t91.H3(this.a, (Uri) obj);
        }
    });
    public final x1 D0 = t2(new w1(), new o1() { // from class: q91
        @Override // defpackage.o1
        public final void a(Object obj) {
            t91.i3(this.a, (ActivityResult) obj);
        }
    });
    public String[][] E0 = (String[][]) Array.newInstance((Class<?>) String.class, 0, 0);
    public int F0 = 0;
    public final List G0 = new ArrayList();
    public int H0 = 0;
    public final qc I0 = new pe0(this);
    public final ec0 K0 = new ec0(this, "application/zip");
    public final gc0 L0 = new gc0(this);
    public final ec0 M0 = new ec0(this, "text/html");

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends az2 {
        public a(Context context) {
            super(context);
        }

        public static /* synthetic */ void b(a aVar, View view, com.tuyafeng.support.dialog.a.d dVar) {
            t91.this.J0 = f53.n(dVar.c[0], "3_=cZHGxZ#FZgZA@");
            t91.this.W3();
        }

        @Override // defpackage.rc
        public void onSuccess() {
            com.tuyafeng.support.dialog.a.m(t91.this.F()).k0(dc2.s4).O(dc2.t4).j("", t91.this.U0(dc2.ea), 1).d0(dc2.U8, new com.tuyafeng.support.dialog.a.c() { // from class: s91
                @Override // com.tuyafeng.support.dialog.a.c
                public final void a(View view, a.d dVar) {
                    t91.a.b(this.a, view, dVar);
                }
            }).V(dc2.U0, null).m0();
        }
    }

    public static /* synthetic */ void A3(t91 t91Var, jc3 jc3Var, int i, View view, int i2, long j) {
        t91Var.u0.A0(t91Var.E0[0][i2]);
        jc3Var.i(t91Var.E0[1][i2]);
        t91Var.y0.m(i);
        t91Var.F0 = i2;
    }

    public static /* synthetic */ void B3(t91 t91Var, jc3 jc3Var, int i, View view, int i2, long j) {
        t91Var.u0.L0(i2 + 1);
        jc3Var.i(e00.c(t91Var.F(), db2.f, i2));
        t91Var.y0.m(i);
        t91Var.u4();
    }

    private void B4() {
        com.tuyafeng.support.dialog.a aVar = this.B0;
        if (aVar != null) {
            aVar.m0();
            return;
        }
        com.tuyafeng.support.dialog.a aVarW = com.tuyafeng.support.dialog.a.m(F()).f0(dc2.gg).v(false).w(false);
        this.B0 = aVarW;
        aVarW.m0();
    }

    public static /* synthetic */ void C3(t91 t91Var, View view, com.tuyafeng.support.dialog.a.d dVar) {
        t91Var.getClass();
        int[] iArr = dVar.a;
        if (iArr == null || iArr.length == 0) {
            return;
        }
        t91Var.A0 = 0;
        for (int i : iArr) {
            if (i == 0) {
                t91Var.A0 |= 2;
            } else if (i == 1) {
                t91Var.A0 |= 4;
            } else if (i == 2) {
                t91Var.A0 |= 8;
            } else if (i == 3) {
                t91Var.A0 |= 1;
            } else if (i == 4) {
                t91Var.A0 |= 32;
            }
        }
        if ((t91Var.A0 & 32) != 0 && sg1.i().j()) {
            t91Var.A0 &= -33;
        }
        if (t91Var.A0 != 0) {
            t91Var.v4();
        }
    }

    public static /* synthetic */ void D3(t91 t91Var, String str, String[][] strArr) {
        t91Var.E0 = strArr;
        t91Var.F0 = 0;
        int i = 0;
        while (true) {
            String[] strArr2 = strArr[0];
            if (i >= strArr2.length) {
                break;
            }
            if (strArr2[i].equals(str)) {
                t91Var.F0 = i;
                break;
            }
            i++;
        }
        t91Var.D4(15, t91Var.E0[1][t91Var.F0]);
    }

    public static /* synthetic */ void F3(t91 t91Var, jc3 jc3Var, int i, View view, com.tuyafeng.support.dialog.a.d dVar) {
        t91Var.getClass();
        if (e00.e(dVar.c, 1)) {
            return;
        }
        String strX = sj3.a.x(dVar.c[0], null);
        if (strX.contains("://")) {
            t91Var.u0.p1(strX);
            jc3Var.i(strX);
            xh3.e().o(true);
            t91Var.y0.m(i);
        }
    }

    public static /* synthetic */ Boolean G3(t91 t91Var, String str, Uri uri) {
        String strJ = t11.j(t91Var.F(), "temp", UUID.randomUUID().toString() + ".zip");
        ZipBackupManager zipBackupManagerZ3 = t91Var.Z3();
        return (strJ == null || !zipBackupManagerZ3.a(new File(strJ), t91Var.A0, str)) ? Boolean.valueOf(zipBackupManagerZ3.b(q01.l(t91Var.F(), uri), t91Var.A0, str)) : Boolean.valueOf(q01.b(t91Var.F(), Uri.fromFile(new File(strJ)), uri));
    }

    public static /* synthetic */ void H3(t91 t91Var, Uri uri) {
        if (uri == null) {
            t91Var.getClass();
            return;
        }
        t91Var.F().getContentResolver().takePersistableUriPermission(uri, 3);
        t91Var.u0.q(uri.toString());
        t91Var.C4();
    }

    public static /* synthetic */ void I3(t91 t91Var, jc3 jc3Var, int i, View view, int i2, long j) {
        t91Var.u0.A1((String) ((m22) t91Var.G0.get(i2)).a);
        jc3Var.i((String) ((m22) t91Var.G0.get(i2)).b);
        t91Var.y0.m(i);
        t91Var.H0 = i2;
    }

    public static /* synthetic */ void J3(t91 t91Var, Throwable th) {
        t91Var.S3();
        he3.j(th);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0102  */
    /* JADX WARN: Code duplicated, block: B:57:0x0105  */
    public static /* synthetic */ Integer K3(t91 t91Var, Uri uri, String str) throws Throwable {
        int i;
        String strK = q01.k(t91Var.F(), uri);
        long j = q01.j(t91Var.F(), uri);
        if (strK == null || j <= 0) {
            return Integer.valueOf(dc2.N6);
        }
        if (j > 67108864) {
            return Integer.valueOf(dc2.O6);
        }
        if (strK.toLowerCase(Locale.ROOT).endsWith(".zip")) {
            String strJ = t11.j(t91Var.F(), "temp", UUID.randomUUID().toString() + ".zip");
            Uri uriFromFile = strJ == null ? null : Uri.fromFile(new File(strJ));
            Uri uri2 = (uriFromFile == null || q01.b(t91Var.F(), uri, Uri.fromFile(new File(strJ)))) ? uriFromFile : null;
            ZipBackupManager zipBackupManagerZ3 = t91Var.Z3();
            Context contextF = t91Var.F();
            if (uri2 != null) {
                uri = uri2;
            }
            ZipBackupManager.RestoreResult restoreResultE = zipBackupManagerZ3.e(q01.i(contextF, uri), str);
            if (restoreResultE == ZipBackupManager.RestoreResult.ENCRYPTED_DATA_SKIPPED) {
                return Integer.valueOf(dc2.M6);
            }
            return Integer.valueOf(restoreResultE == ZipBackupManager.RestoreResult.SUCCESS ? dc2.P6 : dc2.N6);
        }
        StringBuilder sb = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(q01.i(t91Var.F(), uri)));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                    if (ic0.b(t91Var.u0, sg1.f(), sg1.k(), t91Var.v0, kb3.c().b(), sg1.d(), sb.toString())) {
                        i = dc2.P6;
                    } else {
                        i = dc2.N6;
                    }
                    return Integer.valueOf(i);
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
                he3.j(e);
            }
            bufferedReader.close();
        } catch (Exception e) {
            he3.j(e);
        }
        if (ic0.b(t91Var.u0, sg1.f(), sg1.k(), t91Var.v0, kb3.c().b(), sg1.d(), sb.toString())) {
            i = dc2.P6;
        } else {
            i = dc2.N6;
        }
        return Integer.valueOf(i);
    }

    public static /* synthetic */ void L3(t91 t91Var, View view, int i, long j) {
        if (i == 0) {
            t91Var.U3();
        } else if (i == 1) {
            t91Var.f4();
        } else {
            t91Var.getClass();
        }
    }

    public static /* synthetic */ void M3(t91 t91Var, int i, String[] strArr, jc3 jc3Var, int i2, View view, int i3, long j) {
        if (i == i3) {
            t91Var.getClass();
            return;
        }
        t91Var.u0.r1(strArr[i3]);
        xh3.e().j(true);
        t91Var.u0.j2(xh3.e().a());
        jc3Var.i(qk1.a(strArr[i3], t91Var.U0(dc2.G5)));
        t91Var.y0.m(i2);
        t91Var.x4();
    }

    public static /* synthetic */ void N3(t91 t91Var, String str, Integer num) {
        t91Var.S3();
        if (num.intValue() == 0) {
            ab2.p(t91Var.F(), dc2.C8, mb2.r2);
        } else if (num.intValue() > 0) {
            if (str == null) {
                ab2.p(t91Var.F(), dc2.M0, mb2.e0);
            } else {
                ab2.m(t91Var.F(), t91Var.U0(dc2.P8), t91Var.V0(dc2.P4, str));
            }
        }
    }

    public static /* synthetic */ void O3(t91 t91Var, jc3 jc3Var, int i, boolean z, String str, View view, int i2, long j) {
        if (i2 == 1) {
            if (z) {
                t91Var.getClass();
                str = j20.c;
            }
            t91Var.d4(jc3Var, i, str);
            return;
        }
        t91Var.u0.p1("about:home");
        jc3Var.i(t91Var.U0(dc2.c3));
        t91Var.y0.m(i);
        xh3.e().o(true);
    }

    private void S3() {
        com.tuyafeng.support.dialog.a aVar = this.B0;
        if (aVar == null) {
            return;
        }
        aVar.p();
        this.B0 = null;
    }

    private void U3() {
        this.M0.d(F().getResources().getString(dc2.Z) + "_" + F().getResources().getString(dc2.L0) + "_" + this.x0 + ".html", new ec0.a() { // from class: a91
            @Override // ec0.a
            public final void a(Uri uri, String str) {
                this.a.V3(uri, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V3(final Uri uri, final String str) {
        if (uri == null) {
            return;
        }
        B4();
        ((c03) nz2.k(new Callable() { // from class: b91
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return t91.r3(this.c, uri);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.b(this, Lifecycle.Event.ON_DESTROY))).a(new l20() { // from class: c91
            @Override // defpackage.l20
            public final void accept(Object obj) {
                t91.N3(this.c, str, (Integer) obj);
            }
        }, new l20() { // from class: d91
            @Override // defpackage.l20
            public final void accept(Object obj) {
                t91.m3(this.c, (Throwable) obj);
            }
        });
    }

    public static List b4(Context context) {
        ex2 ex2Var = new ex2(context, t91.class, dc2.Qc);
        ex2Var.b(26, dc2.Xd, new String[0]);
        ex2Var.c("mark.via.settings.site.UserAgentSettingsFragment.1", 2, dc2.w, "UA", "user agent", "浏览器标识");
        ex2Var.b(3, dc2.l1, new String[0]);
        ex2Var.b(4, dc2.y0, new String[0]);
        ex2Var.b(5, dc2.hd, new String[0]);
        ex2Var.b(36, dc2.ga, new String[0]);
        ex2Var.b(6, dc2.B8, new String[0]);
        ex2Var.b(30, dc2.ab, new String[0]);
        ex2Var.b(32, dc2.Fe, new String[0]);
        ex2Var.b(28, dc2.T2, new String[0]);
        ex2Var.b(37, dc2.S2, new String[0]);
        ex2Var.b(9, dc2.x7, "language");
        ex2Var.b(10, dc2.r6, new String[0]);
        ex2Var.b(31, dc2.wc, new String[0]);
        ex2Var.b(34, dc2.M, new String[0]);
        ex2Var.b(13, dc2.N9, new String[0]);
        ex2Var.b(14, dc2.C3, "下载目录", "下载路径", "download directory");
        ex2Var.b(15, dc2.t, new String[0]);
        ex2Var.b(27, dc2.X4, new String[0]);
        ex2Var.b(18, dc2.m1, new String[0]);
        ex2Var.b(35, dc2.J5, new String[0]);
        ex2Var.b(19, dc2.Rc, new String[0]);
        ex2Var.b(20, dc2.Q6, new String[0]);
        ex2Var.b(21, dc2.L6, new String[0]);
        ex2Var.b(22, dc2.Q4, new String[0]);
        ex2Var.b(23, dc2.Gb, "恢复标签", "保留标签");
        ex2Var.b(33, dc2.dd, new String[0]);
        ex2Var.b(24, dc2.Lc, new String[0]);
        return ex2Var.f();
    }

    public static /* synthetic */ void d3(t91 t91Var, Throwable th) {
        t91Var.S3();
        he3.j(th);
    }

    public static /* synthetic */ void e3(t91 t91Var, View view, int i, long j) {
        if (i != 0) {
            t91Var.y4();
        } else {
            t91Var.u0.q(null);
            t91Var.C4();
        }
    }

    private void f4() {
        this.L0.b(new String[]{"text/html"}, new gc0.a() { // from class: v81
            @Override // gc0.a
            public final void a(Uri uri) {
                this.a.g4(uri);
            }
        });
    }

    public static /* synthetic */ void g3(t91 t91Var, Integer num) {
        t91Var.S3();
        ab2.p(t91Var.F(), num.intValue(), num.intValue() == dc2.P6 ? mb2.E0 : mb2.r2);
        if (num.intValue() == dc2.P6 || num.intValue() == dc2.M6) {
            t91Var.l4();
            t91Var.m4();
        }
    }

    public static /* synthetic */ void i3(t91 t91Var, ActivityResult activityResult) {
        t91Var.getClass();
        if (activityResult.b() == 0) {
            t91Var.D4(24, t91Var.U0(dc2.J9));
        }
    }

    public static /* synthetic */ void k3(t91 t91Var, String str) {
        int iA4;
        jc3 jc3VarC4;
        if (t91Var.y0 == null || (iA4 = t91Var.a4(2)) < 0 || (jc3VarC4 = t91Var.c4(iA4)) == null) {
            return;
        }
        jc3VarC4.i(str);
        t91Var.y0.m(iA4);
    }

    private void l4() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jc3(26, U0(dc2.Xd)));
        arrayList.add(new jc3(2, U0(dc2.w)));
        arrayList.add(new jc3(3, U0(dc2.l1)));
        arrayList.add(new jc3(4, U0(dc2.y0)));
        arrayList.add(new jc3(5, U0(dc2.hd)));
        arrayList.add(new jc3(36, U0(dc2.ga)));
        arrayList.add(new jc3(6, U0(dc2.B8)));
        arrayList.add(new jc3(30, U0(dc2.ab)));
        arrayList.add(new jc3(32, U0(dc2.Fe)));
        arrayList.add(new jc3(28, U0(dc2.T2)));
        arrayList.add(new jc3(37, U0(dc2.S2)));
        arrayList.add(new jc3(9, U0(dc2.x7), qk1.a(this.u0.G0(), U0(dc2.G5))));
        String strO = this.u0.o();
        String strU0 = U0(dc2.r6);
        if ("about:home".equals(strO)) {
            strO = U0(dc2.c3);
        }
        arrayList.add(new jc3(10, strU0, strO));
        arrayList.add(new jc3(31, U0(dc2.wc)));
        arrayList.add(new jc3(34, U0(dc2.M)));
        boolean zA = x93.a(F());
        jc3 jc3Var = new jc3(13, U0(dc2.N9), e00.c(F(), db2.f, zA ? this.u0.e0() - 1 : 0));
        jc3Var.h(!zA);
        arrayList.add(jc3Var);
        arrayList.add(new jc3(14, U0(dc2.C3), this.u0.M(F())));
        this.E0 = new String[][]{new String[]{""}, new String[]{U0(dc2.P0)}};
        this.F0 = 0;
        jc3 jc3Var2 = new jc3(15, U0(dc2.t), this.E0[1][this.F0]);
        jc3Var2.h(true);
        arrayList.add(jc3Var2);
        this.G0.clear();
        this.G0.add(m22.a("", U0(dc2.Ea)));
        this.H0 = 0;
        jc3 jc3Var3 = new jc3(27, U0(dc2.X4), (String) ((m22) this.G0.get(this.H0)).b);
        jc3Var3.h(true);
        arrayList.add(jc3Var3);
        arrayList.add(new jc3(18, U0(dc2.m1)));
        arrayList.add(new jc3(35, U0(dc2.J5), this.u0.V0()));
        arrayList.add(new jc3(19, U0(dc2.Rc), U0(dc2.A9)));
        arrayList.add(new jc3(20, U0(dc2.Q6)));
        arrayList.add(new jc3(21, U0(dc2.L6)));
        arrayList.add(new jc3(22, U0(dc2.Q4), U0(dc2.R4)));
        arrayList.add(new jc3(23, U0(dc2.Gb), e00.c(F(), db2.e, this.u0.l1())));
        arrayList.add(new u73(33, U0(dc2.dd), U0(dc2.ed), this.u0.u().s()));
        arrayList.add(new jc3(24, U0(dc2.Lc)));
        this.y0.M(arrayList);
        this.y0.l();
        p4();
        o4();
    }

    public static /* synthetic */ void m3(t91 t91Var, Throwable th) {
        t91Var.S3();
        he3.j(th);
    }

    public static /* synthetic */ void o3(t91 t91Var, String str, List list) {
        t91Var.G0.clear();
        t91Var.G0.addAll(list);
        t91Var.H0 = 0;
        for (int i = 0; i < list.size(); i++) {
            if (((String) ((m22) list.get(i)).a).equals(str)) {
                t91Var.H0 = i;
                break;
            }
        }
        t91Var.D4(27, (String) ((m22) t91Var.G0.get(t91Var.H0)).b);
    }

    public static /* synthetic */ void q3(t91 t91Var, jc3 jc3Var, int i, View view, int i2, long j) {
        t91Var.u0.w0(i2);
        jc3Var.i(e00.c(t91Var.F(), db2.e, i2));
        t91Var.y0.m(i);
        if (i2 != 0) {
            ab2.p(t91Var.F(), dc2.Ib, mb2.F0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q4(View view, int i, u73 u73Var) {
        if (u73Var.d() == 33) {
            u73Var.k(!u73Var.j());
            m5 m5VarU = this.u0.u();
            m5VarU.K(u73Var.j());
            this.u0.N1(m5VarU);
            this.y0.m(i);
        }
    }

    public static /* synthetic */ Integer r3(t91 t91Var, Uri uri) {
        t91Var.getClass();
        int iG = 0;
        try {
            OutputStream outputStreamL = q01.l(t91Var.F(), uri);
            try {
                iG = mi.g(outputStreamL, m22.a(t91Var.w0.j(), t91Var.w0.w()));
                if (outputStreamL != null) {
                    outputStreamL.close();
                }
            } catch (Throwable th) {
                if (outputStreamL != null) {
                    try {
                        outputStreamL.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Exception e) {
            he3.j(e);
        }
        return Integer.valueOf(iG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r4(View view, final int i, final jc3 jc3Var) {
        switch (jc3Var.d()) {
            case 2:
                FragmentUtils.i(this, hk3.class);
                break;
            case 3:
                wb0.f(F(), this.u0, sg1.m().b(), sg1.f());
                break;
            case 4:
                FragmentUtils.i(this, e2.class);
                break;
            case 5:
                FragmentUtils.i(this, p23.class);
                break;
            case 6:
                FragmentUtils.i(this, ou1.class);
                break;
            case 9:
                k4(jc3Var, i);
                break;
            case 10:
                e4(jc3Var, i);
                break;
            case 11:
                FragmentUtils.i(this, fs2.class);
                break;
            case 12:
                z4(jc3Var, i);
                break;
            case 13:
                com.tuyafeng.support.dialog.a.m(F()).k0(dc2.N9).h0(db2.f, this.u0.e0() - 1, new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: k81
                    @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
                    public final void a(View view2, int i2, long j) {
                        t91.B3(this.a, jc3Var, i, view2, i2, j);
                    }
                }).m0();
                break;
            case 14:
                T3();
                break;
            case 15:
                com.tuyafeng.support.dialog.a.m(F()).k0(dc2.t).j0(this.E0[1], this.F0, new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: n81
                    @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
                    public final void a(View view2, int i2, long j) {
                        t91.A3(this.a, jc3Var, i, view2, i2, j);
                    }
                }).m0();
                break;
            case 18:
                wb0.g(F(), this.u0);
                break;
            case 19:
                FragmentUtils.i(this, z02.class);
                break;
            case 20:
                com.tuyafeng.support.dialog.a.m(F()).k0(dc2.Q6).I(Arrays.asList(new ds1(0, U0(dc2.O4), mb2.e0), new ds1(1, U0(dc2.K6), mb2.E0)), new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: l81
                    @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
                    public final void a(View view2, int i2, long j) {
                        t91.L3(this.a, view2, i2, j);
                    }
                }).m0();
                break;
            case 21:
                h4();
                break;
            case 22:
                this.A0 = 15;
                X3();
                break;
            case 23:
                com.tuyafeng.support.dialog.a.m(F()).k0(dc2.Gb).h0(db2.e, this.u0.l1(), new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: m81
                    @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
                    public final void a(View view2, int i2, long j) {
                        t91.q3(this.a, jc3Var, i, view2, i2, j);
                    }
                }).m0();
                break;
            case 24:
                w4(jc3Var);
                break;
            case 25:
                A4();
                break;
            case 26:
                FragmentUtils.i(this, mark.via.syncing.a.class);
                break;
            case 27:
                int size = this.G0.size();
                String[] strArr = new String[size];
                for (int i2 = 0; i2 < size; i2++) {
                    strArr[i2] = (String) ((m22) this.G0.get(i2)).b;
                }
                com.tuyafeng.support.dialog.a.m(F()).k0(dc2.X4).O(dc2.Y4).j0(strArr, this.H0, new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: o81
                    @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
                    public final void a(View view2, int i3, long j) {
                        t91.I3(this.a, jc3Var, i, view2, i3, j);
                    }
                }).m0();
                break;
            case 28:
                FragmentUtils.i(this, kr0.class);
                break;
            case 30:
                FragmentUtils.i(this, pe2.class);
                break;
            case 31:
                FragmentUtils.i(this, ms2.class);
                break;
            case 32:
                FragmentUtils.i(this, df3.class);
                break;
            case 34:
                FragmentUtils.i(this, p60.class);
                break;
            case 35:
                FragmentUtils.i(this, r41.class);
                break;
            case 36:
                FragmentUtils.i(this, v42.class);
                break;
            case 37:
                FragmentUtils.i(this, or0.class);
                break;
        }
    }

    public static /* synthetic */ void s3(t91 t91Var, String str, Boolean bool) {
        t91Var.S3();
        if (bool.booleanValue()) {
            if (str != null) {
                ab2.l(t91Var.F(), dc2.P8, t91Var.F().getString(dc2.S4, str));
            } else {
                ab2.p(t91Var.F(), dc2.V2, mb2.e0);
            }
        }
    }

    public static /* synthetic */ void t3(t91 t91Var, View view, com.tuyafeng.support.dialog.a.d dVar) {
        t91Var.getClass();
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
        t91Var.u0.g(i);
        xh3.e().m(true);
    }

    public static /* synthetic */ void v3(t91 t91Var, Integer num) {
        t91Var.S3();
        if (num.intValue() > 0) {
            ab2.s(t91Var.F(), t91Var.V0(dc2.N0, num), mb2.E0);
        } else {
            ab2.p(t91Var.F(), dc2.I0, mb2.r2);
        }
    }

    public static /* synthetic */ void w3(t91 t91Var, Throwable th) {
        t91Var.S3();
        he3.j(th);
    }

    public static /* synthetic */ void x3(t91 t91Var, Uri uri, View view, com.tuyafeng.support.dialog.a.d dVar) {
        t91Var.getClass();
        t91Var.j4(uri, f53.n(dVar.c[0], "3_=cZHGxZ#FZgZA@"));
    }

    public static /* synthetic */ Integer z3(t91 t91Var, Uri uri) {
        t91Var.getClass();
        try {
            InputStream inputStreamI = q01.i(t91Var.F(), uri);
            try {
                Integer numValueOf = Integer.valueOf(t91Var.w0.B(mi.e(inputStreamI)));
                if (inputStreamI != null) {
                    inputStreamI.close();
                }
                return numValueOf;
            } catch (Throwable th) {
                if (inputStreamI != null) {
                    try {
                        inputStreamI.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Exception e) {
            he3.j(e);
            return 0;
        }
    }

    public final void A4() {
        String[] strArr = {U0(dc2.f5), U0(dc2.L0), U0(dc2.q9), U0(dc2.n6), U0(dc2.pc)};
        int iO1 = this.u0.O1();
        int[] iArr = new int[10];
        int i = 0;
        for (int i2 = 0; i2 < 5; i2++) {
            if (((1 << i2) & iO1) != 0) {
                iArr[i] = i2;
                i++;
            }
        }
        com.tuyafeng.support.dialog.a.m(F()).l0(U0(dc2.Bc)).P(U0(dc2.Cc)).S(strArr, Arrays.copyOf(iArr, i)).d0(dc2.U8, new com.tuyafeng.support.dialog.a.c() { // from class: q81
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                t91.t3(this.a, view, dVar);
            }
        }).V(dc2.U0, null).m0();
    }

    public final void C4() {
        int iA4 = a4(14);
        jc3 jc3VarC4 = c4(iA4);
        if (jc3VarC4 == null) {
            return;
        }
        jc3VarC4.i(this.u0.M(F()));
        this.y0.m(iA4);
    }

    public final void D4(int i, String str) {
        int iA4;
        jc3 jc3VarC4;
        if (this.y0 == null || (iA4 = a4(i)) < 0 || (jc3VarC4 = c4(iA4)) == null) {
            return;
        }
        jc3VarC4.i(str);
        jc3VarC4.h(false);
        this.y0.m(iA4);
    }

    @Override // defpackage.pb, androidx.fragment.app.Fragment
    public void O1() {
        super.O1();
        m4();
        p4();
        o4();
        n4();
    }

    public final boolean R3(Uri uri) {
        if (uri == null) {
            return false;
        }
        try {
            ZipInputStream zipInputStream = new ZipInputStream(q01.i(F(), uri));
            while (true) {
                try {
                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                    if (nextEntry == null) {
                        zipInputStream.close();
                        break;
                    }
                    if (!nextEntry.isDirectory() && nextEntry.getName().endsWith(".enc")) {
                        zipInputStream.close();
                        return true;
                    }
                } catch (Throwable th) {
                    try {
                        zipInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
                he3.b(e);
            }
        } catch (IOException e) {
            he3.b(e);
        }
        return false;
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.x0 = ro1.d();
        st1 st1Var = new st1(Collections.EMPTY_LIST);
        this.y0 = st1Var;
        st1Var.L(jc3.class, new lc3(new gz1() { // from class: r91
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                this.a.r4(view2, i, (jc3) obj);
            }
        }));
        this.y0.L(u73.class, new w73(new gz1() { // from class: f81
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                this.a.q4(view2, i, (u73) obj);
            }
        }));
        this.t0.setLayoutManager(new LinearLayoutManager(F()));
        this.t0.setItemAnimator(null);
        this.t0.setAdapter(this.y0);
        SettingsSearchLocator.b(this, this.t0);
        l4();
    }

    public final void T3() {
        if (Environment.DIRECTORY_DOWNLOADS.equals(this.u0.v())) {
            y4();
            return;
        }
        com.tuyafeng.support.dialog.a aVarM = com.tuyafeng.support.dialog.a.m(F());
        aVarM.k0(dc2.C3);
        aVarM.L(new String[]{U0(dc2.b3), U0(dc2.i1)}, new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: u81
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i, long j) {
                t91.e3(this.a, view, i, j);
            }
        });
        aVarM.m0();
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.a(pe3Var, dc2.Qc);
    }

    public final void W3() {
        this.K0.d(U0(dc2.Z) + "_" + U0(dc2.W2) + "_" + this.x0 + ".zip", new ec0.a() { // from class: w81
            @Override // ec0.a
            public final void a(Uri uri, String str) {
                this.a.Y3(uri, str);
            }
        });
    }

    public final void X3() {
        com.tuyafeng.support.dialog.a.m(F()).l0(U0(dc2.Q4)).S(new String[]{U0(dc2.L0), U0(dc2.f5), U0(dc2.n6), U0(dc2.Mc), U0(dc2.na)}, new int[]{0, 1, 2, 3}).d0(dc2.U8, new com.tuyafeng.support.dialog.a.c() { // from class: s81
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                t91.C3(this.a, view, dVar);
            }
        }).V(dc2.U0, null).m0();
    }

    public final void Y3(final Uri uri, final String str) {
        if (uri == null) {
            return;
        }
        final String str2 = this.J0;
        this.J0 = null;
        B4();
        ((c03) nz2.k(new Callable() { // from class: k91
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return t91.G3(this.c, str2, uri);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.b(this, Lifecycle.Event.ON_DESTROY))).a(new l20() { // from class: l91
            @Override // defpackage.l20
            public final void accept(Object obj) {
                t91.s3(this.c, str, (Boolean) obj);
            }
        }, new l20() { // from class: m91
            @Override // defpackage.l20
            public final void accept(Object obj) {
                t91.w3(this.c, (Throwable) obj);
            }
        });
    }

    public ZipBackupManager Z3() {
        ZipBackupManager zipBackupManager = this.z0;
        if (zipBackupManager != null) {
            return zipBackupManager;
        }
        ZipBackupManager zipBackupManager2 = new ZipBackupManager(F(), this.u0, sg1.f(), this.v0, kb3.c().b(), sg1.k(), sg1.d(), sg1.i());
        this.z0 = zipBackupManager2;
        return zipBackupManager2;
    }

    public final int a4(int i) {
        List listH = this.y0.H();
        for (int i2 = 0; i2 < listH.size(); i2++) {
            Object obj = listH.get(i2);
            if ((obj instanceof jc3) && ((jc3) obj).d() == i) {
                return i2;
            }
        }
        return -1;
    }

    public final jc3 c4(int i) {
        List listH = this.y0.H();
        if (i < 0 || i >= listH.size() || !(listH.get(i) instanceof jc3)) {
            return null;
        }
        return (jc3) listH.get(i);
    }

    public final void d4(final jc3 jc3Var, final int i, String str) {
        com.tuyafeng.support.dialog.a.m(F()).k0(dc2.P2).j(str, U0(dc2.P2), 3).d0(dc2.U8, new com.tuyafeng.support.dialog.a.c() { // from class: x81
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                t91.F3(this.a, jc3Var, i, view, dVar);
            }
        }).V(dc2.U0, null).m0();
    }

    public final void e4(final jc3 jc3Var, final int i) {
        final String strO = this.u0.o();
        final boolean zEquals = "about:home".equals(strO);
        com.tuyafeng.support.dialog.a.m(F()).k0(dc2.r6).h0(db2.c, !zEquals ? 1 : 0, new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: p81
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i2, long j) {
                t91.O3(this.a, jc3Var, i, zEquals, strO, view, i2, j);
            }
        }).m0();
    }

    public final void g4(final Uri uri) {
        if (uri == null) {
            return;
        }
        B4();
        ((c03) nz2.k(new Callable() { // from class: h91
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return t91.z3(this.c, uri);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: i91
            @Override // defpackage.l20
            public final void accept(Object obj) {
                t91.v3(this.c, (Integer) obj);
            }
        }, new l20() { // from class: j91
            @Override // defpackage.l20
            public final void accept(Object obj) {
                t91.J3(this.c, (Throwable) obj);
            }
        });
    }

    public final void h4() {
        this.L0.b(new String[]{"text/plain", "application/zip"}, new gc0.a() { // from class: r81
            @Override // gc0.a
            public final void a(Uri uri) {
                this.a.i4(uri);
            }
        });
    }

    public final void i4(final Uri uri) {
        if (R3(uri)) {
            com.tuyafeng.support.dialog.a.m(F()).k0(dc2.ha).O(dc2.ia).j("", U0(dc2.ea), 1).d0(dc2.U8, new com.tuyafeng.support.dialog.a.c() { // from class: y81
                @Override // com.tuyafeng.support.dialog.a.c
                public final void a(View view, a.d dVar) {
                    t91.x3(this.a, uri, view, dVar);
                }
            }).V(dc2.U0, null).m0();
        } else {
            j4(uri, null);
        }
    }

    public final void j4(final Uri uri, final String str) {
        if (uri == null) {
            return;
        }
        B4();
        ((c03) nz2.k(new Callable() { // from class: e91
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return t91.K3(this.c, uri, str);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: f91
            @Override // defpackage.l20
            public final void accept(Object obj) {
                t91.g3(this.c, (Integer) obj);
            }
        }, new l20() { // from class: g91
            @Override // defpackage.l20
            public final void accept(Object obj) {
                t91.d3(this.c, (Throwable) obj);
            }
        });
    }

    public final void k4(final jc3 jc3Var, final int i) {
        Map mapB = qk1.b();
        mapB.put("", U0(dc2.G5));
        final String[] strArr = (String[]) mapB.keySet().toArray(new String[0]);
        Arrays.sort(strArr);
        String[] strArr2 = new String[strArr.length];
        String strG0 = this.u0.G0();
        int length = strArr.length;
        final int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            if (strArr[i3].equals(strG0)) {
                i2 = i3;
            }
            strArr2[i3] = (String) mapB.get(strArr[i3]);
        }
        com.tuyafeng.support.dialog.a.m(F()).k0(dc2.x7).j0(strArr2, i2, new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: t81
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i4, long j) {
                t91.M3(this.a, i2, strArr, jc3Var, i, view, i4, j);
            }
        }).m0();
    }

    public final void m4() {
        final Context contextF = F();
        final String strD2 = this.u0.D2();
        final String strS0 = this.u0.s0();
        ((c03) nz2.k(new Callable() { // from class: g81
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.c.s4(contextF);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: h81
            @Override // defpackage.l20
            public final void accept(Object obj) {
                t91.D3(this.c, strD2, (String[][]) obj);
            }
        }, new qx2());
        ((c03) nz2.k(new Callable() { // from class: i81
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.c.t4(contextF);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: j81
            @Override // defpackage.l20
            public final void accept(Object obj) {
                t91.o3(this.c, strS0, (List) obj);
            }
        }, new qx2());
    }

    public final void n4() {
        int iA4;
        jc3 jc3VarC4;
        if (this.y0 == null || (iA4 = a4(35)) < 0 || (jc3VarC4 = c4(iA4)) == null) {
            return;
        }
        jc3VarC4.i(this.u0.V0());
        this.y0.m(iA4);
    }

    public final void o4() {
        int iA4;
        jc3 jc3VarC4;
        if (this.y0 == null || (iA4 = a4(12)) < 0 || (jc3VarC4 = c4(iA4)) == null) {
            return;
        }
        jc3VarC4.i(String.format(Locale.ROOT, "%d%%", Integer.valueOf(this.u0.B0())));
        this.y0.m(iA4);
    }

    public final void p4() {
        ((c03) nz2.k(new Callable() { // from class: n91
            @Override // java.util.concurrent.Callable
            public final Object call() {
                t91 t91Var = this.c;
                return tk3.d(t91Var.F(), t91Var.u0.h0());
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: o91
            @Override // defpackage.l20
            public final void accept(Object obj) {
                t91.k3(this.c, (String) obj);
            }
        }, new qx2());
    }

    @Override // androidx.fragment.app.Fragment
    public void q1(Context context) {
        super.q1(context);
        sg1.b(context).o(this);
    }

    public final String[][] s4(Context context) {
        return fy0.d().c(context);
    }

    public final List t4(Context context) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(m22.a("", context.getString(dc2.Ea)));
        Intent intentH = rh1.h("https://file-examples.com/wp-content/uploads/2017/04/file_example_MP4_480_1_5MG.mp4", null);
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            Iterator<ResolveInfo> it = packageManager.queryIntentActivities(intentH, 0).iterator();
            while (it.hasNext()) {
                ActivityInfo activityInfo = it.next().activityInfo;
                if (activityInfo.enabled) {
                    arrayList.add(m22.a(activityInfo.packageName, activityInfo.loadLabel(packageManager).toString()));
                }
            }
        }
        return arrayList;
    }

    public final void u4() {
        int iE0 = this.u0.e0();
        int i = 2;
        if (iE0 == 2) {
            i = 10;
        } else if (iE0 == 3) {
            i = 1;
        } else if (iE0 == 4) {
            i = 0;
        }
        x93.i(F(), i);
    }

    public final void v4() {
        if ((this.A0 & 32) == 0) {
            W3();
        } else {
            this.I0.a(U0(dc2.Q4), U0(dc2.of), new a(F()));
        }
    }

    public final void w4(jc3 jc3Var) {
        RoleManager roleManagerA;
        Context contextF = F();
        if (Build.VERSION.SDK_INT >= 29 && (roleManagerA = b81.a(contextF.getSystemService(a81.a()))) != null && roleManagerA.isRoleAvailable("android.app.role.BROWSER")) {
            if (roleManagerA.isRoleHeld("android.app.role.BROWSER")) {
                D4(24, null);
                ab2.p(contextF, dc2.U, mb2.N0);
                return;
            } else if (jc3Var.e() == null) {
                try {
                    this.D0.a(roleManagerA.createRequestRoleIntent("android.app.role.BROWSER"));
                    return;
                } catch (ActivityNotFoundException | SecurityException e) {
                    he3.j(e);
                }
            }
        }
        uu.V(contextF);
    }

    public final void x4() {
        com.tuyafeng.support.dialog.a.m(F()).k0(dc2.x7).O(dc2.Eb).d0(dc2.J2, new com.tuyafeng.support.dialog.a.c() { // from class: z81
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                m6.i(this.a.F());
            }
        }).V(dc2.U0, null).m0();
    }

    public final void y4() {
        String strV = this.u0.v();
        try {
            this.C0.a(q01.o(strV) ? Uri.parse(strV) : null);
        } catch (ActivityNotFoundException e) {
            he3.j(e);
        }
    }

    public final void z4(jc3 jc3Var, int i) {
        FragmentUtils.i(this, xc3.class);
    }
}
