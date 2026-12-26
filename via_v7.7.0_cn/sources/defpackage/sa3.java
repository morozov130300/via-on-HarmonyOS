package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class sa3 extends ReplacementSpan {
    public final ua3 c;
    public final List e;
    public final List m;
    public final boolean o;
    public final boolean p;
    public int s;
    public int t;
    public final Rect q = new Rect();
    public final Paint r = new Paint(1);
    public final TextPaint n = new TextPaint();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements Runnable {
        public final /* synthetic */ int c;
        public final /* synthetic */ int e;
        public final /* synthetic */ b m;

        public a(int i, int i2, b bVar) {
            this.c = i;
            this.e = i2;
            this.m = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            sa3.a(sa3.this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class b {
        public final int a;
        public final CharSequence b;

        public b(int i, CharSequence charSequence) {
            this.a = i;
            this.b = charSequence;
        }

        public String toString() {
            return "Cell{alignment=" + this.a + ", text=" + ((Object) this.b) + '}';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface c {
    }

    public sa3(ua3 ua3Var, List list, boolean z, boolean z2) {
        this.c = ua3Var;
        this.e = list;
        this.m = new ArrayList(list.size());
        this.o = z;
        this.p = z2;
        int i = ua3Var.g;
        if (i > 0) {
            this.s = i;
        }
    }

    public static /* synthetic */ c a(sa3 sa3Var) {
        sa3Var.getClass();
        return null;
    }

    public static Layout.Alignment b(int i) {
        if (i != 1) {
            return i != 2 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    public int c() {
        return d(this.m.size());
    }

    public int d(int i) {
        return (int) (((this.s * 1.0f) / i) + 0.5f);
    }

    /* JADX WARN: Code duplicated, block: B:60:0x014f  */
    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        boolean z;
        int iA = a43.a(canvas, charSequence);
        if (h(iA)) {
            this.s = iA;
            boolean z2 = paint instanceof TextPaint;
            TextPaint textPaint = this.n;
            if (z2) {
                textPaint.set((TextPaint) paint);
            } else {
                textPaint.set(paint);
            }
            g();
        }
        int iH = this.c.h();
        int size = this.m.size();
        int iD = d(size);
        int i6 = iD - (this.s / size);
        if (this.o) {
            this.c.c(this.r);
        } else {
            boolean z3 = this.p;
            ua3 ua3Var = this.c;
            if (z3) {
                ua3Var.d(this.r);
            } else {
                ua3Var.b(this.r);
            }
        }
        if (this.r.getColor() != 0) {
            int iSave = canvas.save();
            try {
                this.q.set(0, 0, this.s, i5 - i3);
                canvas.translate(f, i3);
                canvas.drawRect(this.q, this.r);
                canvas.restoreToCount(iSave);
            } catch (Throwable th) {
                canvas.restoreToCount(iSave);
                throw th;
            }
        }
        this.r.set(paint);
        this.c.a(this.r);
        int iG = this.c.g(this.r);
        boolean z4 = iG > 0;
        int i7 = i5 - i3;
        int i8 = (i7 - this.t) / 4;
        if (z4) {
            ta3[] ta3VarArr = (ta3[]) ((Spanned) charSequence).getSpans(i, i2, ta3.class);
            if (ta3VarArr == null || ta3VarArr.length <= 0 || !wk1.b(i, charSequence, ta3VarArr[0])) {
                z = false;
            } else {
                this.q.set((int) f, i3, this.s, i3 + iG);
                canvas.drawRect(this.q, this.r);
                z = true;
            }
            this.q.set((int) f, i5 - iG, this.s, i5);
            canvas.drawRect(this.q, this.r);
        } else {
            z = false;
        }
        int i9 = iG / 2;
        int i10 = z ? iG : 0;
        int i11 = i7 - iG;
        int i12 = 0;
        int height = 0;
        while (i12 < size) {
            Layout layout = (Layout) this.m.get(i12);
            int iSave2 = canvas.save();
            int i13 = size;
            try {
                canvas.translate(f + (i12 * iD), i3);
                if (z4) {
                    Rect rect = this.q;
                    if (i12 == 0) {
                        rect.set(0, i10, iG, i11);
                    } else {
                        rect.set(-i9, i10, i9, i11);
                    }
                    canvas.drawRect(this.q, this.r);
                    if (i12 == i13 - 1) {
                        this.q.set((iD - iG) - i6, i10, iD - i6, i11);
                        canvas.drawRect(this.q, this.r);
                    }
                }
                canvas.translate(iH, iH + i8);
                layout.draw(canvas);
                if (layout.getHeight() > height) {
                    height = layout.getHeight();
                }
                canvas.restoreToCount(iSave2);
                i12++;
                i9 = i9;
                size = i13;
            } catch (Throwable th2) {
                canvas.restoreToCount(iSave2);
                throw th2;
            }
        }
    }

    public Layout e(int i) {
        int size = this.m.size();
        int iD = i / d(size);
        if (iD >= size) {
            return null;
        }
        return (Layout) this.m.get(iD);
    }

    public final void f(int i, int i2, b bVar) {
        a aVar = new a(i, i2, bVar);
        CharSequence charSequence = bVar.b;
        Spannable spannableString = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(bVar.b);
        StaticLayout staticLayout = new StaticLayout(spannableString, this.n, i2, b(bVar.a), 1.0f, 0.0f, false);
        ic3.a(spannableString, staticLayout);
        i(spannableString, aVar);
        this.m.add(i, staticLayout);
    }

    public final void g() {
        this.n.setFakeBoldText(this.o);
        int size = this.e.size();
        int iD = d(size) - (this.c.h() * 2);
        this.m.clear();
        int size2 = this.e.size();
        for (int i = 0; i < size2; i++) {
            f(i, iD, (b) this.e.get(i));
        }
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        boolean z = paint instanceof TextPaint;
        TextPaint textPaint = this.n;
        if (z) {
            textPaint.set((TextPaint) paint);
        } else {
            textPaint.set(paint);
        }
        g();
        if (this.m.size() > 0 && fontMetricsInt != null) {
            Iterator it = this.m.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                int height = ((Layout) it.next()).getHeight();
                if (height > i3) {
                    i3 = height;
                }
            }
            this.t = i3;
            int i4 = -(i3 + (this.c.h() * 2));
            fontMetricsInt.ascent = i4;
            fontMetricsInt.descent = 0;
            fontMetricsInt.top = i4;
            fontMetricsInt.bottom = 0;
        }
        return this.s;
    }

    public final boolean h(int i) {
        return this.s != i;
    }

    public final void i(Spannable spannable, Runnable runnable) {
        h7[] h7VarArr = (h7[]) spannable.getSpans(0, spannable.length(), h7.class);
        if (h7VarArr == null || h7VarArr.length <= 0 || h7VarArr.length <= 0) {
            return;
        }
        h7 h7Var = h7VarArr[0];
        throw null;
    }
}
