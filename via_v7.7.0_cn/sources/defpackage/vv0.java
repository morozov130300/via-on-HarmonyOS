package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class vv0 {
    public final zv0 a;
    public final byte[] b;

    public vv0(zv0 zv0Var, byte[] bArr) {
        if (zv0Var == null) {
            di2.a("encoding is null");
            throw null;
        }
        if (bArr == null) {
            di2.a("bytes is null");
            throw null;
        }
        this.a = zv0Var;
        this.b = bArr;
    }

    public byte[] a() {
        return this.b;
    }

    public zv0 b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vv0)) {
            return false;
        }
        vv0 vv0Var = (vv0) obj;
        if (this.a.equals(vv0Var.a)) {
            return Arrays.equals(this.b, vv0Var.b);
        }
        return false;
    }

    public int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}
