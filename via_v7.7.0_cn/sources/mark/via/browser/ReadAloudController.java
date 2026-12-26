package mark.via.browser;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import com.tuyafeng.support.utils.FragmentUtils;
import defpackage.ab2;
import defpackage.dc2;
import defpackage.dg0;
import defpackage.he3;
import defpackage.i22;
import defpackage.kd2;
import defpackage.l7;
import defpackage.ld2;
import defpackage.lk0;
import defpackage.lz1;
import defpackage.mb2;
import defpackage.nm3;
import defpackage.pf0;
import defpackage.qf0;
import defpackage.ql1;
import defpackage.r82;
import defpackage.td2;
import defpackage.ud2;
import defpackage.vc2;
import defpackage.xv;
import defpackage.zc2;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
final class ReadAloudController implements qf0 {
    public final Fragment c;
    public final r82 e;
    public final lz1 m = new lz1() { // from class: mark.via.browser.w0
        @Override // defpackage.lz1
        public final void a(td2 td2Var) {
            this.c.s(false);
        }
    };
    public ld2 n;
    public String o;
    public ViewGroup p;
    public zc2 q;
    public i22 r;

    public ReadAloudController(final Fragment fragment, r82 r82Var) {
        this.c = fragment;
        this.e = r82Var;
        FragmentUtils.f(fragment, this);
        fragment.e0().a(new qf0() { // from class: mark.via.browser.ReadAloudController.1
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
                if (ReadAloudController.this.o != null) {
                    vc2.d(fragment.F());
                }
            }

            @Override // defpackage.qf0
            public /* synthetic */ void j(ql1 ql1Var) {
                pf0.d(this, ql1Var);
            }

            @Override // defpackage.qf0
            public /* synthetic */ void k(ql1 ql1Var) {
                pf0.a(this, ql1Var);
            }
        });
    }

    public static /* synthetic */ void h(final ReadAloudController readAloudController, i22 i22Var, String str, String str2, String str3, String str4) {
        if (readAloudController.r != i22Var) {
            return;
        }
        readAloudController.r = null;
        ArrayList arrayList = new ArrayList();
        if (str != null && str.length() >= 2) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(jSONArray.optString(i));
                }
            } catch (JSONException e) {
                he3.b(e);
            }
        }
        List listA = ud2.a.a(arrayList);
        if (listA.isEmpty()) {
            ab2.p(readAloudController.c.F(), dc2.W0, mb2.r2);
            return;
        }
        String strF = readAloudController.n.f(new td2(str2, str3, str4, listA, 0));
        if (strF != null) {
            readAloudController.o = strF;
            vc2.b(readAloudController.c.F(), strF);
            ab2.q(readAloudController.c.F(), dc2.Xa, mb2.A1, dc2.Xf, new View.OnClickListener() { // from class: mark.via.browser.y0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.u();
                }
            });
            readAloudController.s(false);
        }
    }

    public static /* synthetic */ void l(ReadAloudController readAloudController, zc2 zc2Var) {
        if (readAloudController.q == zc2Var) {
            readAloudController.t();
        }
    }

    public static /* synthetic */ void m(ReadAloudController readAloudController, int i) {
        if (i == 1) {
            vc2.b(readAloudController.c.F(), readAloudController.o);
            return;
        }
        if (i == 2) {
            vc2.a(readAloudController.c.F(), readAloudController.o);
            return;
        }
        if (i == 3) {
            vc2.d(readAloudController.c.F());
            readAloudController.o = null;
            readAloudController.s(false);
        } else if (i != 4) {
            readAloudController.getClass();
        } else {
            readAloudController.u();
        }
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
        q();
    }

    @Override // defpackage.qf0
    public void j(ql1 ql1Var) {
        s(false);
    }

    @Override // defpackage.qf0
    public /* synthetic */ void k(ql1 ql1Var) {
        pf0.a(this, ql1Var);
    }

    public void o(ViewGroup viewGroup) {
        if (this.p == viewGroup) {
            return;
        }
        q();
        this.p = viewGroup;
        ld2 ld2Var = this.n;
        if (ld2Var != null) {
            ld2Var.h(this.m);
        }
    }

    public void p(WebView webView) {
        i22 i22Var = this.r;
        if (i22Var != null) {
            if (webView == null || i22Var.a == webView) {
                i22Var.e();
                this.r = null;
            }
        }
    }

    public final void q() {
        ld2 ld2Var;
        p(null);
        if (this.p != null && (ld2Var = this.n) != null) {
            ld2Var.d(this.m);
        }
        this.p = null;
        t();
    }

    public void r(WebView webView) {
        if (this.p == null) {
            return;
        }
        p(null);
        if (this.n == null) {
            dg0 dg0VarN = dg0.n(this.c.F());
            this.n = dg0VarN;
            dg0VarN.h(this.m);
            this.n.g().g(this.e.L());
        }
        int iE = this.n.g().e();
        if (iE != 0 && iE != 1 && iE != 2) {
            ab2.p(this.c.F(), dc2.bf, mb2.r2);
            return;
        }
        ab2.p(this.c.F(), dc2.gg, mb2.A1);
        final String strReplace = UUID.randomUUID().toString().replace("-", "");
        final String url = webView.getUrl();
        final String title = webView.getTitle();
        final i22 i22Var = new i22(webView, lk0.m(webView));
        this.r = i22Var;
        i22Var.g(new ValueCallback() { // from class: mark.via.browser.v0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                ReadAloudController readAloudController = this.a;
                l7.c(readAloudController.c.p0(), new Runnable() { // from class: mark.via.browser.x0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ReadAloudController.h(readAloudController, i22Var, str, str, str, str);
                    }
                });
            }
        });
    }

    public void s(boolean z) {
        String str;
        if (this.p == null) {
            return;
        }
        ld2 ld2Var = this.n;
        td2 td2VarE = (ld2Var == null || (str = this.o) == null) ? null : ld2Var.e(str);
        if (td2VarE == null) {
            final zc2 zc2Var = this.q;
            if (zc2Var != null) {
                nm3.c(zc2Var).a(0.0f).d(100L).i(new Runnable() { // from class: mark.via.browser.t0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ReadAloudController.l(this.c, zc2Var);
                    }
                }).f();
                return;
            }
            return;
        }
        if (z) {
            t();
        }
        zc2 zc2Var2 = this.q;
        if (zc2Var2 == null) {
            zc2 zc2Var3 = new zc2(this.c.F());
            this.q = zc2Var3;
            zc2Var3.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
            this.q.setCallback(new zc2.a() { // from class: mark.via.browser.u0
                @Override // zc2.a
                public final void a(int i) {
                    ReadAloudController.m(this.a, i);
                }
            });
            Bundle bundleC = xv.d().c(zc2.class.getName());
            int height = bundleC == null ? -1 : bundleC.getInt("y", -1);
            zc2 zc2Var4 = this.q;
            if (height == -1) {
                height = this.p.getHeight() / 2;
            }
            zc2Var4.setTranslationY(height);
            this.q.setAlpha(0.0f);
            this.p.addView(this.q);
            nm3.c(this.q).a(1.0f).d(100L).f();
        } else {
            nm3.c(zc2Var2).i(null).b();
            this.q.setAlpha(1.0f);
        }
        this.q.setPlaying(td2VarE.h());
    }

    public final void t() {
        if (this.q == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("y", (int) this.q.getTranslationY());
        xv.d().e(zc2.class.getName(), bundle);
        nm3.c(this.q).i(null).b();
        this.q.setPlaying(false);
        this.q.setCallback(null);
        ViewGroup viewGroup = (ViewGroup) this.q.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(this.q);
        }
        this.q = null;
    }

    public void u() {
        if (FragmentUtils.e(this.c)) {
            return;
        }
        kd2.C3().f3(this.c.u0(), null);
    }
}
