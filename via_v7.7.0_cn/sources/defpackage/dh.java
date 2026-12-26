package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class dh extends sb {
    public boolean m;
    public boolean n;
    public b q;
    public a r;
    public Drawable o = null;
    public Drawable p = null;
    public int s = 0;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {
        void a(RecyclerView.d0 d0Var);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface b {
        boolean a(int i);
    }

    public static /* synthetic */ boolean s(dh dhVar, mz2 mz2Var, View view, MotionEvent motionEvent) {
        a aVar;
        dhVar.getClass();
        if (motionEvent.getAction() != 0 || (aVar = dhVar.r) == null) {
            return true;
        }
        aVar.a(mz2Var);
        return true;
    }

    public static /* synthetic */ boolean t(dh dhVar, mz2 mz2Var, View view, MotionEvent motionEvent) {
        a aVar;
        dhVar.getClass();
        if (motionEvent.getAction() != 0 || (aVar = dhVar.r) == null) {
            return true;
        }
        aVar.a(mz2Var);
        return true;
    }

    public void A(a aVar) {
        this.r = aVar;
    }

    public void B(b bVar) {
        this.q = bVar;
    }

    public void C(boolean z) {
        if (this.m == z) {
            return;
        }
        this.m = z;
    }

    public void D(boolean z) {
        if (this.n == z) {
            return;
        }
        this.n = z;
    }

    public final void E(mz2 mz2Var, tf tfVar, int i) {
        boolean z = !tfVar.i() && i == 1;
        mz2Var.Z(ub2.i2, z);
        if (z) {
            if (tfVar.a() != null) {
                mz2Var.Y(ub2.i2, mz2Var.P().getResources().getQuantityString(bc2.d, tfVar.c(), Integer.valueOf(tfVar.c())));
            } else if (tfVar.b() != null) {
                mz2Var.Y(ub2.i2, pi3.a.e(tfVar.b().g()));
            }
        }
    }

    public int u() {
        return this.s;
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void e(final mz2 mz2Var, tf tfVar) {
        super.e(mz2Var, tfVar);
        Context contextP = mz2Var.P();
        String strJ = f53.j(tfVar.g(), 256);
        mz2Var.Y(ub2.h2, strJ);
        boolean z = this.m && !tfVar.i();
        mz2Var.Z(ub2.q0, z);
        ImageView imageView = (ImageView) mz2Var.Q(ub2.p0);
        if (tfVar.a() != null) {
            if (this.o == null) {
                Drawable drawableB = i33.b(contextP, mb2.q0);
                this.o = drawableB;
                bo0.b(drawableB, e00.a(contextP, fb2.j));
            }
            cz0.e(imageView, null, this.o);
            mz2Var.V(ub2.h2, contextP.getString(dc2.F5, strJ));
        } else if (tfVar.b() != null) {
            if (this.p == null) {
                Drawable drawableB2 = i33.b(contextP, mb2.B);
                this.p = drawableB2;
                bo0.b(drawableB2, e00.a(contextP, fb2.j));
            }
            cz0.e(imageView, tfVar.b().g(), this.p);
            mz2Var.V(ub2.h2, null);
        }
        E(mz2Var, tfVar, this.s);
        b bVar = this.q;
        boolean z2 = bVar != null && bVar.a(mz2Var.m());
        CheckBox checkBox = (CheckBox) mz2Var.Q(ub2.n);
        checkBox.setClickable(false);
        checkBox.setFocusable(false);
        checkBox.setVisibility(z ? 0 : 8);
        checkBox.setChecked(z2);
        imageView.setOnTouchListener(new View.OnTouchListener() { // from class: bh
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return dh.t(this.a, mz2Var, view, motionEvent);
            }
        });
        View viewQ = mz2Var.Q(ub2.q0);
        viewQ.setVisibility((tfVar.i() || !this.n) ? 8 : 0);
        viewQ.setOnTouchListener(new View.OnTouchListener() { // from class: ch
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return dh.s(this.a, mz2Var, view, motionEvent);
            }
        });
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void g(mz2 mz2Var, tf tfVar, List list) {
        if (list.isEmpty()) {
            e(mz2Var, tfVar);
            return;
        }
        for (Object obj : list) {
            if (obj instanceof Boolean) {
                ((CheckBox) mz2Var.Q(ub2.n)).setChecked(((Boolean) obj).booleanValue());
            } else if (obj instanceof Integer) {
                E(mz2Var, tfVar, ((Integer) obj).intValue());
            }
        }
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public mz2 h(Context context, ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(context).inflate(yb2.m, viewGroup, false);
        ((ImageView) viewInflate.findViewById(ub2.q0)).setImageDrawable(i33.a(context, mb2.V));
        od3.d((TextView) viewInflate.findViewById(ub2.h2));
        od3.d((TextView) viewInflate.findViewById(ub2.i2));
        return new mz2(viewInflate);
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void o(mz2 mz2Var) {
        cz0.g(mz2Var.Q(ub2.p0));
    }

    public void z(int i) {
        if (i == this.s) {
            return;
        }
        this.s = i;
    }
}
