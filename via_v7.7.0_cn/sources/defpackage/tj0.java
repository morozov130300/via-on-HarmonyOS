package defpackage;

import android.graphics.Rect;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class tj0 {
    public v23 a;
    public int b;
    public boolean c = false;
    public u82 d = new u31();

    public tj0(int i, v23 v23Var) {
        this.b = i;
        this.a = v23Var;
    }

    public v23 a(List list, boolean z) {
        return this.d.b(list, b(z));
    }

    public v23 b(boolean z) {
        v23 v23Var = this.a;
        if (v23Var == null) {
            return null;
        }
        return z ? v23Var.d() : v23Var;
    }

    public int c() {
        return this.b;
    }

    public Rect d(v23 v23Var) {
        return this.d.d(v23Var, this.a);
    }

    public void e(u82 u82Var) {
        this.d = u82Var;
    }
}
