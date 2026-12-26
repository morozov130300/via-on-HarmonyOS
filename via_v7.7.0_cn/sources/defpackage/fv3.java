package defpackage;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class fv3 implements Comparator {
    public final /* synthetic */ gt3 c;
    public final /* synthetic */ f54 e;

    public fv3(gt3 gt3Var, f54 f54Var) {
        this.c = gt3Var;
        this.e = f54Var;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        xt3 xt3Var = (xt3) obj;
        boolean z = xt3Var instanceof fu3;
        xt3 xt3Var2 = (xt3) obj2;
        gt3 gt3Var = this.c;
        f54 f54Var = this.e;
        if (z) {
            return !(xt3Var2 instanceof fu3) ? 1 : 0;
        }
        if (xt3Var2 instanceof fu3) {
            return -1;
        }
        return gt3Var == null ? xt3Var.f().compareTo(xt3Var2.f()) : (int) c74.a(gt3Var.a(f54Var, Arrays.asList(xt3Var, xt3Var2)).e().doubleValue());
    }
}
