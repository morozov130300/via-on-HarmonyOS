package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class e12 extends hi1 {
    public final a c;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {
        void a(int i);

        void b(int i);
    }

    public e12(a aVar) {
        this.c = aVar;
    }

    public static /* synthetic */ void p(e12 e12Var, int i, View view) {
        a aVar = e12Var.c;
        if (aVar != null) {
            aVar.b(i);
        }
    }

    public static /* synthetic */ void q(e12 e12Var, float f, boolean z) {
        if (e12Var.c == null || !z || Math.abs(f) < 1.0f) {
            return;
        }
        e12Var.c.b(f > 0.0f ? 5 : 6);
    }

    public static /* synthetic */ boolean r(e12 e12Var, int i, View view) {
        a aVar = e12Var.c;
        if (aVar == null) {
            return true;
        }
        aVar.a(i);
        return true;
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void e(mz2 mz2Var, String str) {
        int[] iArr = {fu.r, fu.s, fu.t, fu.u, fu.v};
        int[] iArr2 = {0, 1, 2, 3, 4};
        for (int i = 0; i < 5; i++) {
            View viewFindViewById = mz2Var.a.findViewById(iArr[i]);
            final int i2 = iArr2[i];
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: c12
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    e12.p(this.a, i2, view);
                }
            });
            viewFindViewById.setOnLongClickListener(new View.OnLongClickListener() { // from class: d12
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return e12.r(this.a, i2, view);
                }
            });
        }
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public mz2 h(Context context, ViewGroup viewGroup) {
        xn0 xn0Var = new xn0(context);
        xn0Var.setInterceptTouchEvent(true);
        xn0Var.setDragListener(new xn0.b() { // from class: b12
            @Override // xn0.b
            public final void a(float f, boolean z) {
                e12.q(this.a, f, z);
            }
        });
        xn0Var.addView(new fu(context), -1, Math.round(s20.d(context, kb2.b) * 0.96f));
        xn0Var.setBackground(v20.d(s20.b(context, ib2.e), xd3.e(context), sn3.f(context, 1.0f)));
        kc3 kc3Var = new kc3(context);
        kc3Var.setBackground(null);
        kc3Var.setPadding(kc3Var.getPaddingLeft(), kc3Var.getPaddingTop(), kc3Var.getPaddingRight(), sn3.f(context, 4.0f));
        TextView textView = (TextView) kc3Var.findViewById(kc3.n);
        textView.setText(dc2.Ee);
        textView.setTextAlignment(5);
        TextView textView2 = (TextView) kc3Var.findViewById(kc3.o);
        textView2.setText(dc2.Ge);
        textView2.setTextAlignment(5);
        textView2.setMaxLines(Integer.MAX_VALUE);
        textView2.setEllipsize(null);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        linearLayout.setOrientation(1);
        linearLayout.addView(kc3Var);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(kc3Var.getPaddingLeft(), 0, kc3Var.getPaddingRight(), kc3Var.getPaddingTop());
        linearLayout.addView(xn0Var, layoutParams);
        return new mz2(linearLayout);
    }
}
