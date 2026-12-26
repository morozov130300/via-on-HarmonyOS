package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.o4;
import defpackage.xu;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class c extends RecyclerView.t {
    public ViewPager2.i a;
    public final ViewPager2 b;
    public final RecyclerView c;
    public final LinearLayoutManager d;
    public int e;
    public int f;
    public a g;
    public int h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public int a;
        public float b;
        public int c;

        public void a() {
            this.a = -1;
            this.b = 0.0f;
            this.c = 0;
        }
    }

    public c(ViewPager2 viewPager2) {
        this.b = viewPager2;
        RecyclerView recyclerView = viewPager2.t;
        this.c = recyclerView;
        this.d = (LinearLayoutManager) recyclerView.getLayoutManager();
        this.g = new a();
        n();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public void a(RecyclerView recyclerView, int i) {
        if (!(this.e == 1 && this.f == 1) && i == 1) {
            p(false);
            return;
        }
        if (k() && i == 2) {
            if (this.k) {
                e(2);
                this.j = true;
                return;
            }
            return;
        }
        if (k() && i == 0) {
            q();
            boolean z = this.k;
            a aVar = this.g;
            if (!z) {
                int i2 = aVar.a;
                if (i2 != -1) {
                    c(i2, 0.0f, 0);
                }
            } else if (aVar.c == 0) {
                int i3 = this.h;
                int i4 = aVar.a;
                if (i3 != i4) {
                    d(i4);
                }
            }
            e(0);
            n();
        }
        if (this.e == 2 && i == 0 && this.l) {
            q();
            a aVar2 = this.g;
            if (aVar2.c == 0) {
                int i5 = this.i;
                int i6 = aVar2.a;
                if (i5 != i6) {
                    if (i6 == -1) {
                        i6 = 0;
                    }
                    d(i6);
                }
                e(0);
                n();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001f  */
    /* JADX WARN: Code duplicated, block: B:14:0x0025  */
    @Override // androidx.recyclerview.widget.RecyclerView.t
    public void b(RecyclerView recyclerView, int i, int i2) {
        a aVar;
        int i3;
        this.k = true;
        q();
        if (this.j) {
            this.j = false;
            if (i2 > 0) {
                aVar = this.g;
                if (aVar.c != 0) {
                    i3 = aVar.a + 1;
                } else {
                    i3 = this.g.a;
                }
            } else {
                if (i2 == 0) {
                    if ((i < 0) == this.b.d()) {
                        aVar = this.g;
                        if (aVar.c != 0) {
                            i3 = aVar.a + 1;
                        }
                    }
                }
                i3 = this.g.a;
            }
            this.i = i3;
            if (this.h != i3) {
                d(i3);
            }
        } else if (this.e == 0) {
            int i4 = this.g.a;
            if (i4 == -1) {
                i4 = 0;
            }
            d(i4);
        }
        a aVar2 = this.g;
        int i5 = aVar2.a;
        if (i5 == -1) {
            i5 = 0;
        }
        c(i5, aVar2.b, aVar2.c);
        a aVar3 = this.g;
        int i6 = aVar3.a;
        int i7 = this.i;
        if ((i6 == i7 || i7 == -1) && aVar3.c == 0 && this.f != 1) {
            e(0);
            n();
        }
    }

    public final void c(int i, float f, int i2) {
        ViewPager2.i iVar = this.a;
        if (iVar != null) {
            iVar.b(i, f, i2);
        }
    }

    public final void d(int i) {
        ViewPager2.i iVar = this.a;
        if (iVar != null) {
            iVar.c(i);
        }
    }

    public final void e(int i) {
        if ((this.e == 3 && this.f == 0) || this.f == i) {
            return;
        }
        this.f = i;
        ViewPager2.i iVar = this.a;
        if (iVar != null) {
            iVar.a(i);
        }
    }

    public final int f() {
        return this.d.a2();
    }

    public double g() {
        q();
        a aVar = this.g;
        return ((double) aVar.a) + ((double) aVar.b);
    }

    public int h() {
        return this.f;
    }

    public boolean i() {
        return this.m;
    }

    public boolean j() {
        return this.f == 0;
    }

    public final boolean k() {
        int i = this.e;
        return i == 1 || i == 4;
    }

    public void l() {
        this.l = true;
    }

    public void m(int i, boolean z) {
        this.e = z ? 2 : 3;
        this.m = false;
        boolean z2 = this.i != i;
        this.i = i;
        e(2);
        if (z2) {
            d(i);
        }
    }

    public final void n() {
        this.e = 0;
        this.f = 0;
        this.g.a();
        this.h = -1;
        this.i = -1;
        this.j = false;
        this.k = false;
        this.m = false;
        this.l = false;
    }

    public void o(ViewPager2.i iVar) {
        this.a = iVar;
    }

    public final void p(boolean z) {
        this.m = z;
        this.e = z ? 4 : 1;
        int i = this.i;
        if (i != -1) {
            this.h = i;
            this.i = -1;
        } else if (this.h == -1) {
            this.h = f();
        }
        e(1);
    }

    public final void q() {
        int top;
        a aVar = this.g;
        int iA2 = this.d.a2();
        aVar.a = iA2;
        if (iA2 == -1) {
            aVar.a();
            return;
        }
        View viewD = this.d.D(iA2);
        if (viewD == null) {
            aVar.a();
            return;
        }
        int iB0 = this.d.b0(viewD);
        int iK0 = this.d.k0(viewD);
        int iN0 = this.d.n0(viewD);
        int I = this.d.I(viewD);
        ViewGroup.LayoutParams layoutParams = viewD.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            iB0 += marginLayoutParams.leftMargin;
            iK0 += marginLayoutParams.rightMargin;
            iN0 += marginLayoutParams.topMargin;
            I += marginLayoutParams.bottomMargin;
        }
        int height = viewD.getHeight() + iN0 + I;
        int width = viewD.getWidth() + iB0 + iK0;
        if (this.d.o2() == 0) {
            top = (viewD.getLeft() - iB0) - this.c.getPaddingLeft();
            if (this.b.d()) {
                top = -top;
            }
            height = width;
        } else {
            top = (viewD.getTop() - iN0) - this.c.getPaddingTop();
        }
        int i = -top;
        aVar.c = i;
        if (i >= 0) {
            aVar.b = height == 0 ? 0.0f : i / height;
        } else if (new o4(this.d).d()) {
            xu.a("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
        } else {
            xu.a(String.format(Locale.US, "Page can only be offset by a positive amount, not by %d", Integer.valueOf(aVar.c)));
        }
    }
}
