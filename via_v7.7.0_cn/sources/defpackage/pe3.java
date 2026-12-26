package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class pe3 extends LinearLayout {
    public static final int o = ub2.C1;
    public static final int p = ub2.A1;
    public static final int q = ub2.B1;
    public Space c;
    public final List e;
    public Paint m;
    public int n;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends xc0 {
        public final /* synthetic */ View.OnClickListener c;

        public a(View.OnClickListener onClickListener) {
            this.c = onClickListener;
        }

        @Override // defpackage.xc0
        public void a(View view) {
            this.c.onClick(view);
        }
    }

    public pe3(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e = new ArrayList();
        n();
    }

    public static /* synthetic */ void a(View view) {
        Activity activityA = s20.a(view.getContext());
        if (activityA != null) {
            activityA.onBackPressed();
        }
    }

    private void setNavigationView(View view) {
        i(view);
    }

    public final void b(View view) {
        addView(view, indexOfChild(this.c));
    }

    public void c(View view) {
        b(view);
    }

    public void d(int i, int i2, View.OnClickListener onClickListener) {
        h(getResources().getString(i), i2, onClickListener);
    }

    public void e(int i, View.OnClickListener onClickListener) {
        d(i, 0, onClickListener);
    }

    public void f(ds1 ds1Var, Drawable drawable, View.OnClickListener onClickListener) {
        if (findViewById(ds1Var.a) != null) {
            py1.a("The menu item id must be unique");
            return;
        }
        this.e.add(ds1Var);
        View viewL = l(drawable, ds1Var.b, onClickListener == null ? null : new a(onClickListener));
        viewL.setId(ds1Var.a);
        viewL.setSaveFromParentEnabled(false);
        k(viewL, null);
        j(viewL);
    }

    public void g(ds1 ds1Var, View.OnClickListener onClickListener) {
        f(ds1Var, i33.a(getContext(), ds1Var.c), onClickListener);
    }

    public String getSearchViewContent() {
        EditText editText = (EditText) findViewById(q);
        if (editText != null) {
            return editText.getText().toString();
        }
        return null;
    }

    public void h(String str, int i, View.OnClickListener onClickListener) {
        g(new ds1(sn3.j(), str, i), onClickListener);
    }

    public final void i(View view) {
        addView(view, 0);
    }

    public final void j(View view) {
        addView(view);
    }

    public final void k(View view, Integer num) {
        for (ds1 ds1Var : this.e) {
            if (ds1Var.a == view.getId() && ds1Var.d) {
                num = Integer.valueOf(xd3.f(getContext()));
                break;
            }
        }
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(num != null ? num.intValue() : e00.a(getContext(), fb2.m));
        } else if (view instanceof ImageView) {
            ((ImageView) view).setColorFilter(num != null ? num.intValue() : e00.a(getContext(), fb2.j));
        }
    }

    public final View l(Drawable drawable, String str, View.OnClickListener onClickListener) {
        View view;
        if (drawable != null) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageDrawable(drawable);
            imageView.setContentDescription(str);
            view = imageView;
        } else {
            TextView textView = new TextView(getContext());
            textView.setTextSize(0, s20.d(getContext(), kb2.o));
            textView.setText(str);
            textView.setSingleLine();
            textView.setMaxLines(1);
            textView.setLines(1);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setGravity(17);
            textView.setAllCaps(true);
            od3.d(textView);
            view = textView;
        }
        sn3.P(view, s20.d(getContext(), kb2.c), 0);
        sn3.K(view, s20.e(view.getContext(), mb2.c));
        view.setOnClickListener(onClickListener);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(drawable == null ? -2 : s20.d(getContext(), kb2.d), -1);
        int iM = (int) m(1.0f);
        layoutParams.leftMargin = iM;
        layoutParams.rightMargin = iM;
        layoutParams.topMargin = iM;
        layoutParams.bottomMargin = iM;
        view.setLayoutParams(layoutParams);
        return view;
    }

    public final float m(float f) {
        return TypedValue.applyDimension(1, f, getResources().getDisplayMetrics());
    }

    public final void n() {
        this.m = new Paint(1);
        setWillNotDraw(false);
        setOrientation(0);
        this.c = new Space(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, s20.d(getContext(), kb2.K));
        layoutParams.weight = 1.0f;
        this.c.setLayoutParams(layoutParams);
        addView(this.c);
        this.n = s20.b(getContext(), ib2.e);
    }

    public void o() {
        for (int i = 0; i < getChildCount(); i++) {
            k(getChildAt(i), null);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.m.setColor(this.n);
        this.m.setStyle(Paint.Style.FILL);
        canvas.drawRect(0.0f, getMeasuredHeight() - 2, getMeasuredWidth(), getMeasuredHeight(), this.m);
    }

    public void p(int i, boolean z) {
        View viewFindViewById = findViewById(i);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(z ? 0 : 8);
        }
    }

    public void q(int i, int i2) {
        r(i, i2, new View.OnClickListener() { // from class: oe3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                pe3.a(view);
            }
        });
    }

    public void r(int i, int i2, View.OnClickListener onClickListener) {
        s(i33.a(getContext(), i), getResources().getString(i2), onClickListener);
    }

    public void s(Drawable drawable, String str, View.OnClickListener onClickListener) {
        int i = p;
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            View viewL = l(drawable, str, onClickListener);
            viewL.setId(i);
            k(viewL, null);
            setNavigationView(viewL);
            return;
        }
        if (viewFindViewById instanceof ImageView) {
            ((ImageView) viewFindViewById).setImageDrawable(drawable);
            viewFindViewById.setContentDescription(str);
        } else if (viewFindViewById instanceof TextView) {
            ((TextView) viewFindViewById).setText(str);
        }
        viewFindViewById.setOnClickListener(onClickListener);
    }

    public void setContentColor(int i) {
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            k(getChildAt(i2), Integer.valueOf(i));
        }
    }

    public void setDividerColor(int i) {
        if (i == this.n) {
            return;
        }
        this.n = i;
        invalidate();
    }

    public void setMenusVisible(boolean z) {
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            p(((ds1) it.next()).a, z);
        }
    }

    public void setSearchViewVisible(boolean z) {
        View viewFindViewById = findViewById(q);
        if (viewFindViewById != null) {
            if ((viewFindViewById.getVisibility() == 0) == z) {
                return;
            }
            viewFindViewById.setVisibility(z ? 0 : 8);
        }
    }

    public void setTitle(CharSequence charSequence) {
        int i = o;
        TextView textView = (TextView) findViewById(i);
        if (textView == null) {
            textView = new TextView(getContext());
            textView.setTextSize(0, s20.d(getContext(), kb2.m));
            textView.setTextColor(e00.a(getContext(), fb2.m));
            textView.setSingleLine();
            textView.setMaxLines(1);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setGravity(16);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
            layoutParams.gravity = 16;
            layoutParams.weight = 24.0f;
            textView.setLayoutParams(layoutParams);
            textView.setId(i);
            ce3.o(textView);
            od3.d(textView);
            textView.setTypeface(textView.getTypeface(), 1);
            b(textView);
        }
        if (charSequence == null) {
            textView.setVisibility(8);
        } else {
            textView.setText(charSequence);
            textView.setVisibility(0);
        }
    }

    public pe3(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public pe3(Context context) {
        this(context, null);
    }
}
