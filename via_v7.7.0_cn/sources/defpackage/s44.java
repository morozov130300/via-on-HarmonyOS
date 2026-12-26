package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class s44 implements kl4 {
    public final /* synthetic */ v44 a;

    public s44(v44 v44Var) {
        this.a = v44Var;
    }

    @Override // defpackage.kl4
    public final void a(int i, String str, List list, boolean z, boolean z2) {
        t24 t24VarQ;
        int i2 = i - 1;
        if (i2 == 0) {
            t24VarQ = this.a.a.d().q();
        } else if (i2 != 1) {
            if (i2 == 3) {
                t24VarQ = this.a.a.d().v();
            } else if (i2 != 4) {
                t24VarQ = this.a.a.d().u();
            } else if (z) {
                t24VarQ = this.a.a.d().y();
            } else {
                v44 v44Var = this.a;
                t24VarQ = !z2 ? v44Var.a.d().x() : v44Var.a.d().w();
            }
        } else if (z) {
            t24VarQ = this.a.a.d().t();
        } else {
            v44 v44Var2 = this.a;
            t24VarQ = !z2 ? v44Var2.a.d().s() : v44Var2.a.d().r();
        }
        int size = list.size();
        if (size == 1) {
            t24VarQ.b(str, list.get(0));
            return;
        }
        if (size == 2) {
            t24VarQ.c(str, list.get(0), list.get(1));
        } else if (size != 3) {
            t24VarQ.a(str);
        } else {
            t24VarQ.d(str, list.get(0), list.get(1), list.get(2));
        }
    }
}
