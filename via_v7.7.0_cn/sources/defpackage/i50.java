package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class i50 extends sb {
    public static final int n = sn3.j();
    public static final int o = sn3.j();
    public static final int p = sn3.j();
    public static final int q = sn3.j();
    public static final int r = sn3.j();
    public static final int s = sn3.j();
    public bz1 m;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends xc0 {
        public final /* synthetic */ mz2 c;
        public final /* synthetic */ g50 d;

        public a(mz2 mz2Var, g50 g50Var) {
            this.c = mz2Var;
            this.d = g50Var;
        }

        @Override // defpackage.xc0
        public void a(View view) {
            if (i50.this.c != null) {
                i50.this.c.a(view, this.c.m(), this.d);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements View.OnLongClickListener {
        public final /* synthetic */ mz2 a;
        public final /* synthetic */ g50 b;

        public b(mz2 mz2Var, g50 g50Var) {
            this.a = mz2Var;
            this.b = g50Var;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            return i50.this.e != null && i50.this.e.a(view, this.a.m(), this.b);
        }
    }

    public static void C(TextView textView, int i, int i2, int i3) {
        Context context = textView.getContext();
        od3.m(textView, xd3.w(context));
        textView.setSpannableFactory(pu1.a());
        textView.setTextIsSelectable(true);
        textView.setMovementMethod(la3.a());
        l60 l60Var = new l60(textView);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new l60.a(i, context.getString(dc2.v2)));
        arrayList.add(new l60.a(i2, context.getString(dc2.Ja)));
        arrayList.add(new l60.a(i3, context.getString(dc2.d3)));
        l60Var.a(arrayList);
        textView.setCustomSelectionActionModeCallback(l60Var);
        od3.d(textView);
    }

    public final void A(View view, l60.a aVar, CharSequence charSequence, g50 g50Var) {
        bz1 bz1Var = this.m;
        if (bz1Var != null) {
            bz1Var.a(view, aVar, charSequence, g50Var);
        }
    }

    public void B(bz1 bz1Var) {
        this.m = bz1Var;
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void e(mz2 mz2Var, final g50 g50Var) {
        final TextView textView = (TextView) mz2Var.Q(r);
        textView.setText(g50Var.a());
        ActionMode.Callback customSelectionActionModeCallback = textView.getCustomSelectionActionModeCallback();
        if (customSelectionActionModeCallback instanceof l60) {
            ((l60) customSelectionActionModeCallback).b(new l60.b() { // from class: h50
                @Override // l60.b
                public final void a(l60.a aVar, CharSequence charSequence) {
                    this.a.A(textView, aVar, charSequence, g50Var);
                }
            });
        }
        View viewQ = mz2Var.Q(s);
        viewQ.setOnClickListener(new a(mz2Var, g50Var));
        viewQ.setOnLongClickListener(new b(mz2Var, g50Var));
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void g(mz2 mz2Var, g50 g50Var, List list) {
        if (list.isEmpty()) {
            e(mz2Var, g50Var);
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (it.next() instanceof CharSequence) {
                mz2Var.Y(r, g50Var.a());
            }
        }
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public mz2 h(Context context, ViewGroup viewGroup) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        linearLayout.setOrientation(1);
        int iF = sn3.f(context, 16.0f);
        linearLayout.setPadding(iF, iF, iF, iF);
        TextView textView = new TextView(context);
        textView.setId(q);
        textView.setPaddingRelative(textView.getPaddingStart(), textView.getPaddingTop(), textView.getPaddingEnd(), sn3.f(context, 4.0f));
        od3.l(textView);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setAllCaps(true);
        od3.m(textView, xd3.w(context));
        textView.setText(dc2.e0);
        od3.d(textView);
        linearLayout.addView(textView, -1, -2);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setId(s);
        int iF2 = sn3.f(context, 8.0f);
        frameLayout.setPadding(iF2, iF2, iF2, iF2);
        frameLayout.setBackground(new yn0().g(360743040).h(813727872).c(xd3.e(context)).a());
        linearLayout.addView(frameLayout, -2, -2);
        TextView textView2 = new TextView(context);
        textView2.setId(r);
        od3.l(textView2);
        C(textView2, n, o, p);
        frameLayout.addView(textView2, -2, -2);
        return new mz2(linearLayout);
    }
}
