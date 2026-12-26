package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class jl2 {
    public int a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public int h = 4;
    public String i;
    public String j;
    public int k;
    public int l;
    public boolean m;
    public String n;

    public void A(String str) {
        this.b = str;
    }

    public void B(String str) {
        this.n = str;
    }

    public String a() {
        return this.c;
    }

    public String b() {
        return this.e;
    }

    public String c() {
        return this.g;
    }

    public int d() {
        return this.l;
    }

    public int e() {
        return this.k;
    }

    public int f() {
        return this.a;
    }

    public String g() {
        return this.f;
    }

    public String h() {
        return this.d;
    }

    public String i() {
        return this.i;
    }

    public String j() {
        return this.j;
    }

    public int k() {
        return this.h;
    }

    public String l() {
        return this.b;
    }

    public String m() {
        return this.n;
    }

    public boolean n() {
        return this.m;
    }

    public void o(String str) {
        this.c = str;
    }

    public void p(boolean z) {
        this.m = z;
    }

    public void q(String str) {
        this.e = str;
    }

    public void r(String str) {
        this.g = str;
    }

    public void s(int i) {
        this.l = i;
    }

    public void t(int i) {
        this.k = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ScriptContent{id=");
        sb.append(this.a);
        sb.append(", scriptId='");
        sb.append(this.b);
        sb.append("', contentLength='");
        String str = this.c;
        sb.append(str == null ? -1 : str.length());
        sb.append("', matches='");
        sb.append(this.d);
        sb.append("', excludeMatches='");
        sb.append(this.e);
        sb.append("', includes='");
        sb.append(this.f);
        sb.append("', excludes='");
        sb.append(this.g);
        sb.append("', runAt=");
        sb.append(this.h);
        sb.append(", requires='");
        sb.append(this.i);
        sb.append("', resources='");
        sb.append(this.j);
        sb.append("', flags=");
        sb.append(this.l);
        sb.append(", enabled=");
        sb.append(this.m);
        sb.append('}');
        return sb.toString();
    }

    public void u(int i) {
        this.a = i;
    }

    public void v(String str) {
        this.f = str;
    }

    public void w(String str) {
        this.d = str;
    }

    public void x(String str) {
        this.i = str;
    }

    public void y(String str) {
        this.j = str;
    }

    public void z(int i) {
        this.h = i;
    }
}
