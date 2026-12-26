package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class l1 extends sb {
    public c m;
    public d n;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends xc0 {
        public final /* synthetic */ mz2 c;
        public final /* synthetic */ j1 d;

        public a(mz2 mz2Var, j1 j1Var) {
            this.c = mz2Var;
            this.d = j1Var;
        }

        @Override // defpackage.xc0
        public void a(View view) {
            if (l1.this.m != null) {
                l1.this.m.a(view, this.c.m(), this.d);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements View.OnLongClickListener {
        public final /* synthetic */ mz2 a;
        public final /* synthetic */ j1 b;

        public b(mz2 mz2Var, j1 j1Var) {
            this.a = mz2Var;
            this.b = j1Var;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            return l1.this.n != null && l1.this.n.a(view, this.a.m(), this.b);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface c {
        void a(View view, int i, j1 j1Var);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface d {
        boolean a(View view, int i, j1 j1Var);
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public long a(j1 j1Var) {
        return j1Var.d();
    }

    public void v(mz2 mz2Var, j1 j1Var) {
        super.e(mz2Var, j1Var);
        mz2Var.Y(k1.c, j1Var.a());
        int i = k1.e;
        mz2Var.Y(i, j1Var.e());
        mz2Var.Z(i, !TextUtils.isEmpty(j1Var.e()));
        ImageView imageView = (ImageView) mz2Var.Q(k1.m);
        imageView.setImageDrawable(j1Var.k());
        imageView.setContentDescription(j1Var.j());
        imageView.setEnabled(j1Var.l());
        imageView.setAlpha((j1Var.f() || j1Var.l()) ? 1.0f : 0.5f);
        imageView.setOnClickListener(new a(mz2Var, j1Var));
        imageView.setOnLongClickListener(new b(mz2Var, j1Var));
        mz2Var.a.setAlpha(j1Var.f() ? 0.5f : 1.0f);
        mz2Var.a.setEnabled(!j1Var.f());
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public mz2 h(Context context, ViewGroup viewGroup) {
        k1 k1Var = new k1(context);
        k1Var.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        return new mz2(k1Var);
    }

    public void x(c cVar) {
        this.m = cVar;
    }

    public void y(d dVar) {
        this.n = dVar;
    }
}
