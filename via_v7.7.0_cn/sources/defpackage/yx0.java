package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class yx0 {
    public final sb0 a;
    public final sb0 b;
    public final y21 c;

    public yx0(sb0 sb0Var, sb0 sb0Var2, y21 y21Var) {
        this.a = sb0Var;
        this.b = sb0Var2;
        this.c = y21Var;
    }

    public y21 a() {
        return this.c;
    }

    public sb0 b() {
        return this.a;
    }

    public sb0 c() {
        return this.b;
    }

    public boolean d() {
        return this.b == null;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof yx0)) {
            return false;
        }
        yx0 yx0Var = (yx0) obj;
        return Objects.equals(this.a, yx0Var.a) && Objects.equals(this.b, yx0Var.b) && Objects.equals(this.c, yx0Var.c);
    }

    public int hashCode() {
        return (Objects.hashCode(this.a) ^ Objects.hashCode(this.b)) ^ Objects.hashCode(this.c);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[ ");
        sb.append(this.a);
        sb.append(" , ");
        sb.append(this.b);
        sb.append(" : ");
        y21 y21Var = this.c;
        sb.append(y21Var == null ? "null" : Integer.valueOf(y21Var.c()));
        sb.append(" ]");
        return sb.toString();
    }
}
