package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class jc3 extends rb {
    public int b;
    public int c;
    public String d;
    public boolean e;
    public boolean f;

    public jc3(int i, String str, String str2, boolean z) {
        super(str);
        this.c = i;
        this.d = str2;
        this.e = z;
        this.f = false;
    }

    public int c() {
        return this.b;
    }

    public int d() {
        return this.c;
    }

    public String e() {
        return this.d;
    }

    @Override // defpackage.rb
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        jc3 jc3Var = (jc3) obj;
        if (this.c != jc3Var.c || this.b != jc3Var.b || this.e != jc3Var.e || this.f != jc3Var.f) {
            return false;
        }
        String str = this.d;
        String str2 = jc3Var.d;
        if (str != null) {
            return str.equals(str2);
        }
        return str2 == null;
    }

    public boolean f() {
        return this.e;
    }

    public boolean g() {
        return this.f;
    }

    public void h(boolean z) {
        this.e = z;
    }

    @Override // defpackage.rb
    public int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + this.c) * 31) + this.b) * 31;
        String str = this.d;
        return ((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0);
    }

    public void i(String str) {
        this.d = str;
    }

    public jc3(int i, int i2, String str) {
        this(i, str);
        this.b = i2;
    }

    public jc3(int i, String str, String str2) {
        this(i, str, str2, false);
    }

    public jc3(int i, String str) {
        this(i, str, (String) null);
    }
}
