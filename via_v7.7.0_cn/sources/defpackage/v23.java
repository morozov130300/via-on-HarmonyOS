package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class v23 implements Comparable {
    public final int c;
    public final int e;

    public v23(int i, int i2) {
        this.c = i;
        this.e = i2;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(v23 v23Var) {
        int i = this.e * this.c;
        int i2 = v23Var.e * v23Var.c;
        if (i2 < i) {
            return 1;
        }
        return i2 > i ? -1 : 0;
    }

    public v23 d() {
        return new v23(this.e, this.c);
    }

    public v23 e(v23 v23Var) {
        int i = this.c;
        int i2 = v23Var.e;
        int i3 = i * i2;
        int i4 = v23Var.c;
        int i5 = this.e;
        return i3 <= i4 * i5 ? new v23(i4, (i5 * i4) / i) : new v23((i * i2) / i5, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            v23 v23Var = (v23) obj;
            if (this.c == v23Var.c && this.e == v23Var.e) {
                return true;
            }
        }
        return false;
    }

    public v23 f(v23 v23Var) {
        int i = this.c;
        int i2 = v23Var.e;
        int i3 = i * i2;
        int i4 = v23Var.c;
        int i5 = this.e;
        return i3 >= i4 * i5 ? new v23(i4, (i5 * i4) / i) : new v23((i * i2) / i5, i2);
    }

    public int hashCode() {
        return (this.c * 31) + this.e;
    }

    public String toString() {
        return this.c + "x" + this.e;
    }
}
