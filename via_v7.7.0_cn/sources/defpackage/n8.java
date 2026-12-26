package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class n8 extends s80.d.b {
    public final String a;
    public final byte[] b;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b extends s80.d.b.a {
        public String a;
        public byte[] b;

        @Override // s80.d.b.a
        public s80.d.b a() {
            String strConcat = this.a == null ? " filename" : "";
            if (this.b == null) {
                strConcat = strConcat.concat(" contents");
            }
            if (strConcat.isEmpty()) {
                return new n8(this.a, this.b);
            }
            xu.a("Missing required properties:".concat(strConcat));
            return null;
        }

        @Override // s80.d.b.a
        public s80.d.b.a b(byte[] bArr) {
            if (bArr != null) {
                this.b = bArr;
                return this;
            }
            di2.a("Null contents");
            return null;
        }

        @Override // s80.d.b.a
        public s80.d.b.a c(String str) {
            if (str != null) {
                this.a = str;
                return this;
            }
            di2.a("Null filename");
            return null;
        }
    }

    public n8(String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
    }

    @Override // s80.d.b
    public byte[] b() {
        return this.b;
    }

    @Override // s80.d.b
    public String c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof s80.d.b) {
            s80.d.b bVar = (s80.d.b) obj;
            if (this.a.equals(bVar.c())) {
                if (Arrays.equals(this.b, bVar instanceof n8 ? ((n8) bVar).b : bVar.b())) {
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
        return "File{filename=" + this.a + ", contents=" + Arrays.toString(this.b) + "}";
    }
}
