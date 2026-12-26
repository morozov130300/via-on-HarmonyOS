package com.tuyafeng.support.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager2.widget.ViewPager2;
import defpackage.kc2;
import defpackage.m22;
import defpackage.mb2;
import defpackage.s20;
import defpackage.su1;
import defpackage.ub2;
import defpackage.xu;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class TabLayout extends HorizontalScrollView {
    public static final int[] Q = {R.attr.textColorPrimary, R.attr.padding, R.attr.paddingLeft, R.attr.paddingRight};
    public int A;
    public int B;
    public int C;
    public ColorStateList D;
    public int E;
    public int F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public Typeface K;
    public int L;
    public int M;
    public int N;
    public int O;
    public String[] P;
    public LinearLayout c;
    public LinearLayout.LayoutParams e;
    public final c m;
    public ViewPager2.i n;
    public ViewPager2 o;
    public int p;
    public int q;
    public float r;
    public Paint s;
    public Paint t;
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements View.OnClickListener {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int currentItem = TabLayout.this.o.getCurrentItem();
            int i = this.a;
            TabLayout tabLayout = TabLayout.this;
            if (currentItem == i) {
                TabLayout.e(tabLayout);
                return;
            }
            TabLayout.this.u(tabLayout.c.getChildAt(TabLayout.this.o.getCurrentItem()));
            TabLayout.this.o.setCurrentItem(this.a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface b {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m = new c(this, 0 == true ? 1 : 0);
        this.q = 0;
        this.r = 0.0f;
        this.v = 2;
        this.w = 0;
        this.y = 0;
        this.z = 0;
        this.B = 12;
        this.C = 14;
        this.D = null;
        this.E = 0;
        this.F = 0;
        this.G = false;
        this.I = false;
        this.J = true;
        this.K = null;
        this.L = 0;
        this.N = 0;
        this.O = mb2.d;
        setFillViewport(true);
        setWillNotDraw(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(0);
        addView(this.c);
        Paint paint = new Paint();
        this.s = paint;
        paint.setAntiAlias(true);
        this.s.setStyle(Paint.Style.FILL);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.M = (int) TypedValue.applyDimension(1, this.M, displayMetrics);
        this.v = (int) TypedValue.applyDimension(1, this.v, displayMetrics);
        this.w = (int) TypedValue.applyDimension(1, this.w, displayMetrics);
        this.z = (int) TypedValue.applyDimension(1, this.z, displayMetrics);
        this.B = (int) TypedValue.applyDimension(1, this.B, displayMetrics);
        this.y = (int) TypedValue.applyDimension(1, this.y, displayMetrics);
        this.C = (int) TypedValue.applyDimension(2, this.C, displayMetrics);
        Paint paint2 = new Paint();
        this.t = paint2;
        paint2.setAntiAlias(true);
        this.t.setStrokeWidth(this.y);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Q);
        int color = typedArrayObtainStyledAttributes.getColor(0, s20.b(context, R.color.black));
        this.x = color;
        this.A = color;
        this.u = color;
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.E = dimensionPixelSize > 0 ? dimensionPixelSize : typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.F = dimensionPixelSize <= 0 ? typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0) : dimensionPixelSize;
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, kc2.o);
        this.u = typedArrayObtainStyledAttributes2.getColor(kc2.s, this.u);
        this.v = typedArrayObtainStyledAttributes2.getDimensionPixelSize(kc2.t, this.v);
        this.x = typedArrayObtainStyledAttributes2.getColor(kc2.F, this.x);
        this.w = typedArrayObtainStyledAttributes2.getDimensionPixelSize(kc2.G, this.w);
        this.A = typedArrayObtainStyledAttributes2.getColor(kc2.p, this.A);
        this.y = typedArrayObtainStyledAttributes2.getDimensionPixelSize(kc2.r, this.y);
        this.z = typedArrayObtainStyledAttributes2.getDimensionPixelSize(kc2.q, this.z);
        this.G = typedArrayObtainStyledAttributes2.getBoolean(kc2.w, this.G);
        this.M = typedArrayObtainStyledAttributes2.getDimensionPixelSize(kc2.v, this.M);
        this.I = typedArrayObtainStyledAttributes2.getBoolean(kc2.u, this.I);
        this.B = typedArrayObtainStyledAttributes2.getDimensionPixelSize(kc2.y, this.B);
        this.O = typedArrayObtainStyledAttributes2.getResourceId(kc2.x, this.O);
        this.C = typedArrayObtainStyledAttributes2.getDimensionPixelSize(kc2.D, this.C);
        this.D = typedArrayObtainStyledAttributes2.hasValue(kc2.B) ? typedArrayObtainStyledAttributes2.getColorStateList(kc2.B) : null;
        this.L = typedArrayObtainStyledAttributes2.getInt(kc2.E, this.L);
        this.J = typedArrayObtainStyledAttributes2.getBoolean(kc2.z, this.J);
        int i2 = typedArrayObtainStyledAttributes2.getInt(kc2.A, 150);
        String string = typedArrayObtainStyledAttributes2.getString(kc2.C);
        typedArrayObtainStyledAttributes2.recycle();
        if (this.D == null) {
            this.D = m(color, color, Color.argb(i2, Color.red(color), Color.green(color), Color.blue(color)));
        }
        this.K = Typeface.create(string == null ? "sans-serif-medium" : string, this.L);
        r();
        this.e = this.G ? new LinearLayout.LayoutParams(0, -1, 1.0f) : new LinearLayout.LayoutParams(-2, -1);
    }

    public static /* synthetic */ b e(TabLayout tabLayout) {
        tabLayout.getClass();
        return null;
    }

    public int getCurrentPosition() {
        return this.q;
    }

    public float getCurrentPositionOffset() {
        return this.r;
    }

    public int getDividerColor() {
        return this.A;
    }

    public int getDividerPadding() {
        return this.z;
    }

    public int getDividerWidth() {
        return this.y;
    }

    public int getIndicatorColor() {
        return this.u;
    }

    public m22 getIndicatorCoordinates() {
        int i;
        View childAt = this.c.getChildAt(this.q);
        float left = childAt.getLeft();
        float right = childAt.getRight();
        if (this.r > 0.0f && (i = this.q) < this.p - 1) {
            View childAt2 = this.c.getChildAt(i + 1);
            float left2 = childAt2.getLeft();
            float right2 = childAt2.getRight();
            float f = this.r;
            left = (left2 * f) + ((1.0f - f) * left);
            right = (right2 * f) + ((1.0f - f) * right);
        }
        return new m22(Float.valueOf(left), Float.valueOf(right));
    }

    public int getIndicatorHeight() {
        return this.v;
    }

    public int getScrollOffset() {
        return this.M;
    }

    public boolean getShouldExpand() {
        return this.G;
    }

    public int getTabBackground() {
        return this.O;
    }

    public int getTabCount() {
        return this.p;
    }

    public int getTabPaddingLeftRight() {
        return this.B;
    }

    public LinearLayout getTabsContainer() {
        return this.c;
    }

    public ColorStateList getTextColor() {
        return this.D;
    }

    public int getTextSize() {
        return this.C;
    }

    public int getUnderlineColor() {
        return this.x;
    }

    public int getUnderlineHeight() {
        return this.w;
    }

    public final void k(int i, CharSequence charSequence, View view) {
        TextView textView = (TextView) view.findViewById(ub2.O0);
        if (textView != null && charSequence != null) {
            textView.setText(charSequence);
        }
        view.setFocusable(true);
        view.setOnClickListener(new a(i));
        this.c.addView(view, i, this.e);
    }

    public final ColorStateList l(int i) {
        return new ColorStateList(new int[][]{new int[0]}, new int[]{i});
    }

    public final ColorStateList m(int i, int i2, int i3) {
        return new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, new int[]{R.attr.state_selected}, new int[0]}, new int[]{i, i2, i3});
    }

    public final TextView n() {
        TextView textView = new TextView(getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        textView.setId(ub2.O0);
        textView.setMaxLines(1);
        textView.setGravity(17);
        return textView;
    }

    public void o() {
        this.c.removeAllViews();
        this.p = this.o.getAdapter().g();
        int i = 0;
        while (i < this.p) {
            if (this.H) {
                su1.a(this.o.getAdapter());
                throw null;
            }
            TextView textViewN = n();
            String[] strArr = this.P;
            k(i, i >= strArr.length ? "EMPTY" : strArr[i], textViewN);
            i++;
        }
        w();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewPager2 viewPager2 = this.o;
        if (viewPager2 != null) {
            viewPager2.n(this.m);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isInEditMode() || this.p == 0) {
            return;
        }
        int height = getHeight();
        int i = this.y;
        if (i > 0) {
            this.t.setStrokeWidth(i);
            this.t.setColor(this.A);
            for (int i2 = 0; i2 < this.p - 1; i2++) {
                View childAt = this.c.getChildAt(i2);
                canvas.drawLine(childAt.getRight(), this.z, childAt.getRight(), height - this.z, this.t);
            }
        }
        if (this.w > 0) {
            this.s.setColor(this.x);
            canvas.drawRect(this.E, height - this.w, this.c.getWidth() + this.F, height, this.s);
        }
        if (this.v > 0) {
            this.s.setColor(this.u);
            m22 indicatorCoordinates = getIndicatorCoordinates();
            canvas.drawRect(((Float) indicatorCoordinates.a).floatValue() + this.E, height - this.v, ((Float) indicatorCoordinates.b).floatValue() + this.E, height, this.s);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.I && this.c.getChildCount() > 0) {
            int width = (getWidth() / 2) - (this.c.getChildAt(0).getMeasuredWidth() / 2);
            this.F = width;
            this.E = width;
        }
        boolean z2 = this.I;
        if (z2 || this.E > 0 || this.F > 0) {
            this.c.setMinimumWidth(z2 ? getWidth() : (getWidth() - this.E) - this.F);
            setClipToPadding(false);
        }
        setPadding(this.E, getPaddingTop(), this.F, getPaddingBottom());
        if (this.M == 0) {
            this.M = (getWidth() / 2) - this.E;
        }
        ViewPager2 viewPager2 = this.o;
        if (viewPager2 != null) {
            this.q = viewPager2.getCurrentItem();
        }
        this.r = 0.0f;
        p(this.q, 0);
        v(this.q);
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        int i = savedState.c;
        this.q = i;
        if (i != 0 && this.c.getChildCount() > 0) {
            u(this.c.getChildAt(0));
            q(this.c.getChildAt(this.q));
        }
        requestLayout();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.c = this.q;
        return savedState;
    }

    public final void p(int i, int i2) {
        if (this.p == 0) {
            return;
        }
        int left = this.c.getChildAt(i).getLeft() + i2;
        if (i > 0 || i2 > 0) {
            int i3 = left - this.M;
            m22 indicatorCoordinates = getIndicatorCoordinates();
            left = (int) (i3 + ((((Float) indicatorCoordinates.b).floatValue() - ((Float) indicatorCoordinates.a).floatValue()) / 2.0f));
        }
        if (left != this.N) {
            this.N = left;
            scrollTo(left, 0);
        }
    }

    public final void q(View view) {
        if (view != null) {
            TextView textView = (TextView) view.findViewById(ub2.O0);
            if (textView != null) {
                textView.setSelected(true);
            }
            if (this.H) {
                su1.a(this.o.getAdapter());
                throw null;
            }
        }
    }

    public final void r() {
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), Math.max(this.v, this.w));
    }

    public void s(Typeface typeface, int i) {
        this.K = typeface;
        this.L = i;
        w();
    }

    public void setAllCaps(boolean z) {
        this.J = z;
    }

    public void setDividerColor(int i) {
        this.A = i;
        invalidate();
    }

    public void setDividerColorResource(int i) {
        this.A = s20.b(getContext(), i);
        invalidate();
    }

    public void setDividerPadding(int i) {
        this.z = i;
        invalidate();
    }

    public void setDividerWidth(int i) {
        this.y = i;
        invalidate();
    }

    public void setIndicatorColor(int i) {
        this.u = i;
        invalidate();
    }

    public void setIndicatorColorResource(int i) {
        this.u = s20.b(getContext(), i);
        invalidate();
    }

    public void setIndicatorHeight(int i) {
        this.v = i;
        invalidate();
    }

    public void setOnPageChangeListener(ViewPager2.i iVar) {
        this.n = iVar;
    }

    public void setScrollOffset(int i) {
        this.M = i;
        invalidate();
    }

    public void setShouldExpand(boolean z) {
        this.G = z;
        if (this.o != null) {
            requestLayout();
        }
    }

    public void setTabBackground(int i) {
        this.O = i;
    }

    public void setTabPaddingLeftRight(int i) {
        this.B = i;
        w();
    }

    public void setTextColor(int i) {
        setTextColor(l(i));
    }

    public void setTextColorResource(int i) {
        setTextColor(s20.b(getContext(), i));
    }

    public void setTextColorStateListResource(int i) {
        setTextColor(s20.c(getContext(), i));
    }

    public void setTextSize(int i) {
        this.C = i;
        w();
    }

    public void setUnderlineColor(int i) {
        this.x = i;
        invalidate();
    }

    public void setUnderlineColorResource(int i) {
        this.x = s20.b(getContext(), i);
        invalidate();
    }

    public void setUnderlineHeight(int i) {
        this.w = i;
        invalidate();
    }

    public void t(ViewPager2 viewPager2, String[] strArr) {
        this.P = strArr;
        this.o = viewPager2;
        if (viewPager2.getAdapter() == null) {
            xu.a("ViewPager does not have adapter instance.");
            return;
        }
        viewPager2.getAdapter();
        this.H = false;
        viewPager2.g(this.m);
        o();
    }

    public final void u(View view) {
        if (view != null) {
            TextView textView = (TextView) view.findViewById(ub2.O0);
            if (textView != null) {
                textView.setSelected(false);
            }
            if (this.H) {
                su1.a(this.o.getAdapter());
                throw null;
            }
        }
    }

    public final void v(int i) {
        for (int i2 = 0; i2 < this.p; i2++) {
            View childAt = this.c.getChildAt(i2);
            if (i2 == i) {
                q(childAt);
            } else {
                u(childAt);
            }
        }
    }

    public final void w() {
        for (int i = 0; i < this.p; i++) {
            View childAt = this.c.getChildAt(i);
            childAt.setBackgroundResource(this.O);
            childAt.setPadding(this.B, childAt.getPaddingTop(), this.B, childAt.getPaddingBottom());
            TextView textView = (TextView) childAt.findViewById(ub2.O0);
            if (textView != null) {
                textView.setTextColor(this.D);
                textView.setTypeface(this.K, this.L);
                textView.setTextSize(0, this.C);
                if (this.J) {
                    textView.setAllCaps(true);
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c extends ViewPager2.i {
        public c() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void a(int i) {
            if (i == 0) {
                TabLayout tabLayout = TabLayout.this;
                tabLayout.p(tabLayout.o.getCurrentItem(), 0);
            }
            ViewPager2.i iVar = TabLayout.this.n;
            if (iVar != null) {
                iVar.a(i);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void b(int i, float f, int i2) {
            TabLayout.this.q = i;
            TabLayout.this.r = f;
            TabLayout.this.p(i, TabLayout.this.p > 0 ? (int) (TabLayout.this.c.getChildAt(i).getWidth() * f) : 0);
            TabLayout.this.invalidate();
            ViewPager2.i iVar = TabLayout.this.n;
            if (iVar != null) {
                iVar.b(i, f, i2);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void c(int i) {
            TabLayout.this.v(i);
            TabLayout.this.q(TabLayout.this.c.getChildAt(i));
            if (i > 0) {
                TabLayout.this.u(TabLayout.this.c.getChildAt(i - 1));
            }
            if (i < TabLayout.this.o.getAdapter().g() - 1) {
                TabLayout.this.u(TabLayout.this.c.getChildAt(i + 1));
            }
            ViewPager2.i iVar = TabLayout.this.n;
            if (iVar != null) {
                iVar.c(i);
            }
        }

        public /* synthetic */ c(TabLayout tabLayout, a aVar) {
            this();
        }
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.D = colorStateList;
        w();
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public int c;

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.c = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.c);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public /* synthetic */ SavedState(Parcel parcel, a aVar) {
            this(parcel);
        }
    }

    public void setOnTabReselectedListener(b bVar) {
    }

    public TabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TabLayout(Context context) {
        this(context, null);
    }
}
