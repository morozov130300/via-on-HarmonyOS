package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class kk extends LayerDrawable {
    public kk() {
        super(new Drawable[]{new ColorDrawable(0), new ColorDrawable(0), new ColorDrawable(0)});
        setId(0, 1);
    }

    public kk a(int i) {
        kk kkVar = new kk();
        Drawable.ConstantState constantState = getDrawable(0).getConstantState();
        if (constantState == null) {
            kkVar.g(i);
            return kkVar;
        }
        kkVar.e(constantState.newDrawable());
        kkVar.f(b());
        kkVar.g(((ColorDrawable) getDrawable(1)).getColor());
        return kkVar;
    }

    public int b() {
        return ((ColorDrawable) getDrawable(2)).getColor();
    }

    public boolean c() {
        return !(getDrawable(0) instanceof ColorDrawable);
    }

    public final void d() {
        Drawable drawable = getDrawable(0);
        if (drawable instanceof ColorDrawable) {
            ((ColorDrawable) drawable).setColor(0);
        } else {
            setDrawableByLayerId(1, new ColorDrawable(0));
        }
    }

    public void e(Drawable drawable) {
        if (drawable == null) {
            d();
            invalidateDrawable(getDrawable(0));
        } else {
            setDrawableByLayerId(1, drawable);
            invalidateDrawable(getDrawable(0));
        }
    }

    public void f(int i) {
        ((ColorDrawable) getDrawable(2)).setColor(i);
    }

    public void g(int i) {
        ((ColorDrawable) getDrawable(1)).setColor(i);
        invalidateDrawable(getDrawable(1));
    }
}
