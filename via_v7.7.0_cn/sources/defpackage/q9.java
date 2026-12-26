package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class q9 extends v43 {
    public final v43.a a;
    public final v43.c b;
    public final v43.b c;

    public q9(v43.a aVar, v43.c cVar, v43.b bVar) {
        if (aVar == null) {
            di2.a("Null appData");
            throw null;
        }
        this.a = aVar;
        if (cVar == null) {
            di2.a("Null osData");
            throw null;
        }
        this.b = cVar;
        if (bVar != null) {
            this.c = bVar;
        } else {
            di2.a("Null deviceData");
            throw null;
        }
    }

    @Override // defpackage.v43
    public v43.a a() {
        return this.a;
    }

    @Override // defpackage.v43
    public v43.b c() {
        return this.c;
    }

    @Override // defpackage.v43
    public v43.c d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof v43) {
            v43 v43Var = (v43) obj;
            if (this.a.equals(v43Var.a()) && this.b.equals(v43Var.d()) && this.c.equals(v43Var.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
    }

    public String toString() {
        return "StaticSessionData{appData=" + this.a + ", osData=" + this.b + ", deviceData=" + this.c + "}";
    }
}
