package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class e30 extends sb {
    public static final int o = sn3.j();
    public static final int p = sn3.j();
    public static final int q = sn3.j();
    public b m;
    public Drawable n;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends xc0 {
        public final /* synthetic */ d30 c;
        public final /* synthetic */ mz2 d;

        public a(d30 d30Var, mz2 mz2Var) {
            this.c = d30Var;
            this.d = mz2Var;
        }

        @Override // defpackage.xc0
        public void a(View view) {
            if (e30.this.m != null) {
                e30.this.m.a(view, this.c, this.d.m());
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface b {
        void a(View view, d30 d30Var, int i);
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void e(mz2 mz2Var, d30 d30Var) {
        super.e(mz2Var, d30Var);
        ImageView imageView = (ImageView) mz2Var.Q(o);
        if (d30Var instanceof v70) {
            if (this.n == null) {
                Drawable drawableA = i33.a(mz2Var.P(), mb2.s2);
                this.n = drawableA;
                bo0.b(drawableA, e00.a(mz2Var.P(), fb2.j));
            }
            cz0.e(imageView, ((v70) d30Var).c(), this.n);
        } else {
            cz0.e(imageView, null, null);
        }
        mz2Var.Y(p, d30Var.getTitle());
        mz2Var.Q(q).setOnClickListener(new a(d30Var, mz2Var));
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public mz2 h(Context context, ViewGroup viewGroup) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-2, -1));
        linearLayout.setGravity(16);
        linearLayout.setBackground(new yn0().g(545292416).c(xd3.e(context)).a());
        int iF = sn3.f(context, 36.0f);
        int iF2 = sn3.f(context, 9.0f);
        ImageView imageView = new ImageView(context);
        imageView.setId(o);
        imageView.setPadding(iF2, iF2, iF2, iF2);
        linearLayout.addView(imageView, iF, iF);
        TextView textView = new TextView(context);
        textView.setId(p);
        od3.l(textView);
        od3.m(textView, xd3.z(context));
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMinWidth(sn3.f(context, 56.0f));
        textView.setMaxWidth(sn3.f(context, 120.0f));
        od3.d(textView);
        linearLayout.addView(textView, -2, -2);
        ImageView imageView2 = new ImageView(context);
        imageView2.setId(q);
        imageView2.setPadding(iF2, iF2, iF2, iF2);
        imageView2.setBackgroundResource(mb2.e);
        ce3.n(imageView2);
        imageView2.setImageDrawable(i33.a(context, mb2.F));
        linearLayout.addView(imageView2, iF, iF);
        return new mz2(linearLayout);
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void o(mz2 mz2Var) {
        cz0.g(mz2Var.Q(o));
    }

    public void w(b bVar) {
        this.m = bVar;
    }
}
