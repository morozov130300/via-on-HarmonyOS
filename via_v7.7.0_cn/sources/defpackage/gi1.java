package defpackage;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class gi1 implements fi1 {
    public static final fi1 a = new gi1();

    public static float e(RecyclerView recyclerView, View view) {
        int childCount = recyclerView.getChildCount();
        float f = 0.0f;
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            if (childAt != view) {
                float fR = nm3.r(childAt);
                if (fR > f) {
                    f = fR;
                }
            }
        }
        return f;
    }

    @Override // defpackage.fi1
    public void a(View view) {
        Object tag = view.getTag(rb2.a);
        if (tag instanceof Float) {
            nm3.b0(view, ((Float) tag).floatValue());
        }
        view.setTag(rb2.a, null);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
    }

    @Override // defpackage.fi1
    public void d(Canvas canvas, RecyclerView recyclerView, View view, float f, float f2, int i, boolean z) {
        if (z && view.getTag(rb2.a) == null) {
            Float fValueOf = Float.valueOf(nm3.r(view));
            nm3.b0(view, e(recyclerView, view) + 1.0f);
            view.setTag(rb2.a, fValueOf);
        }
        view.setTranslationX(f);
        view.setTranslationY(f2);
    }

    @Override // defpackage.fi1
    public void b(View view) {
    }

    @Override // defpackage.fi1
    public void c(Canvas canvas, RecyclerView recyclerView, View view, float f, float f2, int i, boolean z) {
    }
}
