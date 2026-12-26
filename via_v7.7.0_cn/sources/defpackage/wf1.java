package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class wf1 extends TextView {
    public float c;
    public float e;
    public int m;

    public wf1(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, kc2.k);
        this.c = typedArrayObtainStyledAttributes.getDimension(kc2.n, 0.0f);
        this.e = typedArrayObtainStyledAttributes.getDimension(kc2.l, 0.0f);
        this.m = typedArrayObtainStyledAttributes.getColor(kc2.m, 0);
        typedArrayObtainStyledAttributes.recycle();
        e();
    }

    public final int a(Drawable drawable) {
        if (drawable == null) {
            return 0;
        }
        float f = this.e;
        if (f > 0.0f) {
            return (int) f;
        }
        if (this.c > 0.0f) {
            return drawable.getIntrinsicWidth() <= 0 ? (int) this.c : (int) (drawable.getIntrinsicHeight() * (this.c / drawable.getIntrinsicWidth()));
        }
        return drawable.getIntrinsicHeight();
    }

    public final int b(Drawable drawable) {
        if (drawable == null) {
            return 0;
        }
        float f = this.c;
        if (f > 0.0f) {
            return (int) f;
        }
        if (this.e > 0.0f) {
            return drawable.getIntrinsicHeight() <= 0 ? (int) this.e : (int) (drawable.getIntrinsicWidth() * (this.e / drawable.getIntrinsicHeight()));
        }
        return drawable.getIntrinsicWidth();
    }

    public final void c(Drawable drawable, int i, int i2, int i3) {
        if (drawable == null) {
            return;
        }
        if (i != 0) {
            bo0.b(drawable, i);
        }
        drawable.setBounds(0, 0, i2, i3);
    }

    public void d(float f, float f2) {
        this.e = f2;
        this.c = f;
        e();
    }

    public final void e() {
        if (this.c > 0.0f || this.e > 0.0f) {
            Drawable[] compoundDrawables = getCompoundDrawables();
            setCompoundDrawablesWithIntrinsicBounds(compoundDrawables[0], compoundDrawables[1], compoundDrawables[2], compoundDrawables[3]);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        c(drawable, this.m, b(drawable), a(drawable));
        c(drawable3, this.m, b(drawable3), a(drawable3));
        c(drawable2, this.m, b(drawable2), a(drawable2));
        c(drawable4, this.m, b(drawable4), a(drawable4));
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        c(drawable, this.m, b(drawable), a(drawable));
        c(drawable3, this.m, b(drawable3), a(drawable3));
        c(drawable2, this.m, b(drawable2), a(drawable2));
        c(drawable4, this.m, b(drawable4), a(drawable4));
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    public void setDrawableTint(int i) {
        if (this.m == i) {
            return;
        }
        this.m = i;
        e();
    }

    public wf1(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public wf1(Context context) {
        this(context, null);
    }
}
