package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class cr extends FrameLayout {
    public st1 c;
    public final List e;
    public e m;
    public int n;
    public ImageView o;
    public t22 p;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends xc0 {
        public a() {
        }

        @Override // defpackage.xc0
        public void a(View view) {
            if (cr.this.m != null) {
                t22 t22Var = cr.this.p;
                cr crVar = cr.this;
                if (t22Var != null) {
                    crVar.setPassDetail(null);
                } else {
                    crVar.m.a();
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b extends f {
        public b() {
            super(null);
        }

        @Override // defpackage.hc3
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public void x(TextView textView, t22 t22Var, int i) {
            textView.setText(t22Var.h());
            textView.setMaxWidth(cr.this.n);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c extends f {
        public c() {
            super(null);
        }

        @Override // defpackage.hc3
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public void x(TextView textView, String str, int i) {
            if (i == 1) {
                StringBuilder sb = new StringBuilder();
                int length = str.length();
                for (int i2 = 0; i2 < length; i2++) {
                    sb.append('*');
                }
                textView.setText(sb);
            } else {
                textView.setText(str);
            }
            textView.setMaxWidth(cr.this.n);
        }

        @Override // cr.f, defpackage.gc3
        public void z(TextView textView) {
            super.z(textView);
            Context context = textView.getContext();
            textView.setCompoundDrawablePadding(sn3.f(context, 2.0f));
            Drawable drawableA = i33.a(context, mb2.K);
            bo0.b(drawableA, e00.a(context, fb2.j));
            int iF = sn3.f(context, 18.0f);
            drawableA.setBounds(0, 0, iF, iF);
            gd3.a(textView, null, null, drawableA, null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class d extends androidx.recyclerview.widget.e.b {
        public final /* synthetic */ List a;

        public d(List list) {
            this.a = list;
        }

        @Override // androidx.recyclerview.widget.e.b
        public boolean a(int i, int i2) {
            return this.a.get(i2).equals(cr.this.c.H().get(i));
        }

        @Override // androidx.recyclerview.widget.e.b
        public boolean b(int i, int i2) {
            Object obj = cr.this.c.H().get(i);
            Object obj2 = this.a.get(i2);
            if (obj.getClass() != obj2.getClass()) {
                return false;
            }
            if (obj instanceof t22) {
                return dw1.a(((t22) obj).b(), ((t22) obj2).b());
            }
            return obj instanceof String;
        }

        @Override // androidx.recyclerview.widget.e.b
        public int d() {
            return this.a.size();
        }

        @Override // androidx.recyclerview.widget.e.b
        public int e() {
            return cr.this.c.g();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface e {
        void a();

        void b(t22 t22Var);

        void c();
    }

    public cr(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e = new ArrayList();
        this.n = -1;
        i();
    }

    public static /* synthetic */ void b(cr crVar, View view, int i, t22 t22Var) {
        e eVar = crVar.m;
        if (eVar != null) {
            eVar.b(t22Var);
        }
    }

    public static /* synthetic */ boolean c(cr crVar, View view) {
        e eVar = crVar.m;
        if (eVar == null) {
            return true;
        }
        eVar.c();
        return true;
    }

    public final List h() {
        if (this.p == null) {
            return new ArrayList(this.e);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.p.h());
        arrayList.add(this.p.e());
        return arrayList;
    }

    public final void i() {
        k(0);
        Context context = getContext();
        float f2 = getResources().getDisplayMetrics().density;
        RecyclerView recyclerView = new RecyclerView(context);
        int i = (int) (12.0f * f2);
        recyclerView.setPadding(i, 0, i, 0);
        recyclerView.setClipToPadding(false);
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        recyclerView.k(new y33(sn3.f(context, 6.0f), sn3.f(context, 4.0f)));
        ce3.e(recyclerView);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.setMarginEnd((int) (72.0f * f2));
        addView(recyclerView, layoutParams);
        this.o = new ImageView(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) (48.0f * f2), -1, 8388613);
        layoutParams2.setMarginEnd(i);
        int i2 = (int) (5.0f * f2);
        layoutParams2.bottomMargin = i2;
        layoutParams2.topMargin = i2;
        int i3 = (int) (13.0f * f2);
        int i4 = (int) (f2 * 4.0f);
        this.o.setPadding(i3, i4, i3, i4);
        this.o.setBackgroundResource(mb2.c);
        sn3.O(xd3.o(context), this.o);
        this.o.setImageDrawable(i33.a(context, mb2.n1));
        this.o.setContentDescription(context.getString(dc2.na));
        this.o.setOnClickListener(new a());
        this.o.setOnLongClickListener(new View.OnLongClickListener() { // from class: zq
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return cr.c(this.a, view);
            }
        });
        addView(this.o, layoutParams2);
        this.c = new st1(Collections.EMPTY_LIST);
        b bVar = new b();
        bVar.q(new gz1() { // from class: ar
            @Override // defpackage.gz1
            public final void a(View view, int i5, Object obj) {
                cr.b(this.a, view, i5, (t22) obj);
            }
        });
        c cVar = new c();
        cVar.q(new gz1() { // from class: br
            @Override // defpackage.gz1
            public final void a(View view, int i5, Object obj) {
                cr crVar = this.a;
                ab2.d(crVar.getContext(), (String) obj, i5 == 1, crVar.getContext().getString(dc2.D2));
            }
        });
        this.c.L(t22.class, bVar);
        this.c.L(String.class, cVar);
        recyclerView.setAdapter(this.c);
    }

    public final void j(List list) {
        if (k(list.size())) {
            this.c.M(list);
            this.c.l();
        } else {
            androidx.recyclerview.widget.e.C0016e c0016eB = androidx.recyclerview.widget.e.b(new d(list));
            this.c.M(list);
            c0016eB.c(this.c);
        }
    }

    public final boolean k(int i) {
        int iF = i >= 3 ? sn3.f(getContext(), 120.0f) : sn3.f(getContext(), 200.0f);
        if (iF == this.n) {
            return false;
        }
        this.n = iF;
        return true;
    }

    public void setCallback(e eVar) {
        this.m = eVar;
    }

    public void setPassDetail(t22 t22Var) {
        if (t22Var == null && this.p == null) {
            return;
        }
        this.p = t22Var;
        ImageView imageView = this.o;
        if (t22Var != null) {
            imageView.setImageDrawable(i33.a(getContext(), mb2.F));
            this.o.setContentDescription(getContext().getString(dc2.W5));
        } else {
            imageView.setImageDrawable(i33.a(getContext(), mb2.n1));
            this.o.setContentDescription(getContext().getString(dc2.na));
        }
        j(h());
    }

    public void setPassList(List<t22> list) {
        this.e.clear();
        if (list != null && !list.isEmpty()) {
            this.e.addAll(list);
        }
        if (this.p == null) {
            j(h());
        } else {
            setPassDetail(null);
            this.c.l();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static abstract class f extends gc3 {
        public f() {
        }

        @Override // defpackage.gc3
        public void z(TextView textView) {
            Context context = textView.getContext();
            textView.setBackgroundResource(mb2.c);
            od3.m(textView, xd3.w(context));
            textView.setTextColor(xd3.u(context));
        }

        public /* synthetic */ f(a aVar) {
            this();
        }
    }

    public cr(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public cr(Context context) {
        this(context, null);
    }
}
