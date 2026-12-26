package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class t9 extends v43.c {
    public final String a;
    public final String b;
    public final boolean c;

    public t9(String str, String str2, boolean z) {
        if (str == null) {
            di2.a("Null osRelease");
            throw null;
        }
        this.a = str;
        if (str2 == null) {
            di2.a("Null osCodeName");
            throw null;
        }
        this.b = str2;
        this.c = z;
    }

    @Override // v43.c
    public boolean b() {
        return this.c;
    }

    @Override // v43.c
    public String c() {
        return this.b;
    }

    @Override // v43.c
    public String d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof v43.c) {
            v43.c cVar = (v43.c) obj;
            if (this.a.equals(cVar.d()) && this.b.equals(cVar.c()) && this.c == cVar.b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ (this.c ? 1231 : 1237);
    }

    public String toString() {
        return "OsData{osRelease=" + this.a + ", osCodeName=" + this.b + ", isRooted=" + this.c + "}";
    }
}
