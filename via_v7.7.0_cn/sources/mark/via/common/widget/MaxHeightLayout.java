package mark.via.common.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class MaxHeightLayout extends FrameLayout {
    public int c;

    public MaxHeightLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = -1;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0016 A[PHI: r1
  0x0016: PHI (r1v1 int) = (r1v0 int), (r1v2 int) binds: [B:6:0x000c, B:8:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int i3 = this.c;
        if (i3 > 0 && mode != 1073741824) {
            if (mode != 0) {
                int size = View.MeasureSpec.getSize(i2);
                i3 = this.c;
                if (size > i3) {
                    i2 = View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
                }
            } else {
                i2 = View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
            }
        }
        super.onMeasure(i, i2);
    }

    public void setMaxHeight(int i) {
        this.c = i;
        requestLayout();
    }

    public MaxHeightLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MaxHeightLayout(Context context) {
        this(context, null);
    }
}
