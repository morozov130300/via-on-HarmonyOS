package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class jv implements LeadingMarginSpan {
    public static final boolean p;
    public zq1 c;
    public final Paint e = hw1.a();
    public final RectF m = hw1.c();
    public final Rect n = hw1.b();
    public final int o;

    static {
        int i = Build.VERSION.SDK_INT;
        p = 24 == i || 25 == i;
    }

    public jv(zq1 zq1Var, int i) {
        this.c = zq1Var;
        this.o = i;
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
        int iMin;
        int iMax;
        if (z && wk1.b(i6, charSequence, this)) {
            this.e.set(paint);
            this.c.g(this.e);
            int iSave = canvas.save();
            try {
                int iJ = this.c.j();
                int iL = this.c.l((int) ((this.e.descent() - this.e.ascent()) + 0.5f));
                int i8 = (iJ - iL) / 2;
                if (p) {
                    int width = i2 < 0 ? i - (layout.getWidth() - (iJ * this.o)) : (iJ * this.o) - i;
                    int i9 = i + (i8 * i2);
                    int i10 = (i2 * iL) + i9;
                    int i11 = i2 * width;
                    iMin = Math.min(i9, i10) + i11;
                    iMax = Math.max(i9, i10) + i11;
                } else {
                    if (i2 <= 0) {
                        i -= iJ;
                    }
                    iMin = i + i8;
                    iMax = iMin + iL;
                }
                int iDescent = (i4 + ((int) (((this.e.descent() + this.e.ascent()) / 2.0f) + 0.5f))) - (iL / 2);
                int i12 = iL + iDescent;
                int i13 = this.o;
                if (i13 == 0 || i13 == 1) {
                    this.m.set(iMin, iDescent, iMax, i12);
                    this.e.setStyle(this.o == 0 ? Paint.Style.FILL : Paint.Style.STROKE);
                    canvas.drawOval(this.m, this.e);
                } else {
                    this.n.set(iMin, iDescent, iMax, i12);
                    this.e.setStyle(Paint.Style.FILL);
                    canvas.drawRect(this.n, this.e);
                }
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z) {
        return this.c.j();
    }
}
