package defpackage;

import com.google.firebase.installations.local.b;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class z91 implements t43 {
    public final yb3 a;

    public z91(yb3 yb3Var) {
        this.a = yb3Var;
    }

    @Override // defpackage.t43
    public boolean a(Exception exc) {
        return false;
    }

    @Override // defpackage.t43
    public boolean b(b bVar) {
        if (!bVar.l() && !bVar.k() && !bVar.i()) {
            return false;
        }
        this.a.e(bVar.d());
        return true;
    }
}
