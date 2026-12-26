package defpackage;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class c94 {
    public final Uri a;
    public final String b;
    public final String c;
    public final boolean d;
    public final boolean e;

    public c94(String str, Uri uri, String str2, String str3, boolean z, boolean z2, boolean z3, boolean z4, x94 x94Var) {
        this.a = uri;
        this.b = "";
        this.c = "";
        this.d = z;
        this.e = z3;
    }

    public final c94 a() {
        return new c94(null, this.a, this.b, this.c, this.d, false, true, false, null);
    }

    public final c94 b() {
        if (this.b.isEmpty()) {
            return new c94(null, this.a, this.b, this.c, true, false, this.e, false, null);
        }
        xu.a("Cannot set GServices prefix and skip GServices");
        return null;
    }

    public final o94 c(String str, double d) {
        return new y84(this, "measurement.test.double_flag", Double.valueOf(-3.0d), true);
    }

    public final o94 d(String str, long j) {
        return new u84(this, str, Long.valueOf(j), true);
    }

    public final o94 e(String str, String str2) {
        return new a94(this, str, str2, true);
    }

    public final o94 f(String str, boolean z) {
        return new w84(this, str, Boolean.valueOf(z), true);
    }

    public c94(Uri uri) {
        this(null, uri, "", "", false, false, false, false, null);
    }
}
