package defpackage;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class z40 {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public int f;
    public long g;
    public long h;

    public static z40 a(String str, String str2) {
        return j(str, "assistant", str2);
    }

    public static z40 j(String str, String str2, String str3) {
        z40 z40Var = new z40();
        z40Var.n(UUID.randomUUID().toString());
        z40Var.q(str3);
        z40Var.p(str2);
        z40Var.k(str);
        z40Var.l(System.currentTimeMillis());
        z40Var.r(z40Var.c());
        return z40Var;
    }

    public static z40 s(String str, String str2) {
        return j(str, "system", str2);
    }

    public static z40 u(String str, String str2) {
        return j(str, "user", str2);
    }

    public String b() {
        return this.c;
    }

    public long c() {
        return this.g;
    }

    public int d() {
        return this.f;
    }

    public String e() {
        return this.a;
    }

    public String f() {
        return this.d;
    }

    public String g() {
        return this.e;
    }

    public String h() {
        return this.b;
    }

    public long i() {
        return this.h;
    }

    public void k(String str) {
        this.c = str;
    }

    public void l(long j) {
        this.g = j;
    }

    public void m(int i) {
        this.f = i;
    }

    public void n(String str) {
        this.a = str;
    }

    public void o(String str) {
        this.d = str;
    }

    public void p(String str) {
        this.e = str;
    }

    public void q(String str) {
        this.b = str;
    }

    public void r(long j) {
        this.h = j;
    }

    public px t() {
        px pxVar = new px();
        pxVar.h(this.e);
        pxVar.f(this.c);
        return pxVar;
    }

    public String toString() {
        return "CopilotMessage{id='" + this.a + "', threadId='" + this.b + "', content='" + this.c + "', reasoningContent='" + this.d + "', role='" + this.e + "', flags=" + this.f + ", createdAt=" + this.g + ", updatedAt=" + this.h + '}';
    }
}
