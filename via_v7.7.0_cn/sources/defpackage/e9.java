package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class e9 extends l90 {
    public final Context a;
    public final uy b;
    public final uy c;
    public final String d;

    public e9(Context context, uy uyVar, uy uyVar2, String str) {
        if (context == null) {
            di2.a("Null applicationContext");
            throw null;
        }
        this.a = context;
        if (uyVar == null) {
            di2.a("Null wallClock");
            throw null;
        }
        this.b = uyVar;
        if (uyVar2 == null) {
            di2.a("Null monotonicClock");
            throw null;
        }
        this.c = uyVar2;
        if (str != null) {
            this.d = str;
        } else {
            di2.a("Null backendName");
            throw null;
        }
    }

    @Override // defpackage.l90
    public Context b() {
        return this.a;
    }

    @Override // defpackage.l90
    public String c() {
        return this.d;
    }

    @Override // defpackage.l90
    public uy d() {
        return this.c;
    }

    @Override // defpackage.l90
    public uy e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof l90) {
            l90 l90Var = (l90) obj;
            if (this.a.equals(l90Var.b()) && this.b.equals(l90Var.e()) && this.c.equals(l90Var.d()) && this.d.equals(l90Var.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode();
    }

    public String toString() {
        return "CreationContext{applicationContext=" + this.a + ", wallClock=" + this.b + ", monotonicClock=" + this.c + ", backendName=" + this.d + "}";
    }
}
