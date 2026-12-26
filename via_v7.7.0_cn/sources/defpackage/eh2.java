package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class eh2 {
    public char a;
    public char b;
    public char c;
    public char d;
    public char e;
    public int f;

    public eh2(eh2 eh2Var) {
        this.a = eh2Var.a;
        this.b = eh2Var.b;
        this.c = eh2Var.c;
        this.d = eh2Var.d;
        this.e = eh2Var.e;
        this.f = eh2Var.f;
    }

    public void a(String str, int i) {
        this.a = str.charAt(i);
        this.b = str.charAt(i + 1);
        this.c = str.charAt(i + 2);
        this.d = str.charAt(i + 3);
        char cCharAt = str.charAt(i + 4);
        this.e = cCharAt;
        this.f = (((((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + cCharAt;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof eh2)) {
            return false;
        }
        eh2 eh2Var = (eh2) obj;
        return this.a == eh2Var.a && this.b == eh2Var.b && this.c == eh2Var.c && this.d == eh2Var.d && this.e == eh2Var.e;
    }

    public int hashCode() {
        return this.f;
    }

    public eh2() {
    }
}
