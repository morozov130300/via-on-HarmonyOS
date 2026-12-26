package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import defpackage.py1;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {
    public final RecyclerView.o a;
    public int b;
    public final Rect c;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends m {
        public a(RecyclerView.o oVar) {
            super(oVar, null);
        }

        @Override // androidx.recyclerview.widget.m
        public int d(View view) {
            return this.a.U(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).rightMargin;
        }

        @Override // androidx.recyclerview.widget.m
        public int e(View view) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            return this.a.T(view) + ((ViewGroup.MarginLayoutParams) pVar).leftMargin + ((ViewGroup.MarginLayoutParams) pVar).rightMargin;
        }

        @Override // androidx.recyclerview.widget.m
        public int f(View view) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            return this.a.S(view) + ((ViewGroup.MarginLayoutParams) pVar).topMargin + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.m
        public int g(View view) {
            return this.a.R(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).leftMargin;
        }

        @Override // androidx.recyclerview.widget.m
        public int h() {
            return this.a.p0();
        }

        @Override // androidx.recyclerview.widget.m
        public int i() {
            return this.a.p0() - this.a.g0();
        }

        @Override // androidx.recyclerview.widget.m
        public int j() {
            return this.a.g0();
        }

        @Override // androidx.recyclerview.widget.m
        public int k() {
            return this.a.q0();
        }

        @Override // androidx.recyclerview.widget.m
        public int l() {
            return this.a.Y();
        }

        @Override // androidx.recyclerview.widget.m
        public int m() {
            return this.a.f0();
        }

        @Override // androidx.recyclerview.widget.m
        public int n() {
            return (this.a.p0() - this.a.f0()) - this.a.g0();
        }

        @Override // androidx.recyclerview.widget.m
        public int p(View view) {
            this.a.o0(view, true, this.c);
            return this.c.right;
        }

        @Override // androidx.recyclerview.widget.m
        public int q(View view) {
            this.a.o0(view, true, this.c);
            return this.c.left;
        }

        @Override // androidx.recyclerview.widget.m
        public void r(int i) {
            this.a.D0(i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b extends m {
        public b(RecyclerView.o oVar) {
            super(oVar, null);
        }

        @Override // androidx.recyclerview.widget.m
        public int d(View view) {
            return this.a.P(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.m
        public int e(View view) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            return this.a.S(view) + ((ViewGroup.MarginLayoutParams) pVar).topMargin + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.m
        public int f(View view) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            return this.a.T(view) + ((ViewGroup.MarginLayoutParams) pVar).leftMargin + ((ViewGroup.MarginLayoutParams) pVar).rightMargin;
        }

        @Override // androidx.recyclerview.widget.m
        public int g(View view) {
            return this.a.V(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).topMargin;
        }

        @Override // androidx.recyclerview.widget.m
        public int h() {
            return this.a.X();
        }

        @Override // androidx.recyclerview.widget.m
        public int i() {
            return this.a.X() - this.a.e0();
        }

        @Override // androidx.recyclerview.widget.m
        public int j() {
            return this.a.e0();
        }

        @Override // androidx.recyclerview.widget.m
        public int k() {
            return this.a.Y();
        }

        @Override // androidx.recyclerview.widget.m
        public int l() {
            return this.a.q0();
        }

        @Override // androidx.recyclerview.widget.m
        public int m() {
            return this.a.h0();
        }

        @Override // androidx.recyclerview.widget.m
        public int n() {
            return (this.a.X() - this.a.h0()) - this.a.e0();
        }

        @Override // androidx.recyclerview.widget.m
        public int p(View view) {
            this.a.o0(view, true, this.c);
            return this.c.bottom;
        }

        @Override // androidx.recyclerview.widget.m
        public int q(View view) {
            this.a.o0(view, true, this.c);
            return this.c.top;
        }

        @Override // androidx.recyclerview.widget.m
        public void r(int i) {
            this.a.E0(i);
        }
    }

    public m(RecyclerView.o oVar) {
        this.b = Integer.MIN_VALUE;
        this.c = new Rect();
        this.a = oVar;
    }

    public static m a(RecyclerView.o oVar) {
        return new a(oVar);
    }

    public static m b(RecyclerView.o oVar, int i) {
        if (i == 0) {
            return a(oVar);
        }
        if (i == 1) {
            return c(oVar);
        }
        py1.a("invalid orientation");
        return null;
    }

    public static m c(RecyclerView.o oVar) {
        return new b(oVar);
    }

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f(View view);

    public abstract int g(View view);

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public abstract int m();

    public abstract int n();

    public int o() {
        if (Integer.MIN_VALUE == this.b) {
            return 0;
        }
        return n() - this.b;
    }

    public abstract int p(View view);

    public abstract int q(View view);

    public abstract void r(int i);

    public void s() {
        this.b = n();
    }

    public /* synthetic */ m(RecyclerView.o oVar, a aVar) {
        this(oVar);
    }
}
