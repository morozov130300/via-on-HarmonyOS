package defpackage;

import android.os.Bundle;
import android.webkit.WebBackForwardList;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class i5 {
    public final int a;
    public f5 b;
    public Bundle c = new Bundle();
    public long d = 0;
    public final b e;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements Runnable {
        public final /* synthetic */ WeakReference c;
        public final /* synthetic */ long e;

        public a(WeakReference weakReference, long j) {
            this.c = weakReference;
            this.e = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            f5 f5Var = (f5) this.c.get();
            if (f5Var == null || f5Var.getScrollY() > 1000) {
                return;
            }
            long j = this.e;
            f5Var.scrollTo((int) j, (int) (j >>> 32));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface b {
        f5 a();

        void b(f5 f5Var, String str);
    }

    public i5(int i, b bVar) {
        this.a = i;
        this.e = bVar;
    }

    public f5 a() {
        f5 f5Var = this.b;
        if (f5Var != null) {
            return f5Var;
        }
        f5 f5VarB = b();
        this.b = f5VarB;
        f5VarB.setId(this.a);
        k();
        return this.b;
    }

    public final f5 b() {
        return this.e.a();
    }

    public final void c() {
        f5 f5Var = this.b;
        if (f5Var == null) {
            return;
        }
        vp3.a(f5Var);
        this.b = null;
    }

    public f5 d() {
        return this.b;
    }

    public long e() {
        return this.d;
    }

    public Bundle f() {
        if (this.b != null) {
            l();
        }
        return this.c;
    }

    public String g() {
        f5 f5Var = this.b;
        if (f5Var != null) {
            return f5Var.getUrl();
        }
        Bundle bundle = this.c;
        if (bundle != null) {
            return bundle.getString("url", null);
        }
        return null;
    }

    public boolean h() {
        return this.b == null;
    }

    public void i() {
        c();
    }

    public void j() {
        if (this.b == null) {
            return;
        }
        l();
        c();
    }

    public final void k() {
        if (this.b == null) {
            return;
        }
        String string = null;
        if (this.c.isEmpty()) {
            this.e.b(this.b, null);
            return;
        }
        WebBackForwardList webBackForwardListRestoreState = this.b.restoreState(this.c);
        if (webBackForwardListRestoreState != null && webBackForwardListRestoreState.getCurrentItem() != null) {
            string = webBackForwardListRestoreState.getCurrentItem().getUrl();
        }
        boolean z = false;
        if ((string == null || string.isEmpty()) && (string = this.c.getString("url")) != null && !string.isEmpty()) {
            z = true;
        }
        this.e.b(this.b, string);
        if (z) {
            this.b.loadUrl(string);
        }
        long j = this.c.getLong("scroll", 0L);
        if (j != 0) {
            this.b.postDelayed(new a(new WeakReference(this.b), j), z ? 500L : 100L);
        }
    }

    public final void l() {
        if (this.b == null) {
            return;
        }
        this.c.clear();
        this.b.saveState(this.c);
        String url = this.b.getUrl();
        if (url != null && !url.isEmpty()) {
            this.c.putString("url", url);
        }
        long scrollX = ((long) this.b.getScrollX()) | (((long) this.b.getScrollY()) << 32);
        if (scrollX != 0) {
            this.c.putLong("scroll", scrollX);
        }
    }

    public void m(long j) {
        this.d = j;
    }

    public void n(Bundle bundle) {
        this.c = bundle;
        c();
    }
}
