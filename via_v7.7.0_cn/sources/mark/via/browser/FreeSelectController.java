package mark.via.browser;

import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.fragment.app.Fragment;
import com.tuyafeng.support.dialog.a;
import com.tuyafeng.support.utils.FragmentUtils;
import defpackage.a00;
import defpackage.ab2;
import defpackage.dc2;
import defpackage.f5;
import defpackage.he3;
import defpackage.lk0;
import defpackage.mb2;
import defpackage.pf0;
import defpackage.qf0;
import defpackage.ql1;
import java.util.UUID;
import mark.via.browser.FreeSelectController;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class FreeSelectController implements View.OnAttachStateChangeListener, qf0 {
    public final Handler c = new Handler(Looper.getMainLooper());
    public f5 e;
    public String m;
    public String n;
    public ValueCallback o;
    public String p;
    public long q;
    public float r;
    public float s;
    public boolean t;
    public boolean u;
    public boolean v;
    public com.tuyafeng.support.dialog.a w;

    public FreeSelectController(Fragment fragment) {
        FragmentUtils.f(fragment, this);
    }

    public static /* synthetic */ void e(FreeSelectController freeSelectController, f5 f5Var, String str) {
        if (freeSelectController.u(f5Var, str)) {
            freeSelectController.s();
        }
    }

    public static /* synthetic */ void g(final FreeSelectController freeSelectController, final f5 f5Var, final String str, Runnable runnable, String str2) {
        if (freeSelectController.u(f5Var, str)) {
            freeSelectController.c.removeCallbacks(runnable);
            try {
                JSONObject jSONObject = new JSONObject(str2);
                if (jSONObject.optBoolean("selected")) {
                    freeSelectController.v = true;
                    return;
                }
                final String strOptString = jSONObject.optString("text");
                if (strOptString.trim().isEmpty()) {
                    freeSelectController.s();
                    return;
                }
                freeSelectController.C(f5Var, "cancel", null);
                f5Var.k();
                com.tuyafeng.support.dialog.a aVarC0 = com.tuyafeng.support.dialog.a.m(f5Var.getContext()).k0(dc2.Ic).P(strOptString).d0(dc2.C2, new com.tuyafeng.support.dialog.a.c() { // from class: g61
                    @Override // com.tuyafeng.support.dialog.a.c
                    public final void a(View view, a.d dVar) {
                        FreeSelectController.l(this.a, f5Var, str, strOptString, view, dVar);
                    }
                }).V(dc2.U0, null).c0(new DialogInterface.OnDismissListener() { // from class: h61
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        this.c.p();
                    }
                });
                freeSelectController.w = aVarC0;
                aVarC0.m0();
            } catch (Exception e) {
                he3.j(e);
                freeSelectController.s();
            }
        }
    }

    public static /* synthetic */ void h(FreeSelectController freeSelectController, f5 f5Var, String str) {
        if (freeSelectController.u(f5Var, str)) {
            freeSelectController.s();
        }
    }

    public static /* synthetic */ void l(FreeSelectController freeSelectController, f5 f5Var, String str, String str2, View view, com.tuyafeng.support.dialog.a.d dVar) {
        if (freeSelectController.u(f5Var, str)) {
            ab2.b(f5Var.getContext(), str2, dc2.D2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v1 */
    public static /* synthetic */ void n(final FreeSelectController freeSelectController, final f5 f5Var, final String str, JSONObject jSONObject, String str2, String str3, String str4, Runnable runnable, String str5) {
        FreeSelectController freeSelectController2 = "frame";
        if (!freeSelectController.u(f5Var, str)) {
            if (jSONObject == null) {
                f5Var.evaluateJavascript(str2, null);
                return;
            }
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(str5);
            try {
                if (jSONObject2.has("frame")) {
                    freeSelectController.y(f5Var, str, str3, str4 + "[" + jSONObject2.getInt("frame") + "]", jSONObject2.getJSONObject("bounds"), runnable);
                    return;
                }
                double d = jSONObject2.getDouble("x");
                double d2 = jSONObject2.getDouble("y");
                if (d >= 0.0d && d < f5Var.getWidth() && d2 >= 0.0d && d2 < f5Var.getHeight()) {
                    freeSelectController.r = (float) d;
                    freeSelectController.s = (float) d2;
                    freeSelectController.c.removeCallbacks(runnable);
                    freeSelectController.u = true;
                    freeSelectController.q = SystemClock.uptimeMillis();
                    freeSelectController.r(0);
                    freeSelectController.c.postDelayed(new Runnable() { // from class: k61
                        @Override // java.lang.Runnable
                        public final void run() {
                            FreeSelectController.o(this.c, f5Var, str);
                        }
                    }, Math.max(500, ViewConfiguration.getLongPressTimeout() + 100));
                    return;
                }
                freeSelectController.s();
                return;
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            freeSelectController2 = freeSelectController;
        }
        freeSelectController2.s();
    }

    public static /* synthetic */ void o(final FreeSelectController freeSelectController, final f5 f5Var, final String str) {
        if (freeSelectController.u(f5Var, str)) {
            freeSelectController.r(1);
            freeSelectController.u = false;
            freeSelectController.c.postDelayed(new Runnable() { // from class: l61
                @Override // java.lang.Runnable
                public final void run() {
                    this.c.q(f5Var, str);
                }
            }, 300L);
        }
    }

    public void A(String str) {
        if (str.equals(this.n)) {
            p();
        }
    }

    public void B(final f5 f5Var, int i, int i2, String str) {
        p();
        if (f5Var == null || !f5Var.isAttachedToWindow() || !f5Var.getSettings().getJavaScriptEnabled() || f5Var.getWidth() <= 0 || f5Var.getHeight() <= 0) {
            return;
        }
        String strC = a00.c(f5Var.getContext());
        if (strC == null) {
            ab2.p(f5Var.getContext(), dc2.x9, mb2.r2);
            return;
        }
        int[] iArr = new int[2];
        f5Var.getLocationOnScreen(iArr);
        float f = i - iArr[0];
        this.r = f;
        float f2 = i2 - iArr[1];
        this.s = f2;
        if (f < 0.0f || f2 < 0.0f || f >= f5Var.getWidth() || this.s >= f5Var.getHeight()) {
            return;
        }
        this.e = f5Var;
        final String string = UUID.randomUUID().toString();
        this.m = string;
        f5Var.addOnAttachStateChangeListener(this);
        String strReplace = strC.replace("__X__", String.valueOf(this.r)).replace("__Y__", String.valueOf(this.s)).replace("__WW__", String.valueOf(f5Var.getWidth())).replace("__WH__", String.valueOf(f5Var.getHeight())).replace("__RADIUS__", String.valueOf(f5Var.getResources().getDisplayMetrics().density * 16.0f)).replace("__FROM__", String.valueOf(f5Var.getId())).replace("__TOKEN__", JSONObject.quote(string)).replace("__SECRET__", JSONObject.quote(str));
        Runnable runnable = new Runnable() { // from class: i61
            @Override // java.lang.Runnable
            public final void run() {
                FreeSelectController.e(this.c, f5Var, string);
            }
        };
        this.c.postDelayed(runnable, 3000L);
        y(f5Var, string, strReplace, "top", null, runnable);
    }

    public final void C(f5 f5Var, String str, ValueCallback valueCallback) {
        String str2 = this.n;
        if (str2 == null) {
            f5Var.evaluateJavascript(D(str), valueCallback);
            return;
        }
        this.o = valueCallback;
        this.p = str;
        lk0.q(f5Var, str2, str, "token", this.m);
    }

    public final String D(String str) {
        return "(function(){var s=window.__viaFreeSelect;if(s&&s.token===" + JSONObject.quote(this.m) + ")return s." + str + "();})()";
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
    public void f(ql1 ql1Var) {
        p();
    }

    @Override // defpackage.qf0
    public void i(ql1 ql1Var) {
        p();
    }

    @Override // defpackage.qf0
    public /* synthetic */ void j(ql1 ql1Var) {
        pf0.d(this, ql1Var);
    }

    @Override // defpackage.qf0
    public /* synthetic */ void k(ql1 ql1Var) {
        pf0.a(this, ql1Var);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        p();
    }

    public void p() {
        f5 f5Var = this.e;
        if (f5Var == null) {
            return;
        }
        C(f5Var, "cancel", null);
        this.o = null;
        this.m = null;
        this.c.removeCallbacksAndMessages(null);
        if (this.u) {
            r(3);
        }
        f5Var.removeOnAttachStateChangeListener(this);
        this.e = null;
        this.v = false;
        this.u = false;
        com.tuyafeng.support.dialog.a aVar = this.w;
        if (aVar != null) {
            this.w = null;
            aVar.p();
        }
        this.n = null;
        f5Var.k();
    }

    public final void q(final f5 f5Var, final String str) {
        if (u(f5Var, str)) {
            final Runnable runnable = new Runnable() { // from class: e61
                @Override // java.lang.Runnable
                public final void run() {
                    FreeSelectController.h(this.c, f5Var, str);
                }
            };
            this.c.postDelayed(runnable, 3000L);
            C(f5Var, "check", new ValueCallback() { // from class: f61
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    FreeSelectController.g(this.a, f5Var, str, runnable, (String) obj);
                }
            });
        }
    }

    public final void r(int i) {
        MotionEvent motionEventObtain = MotionEvent.obtain(this.q, SystemClock.uptimeMillis(), i, this.r, this.s, 0);
        this.t = true;
        try {
            this.e.dispatchTouchEvent(motionEventObtain);
        } finally {
            this.t = false;
            motionEventObtain.recycle();
        }
    }

    public final void s() {
        f5 f5Var = this.e;
        if (f5Var != null) {
            ab2.p(f5Var.getContext(), dc2.x9, mb2.r2);
        }
        p();
    }

    public boolean t() {
        return this.u;
    }

    public final boolean u(f5 f5Var, String str) {
        String str2;
        return this.e == f5Var && (str2 = this.m) != null && str2.equals(str);
    }

    public void v(f5 f5Var) {
        if (this.e == f5Var) {
            p();
        }
    }

    public void w(int i, String str, boolean z) {
        if (u(this.e, str) && this.e.getId() == i && this.w == null) {
            if (z) {
                this.v = true;
            } else if (this.v) {
                p();
            }
        }
    }

    public boolean x(View view, MotionEvent motionEvent) {
        if (view != this.e) {
            return false;
        }
        if (this.t) {
            return true;
        }
        if ((this.u || (!this.v && this.w == null)) && motionEvent.getActionMasked() == 0) {
            p();
        }
        return false;
    }

    public final void y(final f5 f5Var, final String str, final String str2, final String str3, final JSONObject jSONObject, final Runnable runnable) {
        final String strD = D("cancel");
        ValueCallback<String> valueCallback = new ValueCallback() { // from class: j61
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                FreeSelectController.n(this.a, f5Var, str, jSONObject, strD, str2, str3, runnable, (String) obj);
            }
        };
        if (jSONObject == null) {
            f5Var.evaluateJavascript(str2.replace("__BOUNDS__", "null"), valueCallback);
        } else {
            if (!lk0.u()) {
                s();
                return;
            }
            this.o = valueCallback;
            this.p = "prepare";
            lk0.f(f5Var, null, "select", str3, null, "token", str, "x", Float.valueOf(this.r), "y", Float.valueOf(this.s), "width", Integer.valueOf(f5Var.getWidth()), "height", Integer.valueOf(f5Var.getHeight()), "radius", Float.valueOf(f5Var.getResources().getDisplayMetrics().density * 16.0f), "bounds", jSONObject, "from", Integer.valueOf(f5Var.getId()));
        }
    }

    public void z(WebView webView, String str, JSONObject jSONObject) {
        String strOptString = jSONObject.optString("token");
        f5 f5Var = this.e;
        if (webView != f5Var || !u(f5Var, strOptString) || this.o == null || !this.p.equals(jSONObject.optString("step"))) {
            if (!"prepare".equals(jSONObject.optString("step")) || strOptString.equals(this.m)) {
                return;
            }
            lk0.q(webView, str, "cancel", "token", strOptString);
            return;
        }
        if (!"check".equals(this.p) || str.equals(this.n)) {
            this.n = str;
            ValueCallback valueCallback = this.o;
            this.o = null;
            valueCallback.onReceiveValue(jSONObject.optString("result"));
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }
}
