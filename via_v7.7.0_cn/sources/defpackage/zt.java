package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class zt extends LinearLayout {
    public static final int B = ub2.b;
    public static final int C = ub2.a;
    public boolean A;
    public RecyclerView c;
    public ImageView e;
    public st1 m;
    public Drawable n;
    public d o;
    public h p;
    public i q;
    public g r;
    public e s;
    public f t;
    public androidx.recyclerview.widget.i u;
    public int v;
    public int w;
    public int x;
    public int y;
    public boolean z;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends xc0 {
        public a() {
        }

        @Override // defpackage.xc0
        public void a(View view) {
            if (zt.this.p != null) {
                zt.this.p.onClick(view);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c extends fz2 {

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class a extends xc0 {
            public final /* synthetic */ mz2 c;

            public a(mz2 mz2Var) {
                this.c = mz2Var;
            }

            @Override // defpackage.xc0
            public void a(View view) {
                if (zt.this.o != null) {
                    zt.this.o.a(this.c.m());
                }
            }
        }

        public c() {
        }

        public static /* synthetic */ boolean x(c cVar, mz2 mz2Var, View view, MotionEvent motionEvent) {
            cVar.getClass();
            if (motionEvent.getAction() == 0 && zt.this.m.g() >= 2) {
                zt.this.z = true;
                zt.this.u.H(mz2Var);
                return false;
            }
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                return false;
            }
            zt.this.z = false;
            return false;
        }

        public final boolean A(mz2 mz2Var, int i) {
            int iM = mz2Var.m();
            int i2 = i + iM;
            return iM != -1 && i2 >= 0 && i2 < zt.this.m.g() && zt.this.r != null && zt.this.r.onMove(iM, i2);
        }

        @Override // defpackage.fz2
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public void s(final mz2 mz2Var, d5 d5Var, int i) {
            Context context = mz2Var.a.getContext();
            if (zt.this.n == null) {
                zt.this.n = e00.f(i33.b(context, mb2.s2).mutate(), zt.this.v);
                int iD = s20.d(context, kb2.f);
                zt.this.n.setBounds(0, 0, iD, iD);
            }
            du duVar = (du) mz2Var.a;
            String title = d5Var.getTitle();
            String url = d5Var.getUrl();
            float f = d5Var.d() ? 1.0f : 0.45f;
            TextView textView = duVar.getTextView();
            if (TextUtils.isEmpty(title)) {
                title = url;
            }
            textView.setText(title);
            duVar.getIconView().setAlpha(f);
            duVar.getCloseView().setAlpha(f);
            duVar.getCloseView().setOnClickListener(new a(mz2Var));
            duVar.getIconView().setOnTouchListener(new View.OnTouchListener() { // from class: au
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return zt.c.x(this.a, mz2Var, view, motionEvent);
                }
            });
            E(duVar, mz2Var);
            F(mz2Var, d5Var);
            G(mz2Var);
        }

        @Override // defpackage.fz2
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public void t(mz2 mz2Var, d5 d5Var, int i, List list) {
            if (list.isEmpty()) {
                s(mz2Var, d5Var, i);
            } else {
                F(mz2Var, d5Var);
                G(mz2Var);
            }
        }

        @Override // defpackage.hi1
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public void o(mz2 mz2Var) {
            cz0.g(((du) mz2Var.a).getIconView());
        }

        public final void E(du duVar, final mz2 mz2Var) {
            int iM = mz2Var.m();
            d1.a aVar = new d1.a(zt.B, zt.this.getContext().getString(dc2.q8));
            d1.a aVar2 = new d1.a(zt.C, zt.this.getContext().getString(dc2.p8));
            if (iM > 0) {
                nm3.U(duVar, aVar, null, new g1() { // from class: bu
                    @Override // defpackage.g1
                    public final boolean a(View view, g1.a aVar3) {
                        return this.a.A(mz2Var, -1);
                    }
                });
            } else {
                nm3.S(duVar, zt.B);
            }
            if (iM < 0 || iM >= zt.this.m.g() - 1) {
                nm3.S(duVar, zt.C);
            } else {
                nm3.U(duVar, aVar2, null, new g1() { // from class: cu
                    @Override // defpackage.g1
                    public final boolean a(View view, g1.a aVar3) {
                        return this.a.A(mz2Var, 1);
                    }
                });
            }
        }

        public final void F(mz2 mz2Var, d5 d5Var) {
            du duVar = (du) mz2Var.a;
            ce3.m(duVar.getCloseView(), zt.this.v);
            boolean zD = d5Var.d();
            duVar.getTextView().setAlpha((zD || zt.this.A) ? 1.0f : 0.45f);
            duVar.getTextView().setTextColor((zD || !zt.this.A) ? zt.this.w : xd3.v(zt.this.getContext()));
            cz0.d(duVar.getIconView(), d5Var.getUrl(), d5Var.t(), zt.this.n);
        }

        public final void G(mz2 mz2Var) {
            ViewGroup.LayoutParams layoutParams = mz2Var.a.getLayoutParams();
            if (layoutParams.width == zt.this.x) {
                return;
            }
            layoutParams.width = zt.this.x;
            layoutParams.height = -1;
            mz2Var.a.setLayoutParams(layoutParams);
        }

        @Override // defpackage.fz2
        public View v(ViewGroup viewGroup) {
            du duVar = new du(viewGroup.getContext());
            duVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            duVar.setBackgroundResource(mb2.d);
            duVar.getTextView().setEllipsize(TextUtils.TruncateAt.END);
            duVar.getTextView().setHorizontalFadingEdgeEnabled(false);
            return duVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface d {
        void a(int i);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface e {
        void b(int i, int i2);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface f {
        void a(int i);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface g {
        boolean onMove(int i, int i2);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface h {
        void onClick(View view);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface i {
        void a(int i);
    }

    public zt(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.n = null;
        r();
    }

    public static /* synthetic */ void a(zt ztVar, String str, int i2, View view, int i3, long j) {
        int i4 = (int) j;
        switch (i4) {
            case 1:
            case 2:
            case 3:
            case 4:
                e eVar = ztVar.s;
                if (eVar != null) {
                    eVar.b(i2, i4);
                }
                break;
            case 5:
                ab2.a(ztVar.getContext(), str);
                break;
            case 6:
                f fVar = ztVar.t;
                if (fVar != null) {
                    fVar.a(i2);
                }
                break;
            default:
                ztVar.getClass();
                break;
        }
    }

    public static /* synthetic */ boolean b(zt ztVar, View view, int i2, d5 d5Var) {
        if (ztVar.z) {
            return true;
        }
        if (i2 < 0 || i2 >= ztVar.m.g()) {
            return false;
        }
        ztVar.y(view, d5Var, i2);
        return true;
    }

    public static /* synthetic */ void c(zt ztVar, View view, int i2, d5 d5Var) {
        i iVar = ztVar.q;
        if (iVar != null) {
            iVar.a(i2);
        }
    }

    private void setParentWidth(int i2) {
        int i3;
        int iE = sn3.E(getContext(), i2);
        if (iE < 420) {
            i3 = iE / 7;
        } else {
            i3 = iE > 900 ? 72 : 60;
        }
        int i4 = iE / i3;
        setWeightSum(i4);
        RecyclerView recyclerView = this.c;
        if (recyclerView != null) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) recyclerView.getLayoutParams();
            layoutParams.weight = i4 - 1;
            this.c.setLayoutParams(layoutParams);
            this.c.requestLayout();
        }
        int iMin = Math.min(sn3.f(getContext(), 180.0f), Math.max((((i2 / i4) * (i4 - 1)) - (sn3.f(getContext(), 1.0f) * 2)) / 2, sn3.f(getContext(), 100.0f)));
        post(new Runnable() { // from class: vt
            @Override // java.lang.Runnable
            public final void run() {
                this.c.requestLayout();
            }
        });
        if (this.x != iMin) {
            this.x = iMin;
            st1 st1Var = this.m;
            if (st1Var != null) {
                st1Var.r(0, st1Var.g(), new Object());
                w(this.y);
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        setParentWidth(i2);
    }

    public final void r() {
        setOrientation(0);
        this.v = xd3.o(getContext());
        this.w = xd3.u(getContext());
        this.A = sg1.j().e();
        Context context = getContext();
        RecyclerView recyclerView = new RecyclerView(context);
        this.c = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        androidx.recyclerview.widget.d dVar = new androidx.recyclerview.widget.d();
        dVar.V(false);
        this.c.setItemAnimator(dVar);
        ce3.e(this.c);
        androidx.recyclerview.widget.f fVar = new androidx.recyclerview.widget.f(context, 0);
        int iF = sn3.f(context, 1.0f);
        fVar.n(new yn0().g(813727872).f(iF, iF).a());
        this.c.k(fVar);
        int iD = (s20.d(context, kb2.F) - s20.d(context, kb2.f)) / 2;
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        sn3.P(imageView, 0, iD);
        this.e.setContentDescription(context.getString(dc2.y8));
        this.e.setBackgroundResource(mb2.c);
        ce3.m(this.e, this.v);
        this.e.setImageDrawable(i33.a(context, mb2.l));
        this.e.setOnClickListener(new a());
        addView(this.c, new LinearLayout.LayoutParams(0, -1, Math.min(4.0f, getWeightSum() - 1.0f)));
        addView(this.e, new LinearLayout.LayoutParams(0, -1, 1.0f));
        androidx.recyclerview.widget.i iVar = new androidx.recyclerview.widget.i(new b(12, 0));
        this.u = iVar;
        iVar.m(this.c);
        this.m = new st1(Collections.EMPTY_LIST);
        c cVar = new c();
        cVar.q(new gz1() { // from class: wt
            @Override // defpackage.gz1
            public final void a(View view, int i2, Object obj) {
                zt.c(this.a, view, i2, (d5) obj);
            }
        });
        cVar.r(new hz1() { // from class: xt
            @Override // defpackage.hz1
            public final boolean a(View view, int i2, Object obj) {
                return zt.b(this.a, view, i2, (d5) obj);
            }
        });
        this.m.L(d5.class, cVar);
        this.c.setAdapter(this.m);
    }

    public void s(int i2) {
        this.m.m(i2);
    }

    public void setOnDeleteItemClickListener(d dVar) {
        this.o = dVar;
    }

    public void setOnDeleteTabsListener(e eVar) {
        this.s = eVar;
    }

    public void setOnDuplicateTabListener(f fVar) {
        this.t = fVar;
    }

    public void setOnMoveTabListener(g gVar) {
        this.r = gVar;
    }

    public void setOnNewTabButtonClickListener(h hVar) {
        this.p = hVar;
    }

    public void setOnTabItemClickListener(i iVar) {
        this.q = iVar;
    }

    public void setTabs(List<d5> list) {
        this.m.M(list);
        this.m.l();
    }

    public void t(int i2) {
        this.m.o(i2);
    }

    public void u(int i2, int i3) {
        this.m.p(i2, i3);
    }

    public void v(int i2) {
        this.m.u(i2);
    }

    public void w(int i2) {
        if (this.c == null || i2 < 0 || i2 >= this.m.g()) {
            return;
        }
        this.y = i2;
        this.c.q1(i2);
    }

    public void x(int i2, int i3) {
        boolean zE = sg1.j().e();
        if (this.e != null) {
            if (this.v == i2 && this.w == i3 && this.A == zE) {
                return;
            }
            this.v = i2;
            this.w = i3;
            this.A = zE;
            Drawable drawable = this.n;
            if (drawable != null) {
                bo0.b(drawable, i2);
            }
            ce3.m(this.e, i2);
            st1 st1Var = this.m;
            st1Var.r(0, st1Var.g(), new Object());
        }
    }

    public final void y(View view, d5 d5Var, final int i2) {
        int iG = this.m.g();
        final String url = d5Var.getUrl();
        ArrayList arrayList = new ArrayList();
        if (iG > 1) {
            arrayList.add(new ds1(4, getContext().getString(dc2.B1), mb2.E, true));
            arrayList.add(new ds1(1, getContext().getString(dc2.C1), mb2.F, true));
        }
        if (i2 != 0 && i2 != iG - 1) {
            boolean z = getLayoutDirection() == 1;
            arrayList.add(new ds1(z ? 2 : 3, getContext().getString(dc2.F1), z ? mb2.v0 : mb2.t, true));
            arrayList.add(new ds1(z ? 3 : 2, getContext().getString(dc2.G1), z ? mb2.t : mb2.v0, true));
        }
        sj3 sj3Var = sj3.a;
        if (sj3Var.u(url)) {
            arrayList.add(new ds1(6, getContext().getString(dc2.b4), mb2.K));
        }
        if (!sj3Var.m(url)) {
            arrayList.add(new ds1(5, getContext().getString(dc2.z2), mb2.J));
        }
        if (arrayList.isEmpty()) {
            return;
        }
        com.tuyafeng.support.dialog.a.m(getContext()).I(arrayList, new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: yt
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view2, int i3, long j) {
                zt.a(this.a, url, i2, view2, i3, j);
            }
        }).p0(view);
    }

    public zt(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public zt(Context context) {
        this(context, null);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b extends androidx.recyclerview.widget.i.h {
        public b(int i, int i2) {
            super(i, i2);
        }

        @Override // androidx.recyclerview.widget.i.e
        public void A(RecyclerView.d0 d0Var, int i) {
            super.A(d0Var, i);
            if (i == 2 && d0Var != null) {
                d0Var.a.setBackgroundColor(s20.b(zt.this.getContext(), ib2.d));
            } else if (i == 0) {
                zt.this.z = false;
            }
        }

        @Override // androidx.recyclerview.widget.i.e
        public void c(RecyclerView recyclerView, RecyclerView.d0 d0Var) {
            super.c(recyclerView, d0Var);
            sn3.K(d0Var.a, s20.e(zt.this.getContext(), mb2.d));
        }

        @Override // androidx.recyclerview.widget.i.e
        public boolean r() {
            return false;
        }

        @Override // androidx.recyclerview.widget.i.e
        public boolean y(RecyclerView recyclerView, RecyclerView.d0 d0Var, RecyclerView.d0 d0Var2) {
            int iM = d0Var.m();
            int iM2 = d0Var2.m();
            return (iM == -1 || iM2 == -1 || zt.this.r == null || !zt.this.r.onMove(iM, iM2)) ? false : true;
        }

        @Override // androidx.recyclerview.widget.i.e
        public void B(RecyclerView.d0 d0Var, int i) {
        }
    }
}
