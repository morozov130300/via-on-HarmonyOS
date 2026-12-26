package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.k;
import androidx.recyclerview.widget.m;
import androidx.recyclerview.widget.r;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class xd extends r {
    public static final Interpolator n = new a();
    public RecyclerView d;
    public int e;
    public int f;
    public int g;
    public final int h;
    public d i;
    public int j = -1;
    public Scroller k;
    public m l;
    public c m;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2) + 1.0f;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b extends k {
        public b(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.k, androidx.recyclerview.widget.RecyclerView.z
        public void o(View view, RecyclerView.a0 a0Var, RecyclerView.z.a aVar) {
            xd xdVar = xd.this;
            int[] iArrC = xdVar.c(xdVar.d.getLayoutManager(), view);
            int i = iArrC[0];
            int i2 = iArrC[1];
            int iW = w(Math.max(Math.abs(i), Math.abs(i2)));
            if (iW > 0) {
                aVar.d(i, i2, iW, xd.n);
            }
        }

        @Override // androidx.recyclerview.widget.k
        public float v(DisplayMetrics displayMetrics) {
            return 50.0f / displayMetrics.densityDpi;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c {
        public final boolean a;

        public c(int i) {
            this.a = i == 1;
        }

        public int[] a(LinearLayoutManager linearLayoutManager, int i) {
            int[] iArr = new int[2];
            int iA2 = linearLayoutManager.a2();
            if (linearLayoutManager.l() && i <= iA2) {
                if (this.a) {
                    iArr[0] = xd.this.l.d(linearLayoutManager.D(linearLayoutManager.d2())) + ((iA2 - i) * xd.this.g);
                } else {
                    iArr[0] = xd.this.l.g(linearLayoutManager.D(iA2)) - ((iA2 - i) * xd.this.g);
                }
            }
            if (linearLayoutManager.m() && i <= iA2) {
                View viewD = linearLayoutManager.D(iA2);
                iArr[1] = (viewD != null ? viewD.getTop() : 0) - ((iA2 - i) * xd.this.g);
            }
            return iArr;
        }

        public int b(LinearLayoutManager linearLayoutManager, int i, int i2) {
            int iY = xd.this.y(Math.abs(i) / i2);
            int i3 = xd.this.e;
            xd xdVar = xd.this;
            if (iY < i3) {
                iY = xdVar.e;
            } else if (iY > xdVar.f) {
                iY = xd.this.f;
            }
            if (i < 0) {
                iY *= -1;
            }
            if (this.a) {
                iY *= -1;
            }
            boolean zD = xd.this.m.d(i < 0);
            xd xdVar2 = xd.this;
            return (zD ? xdVar2.x(linearLayoutManager.a2()) : xdVar2.x(linearLayoutManager.d2())) + iY;
        }

        public int c(View view) {
            boolean z = this.a;
            xd xdVar = xd.this;
            return z ? xdVar.l.d(view) - xd.this.d.getWidth() : xdVar.l.g(view);
        }

        public boolean d(boolean z) {
            if (this.a) {
                return z;
            }
            return !z;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface d {
        void a(int i);

        void b(int i);
    }

    public xd(int i) {
        this.h = i;
    }

    @Override // androidx.recyclerview.widget.r
    public void b(RecyclerView recyclerView) {
        if (recyclerView != null) {
            this.d = recyclerView;
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
            if (linearLayoutManager == null) {
                xu.a("RecyclerView must have a layout manager");
                return;
            }
            if (linearLayoutManager.l()) {
                boolean zB = so1.b(recyclerView.getContext());
                this.l = m.a(linearLayoutManager);
                this.m = new c(zB ? 1 : 0);
            } else if (!linearLayoutManager.m()) {
                xu.a("RecyclerView must be scrollable");
                return;
            } else {
                this.l = m.c(linearLayoutManager);
                this.m = new c(0);
            }
            this.k = new Scroller(this.d.getContext(), n);
            w(linearLayoutManager);
        }
        super.b(recyclerView);
    }

    @Override // androidx.recyclerview.widget.r
    public int[] c(RecyclerView.o oVar, View view) {
        int[] iArr = new int[2];
        if (oVar.l()) {
            iArr[0] = this.m.c(view);
        }
        if (oVar.m()) {
            iArr[1] = this.m.c(view);
        }
        d dVar = this.i;
        if (dVar != null) {
            if (iArr[0] == 0 && iArr[1] == 0) {
                dVar.a(oVar.i0(view));
                return iArr;
            }
            dVar.b(oVar.i0(view));
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.r
    public View f(RecyclerView.o oVar) {
        int iT = t((LinearLayoutManager) oVar);
        if (iT == -1) {
            return null;
        }
        return oVar.D(iT);
    }

    @Override // androidx.recyclerview.widget.r
    public int g(RecyclerView.o oVar, int i, int i2) {
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) oVar;
        w(oVar);
        this.k.fling(0, 0, i, i2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (i != 0) {
            return this.m.b(linearLayoutManager, this.k.getFinalX(), this.g);
        }
        if (i2 != 0) {
            return this.m.b(linearLayoutManager, this.k.getFinalY(), this.g);
        }
        return -1;
    }

    public final int t(LinearLayoutManager linearLayoutManager) {
        int iW1;
        int iA2 = linearLayoutManager.a2();
        if (iA2 == -1) {
            return -1;
        }
        w(linearLayoutManager);
        if (iA2 >= this.j) {
            iW1 = linearLayoutManager.W1();
            if (iW1 == -1 || iW1 % this.e != 0) {
                iW1 = x(this.e + iA2);
            }
        } else {
            int iX = x(iA2);
            if (linearLayoutManager.D(iX) == null) {
                int[] iArrA = this.m.a(linearLayoutManager, iX);
                this.d.v1(iArrA[0], iArrA[1], n);
            }
            iW1 = iX;
        }
        this.j = iA2;
        return iW1;
    }

    @Override // androidx.recyclerview.widget.r
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public k d(RecyclerView.o oVar) {
        if (oVar instanceof RecyclerView.z.b) {
            return new b(this.d.getContext());
        }
        return null;
    }

    public final int v(RecyclerView.o oVar) {
        if (oVar instanceof GridLayoutManager) {
            return ((GridLayoutManager) oVar).X2();
        }
        return 1;
    }

    public final void w(RecyclerView.o oVar) {
        View viewJ;
        if (this.g == 0 && (viewJ = oVar.J(0)) != null) {
            if (oVar.l()) {
                this.g = viewJ.getWidth();
                this.e = v(oVar) * (this.d.getWidth() / this.g);
            } else if (oVar.m()) {
                this.g = viewJ.getHeight();
                this.e = v(oVar) * (this.d.getHeight() / this.g);
            }
            this.f = this.e * this.h;
        }
    }

    public final int x(int i) {
        return i - (i % this.e);
    }

    public final int y(int i) {
        return x((i + this.e) - 1);
    }

    public void z(d dVar) {
        this.i = dVar;
    }
}
