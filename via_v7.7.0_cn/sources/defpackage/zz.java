package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class zz extends LinearLayout {
    public RecyclerView c;
    public ViewGroup e;
    public TextView m;
    public EditText n;
    public se3 o;
    public Drawable p;
    public boolean q;

    public zz(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a();
    }

    public final void a() {
        setOrientation(1);
        Context context = getContext();
        xy0 xy0Var = new xy0(context);
        this.c = xy0Var;
        xy0Var.setLayoutManager(new LinearLayoutManager(context));
        this.c.setItemAnimator(new d());
        ce3.e(this.c);
        TextView textViewB = ce3.b(context);
        this.m = textViewB;
        textViewB.setVisibility(8);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.addView(this.c, -1, -1);
        this.e.addView(this.m, -1, -1);
        int iF = sn3.f(context, 10.0f);
        int dimensionPixelSize = getResources().getDimensionPixelSize(kb2.x);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(dimensionPixelSize, iF, dimensionPixelSize, iF);
        EditText editText = new EditText(context);
        this.n = editText;
        sn3.P(editText, getResources().getDimensionPixelSize(kb2.y), iF);
        od3.h(this.n);
        this.n.setTextSize(0, xd3.w(context));
        this.n.setCompoundDrawablePadding(sn3.f(context, 12.0f));
        this.n.setHint(dc2.rc);
        this.n.setInputType(1);
        this.n.setImeOptions(6);
        Drawable drawableA = i33.a(context, mb2.F);
        this.p = drawableA;
        sn3.L(this.n, drawableA);
        ce3.o(this.n);
        od3.d(this.n);
        this.o = new se3(context);
        addView(this.n, layoutParams);
        addView(this.e, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        addView(this.o, -1, -2);
        b();
    }

    public void b() {
        Context context = getContext();
        this.n.setBackgroundResource(e00.b(context, fb2.a));
        ce3.k(this.n);
        this.n.setHintTextColor(xd3.t(context));
        bo0.b(this.p, xd3.o(context));
        this.m.setTextColor(xd3.v(context));
        this.o.i();
        ce3.i(this.c);
        ce3.d(this.c);
    }

    public void setEmpty(boolean z) {
        if (z == this.q) {
            return;
        }
        this.q = z;
        this.m.setVisibility(z ? 0 : 8);
        this.c.setVisibility(z ? 4 : 0);
    }

    public void setSearchVisible(boolean z) {
        if (!z && this.n.hasFocus()) {
            m6.c(this.n);
            this.n.clearFocus();
        }
        this.n.setVisibility(z ? 0 : 8);
    }

    public zz(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public zz(Context context) {
        this(context, null);
    }
}
