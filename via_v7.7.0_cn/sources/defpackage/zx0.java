package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class zx0 {
    public final List a;
    public final int b;

    public zx0(List list, int i) {
        this.a = new ArrayList(list);
        this.b = i;
    }

    public List a() {
        return this.a;
    }

    public int b() {
        return this.b;
    }

    public boolean c(List list) {
        return this.a.equals(list);
    }

    public boolean equals(Object obj) {
        if (obj instanceof zx0) {
            return this.a.equals(((zx0) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "{ " + this.a + " }";
    }
}
