package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class z93 extends View {
    public int c;
    public int e;
    public Paint m;
    public int n;
    public int o;
    public int p;
    public int q;
    public boolean r;

    public z93(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.p = 0;
        this.q = 0;
        b();
    }

    public int a(float f) {
        return (int) ((f * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final void b() {
        this.r = so1.b(getContext());
        this.c = e00.a(getContext(), fb2.l);
        this.e = s20.b(getContext(), ib2.l);
        this.o = a(4.0f);
        this.n = a(2.0f);
        Paint paint = new Paint();
        this.m = paint;
        paint.setStyle(Paint.Style.FILL);
        this.m.setAntiAlias(true);
    }

    public int getCurrentIndex() {
        return this.q;
    }

    public int getIndicatorItemCount() {
        return this.p;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.p <= 1) {
            return;
        }
        float measuredHeight = ((getMeasuredHeight() + getPaddingTop()) - getPaddingBottom()) / 2.0f;
        int measuredWidth = (getMeasuredWidth() + getPaddingLeft()) - getPaddingRight();
        int i = this.p;
        int i2 = 0;
        float fMax = (((measuredWidth - ((this.n * i) * 2)) - (Math.max(0, i - 1) * this.o)) / 2.0f) + this.n;
        int i3 = this.r ? (this.p - 1) - this.q : this.q;
        while (i2 < this.p) {
            this.m.setColor(i2 == i3 ? this.c : this.e);
            canvas.drawCircle(fMax, measuredHeight, this.n, this.m);
            fMax += this.o + (this.n * 2);
            i2++;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            int i3 = this.n * 2;
            int i4 = this.p;
            size = (i3 * i4) + (Math.max(0, i4 - 1) * this.o) + getPaddingLeft() + getPaddingRight();
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = (this.n * 2) + getPaddingTop() + getPaddingBottom();
        }
        setMeasuredDimension(size, size2);
    }

    public void setCurrentIndex(int i) {
        if (this.q == i) {
            return;
        }
        this.q = i;
        postInvalidate();
    }

    public void setIndicatorItemCount(int i) {
        if (this.p == i) {
            return;
        }
        this.p = i;
        postInvalidate();
    }

    public z93(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public z93(Context context) {
        this(context, null);
    }
}
