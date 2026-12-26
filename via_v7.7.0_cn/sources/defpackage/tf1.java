package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class tf1 extends LinearLayout {
    public int c;
    public int e;
    public int m;
    public int n;
    public int o;
    public final int[] p;
    public final int[] q;
    public Drawable r;
    public int s;
    public int t;
    public int u;
    public b v;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements View.OnClickListener {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            tf1.this.setHighlighted(this.a);
            if (tf1.this.v != null) {
                tf1.this.v.a(this.a);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface b {
        void a(int i);
    }

    public tf1(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = -1;
        this.p = new int[4];
        this.q = new int[4];
        b(context, attributeSet, i, 0);
    }

    public final void b(Context context, AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, kc2.a);
        this.e = typedArrayObtainStyledAttributes.getColor(kc2.d, 0);
        this.u = typedArrayObtainStyledAttributes.getDimensionPixelSize(kc2.j, 14);
        this.m = typedArrayObtainStyledAttributes.getColor(kc2.i, -16777216);
        this.n = typedArrayObtainStyledAttributes.getColor(kc2.f, -16776961);
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        this.o = typedArrayObtainStyledAttributes.getDimensionPixelSize(kc2.h, (int) TypedValue.applyDimension(1, 6.0f, displayMetrics));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(kc2.e, (int) TypedValue.applyDimension(1, 48.0f, displayMetrics));
        this.s = dimensionPixelSize;
        this.t = typedArrayObtainStyledAttributes.getDimensionPixelSize(kc2.c, dimensionPixelSize);
        Arrays.fill(this.p, typedArrayObtainStyledAttributes.getDimensionPixelSize(kc2.h, (int) TypedValue.applyDimension(1, 12.0f, displayMetrics)));
        Arrays.fill(this.q, typedArrayObtainStyledAttributes.getDimensionPixelSize(kc2.g, (int) TypedValue.applyDimension(1, 4.0f, displayMetrics)));
        this.r = typedArrayObtainStyledAttributes.getDrawable(kc2.b);
        typedArrayObtainStyledAttributes.recycle();
    }

    public void c(int i, int[] iArr, int i2) {
        d(getContext().getResources().getStringArray(i), iArr, i2);
    }

    public void d(String[] strArr, int[] iArr, int i) {
        int length = iArr.length;
        Drawable[] drawableArr = new Drawable[length];
        for (int i2 = 0; i2 < length; i2++) {
            drawableArr[i2] = s20.e(getContext(), iArr[i2]);
        }
        e(strArr, drawableArr, i);
    }

    public void e(String[] strArr, Drawable[] drawableArr, int i) {
        removeAllViews();
        this.c = i;
        int length = strArr.length;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        int[] iArr = this.q;
        layoutParams.leftMargin = iArr[0];
        layoutParams.topMargin = iArr[1];
        layoutParams.rightMargin = iArr[2];
        layoutParams.bottomMargin = iArr[3];
        layoutParams.weight = 1.0f;
        int i2 = this.s;
        if (i2 == 0) {
            i2 = this.t;
            this.s = i2;
        }
        if (this.t == 0) {
            this.t = i2;
        }
        int i3 = 0;
        while (i3 < length) {
            Drawable drawable = drawableArr[i3];
            drawable.setBounds(0, 0, this.s, this.t);
            TextView textView = new TextView(getContext());
            textView.setText(strArr[i3]);
            textView.setCompoundDrawables(null, drawable, null, null);
            textView.setGravity(17);
            textView.setTextSize(0, this.u);
            int[] iArr2 = this.p;
            textView.setPadding(iArr2[0], iArr2[1], iArr2[2], iArr2[3]);
            textView.setCompoundDrawablePadding(this.o);
            textView.setLayoutParams(layoutParams);
            textView.setMaxLines(1);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setBackground(this.r.mutate().getConstantState().newDrawable());
            textView.setClickable(true);
            textView.setFocusable(true);
            textView.setOnClickListener(new a(i3));
            f(textView, i3 == i);
            addView(textView);
            i3++;
        }
    }

    public final void f(TextView textView, boolean z) {
        if (textView == null) {
            return;
        }
        textView.setTextColor(z ? this.n : this.m);
        textView.setTypeface(Typeface.defaultFromStyle(z ? 1 : 0));
        Drawable drawable = textView.getCompoundDrawables()[1];
        if (drawable != null) {
            int i = this.e;
            if (i == 0) {
                drawable.setColorFilter(null);
                return;
            }
            if (z) {
                i = this.n;
            }
            drawable.setColorFilter(i, PorterDuff.Mode.SRC_ATOP);
        }
    }

    public int getHighlighted() {
        return this.c;
    }

    public void setHighlightChangedListener(b bVar) {
        this.v = bVar;
    }

    public void setHighlighted(int i) {
        int i2 = this.c;
        if (i == i2) {
            return;
        }
        f((TextView) getChildAt(i2), false);
        f((TextView) getChildAt(i), true);
        this.c = i;
    }

    public void setItemBackground(Drawable drawable) {
        this.r = drawable;
    }

    public void setItemBackgroundResource(int i) {
        if (i == 0) {
            return;
        }
        this.r = s20.e(getContext(), i);
    }

    public void setItemDrawablePadding(int i) {
        this.o = i;
    }

    public void setItemDrawableTint(int i) {
        this.e = i;
    }

    public void setItemDrawableWidth(int i) {
        this.s = i;
    }

    public void setItemDrawaleHeight(int i) {
        this.t = i;
    }

    public void setItemHighlightColor(int i) {
        this.n = i;
    }

    public void setItemTextColor(int i) {
        this.m = i;
    }

    public void setItemTextSize(int i) {
        this.u = i;
    }

    public tf1(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public tf1(Context context) {
        this(context, null);
    }
}
