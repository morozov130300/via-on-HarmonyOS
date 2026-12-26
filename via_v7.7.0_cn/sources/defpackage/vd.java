package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class vd implements LeadingMarginSpan {
    public final zq1 c;
    public final Rect e = hw1.b();
    public final Paint m = hw1.a();

    public vd(zq1 zq1Var) {
        this.c = zq1Var;
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
        int iK = this.c.k();
        this.m.set(paint);
        this.c.a(this.m);
        int i8 = i2 * iK;
        int i9 = i + i8;
        int i10 = i8 + i9;
        this.e.set(Math.min(i9, i10), i3, Math.max(i9, i10), i5);
        canvas.drawRect(this.e, this.m);
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z) {
        return this.c.j();
    }
}
