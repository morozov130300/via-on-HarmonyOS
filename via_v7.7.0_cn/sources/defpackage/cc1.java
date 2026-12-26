package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.SeekBar;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class cc1 extends SeekBar {
    public int c;
    public Paint e;
    public int m;
    public int n;
    public boolean o;

    public cc1(Context context) {
        super(context);
        this.c = -1;
        a();
    }

    public final void a() {
        this.o = so1.b(getContext());
        Paint paint = new Paint(1);
        this.e = paint;
        paint.setStyle(Paint.Style.FILL);
        this.m = s20.b(getContext(), ib2.l);
        this.n = xd3.m(getContext());
        this.e.setColor(this.m);
    }

    public int getHighlightProgress() {
        return this.c;
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public synchronized void onDraw(Canvas canvas) {
        int max;
        int paddingLeft;
        try {
            int i = this.c;
            if (i >= 0 && i <= getMax()) {
                this.e.setColor(this.c <= getProgress() ? this.n : this.m);
                if (this.o) {
                    max = (int) (((getMax() - this.c) / getMax()) * ((getWidth() - getPaddingLeft()) - getPaddingRight()));
                    paddingLeft = getPaddingLeft();
                } else {
                    max = (int) ((this.c / getMax()) * ((getWidth() - getPaddingLeft()) - getPaddingRight()));
                    paddingLeft = getPaddingLeft();
                }
                int i2 = max + paddingLeft;
                Drawable thumb = getThumb();
                if (thumb == null || thumb.getIntrinsicWidth() <= 0) {
                    canvas.drawCircle(i2, getHeight() / 2.0f, sn3.f(getContext(), 2.0f), this.e);
                } else {
                    canvas.drawCircle(i2, getHeight() / 2.0f, thumb.getIntrinsicWidth() / 3.0f, this.e);
                }
            }
            super.onDraw(canvas);
        } catch (Throwable th) {
            throw th;
        }
    }

    public void setHighlightProgress(int i) {
        this.c = i;
        invalidate();
    }
}
