package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.FileProvider;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class od0 extends zy2 {
    public TextView r0;
    public List s0;
    public int t0 = 0;
    public boolean u0 = false;
    public long v0 = 0;
    public pe3 w0;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends yy0 {
        public a(Context context) {
            super(context);
        }

        @Override // android.view.View
        public void onScrollChanged(int i, int i2, int i3, int i4) {
            super.onScrollChanged(i, i2, i3, i4);
            if (getChildCount() > 0 && getChildAt(getChildCount() - 1).getBottom() - (getHeight() + getScrollY()) == 0) {
                od0.this.n3();
            }
        }
    }

    public static /* synthetic */ Boolean Y2(File file, String str, List list, File file2) throws Throwable {
        File file3 = new File(file, "info.txt");
        t11.O(file3, str);
        ArrayList arrayList = new ArrayList(list);
        arrayList.add(file3);
        return Boolean.valueOf(pr3.c(file2.getAbsolutePath(), arrayList));
    }

    public static /* synthetic */ void a3(od0 od0Var, File file, com.tuyafeng.support.dialog.a aVar, Boolean bool) {
        od0Var.getClass();
        if (bool.booleanValue() && file.exists() && (gx.c() || !od0Var.k3(file))) {
            od0Var.q3(file);
        }
        aVar.p();
    }

    public static /* synthetic */ void c3(final od0 od0Var, View view) {
        final List list = od0Var.s0;
        if (list == null || list.isEmpty()) {
            return;
        }
        mj0.g(view.getContext(), od0Var.U0(dc2.n1), dc2.k1, new Runnable() { // from class: ld0
            @Override // java.lang.Runnable
            public final void run() {
                this.c.j3(list);
            }
        }).r0(view);
    }

    public static /* synthetic */ Integer d3(List list) {
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (t11.f((File) it.next())) {
                i++;
            }
        }
        return Integer.valueOf(i);
    }

    public static /* synthetic */ void e3(od0 od0Var, Integer num) {
        od0Var.getClass();
        if (num.intValue() > 0) {
            od0Var.o3();
        }
    }

    public static /* synthetic */ void f3(od0 od0Var, Serializable serializable) {
        od0Var.u0 = false;
        od0Var.r0.setTextIsSelectable(false);
        od0Var.r0.append((CharSequence) serializable);
        od0Var.r0.setTextIsSelectable(true);
    }

    public static /* synthetic */ Serializable g3(od0 od0Var) {
        StringBuilder sb = new StringBuilder();
        if (!((File) od0Var.s0.get(od0Var.t0)).exists()) {
            od0Var.t0++;
            od0Var.v0 = 0L;
            return sb;
        }
        try {
            InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream((File) od0Var.s0.get(od0Var.t0)), "UTF-8");
            try {
                BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                try {
                    od0Var.v0 = bufferedReader.skip(od0Var.v0);
                    String line = null;
                    for (int i = 0; i < 128 && (line = bufferedReader.readLine()) != null; i++) {
                        od0Var.v0 += (long) (line.length() + 1);
                        sb.append(line);
                        sb.append("\n");
                    }
                    if (line == null) {
                        od0Var.t0++;
                        od0Var.v0 = 0L;
                    }
                    bufferedReader.close();
                    inputStreamReader.close();
                    return sb.toString();
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    inputStreamReader.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static List m3(Context context) {
        ex2 ex2Var = new ex2(context, od0.class, dc2.Mc, dc2.Nc, dc2.Y2);
        ex2Var.c("about.debugging_log", -1, dc2.Y2, "调试日志", "版本", "debugging info", "version");
        return ex2Var.f();
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        o3();
    }

    @Override // defpackage.zy2
    public View V2(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        a aVar = new a(F());
        aVar.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        aVar.setFillViewport(true);
        ce3.g(aVar);
        ce3.i(aVar);
        this.r0 = new TextView(F());
        int iF = sn3.f(F(), 16.0f);
        sn3.P(this.r0, iF, iF);
        this.r0.setTextIsSelectable(true);
        this.r0.setTypeface(Typeface.MONOSPACE);
        od3.m(this.r0, xd3.z(F()));
        od3.l(this.r0);
        ce3.p(this.r0, false);
        aVar.addView(this.r0, -1, -2);
        return aVar;
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        this.w0 = pe3Var;
        qe3.a(pe3Var, dc2.Y2);
        pe3Var.d(dc2.k1, mb2.N, new View.OnClickListener() { // from class: gd0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                od0.c3(this.a, view);
            }
        });
        pe3Var.d(dc2.Vc, mb2.U1, new View.OnClickListener() { // from class: hd0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                od0 od0Var = this.a;
                od0Var.p3(od0Var.s0);
            }
        });
    }

    public void j3(final List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ((c03) nz2.k(new Callable() { // from class: md0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return od0.d3(list);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: nd0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                od0.e3(this.c, (Integer) obj);
            }
        }, new l20() { // from class: ed0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                ((Throwable) obj).printStackTrace();
            }
        });
    }

    public final boolean k3(File file) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("message/rfc822");
        intent.putExtra("android.intent.extra.EMAIL", new String[]{"yafengtu@gmail.com"});
        intent.putExtra("android.intent.extra.TEXT", "");
        intent.putExtra("android.intent.extra.SUBJECT", "Via Issue Report");
        Uri uriFromFile = Uri.fromFile(file);
        if (Build.VERSION.SDK_INT >= 24) {
            uriFromFile = FileProvider.f(F(), "mark.via.provider", file);
            intent.addFlags(1);
        }
        intent.putExtra("android.intent.extra.STREAM", uriFromFile);
        intent.addFlags(268435456);
        try {
            L2(intent);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final List l3() {
        ArrayList arrayList = new ArrayList();
        for (he3.b bVar : he3.g()) {
            if (bVar instanceof w01) {
                arrayList.add(new File(((w01) bVar).w()));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            File file = (File) obj;
            if (file.exists() && file.isFile() && file.length() > 0) {
                arrayList2.add(file);
            }
        }
        return arrayList2;
    }

    public final void n3() {
        int i;
        if (this.u0 || (i = this.t0) < 0 || i >= this.s0.size()) {
            return;
        }
        this.u0 = true;
        ((ax1) iw1.x(new Callable() { // from class: dd0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return od0.g3(this.c);
            }
        }).I(tk2.c()).E(j4.b()).N(ji2.a(Y0()))).a(new l20() { // from class: fd0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                od0.f3(this.c, (Serializable) obj);
            }
        }, new c73());
    }

    public final void o3() {
        List listL3 = l3();
        this.s0 = listL3;
        this.w0.setMenusVisible(!listL3.isEmpty());
        this.r0.setText(m6.b(F()));
        this.r0.append("\n\n");
        this.t0 = 0;
        this.v0 = 0L;
        this.u0 = false;
        n3();
    }

    public final void p3(final List list) {
        if (list.size() <= 0) {
            return;
        }
        final com.tuyafeng.support.dialog.a aVarW = com.tuyafeng.support.dialog.a.m(F()).f0(dc2.gg).v(false).w(false);
        aVarW.m0();
        final File parentFile = ((File) list.get(0)).getParentFile();
        final File file = new File(parentFile, "via-log-" + new SimpleDateFormat("yyyyMMdd-HHmmss", Locale.getDefault()).format(Long.valueOf(System.currentTimeMillis())) + ".zip");
        final String strB = m6.b(F());
        ((ax1) iw1.x(new Callable() { // from class: id0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return od0.Y2(parentFile, strB, list, file);
            }
        }).I(tk2.c()).E(j4.b()).N(ji2.a(Y0()))).a(new l20() { // from class: jd0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                od0.a3(this.c, file, aVarW, (Boolean) obj);
            }
        }, new l20() { // from class: kd0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                aVarW.p();
            }
        });
    }

    public final void q3(File file) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("application/zip");
        Uri uriFromFile = Uri.fromFile(file);
        if (Build.VERSION.SDK_INT >= 24) {
            uriFromFile = FileProvider.f(F(), "mark.via.provider", file);
            intent.addFlags(1);
        }
        intent.putExtra("android.intent.extra.STREAM", uriFromFile);
        intent.addFlags(268435456);
        L2(intent);
    }
}
