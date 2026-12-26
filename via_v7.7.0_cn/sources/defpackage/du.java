package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class du extends LinearLayout {
    public ImageView c;
    public ImageView e;
    public TextView m;

    public du(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a();
    }

    public final void a() {
        setOrientation(0);
        Context context = getContext();
        int iD = s20.d(context, kb2.H);
        int iD2 = s20.d(context, kb2.G);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        sn3.P(imageView, iD2, 0);
        this.c.setImportantForAccessibility(2);
        TextView textView = new TextView(context);
        this.m = textView;
        od3.m(textView, xd3.w(context));
        this.m.setSingleLine();
        this.m.setGravity(16);
        this.m.setFadingEdgeLength(sn3.f(context, 24.0f));
        this.m.setHorizontalFadingEdgeEnabled(true);
        ce3.o(this.m);
        od3.d(this.m);
        ImageView imageView2 = new ImageView(context);
        this.e = imageView2;
        sn3.P(imageView2, iD2, 0);
        this.e.setContentDescription(context.getString(dc2.w9));
        this.e.setBackgroundResource(mb2.c);
        ce3.n(this.e);
        this.e.setImageDrawable(i33.a(context, mb2.F));
        addView(this.c, iD, -1);
        addView(this.m, new LinearLayout.LayoutParams(0, -1, 1.0f));
        addView(this.e, iD, -1);
    }

    public ImageView getCloseView() {
        return this.e;
    }

    public ImageView getIconView() {
        return this.c;
    }

    public TextView getTextView() {
        return this.m;
    }

    public du(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public du(Context context) {
        this(context, null);
    }
}
