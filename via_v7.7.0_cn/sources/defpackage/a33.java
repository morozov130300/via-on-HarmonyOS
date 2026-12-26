package defpackage;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class a33 extends Drawable implements Drawable.Callback {
    public final Drawable c;
    public final int e;
    public final int m;
    public Bitmap o;
    public ColorFilter p;
    public ColorStateList q;
    public final Paint n = new Paint(3);
    public PorterDuff.Mode r = PorterDuff.Mode.SRC_IN;

    public a33(Drawable drawable) {
        this.e = drawable == null ? 96 : drawable.getIntrinsicWidth();
        this.m = drawable != null ? drawable.getIntrinsicHeight() : 96;
        Drawable colorDrawable = drawable == null ? new ColorDrawable(0) : drawable.mutate();
        this.c = colorDrawable;
        colorDrawable.setCallback(this);
    }

    public void a(Bitmap bitmap) {
        this.o = bitmap;
        this.c.setCallback(null);
        invalidateSelf();
    }

    public final void b() {
        ColorFilter porterDuffColorFilter = this.p;
        if (porterDuffColorFilter == null && this.q != null && this.r != null) {
            porterDuffColorFilter = new PorterDuffColorFilter(this.q.getColorForState(getState(), this.q.getDefaultColor()), this.r);
        }
        this.n.setColorFilter(porterDuffColorFilter);
        this.c.setColorFilter(porterDuffColorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.o;
        if (bitmap == null) {
            this.c.draw(canvas);
        } else {
            canvas.drawBitmap(bitmap, (Rect) null, getBounds(), this.n);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.n.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.n.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.m;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.q;
        if (colorStateList == null || !colorStateList.isStateful()) {
            return this.o == null && this.c.isStateful();
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.c.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        return zn0.a(this.c, i);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        return this.c.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean state = this.c.setState(iArr);
        b();
        invalidateSelf();
        if (state) {
            return true;
        }
        ColorStateList colorStateList = this.q;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.n.setAlpha(i);
        this.c.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.p = colorFilter;
        b();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.q = colorStateList;
        b();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.r = mode;
        b();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        return this.c.setVisible(z, z2) || super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }
}
