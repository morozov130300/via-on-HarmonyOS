package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.ArrayList;
import java.util.List;
import mark.via.data.preference.VideoGesture;
import mark.via.settings.search.SettingsSearchLocator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class km3 extends ag2 {
    public static /* synthetic */ void c3(r82 r82Var, List list, st1 st1Var, View view, int i, u73 u73Var) {
        boolean zJ = u73Var.j();
        boolean z = !zJ;
        u73Var.k(z);
        if (u73Var.d() != 0) {
            int iC0 = r82Var.c0();
            r82Var.v2(!zJ ? iC0 & (~u73Var.d()) : iC0 | u73Var.d());
            st1Var.m(i);
            return;
        }
        r82Var.J(z);
        for (Object obj : list) {
            if ((obj instanceof u73) && obj != u73Var) {
                ((u73) obj).h(zJ);
            }
        }
        st1Var.q(0, list.size());
    }

    public static List d3(Context context) {
        ex2 ex2Var = new ex2(context, km3.class, dc2.Qc, dc2.Rc, dc2.Uf);
        ex2Var.b(0, dc2.p4, new String[0]);
        for (VideoGesture videoGesture : VideoGesture.values()) {
            ex2Var.b(videoGesture.flag, videoGesture.label, new String[0]);
        }
        return ex2Var.f();
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        final r82 r82VarJ = sg1.j();
        boolean zW1 = r82VarJ.w1();
        int iC0 = r82VarJ.c0();
        final ArrayList arrayList = new ArrayList();
        arrayList.add(new u73(0, U0(dc2.p4), U0(dc2.q4), zW1));
        arrayList.add(new l82(U0(dc2.U5)));
        for (VideoGesture videoGesture : VideoGesture.values()) {
            arrayList.add(new u73(videoGesture.flag, U0(videoGesture.label), (String) null, (videoGesture.flag & iC0) == 0, !zW1));
        }
        final st1 st1Var = new st1(arrayList);
        st1Var.L(l82.class, new m82());
        st1Var.L(u73.class, new w73(new gz1() { // from class: jm3
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                km3.c3(r82VarJ, arrayList, st1Var, view2, i, (u73) obj);
            }
        }));
        this.t0.setLayoutManager(new LinearLayoutManager(F()));
        this.t0.setItemAnimator(null);
        this.t0.setAdapter(st1Var);
        SettingsSearchLocator.b(this, this.t0);
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        qe3.a(pe3Var, dc2.Uf);
    }
}
