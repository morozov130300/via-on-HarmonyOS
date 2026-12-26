package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ih1 implements ry0 {
    public static final ih1 b = new ih1(null);
    public final Object a;

    public ih1(Object obj) {
        this.a = obj;
    }

    public static ry0 a(Object obj) {
        return new ih1(e82.b(obj, "instance cannot be null"));
    }

    @Override // defpackage.p92
    public Object get() {
        return this.a;
    }
}
