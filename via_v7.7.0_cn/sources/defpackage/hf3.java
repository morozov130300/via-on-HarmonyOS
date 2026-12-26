package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.ImageView;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class hf3 extends ImageView implements hf {
    public final bf c;
    public int e;
    public int m;

    public hf3(Context context) {
        super(context);
        this.c = Build.VERSION.SDK_INT >= 31 ? new bf(this, false, new Consumer() { // from class: gf3
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                super/*android.widget.ImageView*/.draw((Canvas) obj);
            }
        }) : null;
        b();
    }

    public final void b() {
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    public void c() {
        d(false, getWidth(), getHeight());
    }

    public final void d(boolean z, int i, int i2) {
        int i3;
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        int paddingLeft = (i - getPaddingLeft()) - getPaddingRight();
        int paddingTop = (i2 - getPaddingTop()) - getPaddingBottom();
        if (paddingLeft <= 0 || paddingTop <= 0) {
            return;
        }
        if (z && this.e == paddingLeft && paddingTop < (i3 = this.m)) {
            paddingTop = i3;
        } else {
            this.e = paddingLeft;
            this.m = paddingTop;
        }
        drawable.setBounds(0, 0, paddingLeft, paddingTop);
        Matrix imageMatrix = getImageMatrix();
        imageMatrix.reset();
        setImageMatrix(imageMatrix);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        bf bfVar = this.c;
        if (bfVar != null) {
            bfVar.b(canvas);
        } else {
            super.draw(canvas);
        }
    }

    @Override // defpackage.hf
    public bf getBlurSource() {
        return this.c;
    }

    @Override // android.widget.ImageView
    public boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        d(true, i3 - i, i4 - i2);
        return frame;
    }
}
