package defpackage;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import mark.via.common.rx.AutoDisposeViewModel;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class e93 extends AutoDisposeViewModel {
    public final wt1 f = new wt1();
    public final wt1 g = new wt1();
    public ao3 h;
    public boolean i;
    public boolean j;
    public String k;

    public void l() {
        this.g.m(null);
    }

    public final String m() {
        String str = this.k;
        return (str == null || !str.equals(n().e())) ? mo3.a.h(this.k) : this.k;
    }

    public ao3 n() {
        ao3 ao3Var = this.h;
        if (ao3Var != null) {
            return ao3Var;
        }
        if (m6.f()) {
            ao3 ao3Var2 = new ao3("https://dav.jianguoyun.com/dav/", "", "", false, null);
            this.h = ao3Var2;
            return ao3Var2;
        }
        ao3 ao3Var3 = new ao3();
        this.h = ao3Var3;
        return ao3Var3;
    }

    public LiveData o() {
        return this.f;
    }

    public String p() {
        return this.k;
    }

    public LiveData q() {
        return this.g;
    }

    public boolean r() {
        return this.i;
    }

    public boolean s() {
        return this.j;
    }

    public void t(String str, String str2) {
        this.g.m(new ao3(str, str2, null, this.i, this.j, m()));
    }

    public void u(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.g.m(new ao3(str, str2, str3, this.i, this.j, m()));
    }

    public void v(ao3 ao3Var) {
        this.h = ao3Var;
        boolean z = false;
        this.i = ao3Var != null && ao3Var.g();
        if (ao3Var != null && ao3Var.h()) {
            z = true;
        }
        this.j = z;
        this.k = ao3Var == null ? null : ao3Var.e();
    }

    public void w(boolean z) {
        this.i = z;
    }

    public void x(int i) {
        this.f.m(Integer.valueOf(i));
    }

    public void y(String str) {
        this.k = str;
    }

    public void z(boolean z) {
        this.j = z;
    }
}
