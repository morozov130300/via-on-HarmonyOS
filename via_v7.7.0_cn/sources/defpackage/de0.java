package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslCertificate;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.webkit.URLUtil;
import android.webkit.WebBackForwardList;
import android.webkit.WebHistoryItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class de0 implements d5 {
    public final int a;
    public final Context b;
    public final f5.e c;
    public final g5 e;
    public Bundle h;
    public String i;
    public String j;
    public final List d = new ArrayList();
    public int f = -1;
    public boolean g = false;
    public long k = 0;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements i5.b {

        /* JADX INFO: renamed from: de0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class C0035a extends ek {
            public C0035a(g5 g5Var) {
                super(g5Var);
            }

            @Override // defpackage.ek
            public boolean a(f5 f5Var, qj3 qj3Var) {
                if (de0.this.e.n(f5Var, qj3Var)) {
                    return true;
                }
                boolean zI = de0.this.e.I(f5Var, qj3Var);
                a aVar = a.this;
                if (zI) {
                    de0.this.G(qj3Var, 0);
                    return true;
                }
                de0.this.e.s(f5Var, qj3Var);
                f5Var.q();
                de0.this.J();
                return false;
            }
        }

        public a() {
        }

        @Override // i5.b
        public f5 a() {
            f5 f5Var = de0.this.c == null ? new f5(de0.this.b) : de0.this.c.a(de0.this.b);
            f5Var.setTabId(de0.this.a);
            f5Var.setWebViewClient(new C0035a(de0.this.e));
            f5Var.setWebChromeClient(new zj(de0.this.e));
            de0.this.e.F(f5Var);
            return f5Var;
        }

        @Override // i5.b
        public void b(f5 f5Var, String str) {
            de0.this.e.D(f5Var, str);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class b {
        public final int a;
        public g5 b;
        public fa3 c = null;
        public Context d;
        public f5.e e;

        public b(int i) {
            this.a = i;
        }

        public de0 a() {
            return new de0(this.a, this.d, this.b, this.c, this.e);
        }

        public b b(Context context) {
            this.d = context;
            return this;
        }

        public b c(g5 g5Var) {
            this.b = g5Var;
            return this;
        }

        public b d(fa3 fa3Var) {
            this.c = fa3Var;
            return this;
        }

        public b e(f5.e eVar) {
            this.e = eVar;
            return this;
        }
    }

    public de0(int i, Context context, g5 g5Var, fa3 fa3Var, f5.e eVar) {
        this.h = null;
        this.i = null;
        this.j = null;
        this.a = i;
        this.b = context;
        this.c = eVar;
        this.e = g5Var;
        String url = fa3Var != null ? fa3Var.getUrl() : null;
        if (url == null || url.isEmpty() || !(fa3Var instanceof lv)) {
            if (url != null) {
                H(url);
            }
        } else {
            this.i = url;
            lv lvVar = (lv) fa3Var;
            this.h = lvVar.a();
            this.j = lvVar.b();
        }
    }

    public final void G(qj3 qj3Var, int i) {
        String url;
        String strB = qj3Var.b();
        f5 f5VarO = o();
        if ((i & wm1.a) != 0 || f5VarO == null) {
            url = null;
        } else {
            f5VarO.o();
            url = f5VarO.getUrl();
        }
        J();
        i5 i5VarI = I();
        int size = this.d.size();
        f5 f5VarA = i5VarI.a();
        this.d.add(size, i5VarI);
        if (f5VarO != null) {
            f5VarO.stopLoading();
        }
        if (strB != null) {
            String strTrim = strB.trim();
            if (!strTrim.isEmpty()) {
                f5VarA.setReferer(url);
                if (!strTrim.equals(qj3Var.b())) {
                    qj3Var = new qj3(strTrim, qj3Var.a(), qj3Var.c(), qj3Var.d());
                }
                this.e.s(f5VarA, qj3Var);
                f5VarA.loadUrl(strTrim);
            }
        }
        S(size);
    }

    public final void H(String str) {
        G(new qj3(str, 0, null, false), 0);
    }

    public i5 I() {
        return new i5(j5.b().a(), new a());
    }

    public final void J() {
        int size = this.d.size();
        while (true) {
            size--;
            if (size <= this.f) {
                return;
            }
            ((i5) this.d.get(size)).i();
            this.d.remove(size);
        }
    }

    public final i5 K() {
        int i = this.f;
        if (i < 0 || i >= this.d.size()) {
            return null;
        }
        return (i5) this.d.get(this.f);
    }

    public int L() {
        f5 f5VarO = o();
        if (f5VarO == null) {
            return 100;
        }
        return f5VarO.getProgress();
    }

    public final void M(boolean z) {
        f5 f5VarO = o();
        if (f5VarO == null) {
            return;
        }
        if (!(z && f5VarO.canGoBack()) && (z || !f5VarO.canGoForward())) {
            int i = this.f + (z ? -1 : 1);
            if (i < 0 || i >= this.d.size()) {
                return;
            }
            S(i);
            return;
        }
        WebBackForwardList webBackForwardListCopyBackForwardList = f5VarO.copyBackForwardList();
        WebHistoryItem itemAtIndex = webBackForwardListCopyBackForwardList.getItemAtIndex(webBackForwardListCopyBackForwardList.getCurrentIndex() + (z ? -1 : 1));
        if (itemAtIndex != null) {
            this.e.D(f5VarO, itemAtIndex.getUrl());
        }
        if (z) {
            f5VarO.goBack();
        } else {
            f5VarO.goForward();
        }
    }

    public final void N() {
        if (this.h != null) {
            return;
        }
        if (this.g) {
            P(0, 0);
            return;
        }
        this.j = getTitle();
        this.i = getUrl();
        this.h = b();
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ((i5) it.next()).i();
        }
        this.d.clear();
        this.f = -1;
    }

    public final void O() {
        P(3, 2);
    }

    public final void P(int i, int i2) {
        Q(i, i2, 300000L);
    }

    public final void Q(int i, int i2, long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int size = this.d.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (i3 != this.f) {
                i5 i5Var = (i5) this.d.get(i3);
                int i4 = this.f;
                if ((i3 < i4 - i || i3 > i4 + i2 || (j > 0 && jElapsedRealtime - i5Var.e() > j)) && !i5Var.h()) {
                    i5Var.j();
                }
            }
        }
    }

    public void R(Bundle bundle) {
        Parcelable[] parcelableArray = Build.VERSION.SDK_INT >= 33 ? (Parcelable[]) bundle.getParcelableArray("LIST", Bundle.class) : bundle.getParcelableArray("LIST");
        if (parcelableArray == null || parcelableArray.length == 0) {
            String str = this.i;
            if (str != null) {
                H(str);
                return;
            }
            return;
        }
        this.d.clear();
        int i = bundle.getInt("CUR", -1);
        int size = i;
        for (int i2 = 0; i2 < parcelableArray.length; i2++) {
            if (i2 == i) {
                size = this.d.size();
            }
            if (parcelableArray[i2] != null) {
                i5 i5VarI = I();
                i5VarI.n((Bundle) parcelableArray[i2]);
                this.d.add(i5VarI);
            }
        }
        S(Math.max(0, Math.min(size, this.d.size() - 1)));
    }

    public final void S(int i) {
        int i2 = (i < this.f ? 2 : 4) | (this.g ? 1 : 0);
        i5 i5VarK = K();
        if (i5VarK != null) {
            i5VarK.m(SystemClock.elapsedRealtime());
        }
        f5 f5VarD = i5VarK == null ? null : i5VarK.d();
        if (f5VarD != null) {
            if (f5VarD.getProgress() < 100) {
                f5VarD.stopLoading();
            }
            this.e.E(f5VarD, i2);
            f5VarD.onPause();
        }
        f5 f5VarA = ((i5) this.d.get(i)).a();
        this.f = i;
        f5VarA.onResume();
        O();
        this.e.G(f5VarA, i2);
    }

    @Override // defpackage.d5
    public void a() {
        f5 f5VarO = o();
        if (f5VarO != null) {
            f5VarO.onResume();
        }
        if (this.g) {
            this.e.G(f5VarO, 9);
        }
    }

    @Override // defpackage.d5
    public Bundle b() {
        Bundle bundle = this.h;
        if (bundle != null) {
            return bundle;
        }
        Bundle bundle2 = new Bundle();
        if (o() == null) {
            return bundle2;
        }
        bundle2.putString("TITLE", getTitle());
        bundle2.putString("URL", getUrl());
        int size = this.d.size();
        int iMax = Math.max(0, this.f - 6);
        int iMin = Math.min(this.f + 4, size);
        int i = this.f - iMax;
        Bundle[] bundleArr = new Bundle[iMin - iMax];
        for (int i2 = iMax; i2 < iMin; i2++) {
            bundleArr[i2 - iMax] = ((i5) this.d.get(i2)).f();
        }
        bundle2.putParcelableArray("LIST", bundleArr);
        bundle2.putInt("CUR", i);
        return bundle2;
    }

    @Override // defpackage.d5
    public void c() {
        f5 f5VarO = o();
        if (f5VarO != null) {
            f5VarO.reload();
        }
    }

    @Override // defpackage.d5
    public boolean d() {
        return this.g;
    }

    @Override // defpackage.d5
    public void e() {
        M(true);
    }

    @Override // defpackage.d5
    public void f() {
        i5 i5VarK = K();
        if (i5VarK == null) {
            return;
        }
        i5VarK.m(SystemClock.elapsedRealtime());
        f5 f5VarD = i5VarK.d();
        if (f5VarD == null) {
            return;
        }
        if (this.g) {
            this.e.E(f5VarD, 9);
        }
        f5VarD.onPause();
        O();
    }

    @Override // defpackage.d5
    public void g() {
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ((i5) it.next()).i();
        }
        this.d.clear();
    }

    @Override // defpackage.d5
    public int getId() {
        return this.a;
    }

    @Override // defpackage.d5
    public String getTitle() {
        f5 f5VarO = o();
        return f5VarO == null ? this.j : f5VarO.getTitle();
    }

    @Override // defpackage.d5
    public String getUrl() {
        f5 f5VarO = o();
        return f5VarO == null ? this.i : f5VarO.getUrl();
    }

    @Override // defpackage.d5
    public long h() {
        return this.g ? System.currentTimeMillis() : this.k;
    }

    @Override // defpackage.d5
    public boolean i() {
        if (this.f > 0) {
            return true;
        }
        f5 f5VarO = o();
        return f5VarO != null && f5VarO.canGoBack();
    }

    @Override // defpackage.d5
    public void j() {
        this.k = System.currentTimeMillis();
        f();
        this.g = false;
    }

    @Override // defpackage.d5
    public void k() {
        M(false);
    }

    @Override // defpackage.d5
    public void l(int i) {
        if (i < 0 || i >= this.d.size()) {
            return;
        }
        if (i == 0) {
            N();
            return;
        }
        int i2 = i - 1;
        int iCeil = (int) Math.ceil(((double) i2) / 2.0d);
        P(iCeil, i2 - iCeil);
    }

    @Override // defpackage.d5
    public boolean m() {
        if (this.d.size() > this.f + 1) {
            return true;
        }
        f5 f5VarO = o();
        return f5VarO != null && f5VarO.canGoForward();
    }

    @Override // defpackage.d5
    public void n() {
        f5 f5VarO = o();
        if (f5VarO != null) {
            f5VarO.requestFocus();
        }
    }

    @Override // defpackage.d5
    public f5 o() {
        i5 i5VarK = K();
        if (i5VarK == null) {
            return null;
        }
        return i5VarK.d();
    }

    @Override // defpackage.d5
    public boolean p() {
        return L() < 100;
    }

    @Override // defpackage.d5
    public boolean q(int i) {
        if (i < 0 || i >= this.d.size()) {
            return false;
        }
        int i2 = this.f;
        if (i == i2) {
            return true;
        }
        if (i2 > i) {
            i2--;
            this.f = i2;
        }
        int i3 = i2 + 1;
        this.d.add(i3, (i5) this.d.remove(i));
        S(i3);
        return true;
    }

    @Override // defpackage.d5
    public void r() {
        f5 f5VarO = o();
        if (f5VarO != null) {
            f5VarO.stopLoading();
        }
    }

    @Override // defpackage.d5
    public void s() {
        String url = getUrl();
        f5 f5VarO = o();
        if (f5VarO != null) {
            this.e.F(f5VarO);
            this.e.D(f5VarO, url);
        }
    }

    @Override // defpackage.d5
    public Bitmap t() {
        f5 f5VarO = o();
        if (f5VarO == null) {
            return null;
        }
        return f5VarO.getFavicon();
    }

    @Override // defpackage.d5
    public void u(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        f5 f5VarO = o();
        if (URLUtil.isJavaScriptUrl(str)) {
            if (f5VarO != null) {
                f5VarO.loadUrl(str);
                return;
            }
            return;
        }
        qj3 qj3Var = new qj3(str, 0, null, false);
        if (this.e.n(f5VarO, qj3Var)) {
            return;
        }
        String url = getUrl();
        if (f5VarO == null) {
            G(qj3Var, wm1.a);
            return;
        }
        if (str.equals(url)) {
            this.e.s(f5VarO, qj3Var);
            f5VarO.reload();
        } else {
            if (url != null && !url.isEmpty() && this.e.I(f5VarO, qj3Var)) {
                G(qj3Var, wm1.a);
                return;
            }
            this.e.s(f5VarO, qj3Var);
            f5VarO.loadUrl(str);
            f5VarO.o();
            J();
        }
    }

    @Override // defpackage.d5
    public SslCertificate v() {
        f5 f5VarO = o();
        if (f5VarO == null) {
            return null;
        }
        return f5VarO.getCertificate();
    }

    @Override // defpackage.d5
    public void w() {
        f5 f5VarO = o();
        if (f5VarO == null) {
            return;
        }
        f5VarO.resumeTimers();
    }

    @Override // defpackage.d5
    public void x() {
        f5 f5VarO = o();
        if (f5VarO == null) {
            return;
        }
        f5VarO.pauseTimers();
    }

    @Override // defpackage.d5
    public void y() {
        this.g = true;
        a();
        Bundle bundle = this.h;
        if (bundle != null) {
            R(bundle);
            this.h = null;
            this.i = null;
            this.j = null;
        }
    }

    @Override // defpackage.d5
    public List z() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            arrayList.add(((i5) it.next()).g());
        }
        return arrayList;
    }
}
