package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class g30 {
    public String a;
    public String b;
    public String c;
    public String d;
    public List e;
    public int f;
    public long g;
    public long h;

    public long a() {
        return this.g;
    }

    public String b() {
        List list = this.e;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (String) this.e.get(0);
    }

    public int c() {
        return this.f;
    }

    public String d() {
        return this.a;
    }

    public String e() {
        return this.d;
    }

    public List f() {
        return this.e;
    }

    public String g() {
        return this.b;
    }

    public long h() {
        return this.h;
    }

    public String i() {
        return this.c;
    }

    public void j(long j) {
        this.g = j;
    }

    public void k(int i) {
        this.f = i;
    }

    public void l(String str) {
        this.a = str;
    }

    public void m(String str) {
        this.d = str;
    }

    public void n(String str) {
        this.e = f53.o(str, ',');
    }

    public void o(List list) {
        this.e = list;
    }

    public void p(String str) {
        this.b = str;
    }

    public void q(long j) {
        this.h = j;
    }

    public void r(String str) {
        this.c = str;
    }
}
