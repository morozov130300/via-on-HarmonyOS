package mark.via.browser;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import com.tuyafeng.support.utils.FragmentUtils;
import com.tuyafeng.wormhole.UserAgentPreset;
import defpackage.a53;
import defpackage.ab2;
import defpackage.c03;
import defpackage.d5;
import defpackage.dc2;
import defpackage.et1;
import defpackage.f12;
import defpackage.f5;
import defpackage.he3;
import defpackage.j4;
import defpackage.ji2;
import defpackage.l20;
import defpackage.l73;
import defpackage.m22;
import defpackage.mb2;
import defpackage.nc0;
import defpackage.nz2;
import defpackage.ol0;
import defpackage.pf0;
import defpackage.pn0;
import defpackage.q01;
import defpackage.q52;
import defpackage.qf0;
import defpackage.ql1;
import defpackage.qt;
import defpackage.qx2;
import defpackage.qy1;
import defpackage.r82;
import defpackage.rh1;
import defpackage.rl0;
import defpackage.rr3;
import defpackage.s20;
import defpackage.sj3;
import defpackage.t11;
import defpackage.tk2;
import defpackage.un0;
import defpackage.vp3;
import defpackage.x1;
import defpackage.y93;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class PageImageActions implements qf0 {
    public final Fragment c;
    public final qt e;
    public final r82 m;
    public final l73 n;
    public final l73 o;
    public final a1 p = new a1();
    public final x1 q;
    public String r;

    public PageImageActions(final Fragment fragment, qt qtVar, r82 r82Var, l73 l73Var, l73 l73Var2) {
        this.c = fragment;
        this.e = qtVar;
        this.m = r82Var;
        this.n = l73Var;
        this.o = l73Var2;
        this.q = q52.e(fragment, new Runnable() { // from class: mark.via.browser.r
            @Override // java.lang.Runnable
            public final void run() {
                PageImageActions.g(this.c);
            }
        }, new Runnable() { // from class: mark.via.browser.w
            @Override // java.lang.Runnable
            public final void run() {
                PageImageActions.n(this.c, fragment);
            }
        });
        FragmentUtils.f(fragment, this);
    }

    public static /* synthetic */ void e(final PageImageActions pageImageActions, f12 f12Var) {
        pageImageActions.getClass();
        if (!f12Var.d()) {
            ab2.p(pageImageActions.c.F(), dc2.x9, mb2.r2);
        } else {
            final m22 m22Var = (m22) f12Var.b();
            ab2.q(pageImageActions.c.F(), dc2.D6, mb2.J1, dc2.Xf, new View.OnClickListener() { // from class: mark.via.browser.s
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PageImageActions.u(this.a, m22Var, view);
                }
            });
        }
    }

    public static /* synthetic */ void g(PageImageActions pageImageActions) {
        String str = pageImageActions.r;
        pageImageActions.r = null;
        pageImageActions.B(str, 4);
    }

    public static /* synthetic */ void h(PageImageActions pageImageActions, String str, View view, com.tuyafeng.support.dialog.a.d dVar) {
        pageImageActions.getClass();
        pageImageActions.e.e1(sj3.a.x(str, pageImageActions.m.U0()), true);
    }

    public static /* synthetic */ void m(boolean z, String str, String str2, a1.b bVar, String str3, Context context, File file) throws IOException {
        if (z) {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                if (!nc0.i(str, fileOutputStream)) {
                    throw new IOException("Cannot decode image data");
                }
                fileOutputStream.flush();
                fileOutputStream.close();
                return;
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        rl0 rl0Var = new rl0();
        rl0Var.K(file.getName());
        rl0Var.T(str2);
        rl0Var.N(bVar.a);
        rl0Var.w("User-Agent", TextUtils.isEmpty(bVar.b) ? UserAgentPreset.ANDROID_PHONE.getUserAgent() : bVar.b);
        rl0Var.J(str3);
        rl0Var.C(Uri.fromFile(file));
        ol0 ol0Var = (ol0) y93.q(context).p(rl0Var).call();
        if (ol0Var.b()) {
            return;
        }
        throw new IOException("Cannot download image: " + str2, ol0Var.a() == null ? null : ol0Var.a().d());
    }

    public static /* synthetic */ void n(PageImageActions pageImageActions, Fragment fragment) {
        pageImageActions.r = null;
        q52.f(fragment.F(), dc2.xa);
    }

    public static /* synthetic */ String o(Context context, Uri uri) {
        try {
            InputStream inputStreamI = q01.i(context, uri);
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamI);
                String strD = rr3.d(bitmapDecodeStream);
                if (bitmapDecodeStream != null && !bitmapDecodeStream.isRecycled()) {
                    bitmapDecodeStream.recycle();
                }
                if (inputStreamI != null) {
                    inputStreamI.close();
                }
                return strD;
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
        } catch (IOException e) {
            he3.j(e);
            return "";
        }
    }

    public static /* synthetic */ void q(final PageImageActions pageImageActions, final String str) {
        pageImageActions.getClass();
        if (str == null || str.isEmpty()) {
            ab2.p(pageImageActions.c.F(), dc2.Oa, mb2.r2);
        } else {
            com.tuyafeng.support.dialog.a.m(pageImageActions.c.F()).k0(dc2.Pa).P(str).V(dc2.U0, null).Z(dc2.u2, new View.OnClickListener() { // from class: mark.via.browser.t
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ab2.b(this.a.c.F(), str, dc2.D2);
                }
            }).d0(sj3.a.v(str) ? dc2.l9 : dc2.rc, new com.tuyafeng.support.dialog.a.c() { // from class: mark.via.browser.u
                @Override // com.tuyafeng.support.dialog.a.c
                public final void a(View view, com.tuyafeng.support.dialog.a.d dVar) {
                    PageImageActions.h(this.a, str, view, dVar);
                }
            }).m0();
        }
    }

    public static /* synthetic */ void r(PageImageActions pageImageActions, String str, File file) {
        int iC = pageImageActions.p.c(str);
        if (iC != 0) {
            pageImageActions.p.a(str, file);
            pageImageActions.v(str, file, iC);
        }
    }

    public static /* synthetic */ void s(PageImageActions pageImageActions, String str, Context context, Throwable th) {
        pageImageActions.p.c(str);
        he3.j(th);
        ab2.p(context, dc2.H3, mb2.r2);
    }

    public static /* synthetic */ File t(final Context context, final String str, final String str2, final a1.b bVar) throws IOException {
        String strI = t11.i(context, "download");
        if (strI == null) {
            qy1.a("Cannot create image cache directory");
            return null;
        }
        sj3 sj3Var = sj3.a;
        final boolean zL = sj3Var.l(str);
        if (!zL && !sj3Var.u(str2)) {
            qy1.a("Unsupported image URL");
            return null;
        }
        final String strD = zL ? nc0.d(str) : un0.d(str2, "image/*");
        String strB = et1.b(strD);
        if (zL && strB == null) {
            strB = "png";
        }
        return a1.h(new File(strI, "images-v2"), strB, new a1.c() { // from class: mark.via.browser.e0
            @Override // mark.via.browser.a1.c
            public final void a(File file) throws IOException {
                PageImageActions.m(zL, str, str2, bVar, strD, context, file);
            }
        });
    }

    public static /* synthetic */ void u(PageImageActions pageImageActions, m22 m22Var, View view) {
        pageImageActions.getClass();
        try {
            Fragment fragment = pageImageActions.c;
            fragment.L2(rh1.i(fragment.F(), (Uri) m22Var.a, (String) m22Var.b));
        } catch (Exception e) {
            he3.j(e);
            ab2.p(pageImageActions.c.F(), dc2.x9, mb2.r2);
        }
    }

    public final boolean A() {
        return (this.c.X0() == null || this.c.Y0().e0().b() == Lifecycle.State.DESTROYED) ? false : true;
    }

    public final void B(String str, int i) {
        if (!A() || TextUtils.isEmpty(str)) {
            return;
        }
        sj3 sj3Var = sj3.a;
        if (sj3Var.m(str)) {
            v(str, new File(Uri.parse(str).getPath()), i);
            return;
        }
        File fileD = this.p.d(str);
        if (fileD != null) {
            v(str, fileD, i);
            return;
        }
        a1.b bVarF = this.p.f(str, i);
        if (bVarF == null) {
            return;
        }
        if (sj3Var.l(str)) {
            y(str, str);
            return;
        }
        d5 d5Var = (d5) this.n.get();
        f5 f5VarO = d5Var == null ? null : d5Var.o();
        if (f5VarO == null) {
            this.p.c(str);
            return;
        }
        bVarF.a = d5Var.getUrl();
        bVarF.b = f5VarO.getSettings().getUserAgentString();
        if (this.e.a1(f5VarO.getUrl())) {
            vp3.g(f5VarO, "javascript:(function(){var n=\"__URL__\",e=new XMLHttpRequest;e.open(\"GET\",n,!0);e.responseType=\"blob\";e.onload=function(){if(200===e.status){var a=new FileReader;a.onloadend=function(){window.via.send(\"__SECRET__\",JSON.stringify({action:'downloadResult',url:n,data:a.result}))};a.readAsDataURL(e.response)}else window.via.send(\"__SECRET__\",JSON.stringify({action:'downloadResult',url:n,data:\"\"}))};e.onerror=function(){window.via.send(\"__SECRET__\",JSON.stringify({action:'downloadResult',url:n,data:\"\"}))};e.send()})();".replace("\"__URL__\"", JSONObject.quote(str)).replace("__SECRET__", (CharSequence) this.o.get()));
        } else {
            y(str, null);
        }
        ab2.p(this.c.F(), dc2.gg, mb2.D0);
    }

    public void C(String str) {
        if (!A() || TextUtils.isEmpty(str)) {
            return;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 29 || i < 23 || s20.g(this.c.F(), "android.permission.WRITE_EXTERNAL_STORAGE")) {
            B(str, 4);
            return;
        }
        this.r = str;
        try {
            this.q.a("android.permission.WRITE_EXTERNAL_STORAGE");
        } catch (Exception e) {
            this.r = null;
            he3.j(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v7, types: [android.net.Uri, java.lang.Object] */
    public final m22 D(Context context, File file, String str) throws Throwable {
        OutputStream fileOutputStream;
        Uri uri = 0;
        if (!file.isFile()) {
            return null;
        }
        String strS = t11.s(file.getPath());
        String strC = et1.c(strS, "image/*");
        String strB = pn0.b(str, null, strC);
        int iLastIndexOf = strB.lastIndexOf(46);
        boolean z = false;
        Uri uriConcat = strB;
        uriConcat = strB;
        if (strS != null && iLastIndexOf > 0) {
            int length = (strB.length() - strS.length()) - 3;
            uriConcat = strB;
            if (iLastIndexOf > length) {
                int i = iLastIndexOf + 1;
                boolean zEquals = strS.equals(strB.substring(i));
                uriConcat = strB;
                if (!zEquals) {
                    uriConcat = strB.substring(0, i).concat(strS);
                }
            }
        }
        try {
            try {
                try {
                    if (Build.VERSION.SDK_INT >= 29) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("_display_name", (String) uriConcat);
                        contentValues.put("mime_type", strC);
                        contentValues.put("relative_path", Environment.DIRECTORY_PICTURES + "/Via");
                        Uri uriInsert = context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                        if (uriInsert == null) {
                            if (uriInsert != null) {
                                q01.e(context, uriInsert);
                            }
                            return null;
                        }
                        fileOutputStream = context.getContentResolver().openOutputStream(uriInsert);
                        uriConcat = uriInsert;
                    } else {
                        File file2 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Via");
                        File file3 = new File(file2, t11.J(file2.getAbsolutePath(), uriConcat));
                        Uri uriFromFile = Uri.fromFile(file3);
                        fileOutputStream = new FileOutputStream(file3);
                        uriConcat = uriFromFile;
                    }
                    try {
                        InputStream inputStreamI = q01.i(context, Uri.fromFile(file));
                        if (fileOutputStream == null || inputStreamI == null) {
                            if (inputStreamI != null) {
                                inputStreamI.close();
                            }
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            if (uriConcat != 0) {
                                q01.e(context, uriConcat);
                            }
                            return null;
                        }
                        try {
                            a53.a(inputStreamI, fileOutputStream);
                            fileOutputStream.flush();
                            inputStreamI.close();
                            fileOutputStream.close();
                            try {
                                un0.g(context, uriConcat);
                                return m22.a(uriConcat, strC);
                            } catch (Exception e) {
                                e = e;
                                z = true;
                                he3.j(e);
                                if (!z && uriConcat != 0) {
                                    q01.e(context, uriConcat);
                                }
                                return null;
                            } catch (Throwable th) {
                                th = th;
                                uri = uriConcat;
                                z = true;
                                if (!z && uri != 0) {
                                    q01.e(context, uri);
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            try {
                                inputStreamI.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    } catch (Throwable th4) {
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th5) {
                                th4.addSuppressed(th5);
                            }
                        }
                        throw th4;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Throwable th6) {
                th = th6;
                uri = uriConcat;
            }
        } catch (Exception e3) {
            e = e3;
            uriConcat = 0;
        } catch (Throwable th7) {
            th = th7;
        }
    }

    public void E(String str) {
        B(str, 2);
    }

    public final void F(final Uri uri) {
        final Context contextF = this.c.F();
        ((c03) nz2.k(new Callable() { // from class: mark.via.browser.c0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return PageImageActions.o(contextF, uri);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(this.c.Y0()))).a(new l20() { // from class: mark.via.browser.d0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                PageImageActions.q(this.c, (String) obj);
            }
        }, new qx2());
    }

    public void G(final String str, int i, int i2, final List list) {
        if (!A()) {
            return;
        }
        String[] strArr = new String[list.size()];
        int i3 = 0;
        while (true) {
            int size = list.size();
            Fragment fragment = this.c;
            if (i3 >= size) {
                com.tuyafeng.support.dialog.a.m(fragment.F()).k0(dc2.oc).L(strArr, new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: mark.via.browser.v
                    @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
                    public final void a(View view, int i4, long j) {
                        this.a.e.e1(((ImageSearchEngine) list.get(i4)).url + Uri.encode(str), true);
                    }
                }).o0(i, i2);
                return;
            } else {
                strArr[i3] = fragment.U0(((ImageSearchEngine) list.get(i3)).title);
                i3++;
            }
        }
    }

    public void H(String str) {
        B(str, 1);
    }

    @Override // defpackage.qf0
    public /* synthetic */ void c(ql1 ql1Var) {
        pf0.f(this, ql1Var);
    }

    @Override // defpackage.qf0
    public /* synthetic */ void d(ql1 ql1Var) {
        pf0.e(this, ql1Var);
    }

    @Override // defpackage.qf0
    public /* synthetic */ void f(ql1 ql1Var) {
        pf0.c(this, ql1Var);
    }

    @Override // defpackage.qf0
    public void i(ql1 ql1Var) {
        this.p.b();
        this.r = null;
    }

    @Override // defpackage.qf0
    public /* synthetic */ void j(ql1 ql1Var) {
        pf0.d(this, ql1Var);
    }

    @Override // defpackage.qf0
    public /* synthetic */ void k(ql1 ql1Var) {
        pf0.a(this, ql1Var);
    }

    public final void v(final String str, final File file, int i) {
        if ((i & 4) != 0) {
            final Context contextF = this.c.F();
            ((c03) nz2.k(new Callable() { // from class: mark.via.browser.x
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return f12.f(this.c.D(contextF, file, str));
                }
            }).r(tk2.c()).n(j4.b()).t(ji2.a(this.c.Y0()))).a(new l20() { // from class: mark.via.browser.y
                @Override // defpackage.l20
                public final void accept(Object obj) {
                    PageImageActions.e(this.c, (f12) obj);
                }
            }, new qx2());
        }
        Uri uriFromFile = Uri.fromFile(file);
        if ((i & 8) != 0) {
            x(file);
        }
        if ((i & 1) != 0) {
            int iLastIndexOf = file.getName().lastIndexOf(46);
            rh1.m(this.c.F(), uriFromFile, iLastIndexOf > 0 ? et1.c(file.getName().substring(iLastIndexOf + 1), "image/*") : "image/*");
        }
        if ((i & 2) != 0) {
            F(uriFromFile);
        }
    }

    public void w(String str) {
        B(str, 8);
    }

    public final void x(File file) {
        Context contextF = this.c.F();
        try {
            if (file.isFile() && file.canRead()) {
                ClipboardManager clipboardManager = (ClipboardManager) contextF.getSystemService("clipboard");
                if (clipboardManager == null) {
                    ab2.p(contextF, dc2.x9, mb2.r2);
                    return;
                }
                clipboardManager.setPrimaryClip(ClipData.newUri(contextF.getContentResolver(), this.c.U0(dc2.x2), FileProvider.f(contextF, contextF.getPackageName() + ".provider", file)));
                ab2.p(contextF, dc2.y2, mb2.I);
                return;
            }
            ab2.p(contextF, dc2.x9, mb2.r2);
        } catch (Exception e) {
            he3.j(e);
            ab2.p(contextF, dc2.x9, mb2.r2);
        }
    }

    public final void y(final String str, final String str2) {
        final a1.b bVarG = this.p.g(str);
        if (bVarG == null) {
            return;
        }
        final Context contextF = this.c.F();
        ((c03) nz2.k(new Callable() { // from class: mark.via.browser.z
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return PageImageActions.t(contextF, str2, str, bVarG);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(this.c.Y0()))).a(new l20() { // from class: mark.via.browser.a0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                PageImageActions.r(this.c, str, (File) obj);
            }
        }, new l20() { // from class: mark.via.browser.b0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                PageImageActions.s(this.c, str, contextF, (Throwable) obj);
            }
        });
    }

    public boolean z(String str, String str2) {
        if (this.p.e(str) == 0) {
            return false;
        }
        if (!TextUtils.isEmpty(str2) || sj3.a.u(str)) {
            y(str, str2);
            return true;
        }
        this.p.c(str);
        ab2.p(this.c.F(), dc2.V0, mb2.r2);
        return true;
    }
}
