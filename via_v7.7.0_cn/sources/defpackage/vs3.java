package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class vs3 implements xt3 {
    public final boolean c;

    public vs3(Boolean bool) {
        this.c = bool == null ? false : bool.booleanValue();
    }

    @Override // defpackage.xt3
    public final xt3 c() {
        return new vs3(Boolean.valueOf(this.c));
    }

    @Override // defpackage.xt3
    public final Double e() {
        return Double.valueOf(true != this.c ? 0.0d : 1.0d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vs3) && this.c == ((vs3) obj).c;
    }

    @Override // defpackage.xt3
    public final String f() {
        return Boolean.toString(this.c);
    }

    @Override // defpackage.xt3
    public final Boolean g() {
        return Boolean.valueOf(this.c);
    }

    @Override // defpackage.xt3
    public final Iterator h() {
        return null;
    }

    public final int hashCode() {
        return Boolean.valueOf(this.c).hashCode();
    }

    @Override // defpackage.xt3
    public final xt3 n(String str, f54 f54Var, List list) {
        boolean zEquals = "toString".equals(str);
        boolean z = this.c;
        if (zEquals) {
            return new eu3(Boolean.toString(z));
        }
        bv.a("%s.%s is not a function.", new Object[]{Boolean.toString(z), str});
        return null;
    }

    public final String toString() {
        return String.valueOf(this.c);
    }
}
