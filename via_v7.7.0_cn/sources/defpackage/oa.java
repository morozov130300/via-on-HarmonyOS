package defpackage;

import android.R;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class oa extends sb {
    public final List m;
    public int n = -1;

    public oa(List list) {
        this.m = list;
    }

    public void A(st1 st1Var, int i) {
        int i2 = this.n;
        if (i2 == i) {
            return;
        }
        this.n = i;
        x(st1Var, i2);
        x(st1Var, this.n);
    }

    public void B(na naVar) {
        this.n = -1;
        if (naVar == null) {
            return;
        }
        int size = this.m.size();
        for (int i = 0; i < size; i++) {
            if (naVar.equals(this.m.get(i))) {
                this.n = i;
                return;
            }
        }
    }

    public final Drawable s(Context context, int i) {
        return t(context, i, 0, 0);
    }

    public final Drawable t(Context context, int i, int i2, int i3) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(sn3.f(context, 32.0f));
        if (i2 != 0) {
            gradientDrawable.setStroke(sn3.f(context, i3), i2);
        }
        return gradientDrawable;
    }

    public final Drawable u(Context context) {
        int iA = e00.a(context, fb2.j);
        Drawable drawableT = t(context, 0, iA, 2);
        Drawable drawableE = s20.e(context, mb2.D0);
        if (drawableE != null) {
            drawableE.setColorFilter(iA, PorterDuff.Mode.SRC_IN);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawableT, drawableE});
        int iF = sn3.f(context, 16.0f);
        layerDrawable.setLayerInset(1, iF, iF, iF, iF);
        return layerDrawable;
    }

    public na v() {
        int i = this.n;
        if (i < 0 || i >= this.m.size()) {
            return null;
        }
        return (na) this.m.get(this.n);
    }

    public int w() {
        return this.n;
    }

    public final void x(st1 st1Var, int i) {
        if (i < 0 || i >= st1Var.g()) {
            return;
        }
        st1Var.m(i);
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void e(mz2 mz2Var, na naVar) {
        super.e(mz2Var, naVar);
        Context context = mz2Var.a.getContext();
        ImageView imageView = (ImageView) mz2Var.Q(R.id.icon);
        if (naVar instanceof uz) {
            uz uzVar = (uz) naVar;
            int iA = uzVar.a();
            imageView.setImageDrawable(iA == 0 ? t(context, 0, e00.a(context, fb2.j), 1) : s(context, iA));
            imageView.setContentDescription(uzVar.b());
        } else if (naVar instanceof u52) {
            imageView.setImageDrawable(u(context));
            imageView.setContentDescription(context.getString(dc2.za));
        }
        sn3.K(imageView, mz2Var.m() == this.n ? s(context, s20.b(context, ib2.l)) : s20.e(context, mb2.e));
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public mz2 h(Context context, ViewGroup viewGroup) {
        int iF = sn3.f(context, 48.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(iF, -1));
        ImageView imageView = new ImageView(context);
        imageView.setId(R.id.icon);
        int iF2 = sn3.f(context, 6.0f);
        imageView.setPadding(iF2, iF2, iF2, iF2);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(iF, iF, 17));
        return new mz2(frameLayout);
    }
}
