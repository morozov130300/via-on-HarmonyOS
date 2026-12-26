package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class a13 extends hi1 {
    public static final int e = sn3.j();
    public static final int m = sn3.j();
    public static final int n = sn3.j();
    public static final int o = sn3.j();
    public b c = null;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends xc0 {
        public a() {
        }

        @Override // defpackage.xc0
        public void a(View view) {
            if (a13.o == view.getId()) {
                TextView textView = (TextView) view;
                if (textView.getMaxLines() <= 2) {
                    int i = 12;
                    int iMin = Math.min(12, Math.max(3, (int) Math.ceil(((double) textView.getText().length()) / 40.0d)));
                    if (iMin < 8) {
                        i = iMin >= 5 ? 13 : 14;
                    }
                    textView.setMaxLines(iMin);
                    textView.setTextSize(2, i);
                } else {
                    textView.setMaxLines(2);
                    textView.setTextSize(2, 14.0f);
                }
            }
            if (a13.this.c == null) {
                return;
            }
            if (a13.e == view.getId()) {
                a13.this.c.b();
            } else if (a13.m == view.getId()) {
                a13.this.c.a();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface b {
        void a();

        void b();
    }

    public static /* synthetic */ boolean p(String str, Context context, View view) {
        if (str == null || str.isEmpty()) {
            return true;
        }
        ab2.b(context, str, dc2.D2);
        return true;
    }

    public static /* synthetic */ boolean q(Context context, String str, View view) {
        ab2.a(context, str);
        return true;
    }

    public final ImageView v(Context context, int i, int i2, int i3) {
        ImageView imageView = new ImageView(context);
        imageView.setId(i);
        imageView.setContentDescription(context.getString(i2));
        int iD = s20.d(context, kb2.M);
        imageView.setPadding(iD, 0, iD, 0);
        imageView.setBackgroundResource(mb2.e);
        ce3.n(imageView);
        imageView.setImageDrawable(i33.a(context, i3));
        return imageView;
    }

    public final TextView w(Context context, int i) {
        TextView textView = new TextView(context);
        textView.setId(i);
        textView.setLineSpacing(sn3.f(context, 2.0f), 1.0f);
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        ce3.o(textView);
        od3.d(textView);
        return textView;
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void e(mz2 mz2Var, r03 r03Var) {
        int i;
        int i2;
        final Context contextP = mz2Var.P();
        final String strB = r03Var.b();
        final String strA = r03Var.a();
        int i3 = n;
        mz2Var.Y(i3, (strA == null || strA.isEmpty()) ? contextP.getString(dc2.rf) : strA);
        if (strB == null || strB.isEmpty() || to3.k(contextP, strB)) {
            i = o;
            mz2Var.Z(i, false);
            mz2Var.Z(m, false);
            i2 = e;
            mz2Var.Z(i2, false);
        } else {
            String strE = uu.E(strB);
            SpannableString spannableString = new SpannableString(strE);
            if (r03Var.c() && sj3.a.o(strE)) {
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#238e45")), 0, 5, 34);
            }
            int iIndexOf = strE.indexOf("://") + 3;
            int iIndexOf2 = strE.indexOf(47, iIndexOf);
            if (iIndexOf < iIndexOf2) {
                spannableString.setSpan(new ForegroundColorSpan(((TextView) mz2Var.Q(i3)).getTextColors().getDefaultColor()), iIndexOf, iIndexOf2, 34);
            }
            i = o;
            ((TextView) mz2Var.Q(i)).setText(spannableString);
            mz2Var.Z(i, true);
            i2 = e;
            mz2Var.Z(i2, true);
        }
        a aVar = new a();
        mz2Var.Q(i2).setOnClickListener(aVar);
        mz2Var.Q(m).setOnClickListener(aVar);
        mz2Var.Q(i3).setOnClickListener(aVar);
        mz2Var.Q(i).setOnClickListener(aVar);
        mz2Var.Q(i3).setOnLongClickListener(new View.OnLongClickListener() { // from class: y03
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return a13.p(strA, contextP, view);
            }
        });
        mz2Var.Q(i).setOnLongClickListener(new View.OnLongClickListener() { // from class: z03
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return a13.q(contextP, strB, view);
            }
        });
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public mz2 h(Context context, ViewGroup viewGroup) {
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        int iD = s20.d(context, kb2.N);
        int i = e;
        ImageView imageViewV = v(context, i, dc2.Na, mb2.y1);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iD, iD);
        layoutParams.addRule(21);
        layoutParams.addRule(15);
        relativeLayout.addView(imageViewV, layoutParams);
        int i2 = m;
        ImageView imageViewV2 = v(context, i2, dc2.n6, mb2.B0);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iD, iD);
        layoutParams2.addRule(15);
        layoutParams2.addRule(16, i);
        layoutParams2.alignWithParent = true;
        relativeLayout.addView(imageViewV2, layoutParams2);
        int iF = sn3.f(context, 2.0f);
        int iF2 = sn3.f(context, 4.0f);
        int iF3 = sn3.f(context, 12.0f);
        TextView textViewW = w(context, o);
        textViewW.setPaddingRelative(iF2, iF, iF2, iF);
        textViewW.setBackgroundResource(mb2.a);
        textViewW.setTextSize(2, 14.0f);
        textViewW.setTextColor(xd3.v(context));
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams3.setMarginStart(iF3);
        layoutParams3.bottomMargin = sn3.f(context, 8.0f);
        layoutParams3.addRule(16, i2);
        int i3 = n;
        layoutParams3.addRule(3, i3);
        relativeLayout.addView(textViewW, layoutParams3);
        TextView textViewW2 = w(context, i3);
        textViewW2.setPaddingRelative(sn3.f(context, 16.0f), iF3, iF2, iF);
        od3.m(textViewW2, xd3.x(context));
        textViewW2.setTextColor(xd3.u(context));
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams4.addRule(16, i2);
        relativeLayout.addView(textViewW2, layoutParams4);
        return new mz2(relativeLayout);
    }

    public void z(b bVar) {
        this.c = bVar;
    }
}
