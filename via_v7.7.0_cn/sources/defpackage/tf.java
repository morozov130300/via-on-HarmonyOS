package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class tf {
    public final wi a;
    public final ni b;
    public boolean c;
    public int d;

    public tf(wi wiVar) {
        this.b = null;
        this.a = wiVar;
    }

    public ni a() {
        return this.b;
    }

    public wi b() {
        return this.a;
    }

    public int c() {
        return this.d;
    }

    public long d() {
        return h() ? this.b.a() : this.a.a();
    }

    public String e() {
        ni niVar = this.b;
        if (niVar != null) {
            return niVar.b();
        }
        wi wiVar = this.a;
        if (wiVar != null) {
            return wiVar.c();
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            tf tfVar = (tf) obj;
            if (dw1.a(this.a, tfVar.a) && dw1.a(this.b, tfVar.b)) {
                return true;
            }
        }
        return false;
    }

    public int f() {
        ni niVar = this.b;
        if (niVar != null) {
            return niVar.c();
        }
        wi wiVar = this.a;
        if (wiVar != null) {
            return wiVar.d();
        }
        return 0;
    }

    public String g() {
        ni niVar = this.b;
        if (niVar != null) {
            return niVar.e();
        }
        wi wiVar = this.a;
        if (wiVar != null) {
            return wiVar.e();
        }
        return null;
    }

    public boolean h() {
        return this.b != null;
    }

    public int hashCode() {
        return dw1.b(this.a, this.b);
    }

    public boolean i() {
        return this.c;
    }

    public void j(int i) {
        this.d = i;
    }

    public void k(boolean z) {
        this.c = z;
    }

    public String toString() {
        return "BookmarkData{bookmarkItem=" + this.a + ", bookmarkFolder=" + this.b + ", isImmutable=" + this.c + '}';
    }

    public tf(ni niVar) {
        this.b = niVar;
        this.a = null;
    }
}
