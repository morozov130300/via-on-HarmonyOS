package defpackage;

import android.webkit.WebResourceRequest;
import com.tuyafeng.blocker.utils.FilterUtils;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class if0 implements z11 {
    public final a21 a;
    public final vt1 b;
    public final d21 c;
    public final int e;
    public iv0 f;
    public boolean h;
    public final Object d = new Object();
    public String i = null;
    public String j = null;
    public bh2 g = new cb1();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements FilterUtils.b {
        public final /* synthetic */ cb1 a;
        public final /* synthetic */ iv0 b;

        public a(cb1 cb1Var, iv0 iv0Var) {
            this.a = cb1Var;
            this.b = iv0Var;
        }

        @Override // com.tuyafeng.blocker.utils.FilterUtils.b
        public void a(String str) {
            if (this.a.h(str)) {
                return;
            }
            if0.this.r(FilterUtils.w(str), this.a, this.b);
        }
    }

    public if0(a21 a21Var, vt1 vt1Var, d21 d21Var, boolean z, int i) {
        this.a = a21Var;
        this.b = vt1Var;
        this.c = d21Var;
        this.h = z;
        this.e = i;
        this.f = new bb1(i);
    }

    @Override // defpackage.z11
    public synchronized boolean a(List list) {
        return this.c.a(list);
    }

    @Override // defpackage.z11
    public ah2 b(String str, int i, String str2) {
        ah2 ah2VarB;
        if (str.isEmpty()) {
            return null;
        }
        synchronized (this.d) {
            ah2VarB = this.g.b(str, i, str2);
        }
        return ah2VarB;
    }

    @Override // defpackage.z11
    public synchronized boolean c(String str) {
        x11 x11VarC = this.b.c(str);
        if (x11VarC == null) {
            return false;
        }
        synchronized (this.d) {
            try {
                if (x11VarC instanceof ah2) {
                    this.g.c((ah2) x11VarC);
                } else if (x11VarC instanceof hv0) {
                    this.f.e((hv0) x11VarC);
                }
                this.i = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    @Override // defpackage.z11
    public synchronized boolean d(String str) {
        x11 x11VarD;
        x11VarD = this.b.d(str);
        if (x11VarD != null) {
            synchronized (this.d) {
                r(x11VarD, this.g, this.f);
                this.i = null;
            }
        }
        return x11VarD != null;
    }

    @Override // defpackage.z11
    public boolean e() {
        return this.c.e();
    }

    @Override // defpackage.z11
    public synchronized x11 f(String str) {
        return this.b.f(str);
    }

    @Override // defpackage.z11
    public String g(String str) {
        String strJ;
        String strD;
        if (str == null || (strJ = FilterUtils.j(str)) == null || strJ.isEmpty()) {
            return null;
        }
        synchronized (this.d) {
            strD = this.f.d(strJ);
        }
        return strD;
    }

    @Override // defpackage.z11
    public synchronized boolean h(List list) {
        return this.c.b(list);
    }

    @Override // defpackage.z11
    public synchronized List i() {
        return this.c.c();
    }

    @Override // defpackage.z11
    public synchronized boolean j(boolean z) {
        if (this.h == z) {
            return false;
        }
        this.h = z;
        return true;
    }

    @Override // defpackage.z11
    public String k() {
        return this.b.e();
    }

    @Override // defpackage.z11
    public ah2 l(WebResourceRequest webResourceRequest, String str) {
        if (webResourceRequest == null || webResourceRequest.getUrl() == null) {
            return null;
        }
        return b(webResourceRequest.getUrl().toString(), FilterUtils.g(webResourceRequest, str), str);
    }

    @Override // defpackage.z11
    public synchronized boolean m(String str) {
        return this.b.g(str);
    }

    @Override // defpackage.z11
    public synchronized void n() {
        try {
            cb1 cb1Var = new cb1();
            iv0 bb1Var = new bb1(this.e);
            cb1Var.d();
            bb1Var.a();
            s(this.b.a(), cb1Var, bb1Var);
            if (this.h) {
                s(this.a.a(), cb1Var, bb1Var);
            }
            a aVar = new a(cb1Var, bb1Var);
            for (c21 c21Var : this.c.c()) {
                if (c21Var.h()) {
                    FilterUtils.x(c21Var.c(), aVar);
                }
            }
            cb1Var.e();
            bb1Var.c();
            synchronized (this.d) {
                this.g = cb1Var;
                this.f = bb1Var;
                this.i = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.z11
    public synchronized String o() {
        return this.b.b();
    }

    @Override // defpackage.z11
    public ah2 p(String str, String str2) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        return b(str, FilterUtils.h(str, str2), str2);
    }

    public final void r(x11 x11Var, bh2 bh2Var, iv0 iv0Var) {
        if (x11Var instanceof hv0) {
            iv0Var.b((hv0) x11Var);
        } else if (x11Var instanceof ah2) {
            bh2Var.a((ah2) x11Var);
        }
    }

    public final void s(List list, bh2 bh2Var, iv0 iv0Var) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            r((x11) it.next(), bh2Var, iv0Var);
        }
    }
}
