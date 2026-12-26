package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class fu extends LinearLayout {
    public static final int q = ub2.K1;
    public static final int r = ub2.G1;
    public static final int s = ub2.H1;
    public static final int t = ub2.I1;
    public static final int u = ub2.L1;
    public static final int v = ub2.J1;
    public View.OnClickListener c;
    public View.OnLongClickListener e;
    public TextView m;
    public ImageView n;
    public FrameLayout o;
    public FrameLayout p;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends xc0 {
        public a() {
        }

        @Override // defpackage.xc0
        public void a(View view) {
            if (fu.this.c != null) {
                fu.this.c.onClick(view);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements View.OnLongClickListener {
        public b() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            return fu.this.e != null && fu.this.e.onLongClick(view);
        }
    }

    public fu(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = null;
        this.e = null;
        f();
    }

    public void c(View view) {
        if (view == null || view.getParent() == this.p) {
            return;
        }
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(view);
        }
        this.p.removeAllViews();
        this.p.addView(view);
        int measuredWidth = getMeasuredWidth();
        if (measuredWidth > 0) {
            i(measuredWidth);
        }
    }

    public final ImageView d(int i, int i2, int i3, View.OnClickListener onClickListener, View.OnLongClickListener onLongClickListener) {
        Context context = getContext();
        ImageView imageView = new ImageView(context);
        imageView.setId(i);
        imageView.setContentDescription(context.getString(i3));
        imageView.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 1.0f));
        int iD = s20.d(context, kb2.a);
        sn3.P(imageView, iD, iD);
        imageView.setBackgroundResource(mb2.c);
        imageView.setImageDrawable(i33.a(context, i2));
        imageView.setOnClickListener(onClickListener);
        imageView.setOnLongClickListener(onLongClickListener);
        ce3.n(imageView);
        return imageView;
    }

    public final View e(View.OnClickListener onClickListener, View.OnLongClickListener onLongClickListener) {
        Context context = getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        this.o = frameLayout;
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 1.0f));
        int iD = s20.d(context, kb2.a);
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        sn3.P(imageView, iD, iD);
        this.n.setImageDrawable(i33.a(context, mb2.e2));
        this.n.setImportantForAccessibility(2);
        ce3.n(this.n);
        TextView textView = new TextView(context);
        this.m = textView;
        textView.setId(u);
        this.m.setBackgroundResource(mb2.c);
        this.m.setPadding(0, 0, 0, sn3.f(context, 1.0f));
        this.m.setOnClickListener(onClickListener);
        this.m.setOnLongClickListener(onLongClickListener);
        this.m.setGravity(17);
        this.m.setTextColor(e00.a(context, fb2.j));
        this.m.setTextSize(1, 11.0f);
        this.m.setTypeface(Typeface.DEFAULT_BOLD);
        this.m.setText("1");
        this.o.addView(this.n, -1, -1);
        this.o.addView(this.m, -1, -1);
        return this.o;
    }

    public final void f() {
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.p = frameLayout;
        frameLayout.setId(q);
        this.p.setPaddingRelative(sn3.f(getContext(), 12.0f), 0, 0, 0);
        addView(this.p, 0, -1);
        a aVar = new a();
        b bVar = new b();
        addView(d(r, mb2.t, dc2.y9, aVar, bVar));
        addView(d(s, mb2.v0, dc2.z9, aVar, bVar));
        addView(d(t, mb2.C0, dc2.s6, aVar, bVar));
        addView(e(aVar, bVar));
        addView(d(v, mb2.P0, dc2.X7, aVar, bVar));
        postInvalidate();
    }

    public void g() {
        FrameLayout frameLayout = this.o;
        ObjectAnimator duration = ObjectAnimator.ofFloat(frameLayout, "translationY", 0.0f, frameLayout.getHeight() * (-0.3f), 0.0f).setDuration(280L);
        duration.setInterpolator(xd3.c());
        duration.start();
    }

    public void h() {
        if (this.p.getChildCount() == 0) {
            return;
        }
        findViewById(r).setVisibility(0);
        findViewById(s).setVisibility(0);
        ((LinearLayout.LayoutParams) this.p.getLayoutParams()).weight = 0.0f;
        this.p.removeAllViews();
    }

    public final void i(int i) {
        int i2;
        if (this.p.getChildCount() == 0) {
            return;
        }
        int iE = sn3.E(getContext(), i);
        if (iE < 420) {
            i2 = iE / 7;
        } else {
            i2 = iE > 900 ? 72 : 60;
        }
        int i3 = i2 <= 0 ? 6 : iE / i2;
        boolean z = i3 > 8;
        int i4 = (i3 - 3) - (z ? 2 : 0);
        findViewById(r).setVisibility(z ? 0 : 8);
        findViewById(s).setVisibility(z ? 0 : 8);
        ((LinearLayout.LayoutParams) this.p.getLayoutParams()).weight = i4;
        post(new Runnable() { // from class: eu
            @Override // java.lang.Runnable
            public final void run() {
                this.c.requestLayout();
            }
        });
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        i(i);
    }

    public void setAccentColor(int i) {
        sn3.O(i, (ImageView) findViewById(r), (ImageView) findViewById(s), (ImageView) findViewById(t), (ImageView) findViewById(v), this.n);
        this.m.setTextColor(i);
    }

    public void setOnItemClickListener(View.OnClickListener onClickListener) {
        this.c = onClickListener;
    }

    public void setOnItemLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.e = onLongClickListener;
    }

    public void setTabSize(int i) {
        this.m.setText(i <= 99 ? String.valueOf(i) : ":)");
        this.m.setContentDescription(getResources().getQuantityString(bc2.f, i, Integer.valueOf(i)));
    }

    public fu(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public fu(Context context) {
        this(context, null);
    }
}
