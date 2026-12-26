package defpackage;

import android.graphics.Canvas;
import android.text.Layout;
import android.text.Spanned;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class a43 {
    public static int a(Canvas canvas, CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            Layout layoutC = ic3.c(spanned);
            if (layoutC != null) {
                return layoutC.getWidth();
            }
            TextView textViewA = hd3.a(spanned);
            if (textViewA != null) {
                return (textViewA.getWidth() - textViewA.getPaddingLeft()) - textViewA.getPaddingRight();
            }
        }
        return canvas.getWidth();
    }
}
