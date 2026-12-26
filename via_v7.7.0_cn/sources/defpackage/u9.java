package defpackage;

import com.google.android.datatransport.Priority;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class u9 extends kg3 {
    public final String a;
    public final byte[] b;
    public final Priority c;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b extends kg3.a {
        public String a;
        public byte[] b;
        public Priority c;

        @Override // kg3.a
        public kg3 a() {
            String strConcat = this.a == null ? " backendName" : "";
            if (this.c == null) {
                strConcat = strConcat.concat(" priority");
            }
            if (strConcat.isEmpty()) {
                return new u9(this.a, this.b, this.c);
            }
            xu.a("Missing required properties:".concat(strConcat));
            return null;
        }

        @Override // kg3.a
        public kg3.a b(String str) {
            if (str != null) {
                this.a = str;
                return this;
            }
            di2.a("Null backendName");
            return null;
        }

        @Override // kg3.a
        public kg3.a c(byte[] bArr) {
            this.b = bArr;
            return this;
        }

        @Override // kg3.a
        public kg3.a d(Priority priority) {
            if (priority != null) {
                this.c = priority;
                return this;
            }
            di2.a("Null priority");
            return null;
        }
    }

    public u9(String str, byte[] bArr, Priority priority) {
        this.a = str;
        this.b = bArr;
        this.c = priority;
    }

    @Override // defpackage.kg3
    public String b() {
        return this.a;
    }

    @Override // defpackage.kg3
    public byte[] c() {
        return this.b;
    }

    @Override // defpackage.kg3
    public Priority d() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof kg3) {
            kg3 kg3Var = (kg3) obj;
            if (this.a.equals(kg3Var.b())) {
                if (Arrays.equals(this.b, kg3Var instanceof u9 ? ((u9) kg3Var).b : kg3Var.c()) && this.c.equals(kg3Var.d())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b)) * 1000003) ^ this.c.hashCode();
    }
}
