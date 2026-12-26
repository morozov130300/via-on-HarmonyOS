package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class tt3 implements xt3 {
    @Override // defpackage.xt3
    public final xt3 c() {
        return xt3.f;
    }

    @Override // defpackage.xt3
    public final Double e() {
        return Double.valueOf(0.0d);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj instanceof tt3;
    }

    @Override // defpackage.xt3
    public final String f() {
        return "null";
    }

    @Override // defpackage.xt3
    public final Boolean g() {
        return Boolean.FALSE;
    }

    @Override // defpackage.xt3
    public final Iterator h() {
        return null;
    }

    public final int hashCode() {
        return 1;
    }

    @Override // defpackage.xt3
    public final xt3 n(String str, f54 f54Var, List list) {
        throw new IllegalStateException(String.format("null has no function %s", str));
    }
}
