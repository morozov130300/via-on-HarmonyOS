package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class i9 extends xb1 {
    public final String a;
    public final List b;

    public i9(String str, List list) {
        if (str == null) {
            di2.a("Null userAgent");
            throw null;
        }
        this.a = str;
        if (list != null) {
            this.b = list;
        } else {
            di2.a("Null usedDates");
            throw null;
        }
    }

    @Override // defpackage.xb1
    public List b() {
        return this.b;
    }

    @Override // defpackage.xb1
    public String c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof xb1) {
            xb1 xb1Var = (xb1) obj;
            if (this.a.equals(xb1Var.c()) && this.b.equals(xb1Var.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public String toString() {
        return "HeartBeatResult{userAgent=" + this.a + ", usedDates=" + this.b + "}";
    }
}
