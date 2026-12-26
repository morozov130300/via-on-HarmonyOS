package defpackage;

import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class r60 {
    public String a;
    public String b;
    public String c;
    public Map d;
    public List e;
    public int f;
    public int g;
    public long h;
    public long i;

    public static r60 j(String str, String str2) {
        r60 r60Var = new r60();
        r60Var.o(UUID.randomUUID().toString());
        r60Var.p(str);
        r60Var.l(str2);
        r60Var.r(2);
        if (str2 != null && !str2.isEmpty()) {
            List listI = u70.i(str2, r60Var.g());
            if (!listI.isEmpty()) {
                r60Var.q(listI);
            }
        }
        r60Var.m(System.currentTimeMillis());
        r60Var.s(r60Var.b());
        return r60Var;
    }

    public static r60 k(String str, String str2) {
        r60 r60Var = new r60();
        r60Var.o(UUID.randomUUID().toString());
        r60Var.p(str);
        r60Var.l(str2);
        r60Var.r(1);
        if (str2 != null && !str2.isEmpty()) {
            List listI = u70.i(str2, r60Var.g());
            if (!listI.isEmpty()) {
                r60Var.q(listI);
            }
        }
        r60Var.n(u70.g(r60Var.f()));
        r60Var.m(System.currentTimeMillis());
        r60Var.s(r60Var.b());
        return r60Var;
    }

    public String a() {
        return this.c;
    }

    public long b() {
        return this.h;
    }

    public int c() {
        return this.g;
    }

    public String d() {
        return this.a;
    }

    public String e() {
        return this.b;
    }

    public List f() {
        return this.e;
    }

    public int g() {
        return this.f;
    }

    public long h() {
        return this.i;
    }

    public boolean i() {
        List list = this.e;
        return list == null || list.isEmpty();
    }

    public void l(String str) {
        this.c = str;
    }

    public void m(long j) {
        this.h = j;
    }

    public void n(int i) {
        this.g = i;
    }

    public void o(String str) {
        this.a = str;
    }

    public void p(String str) {
        this.b = str;
    }

    public void q(List list) {
        this.e = list;
    }

    public void r(int i) {
        this.f = i;
    }

    public void s(long j) {
        this.i = j;
    }

    public String toString() {
        return "CopilotSuggestion{id='" + this.a + "', name='" + this.b + "', content='" + this.c + "', vendors=" + this.d + ", required=" + this.e + ", type=" + this.f + ", flags=" + this.g + ", createdAt=" + this.h + ", updatedAt=" + this.i + '}';
    }
}
