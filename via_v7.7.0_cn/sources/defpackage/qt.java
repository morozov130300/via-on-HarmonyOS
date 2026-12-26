package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.webkit.URLUtil;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.lifecycle.Lifecycle;
import com.tuyafeng.blocker.utils.FilterUtils;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Callable;
import mark.via.syncing.manager.SyncingManager;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class qt {
    public final vu a;
    public final r82 b;
    public final ae c;
    public final lk d;
    public final o03 e;
    public final SyncingManager f;
    public final cj g;
    public final us2 h;
    public final ca3 i;
    public int m;
    public int j = 0;
    public int k = 0;
    public boolean l = false;
    public int p = -1;
    public final HashSet q = new HashSet();
    public String r = null;
    public final sf s = new sf();
    public wj0 t = null;
    public final Map u = new HashMap();
    public int v = 0;
    public String w = null;
    public boolean n = false;
    public final List o = new ArrayList();

    public qt(vu vuVar, r82 r82Var, lk lkVar, o03 o03Var, ae aeVar, SyncingManager syncingManager, cj cjVar, us2 us2Var, ca3 ca3Var) {
        this.b = r82Var;
        this.d = lkVar;
        this.e = o03Var;
        this.a = vuVar;
        this.c = aeVar;
        this.f = syncingManager;
        this.g = cjVar;
        this.h = us2Var;
        this.i = ca3Var;
    }

    public static /* synthetic */ void A(qt qtVar, fa3 fa3Var) {
        int i;
        qtVar.getClass();
        String url = fa3Var.getUrl();
        if (!sj3.a.u(url)) {
            i = -1;
            break;
        }
        List listN0 = qtVar.N0();
        int size = listN0.size();
        i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (url.equals(((d5) listN0.get(i)).getUrl())) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            qtVar.V1(i);
        } else {
            qtVar.c1(fa3Var, true, qtVar.I0() + 1);
        }
    }

    public static /* synthetic */ void C(final qt qtVar, View view) {
        qtVar.getClass();
        qtVar.A0(new Runnable() { // from class: ct
            @Override // java.lang.Runnable
            public final void run() {
                qt qtVar2 = this.c;
                ((ax1) qtVar2.D1().I(tk2.c()).E(j4.b()).N(ji2.c(qtVar2.K0()))).c(new l20() { // from class: ft
                    @Override // defpackage.l20
                    public final void accept(Object obj) {
                        qtVar2.w0((fa3) obj, false);
                    }
                }, new c73(), new h1() { // from class: ht
                    @Override // defpackage.h1
                    public final void run() {
                        qt qtVar3 = qtVar2;
                        qtVar3.V1(Math.min(qtVar3.O0() - 1, Math.max(0, qtVar3.p)));
                    }
                });
            }
        });
    }

    public static /* synthetic */ void E(qt qtVar, List list) {
        qtVar.getClass();
        int size = list.size();
        int size2 = 0;
        while (true) {
            if (size2 >= size) {
                size2 = -1;
                break;
            } else if ((((aa3) list.get(size2)).c() & 4) == 4) {
                break;
            } else {
                size2++;
            }
        }
        if (size2 <= -1) {
            size2 = list.size() + qtVar.O0();
        }
        qtVar.p = size2;
    }

    public static /* synthetic */ void G(qt qtVar, WebView webView, List list) {
        d5 d5VarD = qtVar.a.d();
        if (d5VarD != null && d5VarD.o() == webView && to3.i(webView.getContext(), webView.getUrl())) {
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(((os2) it.next()).b());
            }
            vp3.g(webView, "javascript:try{OpenSuggestion.pushSuggestions(" + jSONArray + ");}catch(e){}");
        }
    }

    public static /* synthetic */ void J(qt qtVar, Bundle bundle, aa3 aa3Var, long j) {
        if (bundle != null) {
            qtVar.getClass();
            if (!bundle.isEmpty()) {
                String strI = t11.I(qtVar.a.F(), aa3Var.d());
                if (ea3.d(bundle, strI)) {
                    aa3Var.l(j);
                    aa3Var.i(strI);
                }
            }
        }
        qtVar.i.a(aa3Var);
    }

    public static /* synthetic */ void K(qt qtVar, gb3 gb3Var) {
        qtVar.getClass();
        qtVar.p = gb3Var.a() + qtVar.O0();
    }

    public static /* synthetic */ void L(qt qtVar, int i, String str) {
        if (qtVar.H0() != null && to3.k(qtVar.a.F(), qtVar.H0().getUrl())) {
            qtVar.H0().u(str);
        } else if (i == 10 || i == 6) {
            qtVar.e1(str, true);
        } else {
            qtVar.f1(str, true);
        }
    }

    public static /* synthetic */ String N(qt qtVar, Bundle bundle, aa3 aa3Var, int i) {
        qtVar.getClass();
        if (bundle != null && !bundle.isEmpty()) {
            String strI = t11.I(qtVar.a.F(), aa3Var.d());
            if (ea3.d(bundle, strI)) {
                aa3Var.i(strI);
            }
        }
        aa3Var.l(System.currentTimeMillis());
        if (!qtVar.i.a(aa3Var)) {
            return "";
        }
        qtVar.u.remove(Integer.valueOf(i));
        return aa3Var.d();
    }

    public static /* synthetic */ void O(final qt qtVar, int i, final m22 m22Var) {
        qtVar.getClass();
        if (((String[]) m22Var.a).length <= 0 || !qtVar.b.u().s()) {
            return;
        }
        qtVar.a.P((((String[]) m22Var.a).length != 1 || TextUtils.isEmpty((CharSequence) ((m22) m22Var.b).b)) ? qtVar.a.F().getResources().getQuantityString(bc2.h, i, Integer.valueOf(i)) : qtVar.a.F().getString(dc2.I1, ((m22) m22Var.b).b), dc2.jf, new View.OnClickListener() { // from class: ts
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                qt.Q(this.a, m22Var, view);
            }
        });
    }

    public static /* synthetic */ void Q(qt qtVar, m22 m22Var, View view) {
        qtVar.getClass();
        qtVar.C1((String[]) m22Var.a, (String) ((m22) m22Var.b).a);
    }

    public static /* synthetic */ void R(qt qtVar, String str) {
        for (d5 d5Var : qtVar.N0()) {
            if (to3.i(qtVar.a.F(), d5Var.getUrl())) {
                d5Var.u(str);
            }
        }
    }

    public static /* synthetic */ String T(qt qtVar, String str, Integer num) {
        qtVar.getClass();
        he3.a("generate page at %s", Thread.currentThread().getName());
        return qtVar.E0(num.intValue(), str);
    }

    public static /* synthetic */ boolean U(gb3 gb3Var) {
        return !gb3Var.c();
    }

    public static /* synthetic */ void X(qt qtVar, List list, List list2, Map map, long j) {
        qh2.a(qtVar.a.F());
        qtVar.i.e(list);
        qtVar.i.c(list2);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            aa3 aa3Var = (aa3) it.next();
            Bundle bundle = (Bundle) map.get(aa3Var.d());
            if (bundle != null && !bundle.isEmpty()) {
                String strI = t11.I(qtVar.a.F(), aa3Var.d());
                if (ea3.d(bundle, strI)) {
                    aa3Var.l(System.currentTimeMillis());
                    aa3Var.i(strI);
                }
            }
        }
        qtVar.i.c(list2);
        he3.a("save open tabs, cost: %dms", Long.valueOf(SystemClock.uptimeMillis() - j));
    }

    public static /* synthetic */ boolean a(List list) {
        return !list.isEmpty();
    }

    public static /* synthetic */ boolean a0(Integer num) {
        return num.intValue() > 0;
    }

    public static /* synthetic */ void b(qt qtVar, ql1 ql1Var, Boolean bool) {
        qtVar.getClass();
        if (bool.booleanValue()) {
            return;
        }
        qtVar.t1();
        qtVar.U1(ql1Var);
    }

    public static /* synthetic */ void b0(qt qtVar, fa3 fa3Var) {
        qtVar.w0(fa3Var, false);
        he3.a("create tab", new Object[0]);
    }

    public static /* synthetic */ void c0(final qt qtVar, final String[] strArr, final String str, View view) {
        qtVar.getClass();
        qtVar.A0(new Runnable() { // from class: dt
            @Override // java.lang.Runnable
            public final void run() {
                this.c.C1(strArr, str);
            }
        });
    }

    public static /* synthetic */ m22 d(qt qtVar, List list, List list2, Map map, String str) {
        qtVar.i.e(list);
        int size = list2.size();
        if (size != 0) {
            String[] strArr = new String[size];
            Iterator it = list2.iterator();
            String strD = null;
            while (it.hasNext()) {
                aa3 aa3Var = (aa3) it.next();
                Bundle bundle = (Bundle) map.get(aa3Var.d());
                if (bundle != null && !bundle.isEmpty()) {
                    String strI = t11.I(qtVar.a.F(), aa3Var.d());
                    if (ea3.d(bundle, strI)) {
                        aa3Var.i(strI);
                    }
                }
                aa3Var.l(System.currentTimeMillis());
                if (strD == null) {
                    strD = pi3.a.d(aa3Var.f(), aa3Var.g(), qtVar.a.F().getString(dc2.rf), 128);
                }
                size--;
                strArr[size] = aa3Var.d();
            }
            if (qtVar.i.c(list2)) {
                return m22.a(strArr, m22.a(str, strD));
            }
        }
        return null;
    }

    public static /* synthetic */ fa3 e(qt qtVar, String str) {
        String strZ;
        qtVar.getClass();
        if (URLUtil.isContentUrl(str) && (strZ = t11.z(qtVar.a.F(), str)) != null) {
            str = Uri.fromFile(new File(strZ)).toString();
        }
        return new qi3(str);
    }

    public static /* synthetic */ void f0(qt qtVar, boolean z, int i) {
        if (z) {
            qtVar.V1(i);
        } else {
            qtVar.getClass();
        }
    }

    public static /* synthetic */ Integer g(qt qtVar) {
        List listQ = qtVar.d.q();
        if (listQ.isEmpty()) {
            return 1;
        }
        return Integer.valueOf(qtVar.g.B(mi.a(listQ)));
    }

    public static /* synthetic */ void h(qt qtVar, gb3 gb3Var) {
        qtVar.getClass();
        qtVar.p = gb3Var.a() + 1;
    }

    public static /* synthetic */ gb3 i(qt qtVar, boolean z) {
        qtVar.i.i();
        boolean zD = qh2.d(qtVar.a.F());
        if (z && zD) {
            return qh2.c(qtVar.a.F());
        }
        int iL1 = qtVar.b.l1();
        if (!zD || iL1 == 0 || qtVar.b.f2().s()) {
            return null;
        }
        if (iL1 != 2) {
            return qh2.c(qtVar.a.F());
        }
        qtVar.A1();
        return null;
    }

    public static /* synthetic */ String l(final qt qtVar, Intent intent) {
        qtVar.getClass();
        he3.a("intentTab", new Object[0]);
        if (intent != null) {
            final String strA = uu.A(intent, null);
            sj3 sj3Var = sj3.a;
            if (sj3Var.v(strA)) {
                strA = sj3Var.q(strA) ? pi3.a.i(qtVar.b.U0(), strA) : sj3Var.x(strA, qtVar.b.U0());
            } else if (strA != null && !strA.isEmpty()) {
                final List listF = pi3.a.f(strA);
                if (listF.isEmpty()) {
                    strA = sj3Var.x(strA, qtVar.b.U0());
                } else if (listF.size() == 1) {
                    strA = (String) listF.get(0);
                } else {
                    qtVar.A0(new Runnable() { // from class: ds
                        @Override // java.lang.Runnable
                        public final void run() {
                            qt qtVar2 = this.c;
                            qtVar2.a.I(new Runnable() { // from class: xs
                                @Override // java.lang.Runnable
                                public final void run() {
                                    qtVar2.a.n(str, list);
                                }
                            });
                        }
                    });
                    strA = null;
                }
            }
            if (!TextUtils.isEmpty(strA)) {
                if (uu.N(strA)) {
                    qtVar.A0(new Runnable() { // from class: es
                        @Override // java.lang.Runnable
                        public final void run() {
                            qt qtVar2 = this.c;
                            qtVar2.a.I(new Runnable() { // from class: zs
                                @Override // java.lang.Runnable
                                public final void run() {
                                    qtVar2.a.r(str);
                                }
                            });
                        }
                    });
                    return null;
                }
                if (!sj3Var.q(strA)) {
                    if (!uu.M(strA)) {
                        qtVar.A0(new Runnable() { // from class: fs
                            @Override // java.lang.Runnable
                            public final void run() {
                                qt qtVar2 = this.c;
                                qtVar2.a.I(new Runnable() { // from class: at
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.c.a.r(str);
                                    }
                                });
                            }
                        });
                        return null;
                    }
                    qtVar.d2(intent);
                    qtVar.p = -1;
                    return strA;
                }
            }
        }
        return null;
    }

    public static /* synthetic */ void o(final qt qtVar, int i, String str, final boolean z, final String str2) {
        if (qtVar.v == i) {
            qtVar.w = str2;
        }
        if (str2.isEmpty() || !qtVar.b.u().s()) {
            return;
        }
        qtVar.a.P(qtVar.a.F().getString(dc2.I1, str), dc2.jf, new View.OnClickListener() { // from class: as
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                qt.z(this.a, str2, z, view);
            }
        });
    }

    public static /* synthetic */ List q(qt qtVar, boolean z) {
        qtVar.i.i();
        List listD = qtVar.i.d(z);
        boolean zIsEmpty = listD.isEmpty();
        if (!z || zIsEmpty) {
            int iL1 = qtVar.b.l1();
            if (zIsEmpty || iL1 == 0 || qtVar.b.f2().s()) {
                qtVar.f2();
                return null;
            }
            if (iL1 == 2) {
                qtVar.B1(listD);
                return null;
            }
        }
        return listD;
    }

    public static /* synthetic */ Boolean s(qt qtVar, String str, boolean z) {
        if (qtVar.H0() == null || qtVar.H0().o() == null) {
            return Boolean.FALSE;
        }
        String strC = t11.C(qtVar.a.F());
        File file = new File(strC, t11.K(strC, t11.n(str), z ? ".pdf" : ".mht"));
        if (z) {
            l52.a(qtVar.H0().o(), file.getParent(), file.getName());
            return Boolean.TRUE;
        }
        vp3.j(qtVar.H0().o(), file.getAbsolutePath());
        return Boolean.TRUE;
    }

    public static /* synthetic */ void v(qt qtVar, long j) {
        if (qtVar.H0() == null) {
            int i = qtVar.p;
            if (i < 0 || i >= qtVar.O0()) {
                qtVar.V1(qtVar.O0() - 1);
            } else {
                qtVar.V1(qtVar.p);
            }
        }
        d5 d5VarH0 = qtVar.H0();
        if (d5VarH0 != null) {
            d5VarH0.w();
        }
        he3.a("is intent request: %s", Boolean.valueOf(qtVar.l));
        qtVar.D0();
        he3.a("BrowserPresenter::setupTabs, cost time: %d", Long.valueOf(SystemClock.elapsedRealtime() - j));
    }

    public static /* synthetic */ Iterable w(qt qtVar, List list) {
        qtVar.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        boolean z = true;
        while (it.hasNext()) {
            aa3 aa3Var = (aa3) it.next();
            if ((aa3Var.c() & 4) == 4) {
                z = false;
            }
            arrayList.add(ea3.e(aa3Var));
        }
        if (z) {
            arrayList.add(qtVar.J0());
        }
        return arrayList;
    }

    public static /* synthetic */ boolean x(gb3 gb3Var) {
        return !gb3Var.c();
    }

    public static /* synthetic */ void z(qt qtVar, String str, boolean z, View view) {
        qtVar.getClass();
        String[] strArr = {str};
        if (!z) {
            str = null;
        }
        qtVar.C1(strArr, str);
    }

    public void A0(Runnable runnable) {
        if (this.n) {
            runnable.run();
        } else {
            this.o.add(runnable);
        }
    }

    public final void A1() {
        this.a.d0(dc2.Hb, mb2.d2, dc2.U8, new View.OnClickListener() { // from class: bt
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                qt.C(this.a, view);
            }
        });
    }

    public WebResourceResponse B0(WebResourceRequest webResourceRequest, String str, String str2) {
        String str3 = this.r;
        if (str3 != null && !str3.isEmpty() && str.endsWith(this.r)) {
            return sg1.g().e(this.b.V0());
        }
        if (str == null || !str.endsWith("via_inject_blocker.css")) {
            if (!R1(webResourceRequest, str, str2)) {
                return null;
            }
            if (str2 != null && !str.equals(str2)) {
                String strF = uu.F(str);
                return (strF.length() <= 1 || !"html|htm|css|js".contains(strF)) ? ae.e : ae.d;
            }
            if (this.q.contains(sj3.a.g(str))) {
                return null;
            }
            ah2 ah2VarL = this.c.l(str, null);
            WebResourceResponse webResourceResponse = new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(ee.a(this.a.F(), str, ah2VarL == null ? "" : ah2VarL.m()).getBytes(j20.a)));
            HashMap map = new HashMap();
            map.put("Cache-Control", "no-cache");
            map.put("Access-Control-Allow-Origin", "*");
            map.put("Content-Type", "text/css");
            webResourceResponse.setResponseHeaders(map);
            return webResourceResponse;
        }
        StringBuilder sb = new StringBuilder();
        String strF2 = this.c.f(str);
        if (strF2 != null) {
            sb.append(strF2);
        }
        String strC = ki1.c(str);
        if (strC != null) {
            sb.append(strC);
        }
        if (sb.length() == 0) {
            return ae.d;
        }
        WebResourceResponse webResourceResponse2 = new WebResourceResponse("text/css", "UTF-8", new ByteArrayInputStream(sb.toString().getBytes(j20.a)));
        HashMap map2 = new HashMap();
        map2.put("Cache-Control", "no-cache");
        map2.put("Access-Control-Allow-Origin", "*");
        map2.put("Content-Type", "text/css");
        webResourceResponse2.setResponseHeaders(map2);
        return webResourceResponse2;
    }

    public final void B1(List list) {
        int size = list.size();
        final String[] strArr = new String[size];
        final String str = null;
        for (int i = 0; i < size; i++) {
            strArr[i] = ((aa3) list.get(i)).d();
            if ((((aa3) list.get(i)).c() & 4) == 4) {
                str = strArr[i];
            }
        }
        f2();
        this.a.d0(dc2.Hb, mb2.d2, dc2.U8, new View.OnClickListener() { // from class: us
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                qt.c0(this.a, strArr, str, view);
            }
        });
    }

    public int C0(int i) {
        return this.a.e(i);
    }

    public void C1(String[] strArr, String str) {
        if (strArr == null || strArr.length == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i = -1;
        int i2 = 0;
        for (String str2 : strArr) {
            aa3 aa3VarF = this.i.f(str2);
            if (aa3VarF != null && (aa3VarF.c() & 2) == 0) {
                arrayList.add(aa3VarF);
                if (str != null && str.equals(aa3VarF.d())) {
                    i = i2;
                }
                i2++;
            }
        }
        if (i2 == 0) {
            return;
        }
        final boolean z = O0() <= 0 || I0() < 0 || i >= 0;
        if (i < 0) {
            i = i2 - 1;
        }
        final int iO0 = O0() + Math.min(Math.max(i, 0), i2 - 1);
        ((ax1) iw1.y(arrayList).C(new n71() { // from class: zr
            @Override // defpackage.n71
            public final Object apply(Object obj) {
                return ea3.e((aa3) obj);
            }
        }).I(tk2.c()).E(j4.b()).N(ji2.c(K0()))).c(new l20() { // from class: ks
            @Override // defpackage.l20
            public final void accept(Object obj) {
                this.c.w0((fa3) obj, false);
            }
        }, new qx2(), new h1() { // from class: vs
            @Override // defpackage.h1
            public final void run() {
                qt.f0(this.a, z, iO0);
            }
        });
    }

    public final void D0() {
        this.n = true;
        Iterator it = this.o.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.o.clear();
    }

    public final iw1 D1() {
        return nz2.k(new Callable() { // from class: jt
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return qh2.c(this.c.a.F());
            }
        }).i(new g82() { // from class: kt
            @Override // defpackage.g82
            public final boolean test(Object obj) {
                return qt.x((gb3) obj);
            }
        }).e(new l20() { // from class: lt
            @Override // defpackage.l20
            public final void accept(Object obj) {
                qt.h(this.c, (gb3) obj);
            }
        }).h(new qs());
    }

    public final String E0(int i, String str) {
        if (i == 1) {
            return ed1.f(this.a.F());
        }
        if (i == 6 || i == 10) {
            boolean z = i == 10;
            return r12.a(this.a.F(), fu1.c().d(this.m, z, 64), z);
        }
        if (i != 13) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (str != null && str.length() > 2) {
            try {
                JSONArray jSONArray = new JSONArray(str.substring(1, str.length() - 1).replace("\\\"", "\""));
                int length = jSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
                    String strOptString = jSONObjectOptJSONObject.optString("url");
                    if (!strOptString.isEmpty()) {
                        arrayList.add(new xc1(strOptString, jSONObjectOptJSONObject.optString("alt")));
                    }
                }
            } catch (JSONException e) {
                he3.j(e);
            }
        }
        return r12.b(this.a.F(), this.a.W(), arrayList);
    }

    public final iw1 E1(boolean z) {
        return qh2.d(this.a.F()) ? F1(z) : G1(z);
    }

    public String F0(String str) {
        return ki1.a(this.c.f(str));
    }

    public final iw1 F1(final boolean z) {
        return pr1.i(new Callable() { // from class: ns
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return qt.i(this.c, z);
            }
        }).f(new g82() { // from class: os
            @Override // defpackage.g82
            public final boolean test(Object obj) {
                return qt.U((gb3) obj);
            }
        }).e(new l20() { // from class: ps
            @Override // defpackage.l20
            public final void accept(Object obj) {
                qt.K(this.c, (gb3) obj);
            }
        }).h(new qs());
    }

    public int G0(String str) {
        g03 g03VarG = this.e.g(sj3.a.f(str));
        return (g03VarG == null || !g03VarG.s() || g03VarG.b() == 0) ? this.b.f2().e() : g03VarG.b();
    }

    public final iw1 G1(final boolean z) {
        return pr1.i(new Callable() { // from class: is
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return qt.q(this.c, z);
            }
        }).f(new g82() { // from class: js
            @Override // defpackage.g82
            public final boolean test(Object obj) {
                return qt.a((List) obj);
            }
        }).e(new l20() { // from class: ls
            @Override // defpackage.l20
            public final void accept(Object obj) {
                qt.E(this.c, (List) obj);
            }
        }).h(new n71() { // from class: ms
            @Override // defpackage.n71
            public final Object apply(Object obj) {
                return qt.w(this.c, (List) obj);
            }
        });
    }

    public d5 H0() {
        return this.a.d();
    }

    public void H1(d5 d5Var) {
        if (d5Var == null) {
            return;
        }
        String url = d5Var.getUrl();
        final int id = d5Var.getId();
        if (!T1() || b1(url)) {
            final String str = (String) this.u.get(Integer.valueOf(id));
            if (str != null) {
                this.u.remove(Integer.valueOf(id));
                l7.b(new Runnable() { // from class: sr
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.c.i.b(str);
                    }
                });
                return;
            }
            return;
        }
        final int i = this.v + 1;
        this.v = i;
        String title = d5Var.getTitle();
        final aa3 aa3VarF = this.i.f((String) this.u.get(Integer.valueOf(id)));
        if (aa3VarF == null) {
            aa3VarF = new aa3(UUID.randomUUID().toString());
        }
        final Bundle bundleB = aa3VarF.e() < d5Var.h() ? d5Var.b() : null;
        aa3VarF.n(url);
        aa3VarF.m(title);
        aa3VarF.h();
        final boolean zD = d5Var.d();
        final String strD = pi3.a.d(title, url, this.a.F().getString(dc2.rf), 128);
        ((c03) nz2.k(new Callable() { // from class: tr
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return qt.N(this.c, bundleB, aa3VarF, id);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.c(K0()))).a(new l20() { // from class: ur
            @Override // defpackage.l20
            public final void accept(Object obj) {
                qt.o(this.c, i, strD, zD, (String) obj);
            }
        }, new qx2());
    }

    public int I0() {
        return this.a.f();
    }

    public void I1(List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        if (list.size() == 1) {
            H1((d5) list.get(0));
            return;
        }
        final HashMap map = new HashMap();
        HashSet hashSet = new HashSet();
        final ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        final String strD = null;
        while (it.hasNext()) {
            d5 d5Var = (d5) it.next();
            String url = d5Var.getUrl();
            int id = d5Var.getId();
            if (url == null || url.isEmpty() || hashSet.contains(url) || !T1() || b1(url)) {
                String str = (String) this.u.get(Integer.valueOf(id));
                if (str != null) {
                    arrayList.add(str);
                }
            } else {
                hashSet.add(url);
                aa3 aa3VarF = this.i.f((String) this.u.get(Integer.valueOf(id)));
                if (aa3VarF == null) {
                    aa3VarF = new aa3(UUID.randomUUID().toString());
                }
                aa3VarF.n(url);
                aa3VarF.m(d5Var.getTitle());
                aa3VarF.h();
                if (d5Var.d()) {
                    strD = aa3VarF.d();
                }
                if (aa3VarF.e() < d5Var.h()) {
                    map.put(aa3VarF.d(), d5Var.b());
                }
                arrayList2.add(aa3VarF);
            }
        }
        final int size = list.size();
        ((as1) pr1.i(new Callable() { // from class: gs
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return qt.d(this.c, arrayList, arrayList2, map, strD);
            }
        }).o(tk2.c()).l(j4.b()).q(ji2.c(K0()))).a(new l20() { // from class: hs
            @Override // defpackage.l20
            public final void accept(Object obj) {
                qt.O(this.c, size, (m22) obj);
            }
        }, new qx2());
    }

    public final fa3 J0() {
        String strO = this.b.o();
        if ("about:home".equals(strO)) {
            strO = E0(1, null);
        }
        return new qi3(strO);
    }

    public void J1(d5 d5Var) {
        if (d5Var == null) {
            return;
        }
        String url = d5Var.getUrl();
        int id = d5Var.getId();
        if (b1(url)) {
            final String str = (String) this.u.get(Integer.valueOf(id));
            if (str != null) {
                this.u.remove(Integer.valueOf(id));
                l7.b(new Runnable() { // from class: hr
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.c.i.b(str);
                    }
                });
                return;
            }
            return;
        }
        int i = !T1() ? 1 : 0;
        String title = d5Var.getTitle();
        final long jH = d5Var.h();
        aa3 aa3VarF = this.i.f((String) this.u.get(Integer.valueOf(id)));
        final Bundle bundleB = (aa3VarF == null || aa3VarF.e() < jH) ? d5Var.b() : null;
        if (aa3VarF == null) {
            aa3VarF = new aa3(UUID.randomUUID().toString());
            this.u.put(Integer.valueOf(id), aa3VarF.d());
        }
        final aa3 aa3Var = aa3VarF;
        aa3Var.m(title);
        aa3Var.n(url);
        aa3Var.j(i | 2);
        l7.b(new Runnable() { // from class: ir
            @Override // java.lang.Runnable
            public final void run() {
                qt.J(this.c, bundleB, aa3Var, jH);
            }
        });
    }

    public final f4 K0() {
        return f4.f(this.a.f0());
    }

    public void K1() {
        if (this.n) {
            final long jUptimeMillis = SystemClock.uptimeMillis();
            List<d5> listN0 = N0();
            final HashMap map = new HashMap();
            final ArrayList arrayList = new ArrayList();
            final ArrayList arrayList2 = new ArrayList();
            for (d5 d5Var : listN0) {
                String url = d5Var.getUrl();
                if (b1(url)) {
                    String str = (String) this.u.get(Integer.valueOf(d5Var.getId()));
                    if (str != null) {
                        arrayList2.add(str);
                    }
                } else {
                    aa3 aa3VarF = this.i.f((String) this.u.get(Integer.valueOf(d5Var.getId())));
                    if (aa3VarF == null) {
                        aa3VarF = new aa3(UUID.randomUUID().toString());
                        this.u.put(Integer.valueOf(d5Var.getId()), aa3VarF.d());
                    }
                    if (aa3VarF.e() < d5Var.h()) {
                        map.put(aa3VarF.d(), d5Var.b());
                    }
                    aa3VarF.n(url);
                    aa3VarF.m(d5Var.getTitle());
                    aa3VarF.j((d5Var.d() ? 4 : 0) | (!T1() ? 1 : 0) | 2);
                    arrayList.add(aa3VarF);
                }
            }
            l7.b(new Runnable() { // from class: gt
                @Override // java.lang.Runnable
                public final void run() {
                    qt.X(this.c, arrayList2, arrayList, map, jUptimeMillis);
                }
            });
        }
    }

    public int L0(String str) {
        g03 g03VarG = this.e.g(sj3.a.f(str));
        return (g03VarG == null || !g03VarG.s() || g03VarG.h() == 0) ? this.b.f2().f() : g03VarG.h();
    }

    public iw1 L1(final String str, final boolean z) {
        return iw1.x(new Callable() { // from class: ws
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return qt.s(this.c, str, z);
            }
        }).I(j4.b()).E(j4.b());
    }

    public final String M0(Intent intent) {
        Uri referrer;
        if (intent == null || !intent.hasExtra("mark.via.REFERER")) {
            referrer = null;
        } else {
            try {
                referrer = Build.VERSION.SDK_INT >= 33 ? (Uri) intent.getParcelableExtra("mark.via.REFERER", Uri.class) : (Uri) intent.getParcelableExtra("mark.via.REFERER");
            } catch (Exception e) {
                he3.j(e);
                referrer = null;
            }
        }
        if (referrer == null && Build.VERSION.SDK_INT >= 22) {
            referrer = s20.a(this.a.F()).getReferrer();
        }
        if (referrer == null) {
            return null;
        }
        return referrer.getHost();
    }

    public void M1() {
        f5 f5VarO = H0() != null ? H0().o() : null;
        if (sj3.a.m(f5VarO == null ? null : f5VarO.getUrl())) {
            this.a.U(dc2.sb, mb2.r2);
        } else {
            this.a.g0(f53.n(f5VarO != null ? f5VarO.getTitle() : null, UUID.randomUUID().toString().toUpperCase(Locale.ROOT)));
        }
    }

    public List N0() {
        return this.a.c();
    }

    public void N1(String str, int i) {
        if (str == null || str.isEmpty()) {
            return;
        }
        String strF = sj3.a.f(str);
        xt1 xt1VarJ = this.e.j(strF);
        xt1VarJ.P(true);
        if (i == this.b.B0()) {
            i = 0;
        }
        xt1VarJ.Z(i);
        boolean zR = xt1VarJ.r();
        o03 o03Var = this.e;
        if (zR) {
            o03Var.b(strF);
        } else {
            o03Var.e(strF, xt1VarJ);
        }
    }

    public int O0() {
        return this.a.i();
    }

    public void O1(boolean z) {
        he3.a("BrowserPresenter::setupTabs", new Object[0]);
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        ((ax1) V0(z).I(tk2.c()).E(j4.b()).N(ji2.c(K0()))).c(new l20() { // from class: mr
            @Override // defpackage.l20
            public final void accept(Object obj) {
                qt.b0(this.c, (fa3) obj);
            }
        }, new c73(), new h1() { // from class: nr
            @Override // defpackage.h1
            public final void run() {
                qt.v(this.a, jElapsedRealtime);
            }
        });
    }

    public int P0(String str) {
        g03 g03VarG = this.e.g(sj3.a.f(str));
        if (g03VarG == null || !g03VarG.s()) {
            return 0;
        }
        return g03VarG.i(0);
    }

    public void P1() {
        d5 d5VarH0 = H0();
        String url = d5VarH0 == null ? null : d5VarH0.getUrl();
        if (d5VarH0 == null || TextUtils.isEmpty(url) || sj3.a.m(url)) {
            url = gx.f() ? "https://play.google.com/store/apps/details?id=mark.via.gp" : "https://sj.qq.com/appdetail/mark.via";
        } else {
            String title = d5VarH0.getTitle();
            if (title != null && !title.isEmpty()) {
                url = title + "\n" + url;
            }
        }
        rh1.k(this.a.F(), url);
    }

    public void Q0() {
        String str = this.w;
        if (str == null || str.isEmpty()) {
            return;
        }
        String str2 = this.w;
        C1(new String[]{str2}, str2);
        this.v++;
        this.w = null;
    }

    public boolean Q1(String str) {
        return !this.c.v(str, null);
    }

    public void R0() {
        final d5 d5VarH0 = H0();
        if (d5VarH0 == null || to3.m(this.a.F(), d5VarH0.getUrl())) {
            return;
        }
        ((ax1) iw1.x(new mt(this)).C(new n71() { // from class: kr
            @Override // defpackage.n71
            public final Object apply(Object obj) {
                return ((fa3) obj).getUrl();
            }
        }).I(tk2.c()).E(j4.b()).N(ji2.c(K0()))).a(new l20() { // from class: lr
            @Override // defpackage.l20
            public final void accept(Object obj) {
                d5VarH0.u((String) obj);
            }
        }, new c73());
    }

    public final boolean R1(WebResourceRequest webResourceRequest, String str, String str2) {
        if (str == null) {
            return false;
        }
        sj3 sj3Var = sj3.a;
        if (sj3Var.m(str) || sj3Var.m(str2) || !X0(str2)) {
            return false;
        }
        ae aeVar = this.c;
        boolean zU = webResourceRequest != null ? aeVar.u(webResourceRequest, str2) : aeVar.v(str, str2);
        if (zU) {
            this.j++;
            this.k += uu.C(str);
        }
        return zU;
    }

    public boolean S0() {
        String str = this.w;
        return (str == null || str.isEmpty()) ? false : true;
    }

    public boolean S1(String str, String str2) {
        return this.c.w(f53.m(str), f53.m(str2));
    }

    public boolean T0(String str) {
        g03 g03VarG = this.e.g(sj3.a.f(str));
        return g03VarG != null && g03VarG.s();
    }

    public boolean T1() {
        return !this.b.f2().s();
    }

    public final void U1(ql1 ql1Var) {
        o83 o83VarE = this.f.e(true);
        if (o83VarE == null) {
            return;
        }
        Context contextF = this.a.F();
        if (this.s.g(contextF, ql1Var, this.f, o83VarE, true)) {
            return;
        }
        for (a83 a83Var : o83VarE.f()) {
            String strA = a83Var.a(contextF);
            if (a83Var.d()) {
                this.a.u(strA, mb2.r2);
            }
            he3.a("sync data error: %s", strA);
        }
    }

    public final iw1 V0(boolean z) {
        return E1(z).e(W0(this.a.f0().getIntent())).l(new h1() { // from class: yr
            @Override // defpackage.h1
            public final void run() {
                this.a.m0();
            }
        }).J(iw1.x(new mt(this)));
    }

    public void V1(int i) {
        this.a.j(i);
    }

    public final pr1 W0(final Intent intent) {
        return pr1.i(new Callable() { // from class: wr
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return qt.l(this.c, intent);
            }
        }).k(new n71() { // from class: xr
            @Override // defpackage.n71
            public final Object apply(Object obj) {
                return qt.e(this.c, (String) obj);
            }
        });
    }

    public void W1() {
        z73 z73VarA = this.f.a();
        if (z73VarA == null || !z73VarA.g() || this.s.h() || z73VarA.e() == null || z73VarA.e().a()) {
            return;
        }
        this.f.c(SyncingManager.Mode.AUTO);
    }

    public boolean X0(String str) {
        if (p13.a.a(str)) {
            return false;
        }
        String strF = sj3.a.f(str);
        boolean zG = this.b.f2().g();
        g03 g03VarG = this.e.g(strF);
        return (g03VarG == null || !g03VarG.s()) ? zG : g03VarG.l(zG);
    }

    public void X1() {
        if ((gx.d() || m6.f()) && this.b.C1() != -1) {
            Z1();
        } else {
            Y1();
        }
    }

    public boolean Y0(String str) {
        boolean zK = this.b.f2().k();
        g03 g03VarG = this.e.g(sj3.a.f(str));
        return (g03VarG == null || !g03VarG.s()) ? zK : g03VarG.n(zK);
    }

    public void Y1() {
        d5 d5VarH0 = H0();
        if (d5VarH0 == null || !sj3.a.u(d5VarH0.getUrl())) {
            this.a.U(dc2.sb, mb2.r2);
            return;
        }
        rf3.a.j(new n4(d5VarH0.o()), ro1.g(), this.a.W());
        this.a.U(dc2.gg, mb2.i2);
    }

    public boolean Z0(String str) {
        g03 g03VarG = this.e.g(sj3.a.f(str));
        boolean zL = this.b.f2().l();
        return (g03VarG == null || !g03VarG.s()) ? zL : g03VarG.p(zL);
    }

    public void Z1() {
        d5 d5VarH0 = H0();
        if (d5VarH0 == null || !sj3.a.u(d5VarH0.getUrl())) {
            this.a.U(dc2.sb, mb2.r2);
            return;
        }
        rf3.a.k(new n4(d5VarH0.o()), ro1.g(), this.a.W());
        this.a.U(dc2.gg, mb2.i2);
    }

    public boolean a1(String str) {
        boolean zT = this.b.f2().t();
        g03 g03VarG = this.e.g(sj3.a.f(str));
        return (g03VarG == null || !g03VarG.s()) ? zT : g03VarG.z(zT);
    }

    public final void a2() {
        int i = this.j;
        if (i > 0) {
            this.b.C2(i);
            this.b.x2(this.k);
            this.j = 0;
            this.k = 0;
        }
    }

    public final boolean b1(String str) {
        return str == null || str.isEmpty() || to3.k(this.a.F(), str) || sj3.a.j(str);
    }

    public final void b2() {
        if (this.b.C1() == -999) {
            this.b.r(this.d.v().b(rw2.k(this.a.F().getString(dc2.A), this.b.K())));
        }
    }

    public void c1(fa3 fa3Var, boolean z, int i) {
        r0();
        x0(fa3Var, z, i);
    }

    public final void c2() {
        if (this.b.h0() == -999) {
            this.b.D(this.d.v().b(rw2.m(this.a.F().getString(dc2.A), this.b.H(null))));
        }
    }

    public void d1(String str, final boolean z, final int i) {
        if (str == null) {
            ((ax1) iw1.x(new mt(this)).I(tk2.c()).E(j4.b()).N(ji2.c(K0()))).a(new l20() { // from class: nt
                @Override // defpackage.l20
                public final void accept(Object obj) {
                    this.c.x0((fa3) obj, z, i);
                }
            }, new c73());
        } else {
            r0();
            x0(new qi3(str), z, i);
        }
    }

    public final void d2(Intent intent) {
        final boolean z = !"mark.via".equals(M0(intent)) && uu.L(intent);
        A0(new Runnable() { // from class: ys
            @Override // java.lang.Runnable
            public final void run() {
                this.c.l = z;
            }
        });
    }

    public void e1(String str, boolean z) {
        d1(str, z, I0() + 1);
    }

    public void e2() {
        this.r = cw0.a.f(this.b.V0());
    }

    public void f1(String str, boolean z) {
        d1(str, z, O0());
    }

    public void f2() {
        List<aa3> listD = this.i.d(true);
        if (listD.isEmpty()) {
            return;
        }
        for (aa3 aa3Var : listD) {
            if ((aa3Var.c() & 1) == 1) {
                this.i.b(aa3Var.d());
            } else {
                aa3Var.j(aa3Var.c() & (-7));
                this.i.a(aa3Var);
            }
        }
    }

    public void g0(String str, String str2) {
        h0(FilterUtils.A(str, str2));
    }

    public void g1(String str, boolean z) {
        String strF = sj3.a.f(str);
        xt1 xt1VarJ = this.e.j(strF);
        xt1VarJ.P(true);
        xt1VarJ.U(true);
        this.e.h(strF, new ec3(xt1VarJ));
        d1(str, z, I0() + 1);
        this.e.l(strF);
    }

    public void g2() {
        d5 d5VarH0 = H0();
        if (d5VarH0 != null) {
            String url = d5VarH0.getUrl();
            if (!TextUtils.isEmpty(url)) {
                e1("view-source:" + url, true);
                return;
            }
        }
        this.a.U(dc2.sb, mb2.r2);
    }

    public final void h0(final String str) {
        l7.b(new Runnable() { // from class: rs
            @Override // java.lang.Runnable
            public final void run() {
                this.c.c.a(str);
            }
        });
    }

    public void h1() {
        j1(false, false);
    }

    public void i0(String str) {
        h0(FilterUtils.B(str, true));
    }

    public void i1(boolean z) {
        j1(z, false);
    }

    public void j0(String str) {
        h0(FilterUtils.B(str, false));
    }

    public void j1(boolean z, boolean z2) {
        f5 f5VarO;
        if (H0() == null) {
            return;
        }
        this.b.p2();
        for (d5 d5Var : N0()) {
            if (d5Var != null && (f5VarO = d5Var.o()) != null) {
                String url = f5VarO.getUrl();
                if (z) {
                    f5VarO.setTag(ac.e, null);
                }
                d5Var.s();
                if (z2 && f5VarO.getProgress() >= 100 && !TextUtils.isEmpty(url) && !sj3.a.m(url)) {
                    StringBuilder sb = new StringBuilder("javascript:");
                    sb.append((this.b.e() && this.b.t1()) ? "(function(){if(!document.getElementById('via_inject_css_night')){var css=document.createElement('style');css.id='via_inject_css_night';css.type='text/css';css.rel=\"stylesheet\";var textNode=document.createTextNode('html{background-color:#000!important}*{color:#999!important;box-shadow:none!important;background-color:transparent!important;border-color:#444!important;border-top-color:#444!important;border-bottom-color:#444!important;border-left-color:#444!important;border-right-color:#444!important}body{background-color:transparent!important}:after,:before{background-color:transparent!important;border-color:#444!important}a,a *{color:#409B9B!important;text-decoration:none!important}.link:hover,.link:hover *,[role=button]:hover *,[role=link]:hover,[role=link]:hover *,[role=menuitem]:hover,[role=menuitem]:hover *,a:hover,a:hover *,a:visited:hover,a:visited:hover *,div[onclick]:hover,span[onclick]:hover{color:#F0F0F0!important}a:visited,a:visited *{color:#607069!important}.selected,.selected *,[href=\"#\"],a.active,a.active *,a.highlight,a.highlight *{color:#DDD!important;font-weight:700!important}[class*=header],[class*=header] td,[class*=headline],[id*=header],[id*=headline],h1,h1 *,h2,h2 *,h3,h3 *,h4,h5,h6,strong{color:#DDD!important}[class*=alert],[class*=error],code,div[onclick],span[onclick]{color:#900!important}::-moz-selection{background-color:#377!important;color:#000!important}::selection{background-color:#377!important;color:#000!important}:focus{outline:0!important}div[role=navigation],div[style=\"display: block;\"]{background-color:rgba(0,0,0,.5)!important}table{background-color:rgba(40,30,30,.6)!important;border-radius:6px!important}table>tbody>tr:nth-child(even),table>tbody>tr>td:nth-child(even){background-color:rgba(0,0,0,.2)!important}#ghostery-purple-bubble,#translator-popup,.hovercard,.menu,.tooltip,.vbmenu_popup,[class*=dropdown],[class*=nav] ul,[class*=popup],[class=title],[id*=Menu],[id*=menu],[id*=nav] ul,a[id*=ghosteryfirefox],a[onclick][style*=display],div[role=dialog],div[role=menu],div[style*=\"position:\"][style*=\"left:\"][style*=visible],div[style*=\"z-index:\"][style*=\"left:\"][style*=visible],div[style*=\"-moz-user-select\"],embed,iframe,label [onclick],nav,nav ul,span[class*=script] div,ul[class*=menu],ul[style*=\"display:\"],ul[style*=\"visibility:\"] ul{background-color:rgba(5,5,5,.9)!important;border-radius:5px;box-shadow:1px 1px 5px #000!important}#footer,#header,footer,header{background-color:rgba(19,19,19,.9)!important;box-shadow:0 0 5px #000!important}body>#dialog,body>.xenOverlay{background-color:rgba(19,19,19,.96)!important;background-clip:padding-box!important;box-shadow:0 0 15px #000,inset 0 0 0 1px rgba(200,200,200,.5),inset 0 0 5px #111!important}[id*=lightbox],[id*=overlay],blockquote{background-color:rgba(35,35,35,.9)!important;border-radius:5px}.Message code,dl,pre{background-color:rgba(5,5,5,.5)!important}.install[onclick],[role=button],a.BigButton,a.TabLink,a.button,a.submit,button,input,select{-moz-appearance:none!important;-webkit-appearance:none!important;transition:border-color .3s!important;background-color:#060606!important;color:#BBB!important;box-shadow:0 0 2px rgba(0,0,0,.9)!important}a[class*=button]:not(:empty),a[href=\"javascript:;\"],a[id*=Button]:not(:empty),a[id*=button]:not(:empty),div[class*=button][onclick]{transition:border-color .3s!important;background-color:#060606!important;color:#BBB!important;border-color:#333!important;box-shadow:0 0 2px rgba(0,0,0,.9)!important}a[class*=button]:not(:empty):hover,a[href=\"javascript:;\"]:hover,a[id*=Button]:not(:empty):hover,a[id*=button]:hover,div[class*=button][onclick]:hover{background-color:#151515!important;color:#FFF!important}a.button *,a.submit *,button *,input *,select *{color:#BBB!important}[role=button]:hover,a.BigButton:hover,a.TabLink:hover,a.button:hover,a.submit:hover,button:hover,input:hover,input[type=button]:hover,select:hover{border-top-color:#555!important;border-bottom-color:#555!important;border-left-color:#555!important;border-right-color:#555!important}input:focus,select:focus{box-shadow:0 0 5px #077!important}input :hover *{color:#F0F0F0!important}button[disabled],button[disabled]:focus,button[disabled]:hover,input[disabled],input[disabled]:focus,input[disabled]:hover,select[disabled],select[disabled]:focus,select[disabled]:hover{opacity:.5!important;border-color:#333!important}input[type=checkbox]{border-radius:1px!important}input[type=radio],input[type=radio]:focus{border-radius:100%!important}input[type=checkbox],input[type=radio]{min-width:12px;min-height:12px}input[type=checkbox]:checked,input[type=radio]:checked{border-color:#077!important;box-shadow:0 0 5px #077!important}select{padding-right:15px!important;background-color:#060606!important;transition:border-color .3s,background-position .3s!important}.Active .TabLink,a.BigButton:active,a.TabLink:active,a.button:active,a.submit:active,a[class*=button]:not(:empty):active,button:active,input[type=button]:active,input[type=submit]:active{background-color:#292929!important;color:#FFF!important}textarea{-moz-appearance:none!important;-webkit-appearance:none!important;background-color:rgba(0,0,0,.3)!important;border-radius:3px!important;box-shadow:inset 0 0 8px #000!important;transition:border-color,background,.3s!important}textarea,textarea *{color:#C8C8C8!important}textarea:focus:hover,textarea:hover{border-color:#333!important}textarea:focus{background-color:rgba(0,0,0,.5)!important;border-color:#222!important}textarea:focus,textarea:focus>*{box-shadow:none!important}optgroup,option{-moz-appearance:none!important;-webkit-appearance:none!important;background-color:0 0!important;color:#666!important}optgroup{background-color:#222!important;color:#DDD!important}option:checked,option:focus,option:not([disabled]):hover{background-color:linear-gradient(#333,#292929)!important;color:#DDD!important}img{opacity:.7!important;transition:opacity .2s}#mpiv-popup,a:hover img,img:hover{opacity:1!important}.read-whole-mask .exp-mask,.se-head-tabcover,.wgt-exp-content .exp-img-mask{background-image:none!important}.s_card{background:0 0!important}');css.appendChild(textNode);(document.head||document.documentElement).appendChild(css);};})();" : "(function(){if(document.getElementById(\"via_inject_css_night\")){var e=document.getElementById(\"via_inject_css_night\");e.parentNode.removeChild(e)}})();");
                    f5VarO.loadUrl(sb.toString());
                }
            }
        }
        xh3.e().o(false);
    }

    public void k0(String str) {
        if (this.b.f2().s() || (this.b.O1() & 32) == 0) {
            return;
        }
        this.h.e(str);
    }

    public void k1(final ql1 ql1Var) {
        U1(ql1Var);
        ((ax1) this.f.b().G(1L).N(ji2.b(ql1Var, Lifecycle.Event.ON_PAUSE))).a(new l20() { // from class: jr
            @Override // defpackage.l20
            public final void accept(Object obj) {
                qt.b(this.c, ql1Var, (Boolean) obj);
            }
        }, new qx2());
    }

    public void l0(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        this.q.add(str);
    }

    public final void m0() {
        int iC = this.b.C();
        wg2.a().b(iC == 0);
        if (20261222 <= iC) {
            return;
        }
        xh3.e().j(true);
        c2();
        b2();
        this.b.z1(20261222);
    }

    public void m1() {
        this.l = false;
        this.b.j2(xh3.e().a());
        a2();
    }

    public void n0(final String str, int i, boolean z) {
        aa3 aa3VarF;
        if (str == null || str.isEmpty() || (aa3VarF = this.i.f(str)) == null) {
            return;
        }
        if (i < 0) {
            this.u.remove(Integer.valueOf(i));
            l7.b(new Runnable() { // from class: rr
                @Override // java.lang.Runnable
                public final void run() {
                    this.c.i.b(str);
                }
            });
            return;
        }
        int iC = aa3VarF.c() & (-8);
        int i2 = iC | 2;
        if (!T1()) {
            i2 = iC | 3;
        }
        if (z) {
            i2 |= 4;
        }
        aa3VarF.j(i2);
        aa3VarF.l(System.currentTimeMillis());
        this.i.a(aa3VarF);
        this.u.put(Integer.valueOf(i), str);
    }

    public void n1(Intent intent) {
        ((as1) W0(intent).o(tk2.c()).l(j4.b()).q(ji2.b(this.a.f0(), Lifecycle.Event.ON_DESTROY))).a(new l20() { // from class: vr
            @Override // defpackage.l20
            public final void accept(Object obj) {
                qt.A(this.c, (fa3) obj);
            }
        }, new qx2());
    }

    public void o0() {
        if (this.b.k1() < 2) {
            ((as1) nz2.k(new Callable() { // from class: or
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return qt.g(this.c);
                }
            }).i(new g82() { // from class: pr
                @Override // defpackage.g82
                public final boolean test(Object obj) {
                    return qt.a0((Integer) obj);
                }
            }).o(tk2.c()).l(j4.b()).q(ji2.c(K0()))).a(new l20() { // from class: qr
                @Override // defpackage.l20
                public final void accept(Object obj) {
                    this.c.b.I0(2);
                }
            }, new qx2());
        }
    }

    public void o1() {
        d5 d5VarH0 = H0();
        if (d5VarH0 != null && !to3.k(this.a.F(), d5VarH0.getUrl())) {
            this.m = d5VarH0.getId();
        }
        if (C0(this.m) == -1 || !fu1.c().f(this.m)) {
            this.a.U(dc2.J8, 0);
        } else {
            p1(6, null);
        }
    }

    public void p0() {
        he3.a("Check for update", new Object[0]);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o21(this.b, this.c));
        arrayList.add(new qr2(this.b, kb3.c().b()));
        ((ax1) new kh2(arrayList).b().I(tk2.c()).N(ji2.c(K0()))).c(new l20() { // from class: ot
            @Override // defpackage.l20
            public final void accept(Object obj) {
                he3.a("Update result: %s", (wh3) obj);
            }
        }, new qx2(), new h1() { // from class: pt
            @Override // defpackage.h1
            public final void run() {
                he3.a("Update completed", new Object[0]);
            }
        });
    }

    public void p1(final int i, final String str) {
        ((c03) nz2.l(Integer.valueOf(i)).m(new n71() { // from class: bs
            @Override // defpackage.n71
            public final Object apply(Object obj) {
                return qt.T(this.c, str, (Integer) obj);
            }
        }).n(j4.b()).r(tk2.c()).t(ji2.c(K0()))).b(new l20() { // from class: cs
            @Override // defpackage.l20
            public final void accept(Object obj) {
                qt.L(this.c, i, (String) obj);
            }
        });
    }

    public void q0() {
        wb0.d(this.a.F(), this.b, null, this.i, this.d);
    }

    public void q1() {
        d5 d5VarH0 = H0();
        if (d5VarH0 != null && p13.a.c(d5VarH0.getUrl())) {
            this.a.U(dc2.kd, mb2.r2);
            return;
        }
        if (d5VarH0 != null && !to3.k(this.a.F(), d5VarH0.getUrl())) {
            this.m = d5VarH0.getId();
        }
        int iC0 = C0(this.m);
        if (d5VarH0 != null) {
            he3.a("log id: %d, resource id: %d, has resource: %s", Integer.valueOf(d5VarH0.getId()), Integer.valueOf(d5VarH0.o().getId()), Boolean.valueOf(fu1.c().g(this.m)));
        }
        if (iC0 != -1 && fu1.c().g(this.m)) {
            p1(10, null);
            return;
        }
        this.a.u(this.a.F().getString(dc2.L8) + this.a.F().getString(dc2.Cb), mb2.F1);
    }

    public void r0() {
        this.w = null;
        this.v++;
    }

    public void r1() {
        d5 d5VarH0 = H0();
        if (d5VarH0 == null || !p13.a.c(d5VarH0.getUrl())) {
            if (d5VarH0 == null || !fu1.c().g(d5VarH0.getId())) {
                this.a.Y(new String[0], null);
                return;
            }
            List listD = fu1.c().d(d5VarH0.getId(), true, Integer.MAX_VALUE);
            String[] strArr = new String[listD.size()];
            for (int i = 0; i < listD.size(); i++) {
                strArr[i] = ((hp1) listD.get(i)).c();
            }
            this.a.Y(strArr, d5VarH0.getTitle());
        }
    }

    public void s0() {
        if (C0(this.m) != -1) {
            fu1.c().b(this.m);
            u1();
        }
    }

    public void s1(String str) {
        f5 f5VarO;
        d5 d5VarH0 = H0();
        if (d5VarH0 == null || (f5VarO = d5VarH0.o()) == null) {
            return;
        }
        f5VarO.setTag(ac.e, null);
        d5VarH0.s();
        f5VarO.reload();
    }

    public final boolean t0(String str) {
        return this.c.b(str);
    }

    public void t1() {
        Iterator it = N0().iterator();
        while (it.hasNext()) {
            if (to3.i(this.a.F(), ((d5) it.next()).getUrl())) {
                v1();
                return;
            }
        }
    }

    public boolean u0(String str) {
        return t0(FilterUtils.B(str, true));
    }

    public void u1() {
        d5 d5VarH0 = H0();
        if (d5VarH0 == null || !to3.i(this.a.F(), d5VarH0.getUrl())) {
            return;
        }
        v1();
    }

    public boolean v0(String str) {
        return t0(FilterUtils.B(str, false));
    }

    public final void v1() {
        xh3 xh3VarE = xh3.e();
        if (xh3VarE.g() || xh3VarE.f()) {
            ((c03) nz2.k(new Callable() { // from class: fr
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return ed1.f(this.c.a.F());
                }
            }).r(tk2.c()).n(j4.b()).t(ji2.c(K0()))).a(new l20() { // from class: gr
                @Override // defpackage.l20
                public final void accept(Object obj) {
                    qt.R(this.c, (String) obj);
                }
            }, new qx2());
        }
    }

    public final void w0(fa3 fa3Var, boolean z) {
        x0(fa3Var, z, O0());
    }

    public final void w1(final String str) {
        l7.b(new Runnable() { // from class: et
            @Override // java.lang.Runnable
            public final void run() {
                this.c.c.o(str);
            }
        });
    }

    public final void x0(fa3 fa3Var, boolean z, int i) {
        this.a.h(fa3Var, i, z);
    }

    public void x1(String str) {
        w1(FilterUtils.B(str, true));
    }

    public void y0() {
        z0(I0());
    }

    public void y1(String str) {
        w1(FilterUtils.B(str, false));
    }

    public void z0(int i) {
        he3.a("is intent request: %s", Boolean.valueOf(this.l));
        int iO0 = O0();
        boolean z = this.l && (i == I0()) && H0() != null && !to3.k(this.a.F(), H0().getUrl()) && iO0 <= 1;
        this.a.b(i);
        this.l = false;
        he3.a("delete tab at %d", Integer.valueOf(i));
        if (!z) {
            if (iO0 == 1) {
                d1(null, true, 0);
            }
        } else {
            int i2 = this.a.i();
            vu vuVar = this.a;
            if (i2 > 0) {
                ((Activity) vuVar.F()).moveTaskToBack(true);
            } else {
                ((Activity) vuVar.F()).finish();
            }
        }
    }

    public void z1(final WebView webView, String str) {
        iw1 iw1VarM;
        wj0 wj0Var = this.t;
        if (wj0Var != null) {
            if (!wj0Var.isDisposed()) {
                this.t.dispose();
            }
            this.t = null;
        }
        int iO1 = this.b.O1();
        if (iO1 == 0) {
            return;
        }
        if (str == null || str.isEmpty()) {
            iw1VarM = this.h.m(str, iO1);
        } else {
            this.h.s(this.b.S());
            iw1VarM = this.h.p(str, iO1);
        }
        this.t = ((ax1) iw1VarM.I(tk2.c()).E(j4.b()).N(ji2.c(K0()))).a(new l20() { // from class: ss
            @Override // defpackage.l20
            public final void accept(Object obj) {
                qt.G(this.c, webView, (List) obj);
            }
        }, new qx2());
    }

    public void U0() {
    }

    public void l1() {
    }
}
