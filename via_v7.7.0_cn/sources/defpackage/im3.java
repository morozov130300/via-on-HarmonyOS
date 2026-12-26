package defpackage;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class im3 implements v72.a {
    public final WebView a;
    public long e;
    public a f;
    public long g;
    public long h;
    public Runnable i;
    public boolean j;
    public final Map c = new HashMap();
    public final Map d = new HashMap();
    public final boolean b = lk0.u();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public final String a;
        public final long b;
        public int c;
        public long d;
        public float e;
        public float f = 1.0f;
        public int g;
        public int h;
        public int i;

        public a(String str, long j) {
            this.a = str;
            this.b = j;
        }
    }

    public im3(WebView webView) {
        this.a = webView;
    }

    public static /* synthetic */ void h(im3 im3Var, ValueCallback valueCallback, long j, String str) {
        if (valueCallback == null) {
            im3Var.getClass();
        } else if (j == im3Var.h) {
            valueCallback.onReceiveValue(Integer.valueOf(v(str)));
        }
    }

    public static /* synthetic */ void i(im3 im3Var, long j, ValueCallback valueCallback, Integer num) {
        if (j == im3Var.h) {
            valueCallback.onReceiveValue(num);
        }
    }

    public static /* synthetic */ void j(im3 im3Var, long j) {
        ValueCallback valueCallback = (ValueCallback) im3Var.d.remove(Long.valueOf(j));
        if (valueCallback != null) {
            valueCallback.onReceiveValue(0);
        }
    }

    public static /* synthetic */ void k(im3 im3Var, long j, String str) {
        if (j != im3Var.h) {
            return;
        }
        String[] strArrSplit = str.replace("\"", "").split(",");
        if (strArrSplit.length >= 4) {
            try {
                a aVar = new a(null, 0L);
                float f = Float.parseFloat(strArrSplit[0]);
                aVar.e = f;
                if (Float.isInfinite(f) || Float.isNaN(aVar.e)) {
                    aVar.e = -1.0f;
                }
                aVar.f = Float.parseFloat(strArrSplit[1]);
                aVar.g = Integer.parseInt(strArrSplit[2]);
                aVar.h = Integer.parseInt(strArrSplit[3]);
                im3Var.f = aVar;
            } catch (NumberFormatException e) {
                he3.j(e);
            }
        }
        im3Var.i.run();
    }

    public static a l(Collection collection, a aVar, boolean z) {
        int i;
        int i2;
        Iterator it = collection.iterator();
        boolean z2 = false;
        a aVar2 = null;
        while (it.hasNext()) {
            a aVar3 = (a) it.next();
            if (aVar3 == aVar) {
                z2 = z;
            }
            if (aVar2 == null || (i = aVar3.c) > (i2 = aVar2.c) || (i == i2 && aVar3.d > aVar2.d)) {
                aVar2 = aVar3;
            }
        }
        return (!z2 || aVar2.c >= 3) ? aVar2 : aVar;
    }

    public static im3 p(WebView webView) {
        im3 im3Var = (im3) webView.getTag(ub2.q1);
        if (im3Var != null) {
            return im3Var;
        }
        im3 im3Var2 = new im3(webView);
        webView.setTag(ub2.q1, im3Var2);
        return im3Var2;
    }

    public static int v(String str) {
        if ("1".equals(str) || "\"1\"".equals(str)) {
            return 1;
        }
        return ("2".equals(str) || "\"2\"".equals(str)) ? 2 : 0;
    }

    public void A(ValueCallback valueCallback) {
        o("toggle", 0.0f, valueCallback);
    }

    public void B(Runnable runnable) {
        this.i = runnable;
        final long j = this.h + 1;
        this.h = j;
        if (this.b) {
            u(true);
            runnable.run();
            return;
        }
        this.f = null;
        runnable.run();
        String strA = lm3.a(this.a.getContext());
        if (strA == null) {
            return;
        }
        this.a.evaluateJavascript(strA, new ValueCallback() { // from class: hm3
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                im3.k(this.a, j, (String) obj);
            }
        });
    }

    public void C() {
        if (this.i == null) {
            return;
        }
        u(false);
        this.i = null;
        this.h++;
        if (this.b) {
            this.f = l(this.c.values(), null, false);
        }
    }

    public void D(String str, JSONObject jSONObject) {
        ValueCallback valueCallback;
        if (jSONObject.has("request")) {
            a aVar = this.f;
            if (aVar == null || !str.equals(aVar.a) || (valueCallback = (ValueCallback) this.d.remove(Long.valueOf(jSONObject.optLong("request")))) == null) {
                return;
            }
            valueCallback.onReceiveValue(Integer.valueOf(jSONObject.optInt("paused")));
            return;
        }
        long jOptLong = jSONObject.optLong("target");
        if (jOptLong <= 0) {
            x(str);
            return;
        }
        a aVar2 = (a) this.c.get(str);
        if (aVar2 == null || aVar2.b != jOptLong) {
            aVar2 = new a(str, jOptLong);
            this.c.put(str, aVar2);
        }
        float fOptDouble = (float) jSONObject.optDouble("duration", -1.0d);
        float fOptDouble2 = (float) jSONObject.optDouble("rate", 1.0d);
        int iOptInt = jSONObject.optInt("width");
        int iOptInt2 = jSONObject.optInt("height");
        boolean z = false;
        boolean z2 = (aVar2.e == fOptDouble && aVar2.f == fOptDouble2 && aVar2.g == iOptInt && aVar2.h == iOptInt2) ? false : true;
        aVar2.c = Math.max(1, Math.min(3, jSONObject.optInt("priority")));
        if (aVar2.d == 0 || jSONObject.optBoolean("active")) {
            long j = this.g + 1;
            this.g = j;
            aVar2.d = j;
        }
        aVar2.e = fOptDouble;
        aVar2.f = fOptDouble2;
        aVar2.g = iOptInt;
        aVar2.h = iOptInt2;
        aVar2.i = jSONObject.optInt("paused");
        if (z2 && aVar2 == this.f) {
            z = true;
        }
        z(z);
    }

    @Override // v72.a
    public void a(ValueCallback valueCallback) {
        o("state", 0.0f, valueCallback);
    }

    @Override // v72.a
    public void b(int i) {
        o("seek", i, null);
    }

    @Override // v72.a
    public void c(float f) {
        o("rate", f, null);
    }

    @Override // v72.a
    public float d() {
        a aVar = this.f;
        if (aVar == null) {
            return 1.0f;
        }
        return aVar.f;
    }

    @Override // v72.a
    public Object e() {
        return this.f;
    }

    @Override // v72.a
    public Runnable f(float f, float f2) {
        final a aVar = this.f;
        n(aVar, "hold", f, null);
        return new Runnable() { // from class: gm3
            @Override // java.lang.Runnable
            public final void run() {
                this.c.n(aVar, "release", 0.0f, null);
            }
        };
    }

    @Override // v72.a
    public float getDuration() {
        a aVar = this.f;
        if (aVar == null) {
            return 0.0f;
        }
        return aVar.e;
    }

    public void m() {
        this.d.clear();
        this.c.clear();
        this.f = null;
        this.h++;
        Runnable runnable = this.i;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void n(a aVar, String str, float f, final ValueCallback valueCallback) {
        String strG;
        final long j;
        char c;
        if (this.b) {
            if (aVar == null) {
                if (valueCallback != null) {
                    valueCallback.onReceiveValue(0);
                    return;
                }
                return;
            }
            if (valueCallback == null) {
                j = 0;
            } else {
                j = this.e + 1;
                this.e = j;
            }
            if (valueCallback != null) {
                final long j2 = this.h;
                c = 0;
                this.d.put(Long.valueOf(j), new ValueCallback() { // from class: dm3
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        im3.i(this.a, j2, valueCallback, (Integer) obj);
                    }
                });
                this.a.postDelayed(new Runnable() { // from class: em3
                    @Override // java.lang.Runnable
                    public final void run() {
                        im3.j(this.c, j);
                    }
                }, 2000L);
            } else {
                c = 0;
            }
            WebView webView = this.a;
            String str2 = aVar.a;
            Long lValueOf = Long.valueOf(aVar.b);
            Float fValueOf = Float.valueOf(f);
            Long lValueOf2 = Long.valueOf(j);
            Object[] objArr = new Object[6];
            objArr[c] = "target";
            objArr[1] = lValueOf;
            objArr[2] = "value";
            objArr[3] = fValueOf;
            objArr[4] = "request";
            objArr[5] = lValueOf2;
            lk0.q(webView, str2, str, objArr);
            return;
        }
        if (aVar == this.f || "release".equals(str)) {
            str.getClass();
            switch (str) {
                case "toggle":
                    strG = lm3.g(this.a.getContext());
                    break;
                case "hold":
                case "release":
                    strG = lm3.i(this.a.getContext(), f);
                    break;
                case "rate":
                    strG = lm3.h(this.a.getContext(), f);
                    break;
                case "seek":
                    strG = lm3.f(this.a.getContext(), (int) f);
                    break;
                default:
                    strG = lm3.c(this.a.getContext());
                    break;
            }
            if (strG != null) {
                final long j3 = this.h;
                this.a.evaluateJavascript(strG, new ValueCallback() { // from class: fm3
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        im3.h(this.a, valueCallback, j3, (String) obj);
                    }
                });
            } else if (valueCallback != null) {
                valueCallback.onReceiveValue(0);
            }
        }
    }

    public final void o(String str, float f, ValueCallback valueCallback) {
        n(this.f, str, f, valueCallback);
    }

    public int q() {
        a aVar = this.f;
        if (aVar == null) {
            return 0;
        }
        return aVar.h;
    }

    public int r() {
        a aVar = this.f;
        if (aVar == null) {
            return 0;
        }
        return aVar.i;
    }

    public int s() {
        a aVar = this.f;
        if (aVar == null) {
            return 0;
        }
        return aVar.g;
    }

    public boolean t() {
        return this.f != null;
    }

    public final void u(boolean z) {
        a aVar = this.f;
        if (aVar == null || !this.b) {
            return;
        }
        lk0.q(this.a, aVar.a, "lock", "target", Long.valueOf(aVar.b), "value", Boolean.valueOf(z));
    }

    public void w() {
        WebView webView = this.a;
        vp3.g(webView, lm3.d(webView.getContext()));
        this.j = true;
    }

    public void x(String str) {
        if (this.c.remove(str) != null) {
            z(false);
        }
    }

    public void y() {
        if (this.j) {
            WebView webView = this.a;
            vp3.g(webView, lm3.e(webView.getContext()));
            this.j = false;
        }
    }

    public final void z(boolean z) {
        Runnable runnable;
        a aVarL = l(this.c.values(), this.f, this.i != null);
        if (this.f != aVarL) {
            if (this.i != null) {
                u(false);
            }
            this.f = aVarL;
            this.h++;
            if (this.i != null) {
                u(true);
            }
            z = true;
        }
        if (!z || (runnable = this.i) == null) {
            return;
        }
        runnable.run();
    }
}
