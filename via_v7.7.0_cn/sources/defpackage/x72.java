package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class x72 implements w72 {
    public final Object[] a;
    public int b;

    public x72(int i) {
        if (i > 0) {
            this.a = new Object[i];
        } else {
            py1.a("The max pool size must be > 0");
            throw null;
        }
    }

    @Override // defpackage.w72
    public boolean a(Object obj) {
        if (c(obj)) {
            xu.a("Already in the pool!");
            return false;
        }
        int i = this.b;
        Object[] objArr = this.a;
        if (i >= objArr.length) {
            return false;
        }
        objArr[i] = obj;
        this.b = i + 1;
        return true;
    }

    @Override // defpackage.w72
    public Object b() {
        int i = this.b;
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        Object[] objArr = this.a;
        Object obj = objArr[i2];
        objArr[i2] = null;
        this.b = i - 1;
        return obj;
    }

    public final boolean c(Object obj) {
        for (int i = 0; i < this.b; i++) {
            if (this.a[i] == obj) {
                return true;
            }
        }
        return false;
    }
}
