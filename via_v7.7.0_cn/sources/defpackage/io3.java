package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class io3 {
    public final boolean a;
    public final String b;
    public final String c;
    public final boolean d;

    public io3(boolean z, String str, String str2, boolean z2) {
        this.a = z;
        this.b = str;
        this.c = str2;
        this.d = z2;
    }

    public final boolean a() {
        if (!this.a || this.b != null) {
            return true;
        }
        String str = this.c;
        return (str == null || str.length() == 0) ? false : true;
    }

    public final String b() {
        return this.b;
    }

    public final boolean c() {
        return this.a;
    }

    public final String d() {
        return this.c;
    }

    public final long e() {
        Long lF;
        String str = this.c;
        if (str == null || (lF = ro3.f(str)) == null) {
            return 0L;
        }
        return lF.longValue();
    }

    public final boolean f() {
        return this.d;
    }

    public /* synthetic */ io3(boolean z, String str, String str2, boolean z2, int i, xe0 xe0Var) {
        this(z, str, str2, (i & 8) != 0 ? false : z2);
    }
}
