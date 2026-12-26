package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class zc1 {
    public static final a A = new a(null);
    public boolean a;
    public boolean b;
    public int c;
    public String d;
    public boolean e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public boolean j;
    public String k;
    public int l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public boolean q;
    public boolean r;
    public int s;
    public float t;
    public int u;
    public float v;
    public boolean w;
    public boolean x;
    public String y;
    public boolean z;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ zc1(boolean z, boolean z2, int i, String str, boolean z3, int i2, int i3, int i4, boolean z4, boolean z5, String str2, int i5, int i6, int i7, int i8, boolean z6, boolean z7, boolean z8, int i9, float f, int i10, float f2, boolean z9, boolean z10, String str3, boolean z11, int i11, xe0 xe0Var) {
        boolean z12 = (i11 & 1) != 0 ? false : z;
        boolean z13 = (i11 & 2) != 0 ? false : z2;
        int i12 = (i11 & 4) != 0 ? -16776961 : i;
        String str4 = (i11 & 8) != 0 ? "" : str;
        boolean z14 = (i11 & 16) != 0 ? false : z3;
        int i13 = (i11 & 32) != 0 ? 48 : i2;
        int i14 = (i11 & 64) == 0 ? i3 : 48;
        int i15 = (i11 & 128) != 0 ? i13 / 2 : i4;
        boolean z15 = (i11 & 256) != 0 ? false : z4;
        boolean z16 = (i11 & 512) != 0 ? false : z5;
        String str5 = (i11 & 1024) != 0 ? "data:image/svg+xml;base64,PHN2ZyBmaWxsPSJub25lIiBoZWlnaHQ9IjkwIiB2aWV3Qm94PSIwIDAgMTI0IDkwIiB3aWR0aD0iMTI0IiB4bWxucz0iaHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmciPjxwYXRoIGQ9Im0yMS43Mzg0IDI2LjY3MzljLjE5MzktMS42MTY1IDEuMzQ4My0yLjk1NDEgMi45MTktMy4zODI1bDExLjM3NTYtMy4xMDI0YzEuMjcyMy0uMzQ3IDIuNTI2Mi42MTA4IDIuNTI2MiAxLjkyOTV2MTcuODgxNWwtMjEuMDU5MiAyMnoiIGZpbGw9IiMwMGE1ZjYiLz48cGF0aCBkPSJtNjcgNy41IDMuNSAyMy0zMS43MTE0IDM3Ljg2NDRjLTEuMDc0OSAxLjI4MzQtMi44MzU0IDEuNzYxOC00LjQxMiAxLjE5ODdsLTE1LjUzNDktNS41NDgyYy0xLjM0ODQtLjQ4MTYtMS43Njg4LTIuMTgyNS0uOC0zLjIzNjd6IiBmaWxsPSIjZmYzZTAwIi8+PHBhdGggZD0ibTY2LjcyMTQgOC4yOTQzYy0uMTExNC0uNjUxMDkuNDI3OS0xLjIyOTM3IDEuMDg1Mi0xLjE2MzY0bDE3LjM5MjEgMS43MzkyMWMuNzkwNS4wNzkwNSAxLjQ1OTMuNjE4NTMgMS43MDM5IDEuMzc0NDNsMjAuOTEwNCA2NC42MzM1Yy4zNjcgMS4xMzI4LS4zMzEgMi4zMzI5LTEuNDk3IDIuNTc0MWwtMjIuNzYxIDQuNzA5MWMtMi4yMTY1LjQ1ODYtNC4zNzE2LTEuMDExNi00Ljc1MzItMy4yNDI2eiIgZmlsbD0iI2ZmYjcwMCIvPjwvc3ZnPg==" : str2;
        int i16 = (i11 & 2048) != 0 ? 0 : i5;
        int i17 = (i11 & 4096) != 0 ? 54 : i6;
        this(z12, z13, i12, str4, z14, i13, i14, i15, z15, z16, str5, i16, i17, (i11 & 8192) != 0 ? i17 / 2 : i7, (i11 & 16384) != 0 ? 28 : i8, (i11 & 32768) != 0 ? true : z6, (i11 & 65536) != 0 ? false : z7, (i11 & 131072) != 0 ? false : z8, (i11 & 262144) != 0 ? 100 : i9, (i11 & 524288) != 0 ? 0.0f : f, (i11 & 1048576) == 0 ? i10 : 1, (i11 & 2097152) != 0 ? 0.5f : f2, (i11 & 4194304) != 0 ? false : z9, (i11 & 8388608) != 0 ? false : z10, (i11 & 16777216) != 0 ? null : str3, (i11 & 33554432) != 0 ? false : z11);
    }

    public final void A(int i) {
        this.c = i;
    }

    public final void B(String str) {
        this.y = str;
    }

    public final void C(String str) {
        this.d = str;
    }

    public final void D(boolean z) {
        this.i = z;
    }

    public final void E(boolean z) {
        this.j = z;
    }

    public final void F(int i, int i2, int i3) {
        if (i2 == 0) {
            i2 = i != 0 ? i : 48;
        }
        this.g = i2;
        if (i == 0) {
            i = i2;
        }
        this.f = i;
        this.h = (Math.min(i, i2) * i3) / 200;
    }

    public final void G(boolean z) {
        this.x = z;
    }

    public final void H(boolean z) {
        this.p = z;
    }

    public final void I(int i) {
        this.o = i;
    }

    public final void J(boolean z) {
        this.q = z;
    }

    public final void K(int i, int i2, int i3) {
        this.l = i;
        if (i == 0 && i2 == 0) {
            i2 = 72;
        }
        this.m = i2;
        this.n = (Math.max(i, i2) * i3) / 200;
    }

    public final void L(boolean z) {
        this.b = z;
    }

    public final void M(boolean z) {
        this.a = z;
    }

    public final void N(boolean z) {
        this.r = z;
    }

    public final void O(boolean z, int i, int i2, int i3, int i4) {
        this.w = z;
        this.t = z ? 0.0f : i / 100.0f;
        this.v = i2 / 100.0f;
        this.u = i3;
        this.s = z ? 0 : ((i3 + 23) * i4) / 100;
    }

    public final void P(boolean z) {
        this.z = z;
    }

    public final void Q(boolean z) {
        this.e = z;
    }

    public final int a() {
        return this.c;
    }

    public final String b() {
        return this.y;
    }

    public final String c() {
        return this.d;
    }

    public final boolean d() {
        return this.i;
    }

    public final boolean e() {
        return this.j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zc1)) {
            return false;
        }
        zc1 zc1Var = (zc1) obj;
        return this.a == zc1Var.a && this.b == zc1Var.b && this.c == zc1Var.c && ai1.a(this.d, zc1Var.d) && this.e == zc1Var.e && this.f == zc1Var.f && this.g == zc1Var.g && this.h == zc1Var.h && this.i == zc1Var.i && this.j == zc1Var.j && ai1.a(this.k, zc1Var.k) && this.l == zc1Var.l && this.m == zc1Var.m && this.n == zc1Var.n && this.o == zc1Var.o && this.p == zc1Var.p && this.q == zc1Var.q && this.r == zc1Var.r && this.s == zc1Var.s && Float.compare(this.t, zc1Var.t) == 0 && this.u == zc1Var.u && Float.compare(this.v, zc1Var.v) == 0 && this.w == zc1Var.w && this.x == zc1Var.x && ai1.a(this.y, zc1Var.y) && this.z == zc1Var.z;
    }

    public final int f() {
        return this.g;
    }

    public final int g() {
        return this.h;
    }

    public final int h() {
        return this.f;
    }

    public int hashCode() {
        int iA = ((((yc1.a(this.a) * 31) + yc1.a(this.b)) * 31) + this.c) * 31;
        String str = this.d;
        int iHashCode = (((((((((((((((((((((((((((((((((((((((((iA + (str == null ? 0 : str.hashCode())) * 31) + yc1.a(this.e)) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + yc1.a(this.i)) * 31) + yc1.a(this.j)) * 31) + this.k.hashCode()) * 31) + this.l) * 31) + this.m) * 31) + this.n) * 31) + this.o) * 31) + yc1.a(this.p)) * 31) + yc1.a(this.q)) * 31) + yc1.a(this.r)) * 31) + this.s) * 31) + Float.floatToIntBits(this.t)) * 31) + this.u) * 31) + Float.floatToIntBits(this.v)) * 31) + yc1.a(this.w)) * 31) + yc1.a(this.x)) * 31;
        String str2 = this.y;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + yc1.a(this.z);
    }

    public final int i() {
        return this.o;
    }

    public final int j() {
        return this.m;
    }

    public final String k() {
        return this.k;
    }

    public final int l() {
        return this.n;
    }

    public final int m() {
        return this.l;
    }

    public final float n() {
        return this.t;
    }

    public final boolean o() {
        return this.r;
    }

    public final boolean p() {
        return this.w;
    }

    public final int q() {
        return this.s;
    }

    public final float r() {
        return this.v;
    }

    public final int s() {
        return this.u;
    }

    public final boolean t() {
        return this.z;
    }

    public String toString() {
        return "HomepageConfig(isRtl=" + this.a + ", isNight=" + this.b + ", accentColor=" + this.c + ", backgroundPath=" + this.d + ", usingBlur=" + this.e + ", favoriteItemWidth=" + this.f + ", favoriteItemHeight=" + this.g + ", favoriteItemRadius=" + this.h + ", favoriteColorDisabled=" + this.i + ", favoriteIconDisabled=" + this.j + ", logoPath=" + this.k + ", logoWidth=" + this.l + ", logoHeight=" + this.m + ", logoRadius=" + this.n + ", logoFontSize=" + this.o + ", isLogoBold=" + this.p + ", isLogoItalic=" + this.q + ", searchBarEnabled=" + this.r + ", searchBarRadius=" + this.s + ", searchBarAlpha=" + this.t + ", searchBarStrokeWidth=" + this.u + ", searchBarStrokeAlpha=" + this.v + ", searchBarLineEnabled=" + this.w + ", isLight=" + this.x + ", additionalStyleSheet=" + this.y + ", searchOnHomepage=" + this.z + ')';
    }

    public final boolean u() {
        return this.e;
    }

    public final boolean v() {
        return this.x;
    }

    public final boolean w() {
        return this.p;
    }

    public final boolean x() {
        return this.q;
    }

    public final boolean y() {
        return this.b;
    }

    public final boolean z() {
        return this.a;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public /* synthetic */ a(xe0 xe0Var) {
            this();
        }

        public a() {
        }
    }

    public zc1(boolean z, boolean z2, int i, String str, boolean z3, int i2, int i3, int i4, boolean z4, boolean z5, String str2, int i5, int i6, int i7, int i8, boolean z6, boolean z7, boolean z8, int i9, float f, int i10, float f2, boolean z9, boolean z10, String str3, boolean z11) {
        str2.getClass();
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = str;
        this.e = z3;
        this.f = i2;
        this.g = i3;
        this.h = i4;
        this.i = z4;
        this.j = z5;
        this.k = str2;
        this.l = i5;
        this.m = i6;
        this.n = i7;
        this.o = i8;
        this.p = z6;
        this.q = z7;
        this.r = z8;
        this.s = i9;
        this.t = f;
        this.u = i10;
        this.v = f2;
        this.w = z9;
        this.x = z10;
        this.y = str3;
        this.z = z11;
    }

    public zc1() {
        this(false, false, 0, null, false, 0, 0, 0, false, false, null, 0, 0, 0, 0, false, false, false, 0, 0.0f, 0, 0.0f, false, false, null, false, 67108863, null);
    }
}
