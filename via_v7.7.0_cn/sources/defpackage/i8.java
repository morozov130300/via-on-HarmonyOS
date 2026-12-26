package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class i8 extends h90 {
    public final s80 a;
    public final String b;
    public final File c;

    public i8(s80 s80Var, String str, File file) {
        if (s80Var == null) {
            di2.a("Null report");
            throw null;
        }
        this.a = s80Var;
        if (str == null) {
            di2.a("Null sessionId");
            throw null;
        }
        this.b = str;
        if (file != null) {
            this.c = file;
        } else {
            di2.a("Null reportFile");
            throw null;
        }
    }

    @Override // defpackage.h90
    public s80 b() {
        return this.a;
    }

    @Override // defpackage.h90
    public File c() {
        return this.c;
    }

    @Override // defpackage.h90
    public String d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h90) {
            h90 h90Var = (h90) obj;
            if (this.a.equals(h90Var.b()) && this.b.equals(h90Var.d()) && this.c.equals(h90Var.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
    }

    public String toString() {
        return "CrashlyticsReportWithSessionId{report=" + this.a + ", sessionId=" + this.b + ", reportFile=" + this.c + "}";
    }
}
