package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class gk1 {
    public final String a;
    public final String b;
    public final int c;

    public gk1(String str, String str2, int i) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
    }

    public final String a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gk1)) {
            return false;
        }
        gk1 gk1Var = (gk1) obj;
        return ai1.a(this.a, gk1Var.a) && ai1.a(this.b, gk1Var.b) && this.c == gk1Var.c;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c;
    }

    public String toString() {
        return "Key(kind=" + this.a + ", id=" + this.b + ", index=" + this.c + ')';
    }

    public /* synthetic */ gk1(String str, String str2, int i, int i2, xe0 xe0Var) {
        this(str, str2, (i2 & 4) != 0 ? 0 : i);
    }
}
