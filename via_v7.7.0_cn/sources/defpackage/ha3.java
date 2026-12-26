package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ha3 extends sb {
    public b m;
    public c n;
    public Drawable o;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends xc0 {
        public final /* synthetic */ mz2 c;

        public a(mz2 mz2Var) {
            this.c = mz2Var;
        }

        @Override // defpackage.xc0
        public void a(View view) {
            int iM = this.c.m();
            if (iM == -1 || ha3.this.m == null) {
                return;
            }
            ha3.this.m.a(iM);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface b {
        void a(int i);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface c {
        void a(RecyclerView.d0 d0Var);
    }

    public static /* synthetic */ boolean s(ha3 ha3Var, mz2 mz2Var, View view, MotionEvent motionEvent) {
        c cVar;
        ha3Var.getClass();
        if (motionEvent.getAction() != 0 || (cVar = ha3Var.n) == null) {
            return false;
        }
        cVar.a(mz2Var);
        return false;
    }

    public void A(c cVar) {
        this.n = cVar;
    }

    public final void u(TextView textView, boolean z) {
        Context context = textView.getContext();
        Typeface typefaceI = od3.i();
        if (z) {
            textView.setTypeface(typefaceI, 1);
            textView.setTextColor(xd3.m(context));
        } else {
            textView.setTypeface(typefaceI, 0);
            textView.setTextColor(xd3.u(context));
        }
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void e(final mz2 mz2Var, d5 d5Var) {
        super.e(mz2Var, d5Var);
        Context context = mz2Var.a.getContext();
        du duVar = (du) mz2Var.a;
        if (this.o == null) {
            this.o = e00.f(i33.b(context, mb2.s2), e00.a(context, fb2.j));
            int iD = s20.d(context, kb2.f);
            this.o.setBounds(0, 0, iD, iD);
        }
        TextView textView = duVar.getTextView();
        String strG = uu.G(d5Var.getTitle(), d5Var.getUrl());
        if (TextUtils.isEmpty(strG)) {
            strG = d5Var.getUrl();
        }
        if (TextUtils.isEmpty(strG)) {
            strG = context.getString(dc2.rf);
        }
        textView.setText(strG);
        u(textView, d5Var.d());
        cz0.d(duVar.getIconView(), d5Var.getUrl(), d5Var.t(), this.o);
        duVar.getCloseView().setContentDescription(context.getString(dc2.D1, strG));
        duVar.getCloseView().setOnClickListener(new a(mz2Var));
        duVar.getIconView().setOnTouchListener(new View.OnTouchListener() { // from class: ga3
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return ha3.s(this.a, mz2Var, view, motionEvent);
            }
        });
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void g(mz2 mz2Var, d5 d5Var, List list) {
        if (list.isEmpty()) {
            e(mz2Var, d5Var);
        } else {
            u(((du) mz2Var.a).getTextView(), d5Var.d());
        }
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public mz2 h(Context context, ViewGroup viewGroup) {
        du duVar = new du(context);
        duVar.setLayoutParams(new ViewGroup.LayoutParams(-1, s20.d(context, kb2.I)));
        return new mz2(duVar);
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void o(mz2 mz2Var) {
        cz0.g(((du) mz2Var.a).getIconView());
    }

    public void z(b bVar) {
        this.m = bVar;
    }
}
