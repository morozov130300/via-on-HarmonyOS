package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class xy2 extends ag2 {

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends fz2 {
        public a() {
        }

        @Override // defpackage.fz2
        public View v(ViewGroup viewGroup) {
            Context context = viewGroup.getContext();
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setLayoutParams(new RecyclerView.p(-1, -2));
            linearLayout.setBackgroundResource(mb2.d);
            linearLayout.setGravity(17);
            sn3.P(linearLayout, s20.d(context, kb2.k), sn3.f(context, 12.0f));
            TextView textViewX = x(context, ub2.f0);
            textViewX.setTypeface(textViewX.getTypeface(), 1);
            linearLayout.addView(textViewX, -2, -2);
            TextView textViewX2 = x(context, ub2.e0);
            textViewX2.setGravity(8388613);
            linearLayout.addView(textViewX2, -1, -2);
            return linearLayout;
        }

        public final TextView x(Context context, int i) {
            TextView textView = new TextView(context);
            textView.setId(i);
            textView.setTextDirection(5);
            textView.setTextColor(xd3.u(context));
            textView.setTextSize(0, xd3.w(context));
            return textView;
        }

        @Override // defpackage.fz2
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public void s(mz2 mz2Var, b bVar, int i) {
            mz2Var.Y(ub2.f0, bVar.a);
            mz2Var.Y(ub2.e0, xy2.this.U0(bVar.b));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class b {
        public final String a;
        public final int b;

        public b(String str, int i) {
            this.a = str;
            this.b = i;
        }
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b("Ctrl + t", dc2.y8));
        arrayList.add(new b("Ctrl + Tab", dc2.D9));
        arrayList.add(new b("Ctrl + Shift + Tab", dc2.C9));
        arrayList.add(new b("Alt + ←", dc2.y9));
        arrayList.add(new b("Alt + →", dc2.z9));
        arrayList.add(new b("Ctrl + w", dc2.w9));
        arrayList.add(new b("Alt + f", dc2.X7));
        arrayList.add(new b("Ctrl + Shift + b", dc2.L0));
        arrayList.add(new b("Ctrl + h", dc2.n6));
        arrayList.add(new b("Ctrl + f", dc2.B5));
        arrayList.add(new b("Ctrl + l", dc2.B9));
        arrayList.add(new b("F5 / Ctrl + r", dc2.K9));
        arrayList.add(new b("Ctrl + u", dc2.eg));
        arrayList.add(new b("Ctrl + d", dc2.g));
        this.t0.setLayoutManager(new LinearLayoutManager(F()));
        this.t0.setItemAnimator(new d());
        st1 st1Var = new st1(arrayList);
        st1Var.L(b.class, new a());
        this.t0.setAdapter(st1Var);
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.a(pe3Var, dc2.w7);
    }
}
