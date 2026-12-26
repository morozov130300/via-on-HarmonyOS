package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class al3 extends sb {
    public static final int n = sn3.j();
    public static final int o = sn3.j();
    public static final int p = sn3.j();
    public static final int q = sn3.j();
    public bz1 m;

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void e(mz2 mz2Var, final yk3 yk3Var) {
        super.e(mz2Var, yk3Var);
        final TextView textView = (TextView) mz2Var.Q(q);
        textView.setText(yk3Var.a());
        ActionMode.Callback customSelectionActionModeCallback = textView.getCustomSelectionActionModeCallback();
        if (customSelectionActionModeCallback instanceof l60) {
            ((l60) customSelectionActionModeCallback).b(new l60.b() { // from class: zk3
                @Override // l60.b
                public final void a(l60.a aVar, CharSequence charSequence) {
                    this.a.w(textView, aVar, charSequence, yk3Var);
                }
            });
        }
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void g(mz2 mz2Var, yk3 yk3Var, List list) {
        if (list.isEmpty()) {
            e(mz2Var, yk3Var);
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (it.next() instanceof CharSequence) {
                mz2Var.Y(q, yk3Var.a());
            }
        }
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public mz2 h(Context context, ViewGroup viewGroup) {
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        int iF = sn3.f(context, 16.0f);
        frameLayout.setPadding(iF, iF, iF, iF);
        TextView textView = new TextView(context);
        textView.setId(q);
        int iF2 = sn3.f(context, 8.0f);
        textView.setPadding(iF2, iF2, iF2, iF2);
        textView.setBackground(new yn0().g(e00.a(context, fb2.h)).c(xd3.e(context)).a());
        textView.setTextColor(e00.a(context, fb2.k));
        i50.C(textView, n, o, p);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 8388613);
        layoutParams.setMarginStart(sn3.f(context, 32.0f));
        frameLayout.addView(textView, layoutParams);
        return new mz2(frameLayout);
    }

    public final void w(View view, l60.a aVar, CharSequence charSequence, yk3 yk3Var) {
        bz1 bz1Var = this.m;
        if (bz1Var != null) {
            bz1Var.a(view, aVar, charSequence, yk3Var);
        }
    }

    public void x(bz1 bz1Var) {
        this.m = bz1Var;
    }
}
