package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class i70 extends sb {
    public static final int n = sn3.j();
    public static final int o = sn3.j();
    public static final int p = sn3.j();
    public static final int q = sn3.j();
    public static final int r = sn3.j();
    public a m;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {
        boolean a(int i);
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void e(mz2 mz2Var, g70 g70Var) {
        super.e(mz2Var, g70Var);
        mz2Var.Y(o, f53.n(g70Var.d(), mz2Var.P().getString(dc2.rf)));
        mz2Var.Y(p, f53.n(g70Var.e(), mz2Var.P().getString(dc2.I8)));
        mz2Var.Y(q, le3.a(mz2Var.P(), g70Var.f()));
        a aVar = this.m;
        v(mz2Var, aVar != null && aVar.a(mz2Var.m()));
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void g(mz2 mz2Var, g70 g70Var, List list) {
        Iterator it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof Boolean) {
                v(mz2Var, next == Boolean.TRUE);
                z = true;
            }
        }
        if (z) {
            return;
        }
        super.g(mz2Var, g70Var, list);
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public mz2 h(Context context, ViewGroup viewGroup) {
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        relativeLayout.setId(n);
        relativeLayout.setBackgroundResource(mb2.d);
        int iF = sn3.f(context, 16.0f);
        int iF2 = sn3.f(context, 2.0f);
        ImageView imageView = new ImageView(context);
        int i = r;
        imageView.setId(i);
        int iF3 = sn3.f(context, 13.0f);
        imageView.setPadding(iF3, 0, iF3, 0);
        imageView.setImageDrawable(i33.a(context, mb2.H));
        ce3.n(imageView);
        int iF4 = sn3.f(context, 48.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iF4, iF4);
        layoutParams.setMarginStart(sn3.f(context, 3.0f));
        layoutParams.addRule(15);
        relativeLayout.addView(imageView, layoutParams);
        TextView textView = new TextView(context);
        int i2 = o;
        textView.setId(i2);
        od3.l(textView);
        od3.m(textView, xd3.w(context));
        od3.k(textView);
        od3.d(textView);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = iF;
        layoutParams2.bottomMargin = iF2;
        int i3 = q;
        layoutParams2.addRule(16, i3);
        layoutParams2.addRule(17, i);
        relativeLayout.addView(textView, layoutParams2);
        TextView textView2 = new TextView(context);
        textView2.setId(i3);
        textView2.setTextColor(xd3.v(context));
        od3.m(textView2, xd3.A(context));
        od3.d(textView2);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(6, i2);
        layoutParams3.addRule(21);
        layoutParams3.setMarginStart(iF2);
        layoutParams3.setMarginEnd(iF);
        relativeLayout.addView(textView2, layoutParams3);
        TextView textView3 = new TextView(context);
        textView3.setId(p);
        textView3.setTextColor(xd3.v(context));
        od3.m(textView3, xd3.z(context));
        od3.k(textView3);
        od3.d(textView3);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams4.addRule(3, i2);
        layoutParams4.addRule(18, i2);
        layoutParams4.bottomMargin = iF;
        layoutParams4.setMarginEnd(iF);
        relativeLayout.addView(textView3, layoutParams4);
        return new mz2(relativeLayout);
    }

    public final void v(mz2 mz2Var, boolean z) {
        Context contextP = mz2Var.P();
        if (z) {
            mz2Var.S(n, s20.b(contextP, ib2.e));
        } else {
            mz2Var.T(n, mb2.d);
        }
    }

    public void w(a aVar) {
        this.m = aVar;
    }
}
