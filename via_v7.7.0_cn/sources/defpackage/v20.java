package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class v20 extends Drawable {
    public final Paint a;
    public final Path b;
    public final float c;
    public final float d;
    public int e;
    public int f;

    public v20(int i, float f, float f2) {
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Path();
        this.f = 255;
        this.c = Math.max(0.0f, f);
        this.d = Math.max(0.0f, f2);
        this.e = i;
        paint.setColor(i);
    }

    public static v20 d(int i, float f, float f2) {
        v20 v20Var = new v20(i, f);
        v20Var.a.setStyle(Paint.Style.STROKE);
        v20Var.a.setStrokeWidth(f2);
        return v20Var;
    }

    public final void a(float f, float f2, float f3, float f4) {
        Path path = this.b;
        if (f4 == 0.0f) {
            path.lineTo(f2, f3);
            return;
        }
        float f5 = 1.5f * f4;
        float f6 = f4 * 0.8f;
        float f7 = f4 * 0.3f;
        float f8 = f7 * 2.0f;
        float f9 = f3 + f6;
        float f10 = f3 + f8;
        float f11 = f3 + f7;
        path.cubicTo(f, f9, f, f10, f + f7, f11);
        this.b.cubicTo(f + f8, f3, f + f6, f3, f + f5, f3);
        this.b.lineTo(f2 - f5, f3);
        this.b.cubicTo(f2 - f6, f3, f2 - f8, f3, f2 - f7, f11);
        this.b.cubicTo(f2, f10, f2, f9, f2, f3 + f5);
    }

    public void b(Canvas canvas) {
        canvas.clipPath(this.b);
    }

    public void c(int i) {
        if (this.e == i) {
            return;
        }
        this.e = i;
        this.a.setColor(i);
        e();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        canvas.drawPath(this.b, this.a);
    }

    public final void e() {
        this.a.setAlpha(((Color.alpha(this.e) * this.f) + 127) / 255);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Rect bounds = getBounds();
        if (this.b.isEmpty()) {
            outline.setEmpty();
        } else {
            float f = this.c;
            if (f == this.d) {
                outline.setRoundRect(bounds, Math.min(f, Math.min(bounds.width(), bounds.height()) / 3.0f));
            } else if (Build.VERSION.SDK_INT >= 29 || this.b.isConvex()) {
                outline.setConvexPath(this.b);
            } else {
                outline.setEmpty();
            }
        }
        outline.setAlpha(this.a.getStyle() == Paint.Style.STROKE ? 0.0f : this.a.getAlpha() / 255.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.b.rewind();
        if (rect.isEmpty()) {
            return;
        }
        float strokeWidth = this.a.getStyle() == Paint.Style.STROKE ? this.a.getStrokeWidth() / 2.0f : 0.0f;
        float f = 2.0f * strokeWidth;
        float fWidth = rect.width() - f;
        float fHeight = rect.height() - f;
        if (fWidth <= 0.0f || fHeight <= 0.0f) {
            return;
        }
        float fMin = Math.min(fWidth, fHeight) / 3.0f;
        float fMin2 = Math.min(Math.max(0.0f, this.c - strokeWidth), fMin);
        float fMin3 = Math.min(Math.max(0.0f, this.d - strokeWidth), fMin);
        this.b.moveTo(0.0f, fMin2 * 1.5f);
        a(0.0f, fWidth, 0.0f, fMin2);
        this.b.lineTo(fWidth, fHeight - (1.5f * fMin3));
        a(fWidth, 0.0f, fHeight, -fMin3);
        this.b.close();
        this.b.offset(rect.left + strokeWidth, rect.top + strokeWidth);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.f == i) {
            return;
        }
        this.f = i;
        e();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.a.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public v20(int i, float f) {
        this(i, f, f);
    }
}
