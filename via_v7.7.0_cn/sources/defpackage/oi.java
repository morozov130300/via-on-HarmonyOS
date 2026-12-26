package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class oi {
    public final ni a;
    public final int b;
    public boolean c;

    public oi(ni niVar, int i, boolean z) {
        this.a = niVar;
        this.b = i;
        this.c = z;
    }

    public ni a() {
        return this.a;
    }

    public int b() {
        return this.b;
    }

    public boolean c() {
        return this.c;
    }

    public void d(boolean z) {
        this.c = z;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            oi oiVar = (oi) obj;
            if (this.b == oiVar.b && this.c == oiVar.c && dw1.a(this.a, oiVar.a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return dw1.b(this.a, Integer.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public String toString() {
        return "BookmarkFolderWrapper{folder=" + this.a + ", level=" + this.b + ", selected=" + this.c + '}';
    }
}
