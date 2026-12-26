package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class av2 extends sb {
    public final a m;
    public int n = -1;
    public boolean o = true;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {
        void a(String str);
    }

    public av2(a aVar) {
        this.m = aVar;
    }

    public static /* synthetic */ void s(av2 av2Var, yu2 yu2Var, View view) {
        if (av2Var.o) {
            av2Var.m.a(yu2Var.a().b());
        }
    }

    public void t(int i) {
        if (this.n >= 0 || i == 0) {
            return;
        }
        this.n = 14 - (i <= 6 ? 0 : Math.min((i - 6) / 2, 8));
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void e(mz2 mz2Var, final yu2 yu2Var) {
        String string;
        super.e(mz2Var, yu2Var);
        Context contextP = mz2Var.P();
        LinearLayout linearLayout = (LinearLayout) mz2Var.a;
        ImageView imageView = (ImageView) linearLayout.getChildAt(0);
        TextView textView = (TextView) linearLayout.getChildAt(1);
        String string2 = yu2Var.a().b().isEmpty() ? contextP.getString(dc2.Lb) : yu2Var.a().e();
        textView.setText(string2);
        int iF = sn3.f(contextP, this.n);
        linearLayout.setMinimumHeight(s20.d(contextP, kb2.f) + (iF * 2));
        nm3.f0(textView, sn3.f(contextP, 3.0f), iF, 0, iF);
        nm3.f0(linearLayout, sn3.f(contextP, (Math.min(9, yu2Var.b()) * 16) + 3), 0, sn3.f(contextP, 16.0f), 0);
        linearLayout.setSelected(yu2Var.c());
        sn3.K(linearLayout, yu2Var.c() ? new ColorDrawable(s20.b(contextP, ib2.d)) : s20.e(contextP, mb2.d));
        imageView.setImageDrawable(i33.a(contextP, yu2Var.e() ? mb2.s0 : mb2.q0));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: zu2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                av2.s(this.a, yu2Var, view);
            }
        });
        imageView.setFocusable(this.o);
        nm3.c0(imageView, this.o ? 1 : 2);
        if (this.o) {
            string = contextP.getString(yu2Var.e() ? dc2.L1 : dc2.I4, string2);
        } else {
            string = null;
        }
        imageView.setContentDescription(string);
        sn3.K(imageView, this.o ? s20.e(contextP, mb2.c) : null);
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public mz2 h(Context context, ViewGroup viewGroup) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        int iF = sn3.f(context, 48.0f);
        int iF2 = sn3.f(context, 13.0f);
        imageView.setPadding(iF2, 0, iF2, 0);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        xf1.a(imageView, ColorStateList.valueOf(e00.a(context, fb2.m)));
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(iF, -1));
        TextView textView = new TextView(context);
        textView.setGravity(16);
        textView.setTextColor(e00.a(context, fb2.m));
        textView.setTextSize(0, xd3.w(context));
        ce3.q(textView);
        ce3.o(textView);
        od3.d(textView);
        linearLayout.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
        return new mz2(linearLayout);
    }

    public boolean w(boolean z) {
        boolean z2 = this.o != z;
        this.o = z;
        return z2;
    }
}
