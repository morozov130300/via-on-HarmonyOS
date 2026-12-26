package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class yt0 extends sb {
    public final String m;
    public final boolean n;
    public final boolean o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;
    public a t;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {
        void a(View view, int i);
    }

    public yt0(String str, iz0 iz0Var, Resources resources) {
        this.m = str;
        int iB = iz0Var.b();
        int iD = iz0Var.d();
        iB = iB == 0 ? iD : iB;
        iD = iD == 0 ? iB : iD;
        if (iB == 0) {
            iB = 48;
            iD = 48;
        }
        float f = resources.getDisplayMetrics().density;
        this.r = iD;
        int i = (int) ((iD * f) + 0.5f);
        this.q = i;
        int i2 = (int) ((iB * f) + 0.5f);
        this.p = i2;
        this.s = (int) (((iz0Var.c() / 100.0f) * Math.min(i2, i)) / 2.0f);
        this.o = iz0Var.e();
        this.n = iz0Var.f();
    }

    public static /* synthetic */ void s(yt0 yt0Var, mz2 mz2Var, View view) {
        a aVar;
        yt0Var.getClass();
        int iM = mz2Var.m();
        if (iM == -1 || (aVar = yt0Var.t) == null) {
            return;
        }
        aVar.a(view, iM);
    }

    public int t() {
        return this.r;
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void e(final mz2 mz2Var, xc1 xc1Var) {
        super.e(mz2Var, xc1Var);
        mz2Var.Y(ub2.c2, xc1Var.e());
        Drawable drawableJ = this.n ? null : if3.j(this.m, xc1Var.g(), this.q, this.p, this.s);
        if (drawableJ == null) {
            if (xc1Var.e().length() > 0) {
                mz2Var.Y(ub2.b2, f53.a(xc1Var.e()));
            }
            if (!this.o) {
                sn3.K(mz2Var.Q(ub2.b2), if3.o(this.s, ed1.j(xc1Var.g())));
            }
        } else {
            mz2Var.Y(ub2.b2, "");
            sn3.K(mz2Var.Q(ub2.b2), drawableJ);
        }
        mz2Var.Q(ub2.i0).setOnClickListener(new View.OnClickListener() { // from class: xt0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                yt0.s(this.a, mz2Var, view);
            }
        });
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public mz2 h(Context context, ViewGroup viewGroup) {
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setLayoutParams(new RecyclerView.p(-1, -2));
        relativeLayout.setBackgroundResource(mb2.c);
        TextView textView = new TextView(context);
        textView.setId(ub2.b2);
        textView.setContentDescription(context.getString(dc2.e5));
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(this.o ? xd3.u(context) : -1);
        textView.setGravity(17);
        od3.d(textView);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(this.q, this.p);
        layoutParams.addRule(14);
        layoutParams.topMargin = sn3.f(context, 4.0f);
        int iF = sn3.f(context, 9.0f);
        layoutParams.rightMargin = iF;
        layoutParams.leftMargin = iF;
        relativeLayout.addView(textView, layoutParams);
        ImageView imageView = new ImageView(context);
        imageView.setId(ub2.i0);
        imageView.setImageResource(mb2.O);
        imageView.setColorFilter(1442840575, PorterDuff.Mode.SRC_ATOP);
        imageView.setAlpha(0.8f);
        imageView.setContentDescription(context.getString(dc2.d3));
        int iF2 = sn3.f(context, 5.0f);
        imageView.setPadding(iF2, iF2, iF2, iF2);
        int iF3 = sn3.f(context, 28.0f);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iF3, iF3);
        layoutParams2.addRule(19, textView.getId());
        layoutParams2.addRule(6, textView.getId());
        int i = -sn3.f(context, 8.0f);
        layoutParams2.topMargin = i;
        layoutParams2.setMarginEnd(i);
        relativeLayout.addView(imageView, layoutParams2);
        TextView textView2 = new TextView(context, null, 0, fc2.n);
        textView2.setId(ub2.c2);
        textView2.setMaxLines(1);
        textView2.setGravity(17);
        textView2.setTextSize(1, 10.0f);
        od3.d(textView2);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(this.q, sn3.f(context, 20.0f));
        layoutParams3.addRule(3, textView.getId());
        layoutParams3.addRule(14);
        layoutParams3.topMargin = sn3.f(context, 2.0f);
        layoutParams3.bottomMargin = sn3.f(context, 4.0f);
        relativeLayout.addView(textView2, layoutParams3);
        return new mz2(relativeLayout);
    }

    public void w(a aVar) {
        this.t = aVar;
    }
}
