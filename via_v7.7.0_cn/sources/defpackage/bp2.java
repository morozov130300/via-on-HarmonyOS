package defpackage;

import android.net.Uri;
import androidx.lifecycle.LiveData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import mark.via.common.rx.AutoDisposeViewModel;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class bp2 extends AutoDisposeViewModel {
    public final tl2 f;
    public String g = null;
    public final wt1 h;
    public LiveData i;
    public final wt1 j;
    public LiveData k;
    public final wt1 l;
    public LiveData m;
    public final xz2 n;
    public LiveData o;
    public final wt1 p;
    public LiveData q;
    public final wt1 r;

    public bp2() {
        wt1 wt1Var = new wt1();
        this.h = wt1Var;
        this.i = wt1Var;
        wt1 wt1Var2 = new wt1();
        this.j = wt1Var2;
        this.k = wt1Var2;
        wt1 wt1Var3 = new wt1();
        this.l = wt1Var3;
        this.m = wt1Var3;
        xz2 xz2Var = new xz2();
        this.n = xz2Var;
        this.o = xz2Var;
        wt1 wt1Var4 = new wt1();
        this.p = wt1Var4;
        this.q = wt1Var4;
        this.r = new wt1();
        this.f = kb3.c().b();
    }

    public static /* synthetic */ List l(bp2 bp2Var, String str) {
        List listG = bp2Var.f.G(str);
        return listG == null ? new ArrayList() : listG;
    }

    public static /* synthetic */ HashMap n(String str) throws JSONException {
        HashMap map = new HashMap();
        JSONObject jSONObject = new JSONObject(str);
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArray = jSONObject.getJSONArray(next);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                arrayList.add(jSONArray.getString(i));
            }
            if (!arrayList.isEmpty()) {
                Collections.sort(arrayList);
                map.put(next, arrayList);
            }
        }
        return map;
    }

    public void A(final String str) {
        ((c03) nz2.k(new Callable() { // from class: yo2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return bp2.n(str);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.c(this))).a(new l20() { // from class: zo2
            @Override // defpackage.l20
            public final void accept(Object obj) {
                this.c.r.m((HashMap) obj);
            }
        }, new qx2());
    }

    public void B(tq2 tq2Var, boolean z) {
        if (tq2Var == null) {
            return;
        }
        tq2Var.n(z);
        this.f.l(tq2Var.e(), tq2Var.j());
    }

    public void C(String str) {
        this.g = str;
        w(str);
    }

    public void o() {
        tq2 tq2Var = (tq2) this.m.e();
        if (tq2Var == null) {
            return;
        }
        tq2Var.n(!tq2Var.j());
        this.p.m(Boolean.valueOf(tq2Var.j()));
        this.f.l(tq2Var.e(), tq2Var.j());
    }

    public boolean p() {
        Uri uri;
        String encodedAuthority;
        int iR = r();
        if (iR <= 0 || !sj3.a.u(this.g) || (encodedAuthority = (uri = Uri.parse(this.g)).getEncodedAuthority()) == null || encodedAuthority.isEmpty()) {
            return false;
        }
        String strSubstring = encodedAuthority.substring(encodedAuthority.lastIndexOf(64) + 1);
        if (strSubstring.isEmpty()) {
            return false;
        }
        String str = uri.getScheme() + "://" + strSubstring + "/*";
        ir2 ir2VarO = this.f.o(iR);
        if (ir2VarO == null) {
            ir2VarO = new ir2();
        }
        List listB = jt1.b(ir2VarO.b(), ir2VarO.c());
        if (listB.contains(str)) {
            return true;
        }
        listB.add(str);
        ir2VarO.h(jt1.d(listB));
        return this.f.q(iR, ir2VarO);
    }

    public LiveData q() {
        return this.r;
    }

    public int r() {
        if (this.m.e() == null) {
            return 0;
        }
        return ((tq2) this.m.e()).e();
    }

    public String s() {
        return this.f.A(r());
    }

    public List t() {
        Map map;
        String strA = this.f.A(r());
        if (strA == null || (map = (Map) this.r.e()) == null) {
            return null;
        }
        return (List) map.get(strA);
    }

    public tq2 u() {
        return (tq2) this.m.e();
    }

    public String v() {
        return this.g;
    }

    public void w(final String str) {
        c03 c03Var = (c03) nz2.k(new Callable() { // from class: ap2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return bp2.l(this.c, str);
            }
        }).t(ji2.c(this));
        wt1 wt1Var = this.j;
        Objects.requireNonNull(wt1Var);
        c03Var.a(new gq0(wt1Var), new c73());
    }

    public void x(jc3 jc3Var) {
        this.n.m(jc3Var);
    }

    public void y(tq2 tq2Var) {
        this.l.m(tq2Var);
    }

    public void z(int i) {
        this.h.m(Integer.valueOf(i));
    }
}
