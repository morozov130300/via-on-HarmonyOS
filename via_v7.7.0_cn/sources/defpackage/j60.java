package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class j60 extends sb {
    public static final int n = sn3.j();
    public static final int o = sn3.j();
    public b m;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends xc0 {
        public final /* synthetic */ String c;
        public final /* synthetic */ mz2 d;

        public a(String str, mz2 mz2Var) {
            this.c = str;
            this.d = mz2Var;
        }

        @Override // defpackage.xc0
        public void a(View view) {
            if (j60.this.m != null) {
                j60.this.m.a(view, this.c, this.d.m());
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface b {
        void a(View view, String str, int i);
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void e(mz2 mz2Var, String str) {
        super.e(mz2Var, str);
        mz2Var.Y(n, str);
        mz2Var.Q(o).setOnClickListener(new a(str, mz2Var));
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public mz2 h(Context context, ViewGroup viewGroup) {
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        frameLayout.setBackgroundResource(mb2.d);
        int iF = sn3.f(context, 40.0f);
        TextView textView = new TextView(context);
        textView.setId(n);
        int iF2 = sn3.f(context, 12.0f);
        textView.setPaddingRelative(sn3.f(context, 16.0f), iF2, textView.getPaddingEnd(), iF2);
        textView.setTextColor(xd3.u(context));
        od3.m(textView, xd3.w(context));
        od3.k(textView);
        od3.d(textView);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2, 16);
        layoutParams.setMarginEnd(iF);
        frameLayout.addView(textView, layoutParams);
        ImageView imageView = new ImageView(context);
        imageView.setId(o);
        int iF3 = sn3.f(context, 9.0f);
        imageView.setPadding(iF3, 0, iF3, 0);
        imageView.setContentDescription(context.getString(dc2.d3));
        imageView.setBackgroundResource(mb2.c);
        ce3.n(imageView);
        imageView.setImageDrawable(i33.a(context, mb2.F));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iF, iF, 8388629);
        layoutParams2.setMarginEnd(sn3.f(context, 10.0f));
        frameLayout.addView(imageView, layoutParams2);
        return new mz2(frameLayout);
    }

    public void v(b bVar) {
        this.m = bVar;
    }
}
