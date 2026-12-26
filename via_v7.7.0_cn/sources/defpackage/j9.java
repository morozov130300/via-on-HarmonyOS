package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class j9 extends hl1 {
    public final String a;
    public final String b;

    public j9(String str, String str2) {
        if (str == null) {
            di2.a("Null libraryName");
            throw null;
        }
        this.a = str;
        if (str2 != null) {
            this.b = str2;
        } else {
            di2.a("Null version");
            throw null;
        }
    }

    @Override // defpackage.hl1
    public String b() {
        return this.a;
    }

    @Override // defpackage.hl1
    public String c() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hl1) {
            hl1 hl1Var = (hl1) obj;
            if (this.a.equals(hl1Var.b()) && this.b.equals(hl1Var.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public String toString() {
        return "LibraryVersion{libraryName=" + this.a + ", version=" + this.b + "}";
    }
}
