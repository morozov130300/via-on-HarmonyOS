package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class of1 extends l13 {
    public l42 z0;

    @Override // defpackage.l13, defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.a(pe3Var, dc2.od);
    }

    @Override // defpackage.l13
    public void l3(List list) {
        this.z0.k(list);
        p3();
    }

    @Override // defpackage.l13
    public List n3() {
        return this.z0.l();
    }

    @Override // defpackage.l13
    public void o3(String str) {
        t3(str, true);
    }

    @Override // androidx.fragment.app.Fragment
    public void q1(Context context) {
        super.q1(context);
        this.z0 = sg1.i();
    }

    @Override // defpackage.l13
    public void q3(String str, String str2) {
        if (str != null) {
            this.z0.c("https://".concat(str), true);
        }
        this.z0.c("https://" + str2, false);
        p3();
    }
}
