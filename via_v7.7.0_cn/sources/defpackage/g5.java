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

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class g5 {
    public boolean A(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        return false;
    }

    public boolean B(f5 f5Var, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        return false;
    }

    public boolean C(ValueCallback valueCallback, String str, String str2) {
        return false;
    }

    public WebResourceResponse H(f5 f5Var, WebResourceRequest webResourceRequest, String str, String str2) {
        return null;
    }

    public boolean I(f5 f5Var, qj3 qj3Var) {
        return false;
    }

    public View a() {
        return null;
    }

    public boolean b(f5 f5Var) {
        return false;
    }

    public boolean c(ConsoleMessage consoleMessage) {
        return false;
    }

    public boolean d(String str, int i, String str2) {
        return false;
    }

    public boolean e(f5 f5Var, boolean z, boolean z2, Message message) {
        return false;
    }

    public boolean f(f5 f5Var, Message message, Message message2) {
        return false;
    }

    public boolean g() {
        return false;
    }

    public boolean h(String str, GeolocationPermissions.Callback callback) {
        return false;
    }

    public boolean i() {
        return false;
    }

    public boolean j(f5 f5Var, String str, String str2, JsResult jsResult) {
        return false;
    }

    public boolean k(f5 f5Var, String str, String str2, JsResult jsResult) {
        return false;
    }

    public boolean l(f5 f5Var, String str, String str2, JsResult jsResult) {
        return false;
    }

    public boolean m(f5 f5Var, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        return false;
    }

    public boolean n(f5 f5Var, qj3 qj3Var) {
        return false;
    }

    public boolean q(PermissionRequest permissionRequest) {
        return false;
    }

    public boolean r(PermissionRequest permissionRequest) {
        return false;
    }

    public void s(f5 f5Var, qj3 qj3Var) {
        D(f5Var, qj3Var.b());
    }

    public boolean u(f5 f5Var, HttpAuthHandler httpAuthHandler, String str, String str2) {
        return false;
    }

    public boolean w(f5 f5Var, int i, String str, String str2) {
        return false;
    }

    public boolean x(f5 f5Var, SslErrorHandler sslErrorHandler, SslError sslError) {
        return false;
    }

    public void F(f5 f5Var) {
    }

    public void D(f5 f5Var, String str) {
    }

    public void E(f5 f5Var, int i) {
    }

    public void G(f5 f5Var, int i) {
    }

    public void o(f5 f5Var, String str) {
    }

    public void t(f5 f5Var, int i) {
    }

    public void v(f5 f5Var, Bitmap bitmap) {
    }

    public void y(f5 f5Var, String str) {
    }

    public void p(f5 f5Var, String str, Bitmap bitmap) {
    }

    public void z(f5 f5Var, String str, boolean z) {
    }
}
