package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.UnderlineSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Space;
import android.widget.TextView;
import com.tuyafeng.support.utils.FragmentUtils;
import mark.via.Shell;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class e3 extends pb {

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends xc0 {
        public a() {
        }

        @Override // defpackage.xc0
        public void a(View view) {
            e3.this.V2();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b extends xc0 {
        public b() {
        }

        @Override // defpackage.xc0
        public void a(View view) {
            e3.this.W2();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c extends ClickableSpan {
        public final /* synthetic */ r82 c;

        public c(r82 r82Var) {
            this.c = r82Var;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            e3.this.Y2(this.c.N0(), e3.this.U0(dc2.re));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class d extends ClickableSpan {
        public final /* synthetic */ r82 c;

        public d(r82 r82Var) {
            this.c = r82Var;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            e3.this.Y2(this.c.F(), e3.this.U0(dc2.La));
        }
    }

    public static /* synthetic */ boolean Q2(e3 e3Var, View view, int i, KeyEvent keyEvent) {
        int nextFocusDownId;
        e3Var.getClass();
        TextView textView = (TextView) view;
        int selectionEnd = textView.getSelectionEnd();
        int action = keyEvent.getAction();
        if (action == 0) {
            view.onKeyDown(i, keyEvent);
        }
        if (action == 1) {
            view.onKeyUp(i, keyEvent);
        }
        if (selectionEnd == textView.getSelectionEnd() && action == 0 && i == 20 && (nextFocusDownId = view.getNextFocusDownId()) != -1) {
            View viewFindViewById = e3Var.X0() == null ? null : e3Var.X0().findViewById(nextFocusDownId);
            if (viewFindViewById != null) {
                viewFindViewById.requestFocus();
            }
        }
        return true;
    }

    public final void V2() {
        sg1.j().j1(1);
        f51 f51VarF0 = f0();
        if (f51VarF0 instanceof Shell) {
            ((Shell) f51VarF0).Z();
        }
    }

    public final void W2() {
        com.tuyafeng.support.dialog.a.m(F()).k0(dc2.P8).O(dc2.I).d0(dc2.U8, null).Z(dc2.E4, new View.OnClickListener() { // from class: c3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.f0().finish();
            }
        }).m0();
    }

    public final void X2(TextView textView) {
        r82 r82VarJ = sg1.j();
        String strU0 = U0(dc2.re);
        String strU1 = U0(dc2.La);
        String strV0 = V0(dc2.Ed, strU0, strU1);
        SpannableString spannableString = new SpannableString(strV0);
        int iIndexOf = strV0.indexOf(strU0);
        int length = strU0.length() + iIndexOf;
        spannableString.setSpan(new c(r82VarJ), iIndexOf, length, 33);
        int iM = xd3.m(F());
        spannableString.setSpan(new ForegroundColorSpan(iM), iIndexOf, length, 33);
        spannableString.setSpan(new UnderlineSpan(), iIndexOf, length, 33);
        int iIndexOf2 = strV0.indexOf(strU1);
        int length2 = strU1.length() + iIndexOf2;
        spannableString.setSpan(new d(r82VarJ), iIndexOf2, length2, 33);
        spannableString.setSpan(new ForegroundColorSpan(iM), iIndexOf2, length2, 33);
        spannableString.setSpan(new UnderlineSpan(), iIndexOf2, length2, 33);
        textView.setText(spannableString);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        nm3.Y(textView, new zl1(textView, v0(), "homeAgree"));
        textView.setOnKeyListener(new View.OnKeyListener() { // from class: d3
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                return e3.Q2(this.a, view, i, keyEvent);
            }
        });
    }

    public final void Y2(String str, String str2) {
        if (str == null || str.isEmpty()) {
            return;
        }
        FragmentUtils.j(this, dq3.class, dq3.c3(str, str2));
    }

    @Override // androidx.fragment.app.Fragment
    public View x1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = layoutInflater.getContext();
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        scrollView.setVerticalScrollBarEnabled(false);
        t93.e(scrollView);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        scrollView.addView(linearLayout, -1, -2);
        int iF = sn3.f(context, 120.0f);
        linearLayout.addView(new Space(context), new LinearLayout.LayoutParams(-1, 0, 1.0f));
        ImageView imageView = new ImageView(context);
        imageView.setContentDescription(context.getString(dc2.Z));
        imageView.setImageResource(mb2.w1);
        linearLayout.addView(imageView, iF, iF);
        linearLayout.addView(new Space(context), new LinearLayout.LayoutParams(-1, 0, 1.0f));
        TextView textView = new TextView(context);
        textView.setId(ub2.w2);
        textView.setText(dc2.Lg);
        textView.setTextSize(0, xd3.y(context));
        textView.setTextColor(xd3.u(context));
        textView.setTextDirection(5);
        textView.setNextFocusDownId(ub2.P1);
        linearLayout.addView(textView, -2, -2);
        int iF2 = sn3.f(context, 16.0f);
        TextView textView2 = new TextView(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(sn3.f(context, 260.0f), -2);
        layoutParams.setMargins(0, iF2, 0, iF2);
        textView2.setId(ub2.P1);
        textView2.setTextSize(0, xd3.w(context));
        textView2.setTextColor(xd3.u(context));
        textView2.setTextDirection(5);
        textView2.setGravity(17);
        textView2.setLineSpacing(0.0f, 1.2f);
        textView2.setNextFocusUpId(ub2.w2);
        textView2.setNextFocusDownId(ub2.O1);
        X2(textView2);
        linearLayout.addView(textView2, layoutParams);
        TextView textView3 = new TextView(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.bottomMargin = sn3.f(context, 4.0f);
        textView3.setId(ub2.O1);
        textView3.setBackground(new yn0().c(s20.d(context, kb2.s)).g(xd3.m(context)).h(xd3.n(context)).a());
        sn3.P(textView3, iF2, sn3.f(context, 12.0f));
        textView3.setText(dc2.H);
        textView3.setTextSize(0, xd3.w(context));
        textView3.setTextColor(xd3.q(context));
        textView3.setMinWidth(sn3.f(context, 216.0f));
        textView3.setGravity(17);
        textView3.setLines(1);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setNextFocusUpId(ub2.P1);
        textView3.setNextFocusDownId(ub2.W1);
        textView3.setOnClickListener(new a());
        linearLayout.addView(textView3, layoutParams2);
        TextView textView4 = new TextView(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.bottomMargin = iF2;
        textView4.setId(ub2.W1);
        textView4.setBackgroundResource(mb2.c);
        sn3.P(textView4, iF2, sn3.f(context, 8.0f));
        textView4.setText(dc2.u3);
        textView4.setTextSize(0, xd3.w(context));
        textView4.setTextColor(xd3.v(context));
        textView4.setMinWidth(sn3.f(context, 80.0f));
        textView4.setGravity(17);
        textView4.setNextFocusUpId(ub2.O1);
        textView4.setOnClickListener(new b());
        linearLayout.addView(textView4, layoutParams3);
        return scrollView;
    }
}
