package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class n9 extends r52 {
    public final long a;
    public final kg3 b;
    public final rw0 c;

    public n9(long j, kg3 kg3Var, rw0 rw0Var) {
        this.a = j;
        if (kg3Var == null) {
            di2.a("Null transportContext");
            throw null;
        }
        this.b = kg3Var;
        if (rw0Var != null) {
            this.c = rw0Var;
        } else {
            di2.a("Null event");
            throw null;
        }
    }

    @Override // defpackage.r52
    public rw0 b() {
        return this.c;
    }

    @Override // defpackage.r52
    public long c() {
        return this.a;
    }

    @Override // defpackage.r52
    public kg3 d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r52) {
            r52 r52Var = (r52) obj;
            if (this.a == r52Var.c() && this.b.equals(r52Var.d()) && this.c.equals(r52Var.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j = this.a;
        return this.c.hashCode() ^ ((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public String toString() {
        return "PersistedEvent{id=" + this.a + ", transportContext=" + this.b + ", event=" + this.c + "}";
    }
}
