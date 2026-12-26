package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class xq2 extends sb {
    public a m;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {
        void a(View view, int i, boolean z, uq2 uq2Var);
    }

    public static /* synthetic */ void s(xq2 xq2Var, mz2 mz2Var, uq2 uq2Var, CompoundButton compoundButton, boolean z) {
        a aVar = xq2Var.m;
        if (aVar != null) {
            aVar.a(compoundButton, mz2Var.m(), z, uq2Var);
        }
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void e(final mz2 mz2Var, final uq2 uq2Var) {
        super.e(mz2Var, uq2Var);
        tq2 tq2VarA = uq2Var.a();
        int i = v73.c;
        mz2Var.Y(i, tq2VarA.g());
        int i2 = v73.e;
        mz2Var.Z(i2, !f53.f(tq2VarA.i()));
        mz2Var.Y(i2, tq2VarA.i());
        int i3 = v73.m;
        CheckBox checkBox = (CheckBox) mz2Var.Q(i3);
        sn3.g(checkBox, sn3.f(mz2Var.P(), 24.0f));
        checkBox.setVisibility(0);
        checkBox.setClickable(true);
        checkBox.setFocusable(true);
        checkBox.setOnCheckedChangeListener(null);
        checkBox.setChecked(tq2VarA.j());
        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: wq2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                xq2.s(this.a, mz2Var, uq2Var, compoundButton, z);
            }
        });
        mz2Var.a.setEnabled(uq2Var.b());
        float f = (!uq2Var.b() || tq2VarA.k()) ? 0.5f : 1.0f;
        mz2Var.R(i, f);
        mz2Var.R(i2, f);
        mz2Var.R(i3, f);
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public mz2 h(Context context, ViewGroup viewGroup) {
        v73 v73Var = new v73(context);
        v73Var.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        return new mz2(v73Var);
    }

    public void v(a aVar) {
        this.m = aVar;
    }
}
