package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class j01 {
    public int a;

    public j01(int i) {
        this.a = i;
    }

    public int a() {
        return this.a;
    }

    public boolean b(int i) {
        return (this.a & i) == i;
    }

    public void c(int i, boolean z) {
        int i2 = this.a;
        if (z) {
            this.a = i | i2;
        } else {
            this.a = (~i) & i2;
        }
    }

    public void d(int i) {
        this.a = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.a == ((j01) obj).a;
    }

    public int hashCode() {
        return dw1.b(Integer.valueOf(this.a));
    }
}
