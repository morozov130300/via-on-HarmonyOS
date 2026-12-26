package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class hp1 {
    public String a;
    public int b = 0;
    public int[] c;
    public long d;

    public hp1(String str, boolean z, boolean z2) {
        this.c = null;
        this.d = 0L;
        this.a = str;
        sj3 sj3Var = sj3.a;
        this.c = sj3Var.e(str);
        this.d = System.currentTimeMillis();
        f(z);
        if (sj3Var.m(str)) {
            return;
        }
        if (z2 || sj3Var.t(b())) {
            this.b |= 2;
        }
    }

    public long a() {
        return this.d;
    }

    public String b() {
        int i;
        int i2;
        int[] iArr = this.c;
        return (iArr == null || iArr.length < 2 || (i = iArr[1]) < (i2 = iArr[0]) || i2 < 0) ? "" : this.a.substring(i2, i).toLowerCase(Locale.ROOT);
    }

    public String c() {
        return this.a;
    }

    public boolean d() {
        return (this.b & 1) == 1;
    }

    public boolean e() {
        return (this.b & 2) == 2;
    }

    public final void f(boolean z) {
        this.b = (z ? 1 : 0) | this.b;
    }
}
