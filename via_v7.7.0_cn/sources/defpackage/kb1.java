package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.TextPaint;
import android.text.style.LeadingMarginSpan;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class kb1 extends MetricAffectingSpan implements LeadingMarginSpan {
    public final zq1 c;
    public final Rect e = hw1.b();
    public final Paint m = hw1.a();
    public final int n;

    public kb1(zq1 zq1Var, int i) {
        this.c = zq1Var;
        this.n = i;
    }

    public final void a(TextPaint textPaint) {
        this.c.e(textPaint, this.n);
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
        int width;
        int i8 = this.n;
        if ((i8 == 1 || i8 == 2) && wk1.a(i7, charSequence, this)) {
            this.m.set(paint);
            this.c.d(this.m);
            float strokeWidth = this.m.getStrokeWidth();
            if (strokeWidth > 0.0f) {
                int i9 = (int) ((i5 - strokeWidth) + 0.5f);
                if (i2 > 0) {
                    width = canvas.getWidth();
                } else {
                    width = i;
                    i -= canvas.getWidth();
                }
                this.e.set(i, i9, width, i5);
                canvas.drawRect(this.e, this.m);
            }
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z) {
        return 0;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        a(textPaint);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        a(textPaint);
    }
}
