package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import com.tuyafeng.support.utils.FragmentUtils;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class m03 extends l13 {
    public o03 z0;

    public static /* synthetic */ void v3(m03 m03Var, Throwable th) {
        m03Var.getClass();
        he3.j(th);
        ab2.p(m03Var.F(), dc2.x9, mb2.r2);
    }

    public static /* synthetic */ void y3(m03 m03Var, String str, Bundle bundle) {
        m03Var.getClass();
        if ((bundle.getInt("changed", 0) & 1) != 0) {
            m03Var.p3();
        }
        m03Var.I0().x("result");
    }

    @Override // defpackage.l13, defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.a(pe3Var, dc2.N);
    }

    @Override // defpackage.l13
    public void l3(final List list) {
        ((q00) g00.g(new h1() { // from class: j03
            @Override // defpackage.h1
            public final void run() {
                this.a.z0.d(list);
            }
        }).j(tk2.c()).h(j4.b()).k(ji2.b(Y0(), Lifecycle.Event.ON_DESTROY))).b(new h1() { // from class: k03
            @Override // defpackage.h1
            public final void run() {
                this.a.p3();
            }
        }, new l20() { // from class: l03
            @Override // defpackage.l20
            public final void accept(Object obj) {
                m03.v3(this.c, (Throwable) obj);
            }
        });
    }

    @Override // defpackage.l13
    public List n3() {
        return this.z0.k();
    }

    @Override // defpackage.l13
    public void o3(String str) {
        I0().z1("result", this, new v51() { // from class: i03
            @Override // defpackage.v51
            public final void a(String str2, Bundle bundle) {
                m03.y3(this.a, str2, bundle);
            }
        });
        FragmentUtils.j(this, l23.class, l23.M3(str));
    }

    @Override // androidx.fragment.app.Fragment
    public void q1(Context context) {
        super.q1(context);
        sg1.b(context).e(this);
    }

    @Override // defpackage.l13
    public void q3(String str, String str2) {
        if (str == null) {
            o3(str2);
        } else if (this.z0.c(str, str2)) {
            p3();
        } else {
            ab2.s(F(), V0(dc2.jd, str2), mb2.r2);
        }
    }
}
