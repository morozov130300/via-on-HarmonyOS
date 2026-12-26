package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class zw extends Drawable {
    public final b a;
    public final Paint b;
    public final Matrix c;

    public zw(b bVar) {
        this.c = new Matrix();
        this.a = bVar;
        this.b = new Paint(3);
    }

    public static int b(Resources resources) {
        if (resources == null) {
            return 160;
        }
        return resources.getDisplayMetrics().densityDpi;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.a.a.isRecycled() || getBounds().isEmpty()) {
            return;
        }
        int iSave = canvas.save();
        canvas.clipRect(getBounds());
        canvas.drawBitmap(this.a.a, this.c, this.b);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.a.a.getScaledHeight(this.a.b);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.a.a.getScaledWidth(this.a.b);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return (this.a.a.hasAlpha() || this.b.getAlpha() < 255) ? -3 : -1;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        int width = this.a.a.getWidth();
        int height = this.a.a.getHeight();
        if (rect.isEmpty() || width <= 0 || height <= 0) {
            this.c.reset();
            return;
        }
        float f = width;
        float f2 = height;
        float fMax = Math.max(rect.width() / f, rect.height() / f2);
        float fWidth = rect.left + ((rect.width() - (f * fMax)) / 2.0f);
        float fHeight = rect.top + ((rect.height() - (f2 * fMax)) / 2.0f);
        this.c.setScale(fMax, fMax);
        this.c.postTranslate(fWidth, fHeight);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.b.getAlpha() != i) {
            this.b.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class b extends Drawable.ConstantState {
        public final Bitmap a;
        public final int b;

        public b(Bitmap bitmap, int i) {
            this.a = bitmap;
            this.b = i;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new zw(new b(this.a, zw.b(resources)));
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new zw(this);
        }
    }

    public zw(Resources resources, Bitmap bitmap) {
        this(new b(bitmap, b(resources)));
    }
}
