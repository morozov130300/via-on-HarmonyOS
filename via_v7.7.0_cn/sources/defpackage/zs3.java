package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class zs3 implements xt3 {
    public final xt3 c;
    public final String e;

    public zs3(String str) {
        this.c = xt3.d;
        this.e = str;
    }

    public final xt3 a() {
        return this.c;
    }

    public final String b() {
        return this.e;
    }

    @Override // defpackage.xt3
    public final xt3 c() {
        return new zs3(this.e, this.c.c());
    }

    @Override // defpackage.xt3
    public final Double e() {
        throw new IllegalStateException("Control is not a double");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zs3)) {
            return false;
        }
        zs3 zs3Var = (zs3) obj;
        return this.e.equals(zs3Var.e) && this.c.equals(zs3Var.c);
    }

    @Override // defpackage.xt3
    public final String f() {
        throw new IllegalStateException("Control is not a String");
    }

    @Override // defpackage.xt3
    public final Boolean g() {
        throw new IllegalStateException("Control is not a boolean");
    }

    @Override // defpackage.xt3
    public final Iterator h() {
        return null;
    }

    public final int hashCode() {
        return (this.e.hashCode() * 31) + this.c.hashCode();
    }

    @Override // defpackage.xt3
    public final xt3 n(String str, f54 f54Var, List list) {
        throw new IllegalStateException("Control does not have functions");
    }

    public zs3(String str, xt3 xt3Var) {
        this.c = xt3Var;
        this.e = str;
    }
}
