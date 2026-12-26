package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class sb extends hi1 {
    public gz1 c;
    public hz1 e;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends xc0 {
        public final /* synthetic */ mz2 c;
        public final /* synthetic */ Object d;

        public a(mz2 mz2Var, Object obj) {
            this.c = mz2Var;
            this.d = obj;
        }

        @Override // defpackage.xc0
        public void a(View view) {
            gz1 gz1Var;
            int iM = this.c.m();
            if (iM == -1 || (gz1Var = sb.this.c) == null) {
                return;
            }
            gz1Var.a(view, iM, this.d);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements View.OnLongClickListener {
        public final /* synthetic */ mz2 a;
        public final /* synthetic */ Object b;

        public b(mz2 mz2Var, Object obj) {
            this.a = mz2Var;
            this.b = obj;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            hz1 hz1Var;
            int iM = this.a.m();
            return (iM == -1 || (hz1Var = sb.this.e) == null || !hz1Var.a(view, iM, this.b)) ? false : true;
        }
    }

    public sb(gz1 gz1Var) {
        this.c = gz1Var;
    }

    /* JADX INFO: renamed from: p */
    public void e(mz2 mz2Var, Object obj) {
        mz2Var.a.setOnClickListener(new a(mz2Var, obj));
        mz2Var.a.setOnLongClickListener(new b(mz2Var, obj));
    }

    public void q(gz1 gz1Var) {
        this.c = gz1Var;
    }

    public void r(hz1 hz1Var) {
        this.e = hz1Var;
    }

    public sb() {
        this(null);
    }
}
