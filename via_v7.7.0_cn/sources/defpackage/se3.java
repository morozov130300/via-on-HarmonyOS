package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class se3 extends LinearLayout {
    public Paint c;
    public Space e;
    public View.OnClickListener m;
    public final View.OnClickListener n;
    public int o;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends xc0 {
        public a() {
        }

        @Override // defpackage.xc0
        public void a(View view) {
            if (se3.this.m != null) {
                se3.this.m.onClick(view);
            }
        }
    }

    public se3(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.n = new a();
        this.o = 0;
        h();
    }

    public TextView b(int i, int i2) {
        return c(new ds1(i, getResources().getString(i2)));
    }

    public TextView c(ds1 ds1Var) {
        return d(ds1Var, indexOfChild(this.e));
    }

    public final TextView d(ds1 ds1Var, int i) {
        TextView textView = new TextView(getContext());
        boolean z = this.o == 1;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(z ? 0 : -2, -2, z ? 1.0f : 0.0f);
        textView.setId(ds1Var.a);
        textView.setBackgroundResource(mb2.c);
        textView.setText(ds1Var.b);
        textView.setTag(ub2.l1, Boolean.valueOf(ds1Var.d));
        g(textView);
        int iF = sn3.f(getContext(), 16.0f);
        textView.setPadding(iF, 0, iF, 0);
        textView.setMinHeight(sn3.f(getContext(), 48.0f));
        textView.setGravity(17);
        textView.setOnClickListener(this.n);
        od3.d(textView);
        addView(textView, i, layoutParams);
        return textView;
    }

    public TextView e(int i, int i2) {
        return f(new ds1(i, getResources().getString(i2)));
    }

    public TextView f(ds1 ds1Var) {
        return d(ds1Var, indexOfChild(this.e) + 1);
    }

    public final void g(TextView textView) {
        int iA = e00.a(getContext(), fb2.m);
        textView.setTextColor(new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{(iA & 16777215) | Integer.MIN_VALUE, Boolean.TRUE.equals(textView.getTag(ub2.l1)) ? xd3.f(getContext()) : iA}));
    }

    public final void h() {
        this.c = new Paint(1);
        setOrientation(0);
        this.e = new Space(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, s20.d(getContext(), kb2.L));
        if (this.o == 0) {
            layoutParams.weight = 1.0f;
        }
        this.e.setLayoutParams(layoutParams);
        addView(this.e);
        setWillNotDraw(false);
    }

    public void i() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof TextView) {
                g((TextView) childAt);
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.c.setColor(s20.b(getContext(), ib2.e));
        this.c.setStyle(Paint.Style.FILL);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 2.0f, this.c);
    }

    public void setOnMenuClickListener(View.OnClickListener onClickListener) {
        this.m = onClickListener;
    }

    public void setStyle(int i) {
        if (i == this.o) {
            return;
        }
        boolean z = i == 1;
        this.o = i;
        ((LinearLayout.LayoutParams) this.e.getLayoutParams()).weight = 0.0f;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (z) {
                if (childAt instanceof Space) {
                    ((LinearLayout.LayoutParams) childAt.getLayoutParams()).weight = 0.0f;
                } else {
                    childAt.getLayoutParams().width = 0;
                    ((LinearLayout.LayoutParams) childAt.getLayoutParams()).weight = 1.0f;
                }
            } else if (childAt instanceof Space) {
                ((LinearLayout.LayoutParams) childAt.getLayoutParams()).weight = 1.0f;
            } else {
                ((LinearLayout.LayoutParams) childAt.getLayoutParams()).weight = 0.0f;
                childAt.getLayoutParams().width = -2;
            }
        }
    }

    public se3(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public se3(Context context) {
        this(context, null);
    }
}
