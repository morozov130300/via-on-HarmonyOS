package mark.via.browser;

import android.content.DialogInterface;
import android.view.View;
import android.webkit.WebView;
import com.tuyafeng.support.dialog.a;
import defpackage.dc2;
import defpackage.lk0;
import defpackage.ub2;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final WebView a;
    public String b;
    public String c;
    public String d = "";
    public long e;
    public InterfaceC0041a f;
    public com.tuyafeng.support.dialog.a g;

    /* JADX INFO: renamed from: mark.via.browser.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface InterfaceC0041a {
        void a(String str);

        void b(String str, String str2);
    }

    public a(WebView webView) {
        this.a = webView;
    }

    public static /* synthetic */ void a(a aVar, long j, String str, String str2, String str3, View view, com.tuyafeng.support.dialog.a.d dVar) {
        if (aVar.e == j && str.equals(aVar.b)) {
            InterfaceC0041a interfaceC0041a = aVar.f;
            lk0.q(aVar.a, str, "hide", new Object[0]);
            aVar.m();
            interfaceC0041a.b(str2, str3);
        }
    }

    public static /* synthetic */ void b(a aVar, long j, DialogInterface dialogInterface) {
        if (aVar.e != j) {
            return;
        }
        aVar.g = null;
        lk0.q(aVar.a, null, "pauseMark", "value", Boolean.FALSE);
    }

    public static a e(WebView webView) {
        a aVar = (a) webView.getTag(ub2.i1);
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a(webView);
        webView.setTag(ub2.i1, aVar2);
        return aVar2;
    }

    public final void c(String str, Object... objArr) {
        String str2;
        if (this.f == null || (str2 = this.b) == null || this.g != null) {
            return;
        }
        lk0.q(this.a, str2, str, objArr);
    }

    public void d() {
        c("parent", new Object[0]);
    }

    public void f(String str, String str2, long j, String str3) {
        if (this.f == null || this.g != null || j != this.e || str3.isEmpty() || str2.isEmpty()) {
            return;
        }
        String str4 = this.b;
        if (str4 != null && !str4.equals(str)) {
            lk0.q(this.a, this.b, "clear", new Object[0]);
        }
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.f.a(str3);
    }

    public void g(String str) {
        if (this.f == null) {
            return;
        }
        WebView webView = this.a;
        Boolean bool = Boolean.TRUE;
        lk0.q(webView, str, "mark", "value", bool, "session", Long.valueOf(this.e));
        if (this.g != null) {
            lk0.q(this.a, str, "pauseMark", "value", bool);
        }
    }

    public void h(String str) {
        if (str.equals(this.b)) {
            this.b = null;
            this.d = "";
            com.tuyafeng.support.dialog.a aVar = this.g;
            if (aVar != null) {
                aVar.p();
            }
            InterfaceC0041a interfaceC0041a = this.f;
            if (interfaceC0041a != null) {
                interfaceC0041a.a("");
            }
        }
    }

    public void i() {
        final String str;
        if (this.f == null || (str = this.b) == null || this.g != null) {
            return;
        }
        final String str2 = this.d;
        final String str3 = this.c;
        final long j = this.e;
        lk0.q(this.a, null, "pauseMark", "value", Boolean.TRUE);
        com.tuyafeng.support.dialog.a aVarC0 = com.tuyafeng.support.dialog.a.m(this.a.getContext()).k0(dc2.P7).P(this.a.getContext().getString(dc2.a2) + "(" + str2 + ")").d0(dc2.U8, new com.tuyafeng.support.dialog.a.c() { // from class: g2
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                mark.via.browser.a.a(this.a, j, str, str3, str2, view, dVar);
            }
        }).V(dc2.U0, null).c0(new DialogInterface.OnDismissListener() { // from class: h2
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                mark.via.browser.a.b(this.c, j, dialogInterface);
            }
        });
        this.g = aVarC0;
        aVarC0.m0();
    }

    public void j(boolean z) {
        c("preview", "value", Boolean.valueOf(z));
    }

    public void k() {
        c("child", new Object[0]);
    }

    public void l(InterfaceC0041a interfaceC0041a) {
        m();
        this.f = interfaceC0041a;
        g(null);
    }

    public void m() {
        if (this.f != null) {
            lk0.q(this.a, null, "mark", "value", Boolean.FALSE);
        }
        this.f = null;
        this.e++;
        this.b = null;
        this.d = "";
        com.tuyafeng.support.dialog.a aVar = this.g;
        if (aVar != null) {
            aVar.p();
        }
        this.g = null;
    }
}
