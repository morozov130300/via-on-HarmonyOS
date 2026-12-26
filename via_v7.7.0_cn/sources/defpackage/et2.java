package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class et2 extends sb {
    public a m;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {
        void a(RecyclerView.d0 d0Var);
    }

    public static /* synthetic */ boolean s(et2 et2Var, mz2 mz2Var, View view, MotionEvent motionEvent) {
        et2Var.getClass();
        if (motionEvent.getAction() != 0 || et2Var.m == null || view.getAlpha() != 1.0f) {
            return true;
        }
        et2Var.m.a(mz2Var);
        return true;
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void e(final mz2 mz2Var, at2 at2Var) {
        super.e(mz2Var, at2Var);
        int i = ct2.c;
        mz2Var.Y(i, at2Var.c());
        int i2 = ct2.e;
        mz2Var.Y(i2, at2Var.b());
        mz2Var.Z(i2, !TextUtils.isEmpty(at2Var.b()));
        int i3 = ct2.n;
        mz2Var.U(i3, at2Var.d());
        mz2Var.Q(i).setAlpha(at2Var.e() ? 0.5f : 1.0f);
        mz2Var.Q(i2).setAlpha(at2Var.e() ? 0.5f : 1.0f);
        mz2Var.Q(i3).setAlpha(at2Var.e() ? 0.5f : 1.0f);
        int i4 = ct2.m;
        mz2Var.Q(i4).setAlpha(at2Var.e() ? 0.5f : 1.0f);
        mz2Var.a.setEnabled(!at2Var.e());
        mz2Var.Q(i4).setOnTouchListener(new View.OnTouchListener() { // from class: dt2
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return et2.s(this.a, mz2Var, view, motionEvent);
            }
        });
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void g(mz2 mz2Var, at2 at2Var, List list) {
        if (list.isEmpty()) {
            e(mz2Var, at2Var);
            return;
        }
        for (Object obj : list) {
            if (!(obj instanceof Boolean)) {
                e(mz2Var, at2Var);
                return;
            }
            ((CheckBox) mz2Var.Q(ct2.n)).setChecked(((Boolean) obj).booleanValue());
        }
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public mz2 h(Context context, ViewGroup viewGroup) {
        ct2 ct2Var = new ct2(context);
        ct2Var.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        return new mz2(ct2Var);
    }

    public void w(a aVar) {
        this.m = aVar;
    }
}
