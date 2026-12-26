package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ut extends FrameLayout {
    public RecyclerView c;
    public st1 e;
    public int m;
    public final List n;
    public d o;
    public int p;
    public int q;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends gc3 {
        public a(int i) {
            super(i);
        }

        @Override // defpackage.hc3
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public void x(TextView textView, rw2 rw2Var, int i) {
            textView.setText(rw2Var.g());
            textView.setSelected(i == ut.this.m);
            if (textView.getTextColors().getDefaultColor() != ut.this.q) {
                textView.setTextColor(xd3.j(ut.this.getContext(), ut.this.q));
            }
        }

        @Override // defpackage.hi1
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public long a(rw2 rw2Var) {
            return rw2Var.d();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b extends sb {
        public b() {
        }

        @Override // defpackage.hi1
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public long a(ds1 ds1Var) {
            return ds1Var.a;
        }

        @Override // defpackage.hi1
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public void e(mz2 mz2Var, ds1 ds1Var) {
            super.e(mz2Var, ds1Var);
            ImageView imageView = (ImageView) mz2Var.a;
            imageView.setContentDescription(ds1Var.b);
            imageView.setImageDrawable(i33.a(imageView.getContext(), ds1Var.c));
            sn3.O(ut.this.p, imageView);
        }

        @Override // defpackage.hi1
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public mz2 h(Context context, ViewGroup viewGroup) {
            ImageView imageView = new ImageView(context);
            imageView.setLayoutParams(new RecyclerView.p(sn3.f(context, 48.0f), -1));
            int i = (int) (context.getResources().getDisplayMetrics().density * 4.0f);
            imageView.setPadding(i, i, i, i);
            imageView.setBackgroundResource(mb2.c);
            return new mz2(imageView);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c extends e.b {
        public final /* synthetic */ List a;

        public c(List list) {
            this.a = list;
        }

        @Override // androidx.recyclerview.widget.e.b
        public boolean a(int i, int i2) {
            return this.a.get(i2).equals(ut.this.e.H().get(i));
        }

        @Override // androidx.recyclerview.widget.e.b
        public boolean b(int i, int i2) {
            Object obj = ut.this.e.H().get(i);
            Object obj2 = this.a.get(i2);
            if (obj.getClass() != obj2.getClass()) {
                return false;
            }
            if (obj instanceof rw2) {
                return ((rw2) obj).d() == ((rw2) obj2).d();
            }
            return (obj instanceof ds1) && ((ds1) obj).a == ((ds1) obj2).a;
        }

        @Override // androidx.recyclerview.widget.e.b
        public int d() {
            return this.a.size();
        }

        @Override // androidx.recyclerview.widget.e.b
        public int e() {
            return ut.this.e.g();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface d {
        boolean a(rw2 rw2Var);

        void b();
    }

    public ut(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m = -1;
        this.n = new ArrayList();
        j();
    }

    public static /* synthetic */ void a(ut utVar, View view, int i, ds1 ds1Var) {
        d dVar = utVar.o;
        if (dVar != null) {
            dVar.b();
        }
    }

    public static /* synthetic */ void b(ut utVar, View view, int i, rw2 rw2Var) {
        d dVar;
        if (i == utVar.m || (dVar = utVar.o) == null || !dVar.a(rw2Var)) {
            return;
        }
        int i2 = utVar.m;
        utVar.m = i;
        utVar.e.m(i2);
        utVar.e.m(i);
    }

    public final List g() {
        ArrayList arrayList = new ArrayList(this.n);
        arrayList.add(new ds1(1, getContext().getString(dc2.wc), mb2.R1));
        return arrayList;
    }

    public m22 h(String str) {
        m22 m22VarI = i(this.n, str);
        if (((Integer) m22VarI.a).intValue() < 0) {
            return null;
        }
        return m22.a((rw2) this.n.get(((Integer) m22VarI.a).intValue()), (String) m22VarI.b);
    }

    public final m22 i(List list, String str) {
        if (list == null || list.isEmpty() || str == null || str.isEmpty()) {
            return m22.a(-1, null);
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            rw2 rw2Var = (rw2) list.get(i);
            String strD = hs2.c(rw2Var.d(), rw2Var.a()).d(str);
            if (strD != null && !strD.isEmpty()) {
                return m22.a(Integer.valueOf(i), strD);
            }
        }
        return m22.a(-1, null);
    }

    public final void j() {
        Context context = getContext();
        this.c = new RecyclerView(context);
        int i = (int) (getResources().getDisplayMetrics().density * 12.0f);
        this.c.setPadding(i, 0, i, 0);
        this.c.setClipToPadding(false);
        this.c.setLayoutManager(new LinearLayoutManager(context, 0, false));
        this.c.k(new y33(sn3.f(context, 6.0f), sn3.f(context, 4.0f)));
        ce3.e(this.c);
        addView(this.c);
        this.e = new st1(Collections.EMPTY_LIST);
        a aVar = new a(12);
        aVar.q(new gz1() { // from class: st
            @Override // defpackage.gz1
            public final void a(View view, int i2, Object obj) {
                ut.b(this.a, view, i2, (rw2) obj);
            }
        });
        this.e.L(rw2.class, aVar);
        b bVar = new b();
        bVar.q(new gz1() { // from class: tt
            @Override // defpackage.gz1
            public final void a(View view, int i2, Object obj) {
                ut.a(this.a, view, i2, (ds1) obj);
            }
        });
        this.e.L(ds1.class, bVar);
        this.c.setAdapter(this.e);
    }

    public void k(int i, int i2) {
        st1 st1Var = this.e;
        if (st1Var != null) {
            if (this.p == i && this.q == i2) {
                return;
            }
            this.p = i;
            this.q = i2;
            st1Var.r(0, st1Var.g(), new Object());
        }
    }

    public void l(List list, String str) {
        this.m = ((Integer) i(list, str).a).intValue();
        this.n.clear();
        if (list != null) {
            this.n.addAll(list);
        }
        n(g());
    }

    public boolean m(String str) {
        if (to3.k(getContext(), str)) {
            return false;
        }
        m22 m22VarI = i(this.n, str);
        int iIntValue = ((Integer) m22VarI.a).intValue();
        int i = this.m;
        if (iIntValue != i) {
            this.m = ((Integer) m22VarI.a).intValue();
            this.e.m(i);
            this.e.m(this.m);
            int i2 = this.m;
            if (i2 >= 0) {
                this.c.y1(i2);
            }
        }
        return this.m >= 0;
    }

    public final void n(List list) {
        e.C0016e c0016eB = e.b(new c(list));
        this.e.M(list);
        c0016eB.c(this.e);
    }

    public void setCallback(d dVar) {
        this.o = dVar;
    }

    public ut(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ut(Context context) {
        this(context, null);
    }
}
