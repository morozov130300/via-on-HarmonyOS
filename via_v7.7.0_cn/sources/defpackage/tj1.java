package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class tj1 {
    public int a;
    public long b;
    public int c;
    public long d;

    public int a(boolean z) {
        return z ? this.c : this.a;
    }

    public long b(boolean z) {
        return z ? this.d : this.b;
    }

    public void c(boolean z, int i) {
        if (z) {
            this.c = i;
        } else {
            this.a = i;
        }
    }

    public void d(boolean z, long j) {
        if (z) {
            this.d = j;
        } else {
            this.b = j;
        }
    }

    public String toString() {
        return "JsAlertRecord{" + this.a + ":" + this.b + ", " + this.c + ":" + this.d + "}";
    }
}
