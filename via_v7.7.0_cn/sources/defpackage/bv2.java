package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.CheckBox;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class bv2 extends fz2 {
    public static final int n = sn3.j();
    public final nt1 m;

    public bv2(nt1 nt1Var) {
        this.m = nt1Var;
    }

    @Override // defpackage.fz2
    public final void s(mz2 mz2Var, Object obj, int i) {
        CheckBox checkBox = (CheckBox) mz2Var.Q(n);
        boolean zC = this.m.c();
        boolean z = false;
        checkBox.setVisibility(zC ? 0 : 8);
        if (zC && this.m.d(i)) {
            z = true;
        }
        checkBox.setChecked(z);
        y(mz2Var, obj);
    }

    @Override // defpackage.fz2
    public final void t(mz2 mz2Var, Object obj, int i, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!(it.next() instanceof Boolean)) {
                s(mz2Var, obj, i);
                return;
            }
        }
        mz2Var.U(n, ((Boolean) list.get(list.size() - 1)).booleanValue());
    }

    public void x(ViewGroup viewGroup, ViewGroup.MarginLayoutParams marginLayoutParams) {
        Context context = viewGroup.getContext();
        CheckBox checkBox = new CheckBox(context);
        checkBox.setId(n);
        checkBox.setClickable(false);
        checkBox.setFocusable(false);
        checkBox.setButtonDrawable(xd3.d(context));
        int i = (int) (context.getResources().getDisplayMetrics().density * 2.0f);
        marginLayoutParams.setMargins(i, i, i, i);
        viewGroup.addView(checkBox, marginLayoutParams);
    }

    public abstract void y(mz2 mz2Var, Object obj);
}
