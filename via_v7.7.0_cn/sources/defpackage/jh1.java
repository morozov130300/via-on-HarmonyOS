package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class jh1 implements sy0 {
    public static final jh1 b = new jh1(null);
    public final Object a;

    public jh1(Object obj) {
        this.a = obj;
    }

    public static sy0 a(Object obj) {
        return new jh1(b82.c(obj, "instance cannot be null"));
    }

    @Override // defpackage.p92
    public Object get() {
        return this.a;
    }
}
