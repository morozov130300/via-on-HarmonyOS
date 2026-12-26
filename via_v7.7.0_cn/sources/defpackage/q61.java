package defpackage;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class q61 {
    public final Context a;
    public final ViewGroup b;
    public final View c;
    public final c d;
    public final int e;
    public boolean f;
    public int g;
    public int h;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends xc0 {
        public final /* synthetic */ View.OnClickListener c;

        public a(View.OnClickListener onClickListener) {
            this.c = onClickListener;
        }

        @Override // defpackage.xc0
        public void a(View view) {
            q61.this.f = true;
            View.OnClickListener onClickListener = this.c;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            q61.this.j();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class b {
        public final Context a;
        public ViewGroup b;
        public Drawable c;
        public String d;
        public boolean e;
        public String f;
        public View.OnClickListener g;
        public View.OnLongClickListener h;
        public c i;
        public int j;

        public b(Context context) {
            this.a = context;
        }

        public q61 a() {
            Activity activityA;
            if (this.b == null && (activityA = s20.a(this.a)) != null) {
                this.b = (ViewGroup) activityA.findViewById(R.id.content);
            }
            return new q61(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, null);
        }

        public b b(int i) {
            return d(this.a.getString(i));
        }

        public b c(int i, View.OnClickListener onClickListener) {
            return b(i).e(onClickListener);
        }

        public b d(String str) {
            this.f = str;
            return this;
        }

        public b e(View.OnClickListener onClickListener) {
            this.g = onClickListener;
            return this;
        }

        public b f(View.OnLongClickListener onLongClickListener) {
            this.h = onLongClickListener;
            return this;
        }

        public b g(c cVar) {
            this.i = cVar;
            return this;
        }

        public b h(int i) {
            return i(i == 0 ? null : i33.a(this.a, i));
        }

        public b i(Drawable drawable) {
            this.c = drawable;
            return this;
        }

        public b j(int i) {
            return k(this.a.getString(i));
        }

        public b k(String str) {
            this.d = str;
            return this;
        }

        public b l(Dialog dialog) {
            if (dialog == null || dialog.getWindow() == null) {
                return this;
            }
            ViewGroup viewGroup = (ViewGroup) dialog.getWindow().getDecorView();
            this.j = sn3.f(dialog.getContext(), 32.0f);
            return m(viewGroup);
        }

        public b m(ViewGroup viewGroup) {
            this.b = viewGroup;
            return this;
        }

        public b n(boolean z) {
            this.e = z;
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface c {
        void onCancel();
    }

    public q61(Context context, ViewGroup viewGroup, Drawable drawable, String str, boolean z, String str2, View.OnClickListener onClickListener, View.OnLongClickListener onLongClickListener, c cVar, int i) {
        this.f = false;
        this.h = 0;
        this.a = context;
        this.b = viewGroup;
        if (context == null || viewGroup == null || TextUtils.isEmpty(str)) {
            this.g = Math.max(0, i);
            this.c = null;
        } else {
            this.g = i <= 0 ? sn3.f(context, 120.0f) : i;
            this.c = i(context, drawable, str, z, str2, onClickListener, onLongClickListener);
        }
        this.d = cVar;
        this.e = TextUtils.isEmpty(str2) ? 1600 : 3500;
    }

    public static /* synthetic */ boolean b(View.OnLongClickListener onLongClickListener, View view) {
        return onLongClickListener != null && onLongClickListener.onLongClick(view);
    }

    public static /* synthetic */ eq3 d(q61 q61Var, View view, eq3 eq3Var) {
        q61Var.getClass();
        fh1 fh1VarF = eq3Var.f(eq3.m.c());
        int i = fh1VarF.d - fh1VarF.b;
        if (i == q61Var.h) {
            return eq3Var;
        }
        q61Var.h = i;
        int iMin = q61Var.g;
        if (i > 0) {
            iMin = Math.min(iMin, sn3.f(view.getContext(), 32.0f)) + i;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.bottomMargin = iMin;
        view.setLayoutParams(marginLayoutParams);
        return eq3Var;
    }

    public static ze h(Context context) {
        ze zeVar = new ze(context);
        final GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(s20.b(context, ib2.k));
        gradientDrawable.setCornerRadius(sn3.f(context, 30.0f));
        zeVar.setBackground(gradientDrawable);
        ve blurBackdrop = zeVar.getBlurBackdrop();
        if (blurBackdrop != null) {
            zeVar.setClipToOutline(true);
            blurBackdrop.g(new Consumer() { // from class: p61
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    gradientDrawable.setAlpha(((Boolean) obj).booleanValue() ? 216 : 255);
                }
            });
        }
        return zeVar;
    }

    public void g() {
        c cVar = this.d;
        if (cVar == null || this.f) {
            return;
        }
        cVar.onCancel();
    }

    public final View i(Context context, Drawable drawable, String str, boolean z, String str2, View.OnClickListener onClickListener, final View.OnLongClickListener onLongClickListener) {
        ze zeVarH = h(context);
        int iF = sn3.f(context, 16.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 81);
        layoutParams.setMargins(iF, iF, iF, this.g);
        zeVarH.setLayoutParams(layoutParams);
        sn3.P(zeVarH, iF, 0);
        zeVarH.setContentDescription(str);
        zeVarH.setGravity(16);
        if (drawable != null) {
            ImageView imageView = new ImageView(context);
            int iF2 = sn3.f(context, 22.0f);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iF2, iF2);
            layoutParams2.setMarginEnd(sn3.f(context, 4.0f));
            ce3.m(imageView, e00.a(context, fb2.o));
            imageView.setImageDrawable(drawable);
            zeVarH.addView(imageView, layoutParams2);
        }
        TextView textView = new TextView(context);
        sn3.P(textView, sn3.f(context, 4.0f), sn3.f(context, 14.0f));
        textView.setTextColor(e00.a(context, fb2.o));
        od3.m(textView, xd3.w(context));
        textView.setMaxWidth(sn3.f(context, 360.0f));
        textView.setText(str);
        if (z) {
            textView.setSingleLine();
            textView.setEllipsize(TextUtils.TruncateAt.END);
        }
        zeVarH.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
        if (str2 != null) {
            TextView textView2 = new TextView(context);
            textView2.setBackgroundResource(mb2.c);
            int iF3 = sn3.f(context, 8.0f);
            sn3.P(textView2, iF3, iF3);
            textView2.setMinWidth(sn3.f(context, 56.0f));
            textView2.setTextColor(xd3.m(context));
            od3.m(textView2, xd3.w(context));
            textView2.setMaxWidth(sn3.f(context, 200.0f));
            textView2.setGravity(17);
            textView2.setTypeface(Typeface.DEFAULT_BOLD);
            textView2.setAllCaps(true);
            textView2.setText(str2);
            textView2.setOnClickListener(new a(onClickListener));
            textView2.setOnLongClickListener(new View.OnLongClickListener() { // from class: m61
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return q61.b(onLongClickListener, view);
                }
            });
            zeVarH.addView(textView2, -2, -2);
        }
        od3.f(zeVarH);
        k(zeVarH);
        return zeVarH;
    }

    public final void j() {
        r61.e().f(true);
    }

    public final void k(final View view) {
        nm3.e0(view, new ty1() { // from class: n61
            @Override // defpackage.ty1
            public final eq3 a(View view2, eq3 eq3Var) {
                return q61.d(this.a, view2, eq3Var);
            }
        });
        view.post(new Runnable() { // from class: o61
            @Override // java.lang.Runnable
            public final void run() {
                nm3.V(view);
            }
        });
    }

    public int l() {
        return this.e;
    }

    public ViewGroup m() {
        return this.b;
    }

    public View n() {
        return this.c;
    }

    public boolean o() {
        return this.a == null || this.b == null || this.c == null;
    }

    public boolean p() {
        View view = this.c;
        return view != null && view.isShown();
    }

    public void q() {
        ViewGroup viewGroup = this.b;
        if (viewGroup == null || !viewGroup.isShown()) {
            return;
        }
        r61.e().a(this);
    }

    public /* synthetic */ q61(Context context, ViewGroup viewGroup, Drawable drawable, String str, boolean z, String str2, View.OnClickListener onClickListener, View.OnLongClickListener onLongClickListener, c cVar, int i, a aVar) {
        this(context, viewGroup, drawable, str, z, str2, onClickListener, onLongClickListener, cVar, i);
    }
}
