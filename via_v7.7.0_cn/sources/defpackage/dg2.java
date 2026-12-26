package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class dg2 {
    public final w91 a;
    public final List b;

    public dg2(w91 w91Var) {
        this.a = w91Var;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.add(new x91(w91Var, new int[]{1}));
    }

    public final x91 a(int i) {
        if (i >= this.b.size()) {
            List list = this.b;
            x91 x91VarI = (x91) list.get(list.size() - 1);
            for (int size = this.b.size(); size <= i; size++) {
                w91 w91Var = this.a;
                x91VarI = x91VarI.i(new x91(w91Var, new int[]{1, w91Var.c((size - 1) + w91Var.d())}));
                this.b.add(x91VarI);
            }
        }
        return (x91) this.b.get(i);
    }

    public void b(int[] iArr, int i) {
        if (i == 0) {
            py1.a("No error correction bytes");
            return;
        }
        int length = iArr.length - i;
        if (length <= 0) {
            py1.a("No data bytes provided");
            return;
        }
        x91 x91VarA = a(i);
        int[] iArr2 = new int[length];
        System.arraycopy(iArr, 0, iArr2, 0, length);
        int[] iArrE = new x91(this.a, iArr2).j(i, 1).b(x91VarA)[1].e();
        int length2 = i - iArrE.length;
        for (int i2 = 0; i2 < length2; i2++) {
            iArr[length + i2] = 0;
        }
        System.arraycopy(iArrE, 0, iArr, length + length2, iArrE.length);
    }
}
