package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class q12 implements cy {
    public final Class c;
    public final String e;

    public q12(Class cls, String str) {
        cls.getClass();
        str.getClass();
        this.c = cls;
        this.e = str;
    }

    @Override // defpackage.cy
    public Class a() {
        return this.c;
    }

    public boolean equals(Object obj) {
        return (obj instanceof q12) && ai1.a(a(), ((q12) obj).a());
    }

    public int hashCode() {
        return a().hashCode();
    }

    public String toString() {
        return a() + " (Kotlin reflection is not available)";
    }
}
