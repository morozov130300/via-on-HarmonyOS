package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class tc2 extends sc2 {
    public static int a(int i, int i2) {
        return i < i2 ? i2 : i;
    }

    public static int b(int i, int i2) {
        return i > i2 ? i2 : i;
    }

    public static int c(int i, int i2, int i3) {
        if (i2 <= i3) {
            if (i < i2) {
                return i2;
            }
            return i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    public static oh1 d(int i, int i2) {
        return oh1.n.a(i, i2, -1);
    }

    public static qh1 e(int i, int i2) {
        return i2 <= Integer.MIN_VALUE ? qh1.o.a() : new qh1(i, i2 - 1);
    }
}
