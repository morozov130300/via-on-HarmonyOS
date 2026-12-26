package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class o13 extends sb {

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a extends mz2 {
        public final ImageView v;
        public final Drawable w;

        public a(kc3 kc3Var) {
            super(kc3Var);
            ImageView iconView = kc3Var.getIconView();
            this.v = iconView;
            iconView.setVisibility(0);
            Context context = kc3Var.getContext();
            this.w = e00.f(i33.a(context, mb2.s2), e00.a(context, fb2.j));
        }
    }

    public o13(final a03 a03Var) {
        super(new gz1() { // from class: n13
            @Override // defpackage.gz1
            public final void a(View view, int i, Object obj) {
                a03Var.a(((m13) obj).a());
            }
        });
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void e(mz2 mz2Var, m13 m13Var) {
        super.e(mz2Var, m13Var);
        String strA = m13Var.a();
        a aVar = (a) mz2Var;
        ((kc3) aVar.a).c(q03.e(strA), m13Var.e());
        cz0.e(aVar.v, "https://" + strA, aVar.w);
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public mz2 h(Context context, ViewGroup viewGroup) {
        kc3 kc3Var = new kc3(context);
        kc3Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return new a(kc3Var);
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void o(mz2 mz2Var) {
        cz0.g(((a) mz2Var).v);
    }
}
