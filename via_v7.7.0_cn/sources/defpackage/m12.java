package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class m12 implements LeadingMarginSpan {
    public final zq1 c;
    public final String e;
    public final Paint m = hw1.a();
    public int n;

    public m12(zq1 zq1Var, String str) {
        this.c = zq1Var;
        this.e = str;
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
        if (z && wk1.b(i6, charSequence, this)) {
            this.m.set(paint);
            this.c.g(this.m);
            int iMeasureText = (int) (this.m.measureText(this.e) + 0.5f);
            int iJ = this.c.j();
            if (iMeasureText > iJ) {
                this.n = iMeasureText;
                iJ = iMeasureText;
            } else {
                this.n = 0;
            }
            canvas.drawText(this.e, i2 > 0 ? (i + (iJ * i2)) - iMeasureText : i + (i2 * iJ) + (iJ - iMeasureText), i4, this.m);
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z) {
        return Math.max(this.n, this.c.j());
    }
}
