package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class vh1 implements xh1 {
    public int c;
    public int e;

    public vh1(int i, int i2) {
        this.c = i;
        this.e = i2;
    }

    @Override // defpackage.xh1
    public int b() {
        return this.c;
    }

    @Override // defpackage.xh1
    public int c() {
        return this.e;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        if (!(obj instanceof xh1)) {
            return -1;
        }
        xh1 xh1Var = (xh1) obj;
        int iB = this.c - xh1Var.b();
        return iB != 0 ? iB : this.e - xh1Var.c();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof xh1)) {
            return false;
        }
        xh1 xh1Var = (xh1) obj;
        return this.c == xh1Var.b() && this.e == xh1Var.c();
    }

    public int hashCode() {
        return (this.c % 100) + (this.e % 100);
    }

    @Override // defpackage.xh1
    public int size() {
        return (this.e - this.c) + 1;
    }

    public String toString() {
        return this.c + ":" + this.e;
    }
}
