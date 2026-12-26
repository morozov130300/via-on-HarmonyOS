package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class fu3 implements xt3 {
    @Override // defpackage.xt3
    public final xt3 c() {
        return xt3.d;
    }

    @Override // defpackage.xt3
    public final Double e() {
        return Double.valueOf(Double.NaN);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj instanceof fu3;
    }

    @Override // defpackage.xt3
    public final String f() {
        return "undefined";
    }

    @Override // defpackage.xt3
    public final Boolean g() {
        return Boolean.FALSE;
    }

    @Override // defpackage.xt3
    public final Iterator h() {
        return null;
    }

    @Override // defpackage.xt3
    public final xt3 n(String str, f54 f54Var, List list) {
        throw new IllegalStateException(String.format("Undefined has no function %s", str));
    }
}
