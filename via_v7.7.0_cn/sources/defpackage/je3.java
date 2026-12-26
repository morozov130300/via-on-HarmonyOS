package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class je3 implements sy0 {

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public static final je3 a = new je3();
    }

    public static je3 a() {
        return a.a;
    }

    public static uy b() {
        return (uy) b82.c(ie3.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // defpackage.p92
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public uy get() {
        return b();
    }
}
