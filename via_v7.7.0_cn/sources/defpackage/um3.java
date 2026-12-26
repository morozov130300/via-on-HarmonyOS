package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.d;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class um3 extends ag2 {
    public List u0;
    public st1 v0;
    public String w0;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends hc3 {
        public a() {
        }

        @Override // defpackage.hc3
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public void x(TextView textView, String str, int i) {
            textView.setText(str);
        }
    }

    public static /* synthetic */ void d3(um3 um3Var, List list) {
        um3Var.u0.clear();
        um3Var.u0.addAll(list);
        um3Var.v0.l();
        he3.a("count: %d", Integer.valueOf(list.size()));
        um3Var.a3(list.isEmpty());
    }

    public static Bundle e3(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("path", str);
        if (!TextUtils.isEmpty(str2)) {
            bundle.putString("title", str2);
        }
        return bundle;
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.u0 = new ArrayList();
        this.t0.setLayoutManager(new LinearLayoutManager(F()));
        this.t0.setItemAnimator(new d());
        this.v0 = new st1(this.u0);
        a aVar = new a();
        aVar.q(new gz1() { // from class: rm3
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                ab2.l(this.a.F(), dc2.Ja, (String) obj);
            }
        });
        this.v0.L(String.class, aVar);
        this.t0.setAdapter(this.v0);
        ((c03) nz2.l(this.w0).m(new n71() { // from class: sm3
            @Override // defpackage.n71
            public final Object apply(Object obj) {
                return t11.u((String) obj);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: tm3
            @Override // defpackage.l20
            public final void accept(Object obj) {
                um3.d3(this.c, (List) obj);
            }
        }, new qx2());
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        String strU0 = U0(dc2.Ja);
        Bundle bundleT0 = t0();
        if (bundleT0 != null) {
            if (bundleT0.containsKey("path")) {
                this.w0 = bundleT0.getString("path");
            }
            if (bundleT0.containsKey("title")) {
                strU0 = bundleT0.getString("title");
            }
        }
        qe3.b(pe3Var, strU0);
    }
}
