package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class l74 extends e94 {
    public final Context a;
    public final ha4 b;

    public l74(Context context, ha4 ha4Var) {
        this.a = context;
        this.b = ha4Var;
    }

    @Override // defpackage.e94
    public final Context a() {
        return this.a;
    }

    @Override // defpackage.e94
    public final ha4 b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        ha4 ha4Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof e94) {
            e94 e94Var = (e94) obj;
            if (this.a.equals(e94Var.a()) && ((ha4Var = this.b) != null ? ha4Var.equals(e94Var.b()) : e94Var.b() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() ^ 1000003;
        ha4 ha4Var = this.b;
        return (iHashCode * 1000003) ^ (ha4Var == null ? 0 : ha4Var.hashCode());
    }

    public final String toString() {
        return "FlagsContext{context=" + this.a.toString() + ", hermeticFileOverrides=" + String.valueOf(this.b) + "}";
    }
}
