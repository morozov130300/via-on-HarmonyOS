package mark.via.settings.helper;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import defpackage.dc2;
import defpackage.hi1;
import defpackage.kc3;
import defpackage.mz2;
import defpackage.ny0;
import defpackage.sg1;
import defpackage.sn3;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class FabPreferenceViewDelegate extends hi1 {
    public static final int e = sn3.j();
    public final ny0.a c;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public enum Item {
        INSTANCE
    }

    public FabPreferenceViewDelegate(ny0.a aVar) {
        this.c = aVar;
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void e(mz2 mz2Var, Item item) {
        ((ny0) mz2Var.Q(e)).u();
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public mz2 h(Context context, ViewGroup viewGroup) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutDirection(3);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        kc3 kc3Var = new kc3(context);
        kc3Var.setBackground(null);
        linearLayout.setPadding(kc3Var.getPaddingLeft(), 0, kc3Var.getPaddingRight(), kc3Var.getPaddingTop());
        kc3Var.setPadding(0, kc3Var.getPaddingTop(), 0, sn3.f(context, 4.0f));
        TextView textView = (TextView) kc3Var.findViewById(kc3.n);
        textView.setText(dc2.a5);
        textView.setTextAlignment(5);
        TextView textView2 = (TextView) kc3Var.findViewById(kc3.o);
        textView2.setText(dc2.Z4);
        textView2.setTextAlignment(5);
        textView2.setMaxLines(Integer.MAX_VALUE);
        textView2.setEllipsize(null);
        linearLayout.addView(kc3Var, -1, -2);
        ny0 ny0Var = new ny0(context, sg1.j(), null, this.c);
        ny0Var.setId(e);
        linearLayout.addView(ny0Var, -1, -2);
        return new mz2(linearLayout);
    }
}
