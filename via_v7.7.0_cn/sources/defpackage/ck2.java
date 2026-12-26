package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.EdgeEffect;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ck2 extends RecyclerView.k {
    @Override // androidx.recyclerview.widget.RecyclerView.k
    public EdgeEffect a(RecyclerView recyclerView, int i) {
        return new a(recyclerView.getContext(), i, recyclerView);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends EdgeEffect {
        public h43 a;
        public boolean b;
        public final /* synthetic */ int c;
        public final /* synthetic */ RecyclerView d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, int i, RecyclerView recyclerView) {
            super(context);
            this.c = i;
            this.d = recyclerView;
            this.a = null;
            this.b = false;
        }

        public final h43 a() {
            return new h43(this.d, e() ? do0.p : do0.q).o(new i43().e(1.0f).d(0.75f).f(200.0f));
        }

        public final float b() {
            boolean zE = e();
            RecyclerView recyclerView = this.d;
            return zE ? recyclerView.getScaleX() : recyclerView.getScaleY();
        }

        public final int c() {
            boolean zE = e();
            RecyclerView recyclerView = this.d;
            if (zE) {
                return recyclerView.getPivotX() == 0.0f ? 0 : 2;
            }
            return recyclerView.getPivotY() == 0.0f ? 1 : 3;
        }

        public final void d(float f) {
            float fB = b();
            if (!this.b && fB == 1.0f) {
                this.b = true;
                f();
            }
            float f2 = ((c() != this.c ? -(fB - 1.0f) : 1.05f - fB) / 0.05f) * f * 0.15f;
            if (f2 != 0.0f) {
                g(fB + f2);
            }
            h43 h43Var = this.a;
            if (h43Var != null) {
                h43Var.b();
            }
        }

        @Override // android.widget.EdgeEffect
        public boolean draw(Canvas canvas) {
            return false;
        }

        public final boolean e() {
            int i = this.c;
            return i == 0 || i == 2;
        }

        public final void f() {
            boolean zE = e();
            RecyclerView recyclerView = this.d;
            if (zE) {
                recyclerView.setPivotX(this.c != 0 ? recyclerView.getWidth() : 0.0f);
            } else {
                recyclerView.setPivotY(this.c != 1 ? recyclerView.getHeight() : 0.0f);
            }
        }

        public final void g(float f) {
            float fMin = Math.min(1.8f, Math.max(f, 0.5f));
            boolean zE = e();
            RecyclerView recyclerView = this.d;
            if (zE) {
                recyclerView.setScaleX(fMin);
            } else {
                recyclerView.setScaleY(fMin);
            }
        }

        @Override // android.widget.EdgeEffect
        public boolean isFinished() {
            h43 h43Var = this.a;
            return h43Var == null || !h43Var.f();
        }

        @Override // android.widget.EdgeEffect
        public void onAbsorb(int i) {
            super.onAbsorb(i);
            f();
            float fMin = Math.min(0.05f, (i / 20000.0f) * 0.25f);
            h43 h43Var = this.a;
            if (h43Var != null) {
                h43Var.b();
            }
            h43 h43VarA = a();
            this.a = h43VarA;
            h43VarA.i(fMin + 1.0f);
            this.a.j();
        }

        @Override // android.widget.EdgeEffect
        public void onPull(float f) {
            super.onPull(f);
            d(f);
        }

        @Override // android.widget.EdgeEffect
        public void onRelease() {
            super.onRelease();
            this.b = false;
            if (b() != 1.0f) {
                h43 h43VarA = a();
                this.a = h43VarA;
                h43VarA.j();
            }
        }

        @Override // android.widget.EdgeEffect
        public void onPull(float f, float f2) {
            super.onPull(f, f2);
            d(f);
        }
    }
}
