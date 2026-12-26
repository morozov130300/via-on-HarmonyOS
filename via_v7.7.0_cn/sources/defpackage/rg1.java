package defpackage;

import androidx.lifecycle.k;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class rg1 {
    public final List a = new ArrayList();

    public final void a(ck1 ck1Var, y61 y61Var) {
        ck1Var.getClass();
        y61Var.getClass();
        this.a.add(new xm3(zj1.a(ck1Var), y61Var));
    }

    public final k.b b() {
        xm3[] xm3VarArr = (xm3[]) this.a.toArray(new xm3[0]);
        return new qg1((xm3[]) Arrays.copyOf(xm3VarArr, xm3VarArr.length));
    }
}
