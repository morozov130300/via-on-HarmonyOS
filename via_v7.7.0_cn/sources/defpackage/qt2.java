package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class qt2 extends RecyclerView.n implements RecyclerView.s {
    public final a a;
    public final Paint b;
    public final RectF c;
    public int d;
    public int e;
    public int f;
    public int g;
    public final int h;
    public final int i;
    public int j;
    public final int k;
    public int l;
    public boolean m;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {
        ot2 a(int i);
    }

    public qt2(Context context, a aVar) {
        Paint paint = new Paint();
        this.b = paint;
        this.c = new RectF();
        this.a = aVar;
        paint.setAntiAlias(true);
        this.m = so1.b(context);
        this.d = sn3.f(context, 32.0f);
        this.e = s20.b(context, ib2.e);
        this.f = e00.a(context, fb2.n);
        this.g = s20.d(context, kb2.q);
        this.h = s20.d(context, kb2.x);
        this.i = s20.d(context, kb2.y);
        this.j = sn3.f(context, 4.0f);
        this.k = sn3.f(context, 12.0f);
        paint.setTextSize(this.g);
        paint.setTypeface(od3.i());
        if (this.m) {
            paint.setTextAlign(Paint.Align.RIGHT);
        }
        this.l = this.e;
    }

    public static int l(int i, float f) {
        return Color.argb(Math.round(f * 255.0f), Color.red(i), Color.green(i), Color.blue(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public boolean c(RecyclerView recyclerView, MotionEvent motionEvent) {
        return motionEvent.getActionMasked() == 0 && recyclerView.getChildCount() > 0 && this.c.contains(motionEvent.getX(), motionEvent.getY());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void g(Rect rect, View view, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
        super.g(rect, view, recyclerView, a0Var);
        if (this.a == null) {
            return;
        }
        if (this.a.a(recyclerView.i0(view)).a() == 0) {
            rect.top = this.d;
        } else {
            rect.top = 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void k(Canvas canvas, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
        super.k(canvas, recyclerView, a0Var);
        this.c.setEmpty();
        if (this.a == null) {
            return;
        }
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            ot2 ot2VarA = this.a.a(recyclerView.i0(childAt));
            int paddingLeft = recyclerView.getPaddingLeft();
            int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
            if (i == 0) {
                int paddingTop = recyclerView.getPaddingTop();
                if (ot2VarA.d()) {
                    paddingTop = Math.min(childAt.getBottom() - this.d, paddingTop);
                }
                int i2 = paddingTop;
                int i3 = i2 + this.d;
                if (childAt.getTop() >= 0) {
                    float top = 1.0f - (childAt.getTop() / this.d);
                    this.l = l(this.e, top);
                    m(canvas, ot2VarA.b(), paddingLeft, i2, width, i3, (int) (childAt.getTranslationY() + 0.5f), top);
                } else {
                    this.l = l(this.e, 1.0f);
                    m(canvas, ot2VarA.b(), paddingLeft, i2, width, i3, (int) (childAt.getTranslationY() + 0.5f), 1.0f);
                }
            } else if (ot2VarA.a() == 0) {
                int top2 = childAt.getTop() - this.d;
                int top3 = childAt.getTop();
                this.l = 0;
                m(canvas, ot2VarA.b(), paddingLeft, top2, width, top3, (int) (childAt.getTranslationY() + 0.5f), 0.0f);
            }
        }
    }

    public final void m(Canvas canvas, String str, int i, int i2, int i3, int i4, int i5, float f) {
        this.b.setColor(this.l);
        int i6 = i2 + i5;
        int i7 = i4 + i5;
        String str2 = str == null ? "" : str;
        float f2 = this.h - ((1.0f - f) * this.k);
        float fMeasureText = this.b.measureText(str2) + (this.i * 2);
        float f3 = this.m ? (i3 - f2) - fMeasureText : i + f2;
        float f4 = f3 + fMeasureText;
        if (f > 0.0f) {
            this.c.set(f3, this.j + i6, f4, i7);
        }
        int i8 = this.i;
        canvas.drawRoundRect(f3, this.j + i6, f4, i7, i8, i8, this.b);
        boolean z = this.m;
        int i9 = this.i;
        float f5 = z ? f4 - i9 : f3 + i9;
        float fDescent = (((i7 - i6) / 2.0f) - ((this.b.descent() + this.b.ascent()) / 2.0f)) + i6 + this.j;
        this.b.setColor(this.f);
        canvas.drawText(str2, f5, fDescent, this.b);
    }

    public void n(int i) {
        this.e = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public void e(boolean z) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public void a(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
