package mark.via.browser;

import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.tuyafeng.support.utils.FragmentUtils;
import defpackage.a03;
import defpackage.ab2;
import defpackage.dc2;
import defpackage.f5;
import defpackage.je2;
import defpackage.l73;
import defpackage.mb2;
import defpackage.n4;
import defpackage.ql1;
import defpackage.r51;
import defpackage.r82;
import defpackage.uh3;
import defpackage.v51;
import defpackage.v9;
import defpackage.vd3;
import defpackage.vu0;
import defpackage.xh3;
import defpackage.y61;
import mark.via.browser.ReadModeController;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ReadModeController {
    public final Fragment a;
    public final r82 b;
    public final l73 c;
    public final a d;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {
        void a(int i, boolean z);

        void b(boolean z);
    }

    public ReadModeController(Fragment fragment, r82 r82Var, l73 l73Var, a aVar) {
        this.a = fragment;
        this.b = r82Var;
        this.c = l73Var;
        this.d = aVar;
    }

    public static /* synthetic */ uh3 a(ReadModeController readModeController, WebView webView, String str, ql1 ql1Var, a03 a03Var, Integer num) {
        if (!readModeController.v(webView, str, ql1Var)) {
            return null;
        }
        a03Var.a(Integer.valueOf(num == null ? 0 : num.intValue()));
        return null;
    }

    public static /* synthetic */ void b(ReadModeController readModeController, C1Cleanup c1Cleanup, String str, Bundle bundle) {
        readModeController.getClass();
        String string = bundle.getString("text", null);
        if (string != null) {
            readModeController.b.d2(string);
            readModeController.k();
        }
        c1Cleanup.l();
    }

    public static /* synthetic */ uh3 c(ReadModeController readModeController, f5 f5Var, String str, ql1 ql1Var, Integer num) {
        if (readModeController.v(f5Var, str, ql1Var)) {
            int iIntValue = num == null ? 4 : num.intValue();
            if (iIntValue == 0) {
                readModeController.l(f5Var);
                ab2.p(readModeController.a.F(), dc2.Za, mb2.B1);
                readModeController.d.b(false);
                return null;
            }
            if (iIntValue == 3) {
                ab2.p(readModeController.a.F(), dc2.ue, mb2.r2);
                return null;
            }
            if (iIntValue == 1) {
                ab2.p(readModeController.a.F(), dc2.X0, mb2.r2);
                return null;
            }
            if (iIntValue == 4) {
                ab2.p(readModeController.a.F(), dc2.sb, mb2.r2);
            }
        }
        return null;
    }

    public static /* synthetic */ void d(ReadModeController readModeController, f5 f5Var, Integer num) {
        readModeController.getClass();
        if (num.intValue() == 3) {
            readModeController.l(f5Var);
        }
    }

    public static /* synthetic */ uh3 e(ReadModeController readModeController, f5 f5Var, String str, ql1 ql1Var, Integer num) {
        if (readModeController.v(f5Var, str, ql1Var)) {
            int iIntValue = num == null ? 2 : num.intValue();
            if (iIntValue == 0) {
                vd3.c().e(str);
                f5Var.setAccentColor(-1);
                readModeController.d.a(-1, false);
                ab2.p(readModeController.a.F(), dc2.Ya, mb2.B1);
                return null;
            }
            if (iIntValue == 1) {
                ab2.p(readModeController.a.F(), dc2.X0, mb2.r2);
            }
        }
        return null;
    }

    public static /* synthetic */ void f(final ReadModeController readModeController, final f5 f5Var, String str, ql1 ql1Var) {
        if (readModeController.v(f5Var, str, ql1Var)) {
            readModeController.o(f5Var, new a03() { // from class: zd2
                @Override // defpackage.a03
                public final void a(Object obj) {
                    ReadModeController.d(this.a, f5Var, (Integer) obj);
                }
            });
        }
    }

    public static /* synthetic */ uh3 g(ReadModeController readModeController, WebView webView, String str, ql1 ql1Var, Boolean bool) {
        readModeController.getClass();
        if (!bool.booleanValue() || !readModeController.v(webView, str, ql1Var)) {
            return null;
        }
        readModeController.m(webView);
        return null;
    }

    public static /* synthetic */ void h(ReadModeController readModeController, f5 f5Var, Integer num) {
        readModeController.getClass();
        if (num.intValue() == 3) {
            readModeController.q(f5Var);
        } else {
            readModeController.t(f5Var);
        }
    }

    public static /* synthetic */ void i(ReadModeController readModeController, WebView webView, Integer num) {
        readModeController.getClass();
        if (num.intValue() == 1) {
            readModeController.d.b(true);
        } else if (num.intValue() == 5) {
            readModeController.t((f5) webView);
        }
    }

    public void k() {
        f5 f5Var = (f5) this.c.get();
        if (f5Var != null && v(f5Var, f5Var.getUrl(), (ql1) this.a.Z0().e())) {
            l(f5Var);
        }
    }

    public final void l(f5 f5Var) {
        int iMin = Math.min(84, Math.max(8, this.b.R1()));
        int iU1 = this.b.U1();
        if (iU1 == 0) {
            iU1 = -1;
        }
        je2.a.e(new n4(f5Var), iU1, iMin, this.b.u0());
        vd3.c().f(f5Var.getUrl(), iU1);
        f5Var.setAccentColor(iU1);
        this.d.a(iU1, true);
    }

    public void m(final WebView webView) {
        o(webView, new a03() { // from class: ce2
            @Override // defpackage.a03
            public final void a(Object obj) {
                ReadModeController.i(this.a, webView, (Integer) obj);
            }
        });
    }

    public void n(a03 a03Var) {
        o((WebView) this.c.get(), a03Var);
    }

    public final void o(final WebView webView, final a03 a03Var) {
        if (a03Var == null || webView == null || !webView.isShown()) {
            return;
        }
        final String url = webView.getUrl();
        final ql1 ql1Var = (ql1) this.a.Z0().e();
        if (v(webView, url, ql1Var)) {
            je2.a.f(new n4(webView), new y61() { // from class: yd2
                @Override // defpackage.y61
                public final Object invoke(Object obj) {
                    return ReadModeController.a(this.c, webView, url, ql1Var, a03Var, (Integer) obj);
                }
            });
        }
    }

    public void p() {
        q((f5) this.c.get());
    }

    public final void q(final f5 f5Var) {
        if (f5Var == null) {
            return;
        }
        final String url = f5Var.getUrl();
        final ql1 ql1Var = (ql1) this.a.Z0().e();
        if (v(f5Var, url, ql1Var)) {
            je2.a.g(new n4(f5Var), new y61() { // from class: ae2
                @Override // defpackage.y61
                public final Object invoke(Object obj) {
                    return ReadModeController.e(this.c, f5Var, url, ql1Var, (Integer) obj);
                }
            });
        }
    }

    public void r() {
        if (FragmentUtils.e(this.a)) {
            return;
        }
        FragmentManager fragmentManagerI0 = this.a.I0();
        final C1Cleanup c1Cleanup = new C1Cleanup(fragmentManagerI0);
        this.a.e0().a(c1Cleanup);
        fragmentManagerI0.m(c1Cleanup);
        fragmentManagerI0.z1("edit_text_result", this.a, new v51() { // from class: mark.via.browser.z0
            @Override // defpackage.v51
            public final void a(String str, Bundle bundle) {
                ReadModeController.b(this.a, c1Cleanup, str, bundle);
            }
        });
        Fragment fragment = this.a;
        FragmentUtils.j(fragment, vu0.class, vu0.c3(fragment.U0(dc2.Q2), this.b.u0(), this.a.U0(dc2.Q2), true));
    }

    public void s() {
        t((f5) this.c.get());
    }

    public final void t(final f5 f5Var) {
        if (f5Var == null) {
            return;
        }
        final String url = f5Var.getUrl();
        final ql1 ql1Var = (ql1) this.a.Z0().e();
        if (v(f5Var, url, ql1Var)) {
            je2.a.h(new n4(f5Var), new y61() { // from class: wd2
                @Override // defpackage.y61
                public final Object invoke(Object obj) {
                    return ReadModeController.c(this.c, f5Var, url, ql1Var, (Integer) obj);
                }
            });
        }
    }

    public void u(final WebView webView) {
        final String url = webView.getUrl();
        final ql1 ql1Var = (ql1) this.a.Z0().e();
        je2.a.l(new n4(webView), new y61() { // from class: be2
            @Override // defpackage.y61
            public final Object invoke(Object obj) {
                return ReadModeController.g(this.c, webView, url, ql1Var, (Boolean) obj);
            }
        });
    }

    public final boolean v(WebView webView, String str, ql1 ql1Var) {
        return ql1Var != null && ql1Var.e0().b() != Lifecycle.State.DESTROYED && webView == this.c.get() && TextUtils.equals(str, webView.getUrl());
    }

    public void w() {
        if (xh3.e().h()) {
            xh3.e().n(false);
            final f5 f5Var = (f5) this.c.get();
            if (f5Var == null) {
                return;
            }
            final String url = f5Var.getUrl();
            final ql1 ql1Var = (ql1) this.a.Z0().e();
            if (v(f5Var, url, ql1Var)) {
                f5Var.post(new Runnable() { // from class: vd2
                    @Override // java.lang.Runnable
                    public final void run() {
                        ReadModeController.f(this.c, f5Var, url, ql1Var);
                    }
                });
            }
        }
    }

    public void x() {
        final f5 f5Var = (f5) this.c.get();
        o(f5Var, new a03() { // from class: xd2
            @Override // defpackage.a03
            public final void a(Object obj) {
                ReadModeController.h(this.a, f5Var, (Integer) obj);
            }
        });
    }

    /* JADX INFO: renamed from: mark.via.browser.ReadModeController$1Cleanup, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class C1Cleanup implements FragmentManager.m, androidx.lifecycle.d {
        public final /* synthetic */ FragmentManager c;

        public C1Cleanup(FragmentManager fragmentManager) {
            this.c = fragmentManager;
        }

        @Override // androidx.fragment.app.FragmentManager.m
        public void a(Fragment fragment, boolean z) {
            if (z && (fragment instanceof vu0)) {
                l();
            }
        }

        @Override // androidx.lifecycle.d
        public void b(ql1 ql1Var, Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_DESTROY) {
                l();
            }
        }

        @Override // androidx.fragment.app.FragmentManager.m
        public /* synthetic */ void e(Fragment fragment, boolean z) {
            r51.d(this, fragment, z);
        }

        @Override // androidx.fragment.app.FragmentManager.m
        public /* synthetic */ void g() {
            r51.a(this);
        }

        @Override // androidx.fragment.app.FragmentManager.m
        public /* synthetic */ void h(v9 v9Var) {
            r51.c(this, v9Var);
        }

        public void l() {
            this.c.x("edit_text_result");
            this.c.p1(this);
            ReadModeController.this.a.e0().c(this);
        }

        @Override // androidx.fragment.app.FragmentManager.m
        public void onBackStackChanged() {
        }
    }
}
