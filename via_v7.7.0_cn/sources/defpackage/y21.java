package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class y21 {
    public final int a;
    public final int[] b;
    public final th2[] c;

    public y21(int i, int[] iArr, int i2, int i3, int i4) {
        this.a = i;
        this.b = iArr;
        float f = i2;
        float f2 = i4;
        this.c = new th2[]{new th2(f, f2), new th2(i3, f2)};
    }

    public th2[] a() {
        return this.c;
    }

    public int[] b() {
        return this.b;
    }

    public int c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof y21) && this.a == ((y21) obj).a;
    }

    public int hashCode() {
        return this.a;
    }
}
