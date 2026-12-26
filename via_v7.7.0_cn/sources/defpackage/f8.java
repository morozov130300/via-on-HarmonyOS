package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class f8 extends aa {
    public final Iterable a;
    public final byte[] b;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b extends aa.a {
        public Iterable a;
        public byte[] b;

        @Override // aa.a
        public aa a() {
            String str = this.a == null ? " events" : "";
            if (str.isEmpty()) {
                return new f8(this.a, this.b);
            }
            xu.a("Missing required properties:".concat(str));
            return null;
        }

        @Override // aa.a
        public aa.a b(Iterable iterable) {
            if (iterable != null) {
                this.a = iterable;
                return this;
            }
            di2.a("Null events");
            return null;
        }

        @Override // aa.a
        public aa.a c(byte[] bArr) {
            this.b = bArr;
            return this;
        }
    }

    public f8(Iterable iterable, byte[] bArr) {
        this.a = iterable;
        this.b = bArr;
    }

    @Override // defpackage.aa
    public Iterable b() {
        return this.a;
    }

    @Override // defpackage.aa
    public byte[] c() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof aa) {
            aa aaVar = (aa) obj;
            if (this.a.equals(aaVar.b())) {
                if (Arrays.equals(this.b, aaVar instanceof f8 ? ((f8) aaVar).b : aaVar.c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public String toString() {
        return "BackendRequest{events=" + this.a + ", extras=" + Arrays.toString(this.b) + "}";
    }
}
