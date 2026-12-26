package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class td2 {
    public final String a;
    public final String b;
    public final String c;
    public final List d;
    public int e;
    public boolean f = false;

    public td2(String str, String str2, String str3, List list, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
        this.e = i;
    }

    public int a() {
        return this.e;
    }

    public String b() {
        return this.a;
    }

    public String c(int i) {
        List list = this.d;
        if (list == null || i < 0 || i >= list.size()) {
            return null;
        }
        return (String) this.d.get(i);
    }

    public List d() {
        return this.d;
    }

    public String e() {
        return this.c;
    }

    public String f() {
        return this.b;
    }

    public boolean g() {
        int i;
        List list = this.d;
        return list == null || (i = this.e) < 0 || i >= list.size();
    }

    public boolean h() {
        return this.f;
    }

    public void i(int i) {
        this.e = i;
    }

    public void j(boolean z) {
        this.f = z;
    }

    public String toString() {
        return "ReadAloudTask{id='" + this.a + "', url='" + this.b + "', title='" + this.c + "', sentences=" + this.d.size() + ", currentIndex=" + this.e + ", isPlaying=" + this.f + '}';
    }
}
