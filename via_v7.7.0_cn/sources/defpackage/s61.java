package defpackage;

import android.R;
import android.app.Activity;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import android.widget.ProgressBar;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class s61 extends g5 {
    public final Activity a;
    public final r82 b;
    public final a c;
    public v72 d;
    public WebChromeClient.CustomViewCallback e;
    public y62 f;
    public int g;
    public long h;
    public int i;
    public boolean j;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {
        f5 G();

        boolean a();

        void h0(boolean z);
    }

    public s61(Activity activity, r82 r82Var, a aVar) {
        this.a = activity;
        this.b = r82Var;
        this.c = aVar;
    }

    @Override // defpackage.g5
    public boolean A(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        if (this.j || view == null || K()) {
            M(customViewCallback);
            return true;
        }
        f5 f5VarG = this.c.G();
        if (f5VarG == null) {
            M(customViewCallback);
            return true;
        }
        this.h = SystemClock.elapsedRealtime();
        boolean z = false;
        if (this.i > 1) {
            this.b.m(0);
        }
        this.g = this.a.getRequestedOrientation();
        this.e = customViewCallback;
        view.setKeepScreenOn(true);
        v72 v72Var = new v72(this.a);
        this.d = v72Var;
        v72Var.setBackgroundColor(-16777216);
        FrameLayout frameLayout = (FrameLayout) this.a.getWindow().getDecorView();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        frameLayout.addView(this.d, layoutParams);
        this.d.addView(view, 0, new FrameLayout.LayoutParams(layoutParams));
        this.d.setTitle(f5VarG.getTitle());
        boolean zA = this.c.a();
        y62 y62VarF = new y62().i(this.d).b(f5VarG).f(this.g);
        if (!zA && this.b.w1()) {
            z = true;
        }
        y62 y62VarG = y62VarF.c(z).g(!zA);
        this.f = y62VarG;
        y62VarG.d();
        this.c.h0(true);
        return true;
    }

    public void J() {
        this.j = true;
        i();
    }

    public boolean K() {
        return this.d != null;
    }

    public boolean L() {
        v72 v72Var = this.d;
        return v72Var != null && v72Var.C();
    }

    public final void M(WebChromeClient.CustomViewCallback customViewCallback) {
        if (customViewCallback != null) {
            try {
                customViewCallback.onCustomViewHidden();
            } catch (Exception unused) {
            }
        }
    }

    public void N(boolean z) {
        v72 v72Var = this.d;
        if (v72Var != null) {
            v72Var.setInPipMode(z);
        }
    }

    @Override // defpackage.g5
    public View a() {
        FrameLayout frameLayout = new FrameLayout(this.a);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        ProgressBar progressBar = new ProgressBar(this.a, null, R.attr.progressBarStyleLarge);
        progressBar.setId(R.id.progress);
        frameLayout.addView(progressBar, new FrameLayout.LayoutParams(-2, -2, 17));
        return frameLayout;
    }

    @Override // defpackage.g5
    public boolean i() {
        if (!K()) {
            return true;
        }
        this.f.e();
        this.f = null;
        this.i = SystemClock.elapsedRealtime() - this.h < 800 ? this.i + 1 : 0;
        x93.i(this.a, this.g);
        this.d.getChildAt(0).setKeepScreenOn(false);
        ViewGroup viewGroup = (ViewGroup) this.d.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(this.d);
        }
        this.d.removeAllViews();
        this.d = null;
        WebChromeClient.CustomViewCallback customViewCallback = this.e;
        this.e = null;
        M(customViewCallback);
        if (!this.j && !K()) {
            this.c.h0(false);
        }
        return true;
    }
}
