package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class wn0 implements RecyclerView.s {
    public int c;
    public b f;
    public final vn0 g;
    public RecyclerView j;
    public float v;
    public final Handler a = new Handler(Looper.getMainLooper());
    public final Runnable b = new a();
    public int h = 0;
    public int i = 0;
    public int k = -1;
    public int l = 0;
    public boolean m = false;
    public int n = 0;
    public int o = 0;
    public int p = 0;
    public int q = 0;
    public boolean r = false;
    public boolean s = false;
    public int t = 0;
    public boolean u = false;
    public final Map w = new HashMap();
    public int d = 0;
    public int e = 0;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z = wn0.this.r;
            wn0 wn0Var = wn0.this;
            if (z) {
                wn0Var.j.scrollBy(0, -wn0.this.t);
                wn0.this.a.postDelayed(this, 25L);
            } else if (wn0Var.s) {
                wn0.this.j.scrollBy(0, wn0.this.t);
                wn0.this.a.postDelayed(this, 25L);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface b {
        void a(boolean z);

        void b(boolean z);
    }

    public wn0(Context context, vn0 vn0Var) {
        this.c = sn3.f(context, 56.0f);
        this.g = vn0Var;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        float y = motionEvent.getY();
        int i = i(recyclerView, motionEvent.getX(), y);
        if (action == 1) {
            m();
            return;
        }
        if (action != 2) {
            return;
        }
        if (this.c > -1) {
            if (y <= this.p) {
                this.s = false;
                if (!this.r) {
                    this.r = true;
                    this.a.removeCallbacks(this.b);
                    this.a.postDelayed(this.b, 25L);
                    l(true);
                }
                this.t = ((int) Math.min(this.c, this.p - y)) / 2;
            } else if (y >= this.q) {
                this.r = false;
                if (!this.s) {
                    this.s = true;
                    this.a.removeCallbacks(this.b);
                    this.a.postDelayed(this.b, 25L);
                    l(true);
                }
                this.t = ((int) Math.min(this.c, y - this.q)) / 2;
            } else if (this.r || this.s) {
                this.a.removeCallbacks(this.b);
                l(false);
                this.r = false;
                this.s = false;
            }
        }
        if (i == -1 || this.k == i) {
            return;
        }
        if (this.v <= 0.0f || j(recyclerView, motionEvent.getX())) {
            int i2 = this.i;
            if (i2 == 1) {
                int i3 = this.k;
                int i4 = i > i3 ? i : i3 - 1;
                boolean zA = this.g.a(this.l);
                for (int i5 = i > i3 ? i3 + 1 : i; i5 <= i4; i5++) {
                    q(i5, zA);
                }
                this.k = i;
                return;
            }
            if (i2 == 0) {
                this.k = i;
                int i6 = this.n;
                if (i6 == -1) {
                    this.n = i;
                    i6 = i;
                }
                int i7 = this.o;
                if (i7 == -1) {
                    this.o = i;
                    i7 = i;
                }
                if (i > i7) {
                    this.o = i;
                }
                if (i < i6) {
                    this.n = i;
                }
                r(this.g.a(this.l), this.l, this.k, this.n, this.o);
                int i8 = this.l;
                int i9 = this.k;
                if (i8 == i9) {
                    this.n = i9;
                    this.o = i9;
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public boolean c(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i;
        if (recyclerView.getAdapter() == null || recyclerView.getAdapter().g() == 0) {
            return false;
        }
        if (this.h != 0 && !this.m) {
            if (motionEvent.getAction() == 0) {
                this.v = j(recyclerView, motionEvent.getX()) ? motionEvent.getY() : -1.0f;
            } else if (this.v >= 0.0f && motionEvent.getAction() == 2 && Math.abs(motionEvent.getY() - this.v) > ViewConfiguration.get(recyclerView.getContext()).getScaledTouchSlop() && ((i = i(recyclerView, motionEvent.getX(), motionEvent.getY())) == -1 || !n(true, i))) {
                this.v = -1.0f;
            }
        }
        if (!this.m) {
            return false;
        }
        this.j = recyclerView;
        int i2 = this.c;
        if (i2 > -1) {
            this.p = this.d + i2;
            this.q = (recyclerView.getMeasuredHeight() - this.c) - this.e;
        }
        if (motionEvent.getAction() == 1) {
            m();
        }
        return true;
    }

    public final int i(RecyclerView recyclerView, float f, float f2) {
        View viewV = recyclerView.V(f, f2);
        if (viewV != null) {
            return recyclerView.i0(viewV);
        }
        return -1;
    }

    public final boolean j(View view, float f) {
        int i = this.h;
        if (i == 0) {
            return false;
        }
        if (i <= 0 || f >= i) {
            return i < 0 && f > ((float) (view.getMeasuredWidth() + this.h));
        }
        return true;
    }

    public final void k(boolean z) {
        if (this.m == z) {
            return;
        }
        this.w.clear();
        this.m = z;
        b bVar = this.f;
        if (bVar != null) {
            bVar.a(z);
        }
    }

    public final void l(boolean z) {
        if (this.u == z) {
            return;
        }
        this.u = z;
        b bVar = this.f;
        if (bVar != null) {
            bVar.b(z);
        }
    }

    public final void m() {
        k(false);
        this.r = false;
        this.s = false;
        this.a.removeCallbacks(this.b);
        l(false);
    }

    public boolean n(boolean z, int i) {
        if (z && this.m) {
            return false;
        }
        this.k = -1;
        this.n = -1;
        this.o = -1;
        this.a.removeCallbacks(this.b);
        l(false);
        this.r = false;
        this.s = false;
        if (!z) {
            this.l = -1;
            return false;
        }
        if (!this.g.c(i)) {
            k(false);
            this.l = -1;
            return false;
        }
        this.g.b(i, !this.g.a(i));
        k(true);
        this.l = i;
        this.k = i;
        return true;
    }

    public void o(b bVar) {
        this.f = bVar;
    }

    public void p(int i) {
        this.h = i;
    }

    public final void q(int i, boolean z) {
        vn0 vn0Var = this.g;
        vn0Var.b(i, z && vn0Var.c(i));
    }

    public final void r(boolean z, int i, int i2, int i3, int i4) {
        if (i == i2) {
            while (i3 <= i4) {
                if (i3 != i) {
                    q(i3, this.w.get(Integer.valueOf(i3)) == Boolean.TRUE);
                }
                i3++;
            }
            return;
        }
        int iMin = Math.min(i, i2);
        int iMax = Math.max(i, i2);
        for (int i5 = iMin; i5 <= iMax; i5++) {
            if (!this.w.containsKey(Integer.valueOf(i5))) {
                this.w.put(Integer.valueOf(i5), Boolean.valueOf(this.g.a(i5)));
            }
            q(i5, z);
        }
        if (i3 > -1) {
            while (i3 < iMin) {
                q(i3, this.w.get(Integer.valueOf(i3)) == Boolean.TRUE);
                i3++;
            }
        }
        if (i4 > -1) {
            for (int i6 = iMax + 1; i6 <= i4; i6++) {
                q(i6, this.w.get(Integer.valueOf(i6)) == Boolean.TRUE);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public void e(boolean z) {
    }
}
