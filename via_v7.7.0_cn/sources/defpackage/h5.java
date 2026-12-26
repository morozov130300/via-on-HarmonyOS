package defpackage;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Message;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.HttpAuthHandler;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class h5 extends g5 {
    public List a = null;

    @Override // defpackage.g5
    public boolean A(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        if (K()) {
            return super.A(view, customViewCallback);
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            if (((g5) it.next()).A(view, customViewCallback)) {
                return true;
            }
        }
        return super.A(view, customViewCallback);
    }

    @Override // defpackage.g5
    public boolean B(f5 f5Var, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        if (K()) {
            return super.B(f5Var, valueCallback, fileChooserParams);
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            if (((g5) it.next()).B(f5Var, valueCallback, fileChooserParams)) {
                return true;
            }
        }
        return super.B(f5Var, valueCallback, fileChooserParams);
    }

    @Override // defpackage.g5
    public boolean C(ValueCallback valueCallback, String str, String str2) {
        if (K()) {
            return super.C(valueCallback, str, str2);
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            if (((g5) it.next()).C(valueCallback, str, str2)) {
                return true;
            }
        }
        return super.C(valueCallback, str, str2);
    }

    @Override // defpackage.g5
    public void D(f5 f5Var, String str) {
        if (K()) {
            super.D(f5Var, str);
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((g5) it.next()).D(f5Var, str);
        }
    }

    @Override // defpackage.g5
    public void E(f5 f5Var, int i) {
        if (K()) {
            super.E(f5Var, i);
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((g5) it.next()).E(f5Var, i);
        }
    }

    @Override // defpackage.g5
    public void F(f5 f5Var) {
        if (K()) {
            super.F(f5Var);
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((g5) it.next()).F(f5Var);
        }
    }

    @Override // defpackage.g5
    public void G(f5 f5Var, int i) {
        if (K()) {
            super.G(f5Var, i);
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((g5) it.next()).G(f5Var, i);
        }
    }

    @Override // defpackage.g5
    public WebResourceResponse H(f5 f5Var, WebResourceRequest webResourceRequest, String str, String str2) {
        if (K()) {
            return super.H(f5Var, webResourceRequest, str, str2);
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            WebResourceResponse webResourceResponseH = ((g5) it.next()).H(f5Var, webResourceRequest, str, str2);
            if (webResourceResponseH != null) {
                return webResourceResponseH;
            }
        }
        return super.H(f5Var, webResourceRequest, str, str2);
    }

    @Override // defpackage.g5
    public boolean I(f5 f5Var, qj3 qj3Var) {
        if (K()) {
            return false;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            if (((g5) it.next()).I(f5Var, qj3Var)) {
                return true;
            }
        }
        return false;
    }

    public void J(g5 g5Var) {
        if (g5Var == null) {
            return;
        }
        List arrayList = this.a;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.a = arrayList;
        }
        arrayList.add(g5Var);
    }

    public final boolean K() {
        List list = this.a;
        return list == null || list.isEmpty();
    }

    public void L() {
        List list = this.a;
        if (list == null) {
            return;
        }
        list.clear();
        this.a = null;
    }

    @Override // defpackage.g5
    public View a() {
        if (K()) {
            return super.a();
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            View viewA = ((g5) it.next()).a();
            if (viewA != null) {
                return viewA;
            }
        }
        return super.a();
    }

    @Override // defpackage.g5
    public boolean b(f5 f5Var) {
        if (K()) {
            return super.b(f5Var);
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            if (((g5) it.next()).b(f5Var)) {
                return true;
            }
        }
        return super.b(f5Var);
    }

    @Override // defpackage.g5
    public boolean c(ConsoleMessage consoleMessage) {
        if (K()) {
            return super.c(consoleMessage);
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            if (((g5) it.next()).c(consoleMessage)) {
                return true;
            }
        }
        return super.c(consoleMessage);
    }

    @Override // defpackage.g5
    public boolean d(String str, int i, String str2) {
        if (K()) {
            return super.d(str, i, str2);
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            if (((g5) it.next()).d(str, i, str2)) {
                return true;
            }
        }
        return super.d(str, i, str2);
    }

    @Override // defpackage.g5
    public boolean e(f5 f5Var, boolean z, boolean z2, Message message) {
        if (K()) {
            return super.e(f5Var, z, z2, message);
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            if (((g5) it.next()).e(f5Var, z, z2, message)) {
                return true;
            }
        }
        return super.e(f5Var, z, z2, message);
    }

    @Override // defpackage.g5
    public boolean f(f5 f5Var, Message message, Message message2) {
        if (K()) {
            return super.f(f5Var, message, message2);
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            if (((g5) it.next()).f(f5Var, message, message2)) {
                return true;
            }
        }
        return super.f(f5Var, message, message2);
    }

    @Override // defpackage.g5
    public boolean g() {
        if (K()) {
            return super.g();
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            if (((g5) it.next()).g()) {
                return true;
            }
        }
        return super.g();
    }

    @Override // defpackage.g5
    public boolean h(String str, GeolocationPermissions.Callback callback) {
        if (K()) {
            return super.h(str, callback);
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            if (((g5) it.next()).h(str, callback)) {
                return true;
            }
        }
        return super.h(str, callback);
    }

    @Override // defpackage.g5
    public boolean i() {
        if (K()) {
            return super.i();
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            if (((g5) it.next()).i()) {
                return true;
            }
        }
        return super.i();
    }

    @Override // defpackage.g5
    public boolean j(f5 f5Var, String str, String str2, JsResult jsResult) {
        if (K()) {
            return super.j(f5Var, str, str2, jsResult);
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            if (((g5) it.next()).j(f5Var, str, str2, jsResult)) {
                return true;
            }
        }
        return super.j(f5Var, str, str2, jsResult);
    }

    @Override // defpackage.g5
    public boolean k(f5 f5Var, String str, String str2, JsResult jsResult) {
        if (K()) {
            return super.k(f5Var, str, str2, jsResult);
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            if (((g5) it.next()).k(f5Var, str, str2, jsResult)) {
                return true;
            }
        }
        return super.k(f5Var, str, str2, jsResult);
    }

    @Override // defpackage.g5
    public boolean l(f5 f5Var, String str, String str2, JsResult jsResult) {
        if (K()) {
            return super.l(f5Var, str, str2, jsResult);
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            if (((g5) it.next()).l(f5Var, str, str2, jsResult)) {
                return true;
            }
        }
        return super.l(f5Var, str, str2, jsResult);
    }

    @Override // defpackage.g5
    public boolean m(f5 f5Var, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        if (K()) {
            return super.m(f5Var, str, str2, str3, jsPromptResult);
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            f5 f5Var2 = f5Var;
            if (((g5) it.next()).m(f5Var2, str, str2, str3, jsPromptResult)) {
                return true;
            }
            f5Var = f5Var2;
        }
        return super.m(f5Var, str, str2, str3, jsPromptResult);
    }

    @Override // defpackage.g5
    public boolean n(f5 f5Var, qj3 qj3Var) {
        if (K()) {
            return false;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            if (((g5) it.next()).n(f5Var, qj3Var)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.g5
    public void o(f5 f5Var, String str) {
        super.o(f5Var, str);
        if (K()) {
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((g5) it.next()).o(f5Var, str);
        }
    }

    @Override // defpackage.g5
    public void p(f5 f5Var, String str, Bitmap bitmap) {
        super.p(f5Var, str, bitmap);
        if (K()) {
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((g5) it.next()).p(f5Var, str, bitmap);
        }
    }

    @Override // defpackage.g5
    public boolean q(PermissionRequest permissionRequest) {
        if (K()) {
            return super.q(permissionRequest);
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            if (((g5) it.next()).q(permissionRequest)) {
                return true;
            }
        }
        return super.q(permissionRequest);
    }

    @Override // defpackage.g5
    public boolean r(PermissionRequest permissionRequest) {
        if (K()) {
            return super.r(permissionRequest);
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            if (((g5) it.next()).r(permissionRequest)) {
                return true;
            }
        }
        return super.r(permissionRequest);
    }

    @Override // defpackage.g5
    public void s(f5 f5Var, qj3 qj3Var) {
        if (K()) {
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((g5) it.next()).s(f5Var, qj3Var);
        }
    }

    @Override // defpackage.g5
    public void t(f5 f5Var, int i) {
        super.t(f5Var, i);
        if (K()) {
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((g5) it.next()).t(f5Var, i);
        }
    }

    @Override // defpackage.g5
    public boolean u(f5 f5Var, HttpAuthHandler httpAuthHandler, String str, String str2) {
        if (K()) {
            return super.u(f5Var, httpAuthHandler, str, str2);
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            if (((g5) it.next()).u(f5Var, httpAuthHandler, str, str2)) {
                return true;
            }
        }
        return super.u(f5Var, httpAuthHandler, str, str2);
    }

    @Override // defpackage.g5
    public void v(f5 f5Var, Bitmap bitmap) {
        super.v(f5Var, bitmap);
        if (K()) {
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((g5) it.next()).v(f5Var, bitmap);
        }
    }

    @Override // defpackage.g5
    public boolean w(f5 f5Var, int i, String str, String str2) {
        if (K()) {
            return super.w(f5Var, i, str, str2);
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            if (((g5) it.next()).w(f5Var, i, str, str2)) {
                return true;
            }
        }
        return super.w(f5Var, i, str, str2);
    }

    @Override // defpackage.g5
    public boolean x(f5 f5Var, SslErrorHandler sslErrorHandler, SslError sslError) {
        if (K()) {
            return super.x(f5Var, sslErrorHandler, sslError);
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            if (((g5) it.next()).x(f5Var, sslErrorHandler, sslError)) {
                return true;
            }
        }
        return super.x(f5Var, sslErrorHandler, sslError);
    }

    @Override // defpackage.g5
    public void y(f5 f5Var, String str) {
        super.y(f5Var, str);
        if (K()) {
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((g5) it.next()).y(f5Var, str);
        }
    }

    @Override // defpackage.g5
    public void z(f5 f5Var, String str, boolean z) {
        super.z(f5Var, str, z);
        if (K()) {
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((g5) it.next()).z(f5Var, str, z);
        }
    }
}
