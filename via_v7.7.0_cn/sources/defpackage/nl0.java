package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.URLUtil;
import android.widget.EditText;
import android.widget.TextView;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class nl0 extends ob {
    public fl0 E0;
    public EditText F0;
    public TextView G0;
    public TextView H0;
    public a I0;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {
        void a(fl0 fl0Var);
    }

    public static /* synthetic */ void i3(nl0 nl0Var, fl0 fl0Var) {
        nl0Var.r3();
        String strD = nl0Var.E0.d();
        if (!dw1.a(nl0Var.F0.getText().toString(), strD)) {
            nl0Var.F0.setText(strD);
            if (nl0Var.F0.hasFocus()) {
                nl0Var.F0.clearFocus();
                nl0Var.F0.requestFocus();
            }
        }
        nl0Var.s3();
        nl0Var.H0.setVisibility(nl0Var.E0.c() > 64198568 ? 8 : 0);
    }

    public static /* synthetic */ void j3(nl0 nl0Var, View view) {
        if (nl0Var.I0 != null) {
            String strTrim = nl0Var.F0.getText().toString().trim();
            nl0Var.E0.n(strTrim);
            int iLastIndexOf = strTrim.lastIndexOf(46);
            if (iLastIndexOf >= 0) {
                nl0Var.E0.p(et1.c(strTrim.substring(iLastIndexOf + 1), "application/octet-stream"));
            }
            nl0Var.I0.a(nl0Var.E0);
        }
        nl0Var.T2();
    }

    public static /* synthetic */ void k3(nl0 nl0Var, View view, boolean z) {
        if (!z) {
            nl0Var.getClass();
            return;
        }
        String string = nl0Var.F0.getText().toString();
        int iLastIndexOf = string.lastIndexOf(".");
        if (iLastIndexOf == -1 || string.length() - iLastIndexOf >= 7) {
            nl0Var.F0.selectAll();
        } else {
            nl0Var.F0.setSelection(0, iLastIndexOf);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    public static /* synthetic */ fl0 l3(nl0 nl0Var) throws Throwable {
        HttpURLConnection httpURLConnection;
        nl0Var.getClass();
        boolean z = false;
        HttpURLConnection httpURLConnection2 = null;
        try {
            String strH = nl0Var.E0.h();
            httpURLConnection = (HttpURLConnection) new URL(strH).openConnection();
            try {
                try {
                    httpURLConnection.setRequestProperty("Cookie", CookieManager.getInstance().getCookie(strH));
                    httpURLConnection.setRequestProperty("Referer", strH);
                    if (nl0Var.E0.i() != null) {
                        httpURLConnection.setRequestProperty("User-Agent", nl0Var.E0.i());
                    }
                    httpURLConnection.setRequestMethod("HEAD");
                    httpURLConnection.connect();
                    if (httpURLConnection.getResponseCode() == 200) {
                        nl0Var.E0.m(Build.VERSION.SDK_INT >= 24 ? httpURLConnection.getContentLengthLong() : httpURLConnection.getContentLength());
                        String contentType = httpURLConnection.getContentType();
                        int iIndexOf = contentType == null ? -1 : contentType.indexOf(59);
                        if (iIndexOf > 0) {
                            contentType = contentType.substring(0, iIndexOf);
                        }
                        if (contentType != null) {
                            nl0Var.E0.p(contentType);
                        }
                        String headerField = httpURLConnection.getHeaderField("Content-Disposition");
                        if (headerField != null) {
                            nl0Var.E0.l(headerField);
                        }
                        if (nl0Var.E0.j()) {
                            String strB = pn0.b(strH, nl0Var.E0.b(), nl0Var.E0.e());
                            if (strB.endsWith(".apk")) {
                                nl0Var.E0.p("application/vnd.android.package-archive");
                            }
                            nl0Var.E0.n(strB);
                        }
                        z = true;
                    }
                } catch (Exception e) {
                    e = e;
                    he3.j(e);
                    if (httpURLConnection != null) {
                    }
                    if (z) {
                        return nl0Var.E0;
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                httpURLConnection2 = httpURLConnection;
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            httpURLConnection = null;
        } catch (Throwable th2) {
            th = th2;
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
            }
            throw th;
        }
        httpURLConnection.disconnect();
        if (z) {
            return nl0Var.E0;
        }
        return null;
    }

    public static nl0 n3(fl0 fl0Var) {
        Bundle bundle = new Bundle();
        bundle.putString("url", fl0Var.h());
        bundle.putString("fileName", fl0Var.d());
        bundle.putString("userAgent", fl0Var.i());
        bundle.putString("contentDisposition", fl0Var.b());
        bundle.putString("mimeType", fl0Var.e());
        bundle.putString("referer", fl0Var.g());
        bundle.putString("path", fl0Var.f());
        bundle.putLong("contentLength", fl0Var.c());
        bundle.putBoolean("fileNameOverwrittable", fl0Var.j());
        bundle.putString("authorization", fl0Var.a());
        nl0 nl0Var = new nl0();
        nl0Var.D2(bundle);
        return nl0Var;
    }

    @Override // defpackage.ob, androidx.fragment.app.Fragment
    public void O1() {
        super.O1();
        Dialog dialogW2 = W2();
        if (dialogW2 != null) {
            dialogW2.setCanceledOnTouchOutside(false);
        }
    }

    @Override // defpackage.ob, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        String strB;
        super.S1(view, bundle);
        fl0 fl0Var = this.E0;
        if (fl0Var == null || fl0Var.h() == null) {
            T2();
            return;
        }
        od3.f(view);
        String strD = this.E0.d();
        boolean zY = ed.v(F()).y(this.E0.h());
        boolean zStartsWith = this.E0.h().startsWith("data:");
        if (zStartsWith || zY) {
            if (zStartsWith && (this.E0.e() == null || this.E0.e().isEmpty() || this.E0.e().contains("/*") || "application/octet-stream".equals(this.E0.e()))) {
                this.E0.p(nc0.d(this.E0.h()));
            }
            if (strD == null || strD.isEmpty()) {
                strD = nc0.c(this.E0.e(), null);
                this.E0.n(strD);
            } else if (strD.indexOf(46, Math.max(0, strD.length() - 7)) < 0 && this.E0.e() != null && (strB = et1.b(this.E0.e())) != null) {
                strD = strD + "." + strB;
                this.E0.n(strD);
            }
            r3();
        }
        if (strD == null) {
            strD = pn0.b(this.E0.h(), this.E0.b(), this.E0.e());
            this.E0.n(strD);
            if (strD.endsWith(".apk")) {
                this.E0.p("application/vnd.android.package-archive");
            }
            r3();
        }
        TextView textView = (TextView) view.findViewById(ub2.e2);
        this.G0 = textView;
        textView.setTextDirection(5);
        EditText editText = (EditText) view.findViewById(ub2.w);
        this.F0 = editText;
        editText.setText(strD);
        this.F0.setSelectAllOnFocus(true);
        this.F0.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: hl0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                nl0.k3(this.a, view2, z);
            }
        });
        view.findViewById(ub2.T1).setOnClickListener(new View.OnClickListener() { // from class: il0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.c3().cancel();
            }
        });
        TextView textView2 = (TextView) view.findViewById(ub2.U1);
        this.H0 = textView2;
        if (zY) {
            textView2.setVisibility(8);
        }
        this.H0.setOnClickListener(new View.OnClickListener() { // from class: jl0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                nl0 nl0Var = this.a;
                ab2.a(nl0Var.F(), nl0Var.E0.h());
            }
        });
        s3();
        view.findViewById(ub2.X1).setOnClickListener(new View.OnClickListener() { // from class: kl0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                nl0.j3(this.a, view2);
            }
        });
        boolean zIsNetworkUrl = URLUtil.isNetworkUrl(this.E0.h());
        fl0 fl0Var2 = this.E0;
        if (zIsNetworkUrl) {
            if (fl0Var2.c() <= 0) {
                p3();
            }
        } else {
            if (!URLUtil.isDataUrl(fl0Var2.h()) || this.E0.c() > 0) {
                return;
            }
            o3();
        }
    }

    public final void o3() {
        this.E0.m(nc0.b(this.E0.h()));
        if (this.E0.c() > 1019904) {
            this.H0.setVisibility(8);
        }
        s3();
        r3();
    }

    @Override // defpackage.gj0, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        if (this.E0 != null) {
            ed.v(F()).z(this.E0.h());
        }
        super.onCancel(dialogInterface);
    }

    public final void p3() {
        ((as1) pr1.i(new Callable() { // from class: ll0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return nl0.l3(this.c);
            }
        }).o(tk2.c()).l(j4.b()).q(ji2.a(Y0()))).a(new l20() { // from class: ml0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                nl0.i3(this.c, (fl0) obj);
            }
        }, new qx2());
    }

    public void q3(a aVar) {
        this.I0 = aVar;
    }

    public final void r3() {
        if (this.E0 == null) {
            D2(null);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("url", this.E0.h());
        bundle.putString("fileName", this.E0.d());
        bundle.putString("contentDisposition", this.E0.b());
        bundle.putString("mimeType", this.E0.e());
        bundle.putString("userAgent", this.E0.i());
        bundle.putString("referer", this.E0.g());
        bundle.putString("authorization", this.E0.a());
        bundle.putLong("contentLength", this.E0.c());
        D2(bundle);
    }

    public final void s3() {
        this.G0.setText(V0(dc2.s5, uu.w(F(), this.E0.c())));
    }

    @Override // defpackage.ob, defpackage.gj0, androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        Bundle bundleT0 = t0();
        if (bundleT0 == null || bundleT0.isEmpty()) {
            return;
        }
        this.E0 = new fl0.b().j(bundleT0.getString("url")).e(bundleT0.getString("fileName")).k(bundleT0.getString("userAgent")).c(bundleT0.getString("contentDisposition")).g(bundleT0.getString("mimeType")).i(bundleT0.getString("referer")).a(bundleT0.getString("authorization")).h(bundleT0.getString("path")).d(bundleT0.getLong("contentLength")).f(bundleT0.getBoolean("fileNameOverwrittable")).b();
    }

    @Override // androidx.fragment.app.Fragment
    public View x1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(yb2.a, viewGroup, false);
    }
}
