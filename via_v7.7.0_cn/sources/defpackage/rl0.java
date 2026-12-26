package defpackage;

import android.net.Uri;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class rl0 {
    public long a;
    public String b;
    public long c;
    public long d;
    public long e;
    public String g;
    public String i;
    public String j;
    public Uri k;
    public String l;
    public Map m;
    public int n;
    public int o;
    public String p;
    public Throwable q;
    public long r;
    public long s;
    public int f = 90;
    public int h = 1;

    public void A(String str) {
        this.p = str;
    }

    public void B(Throwable th) {
        this.q = th;
    }

    public void C(Uri uri) {
        this.k = uri;
        this.l = uri == null ? null : uri.toString();
    }

    public void D(String str) {
        this.l = str;
        try {
            this.k = Uri.parse(str);
        } catch (Exception unused) {
        }
    }

    public void E(int i) {
        this.o = i;
    }

    public void F(boolean z) {
        int i = this.o;
        if (z) {
            this.o = i | 2;
        } else {
            this.o = i & (-3);
        }
    }

    public void G(Map map) {
        this.m = map;
    }

    public void H(long j) {
        this.a = j;
    }

    public void I(boolean z) {
        int i = this.o;
        if (z) {
            this.o = i | 8;
        } else {
            this.o = i & (-9);
        }
    }

    public void J(String str) {
        this.j = str;
    }

    public void K(String str) {
        this.b = str;
    }

    public void L(String str) {
        this.i = str;
    }

    public void M(int i) {
        this.n = i;
    }

    public void N(String str) {
        Map map = this.m;
        if (map == null) {
            if (str == null || str.isEmpty()) {
                return;
            }
            map = new HashMap();
            this.m = map;
        }
        map.remove("Referer");
        this.m.remove("referer");
        if (str != null && !str.isEmpty()) {
            this.m.put("Referer", str);
        }
        if (this.m.isEmpty()) {
            this.m = null;
        }
    }

    public void O(boolean z) {
        int i = this.o;
        if (z) {
            this.o = i | 1;
        } else {
            this.o = i & (-2);
        }
    }

    public void P(long j) {
        this.e = j;
    }

    public void Q(int i) {
        this.f = i;
    }

    public void R(long j) {
        if (j <= 0) {
            O(false);
        }
        this.d = j;
    }

    public void S(long j) {
        this.s = j;
    }

    public void T(String str) {
        this.g = str;
    }

    public void U(boolean z) {
        int i = this.o;
        if (z) {
            this.o = i | 16;
        } else {
            this.o = i & (-17);
        }
    }

    public boolean V() {
        return (this.o & 4) == 4;
    }

    public boolean W() {
        return (this.o & 8) != 0;
    }

    public boolean X() {
        return (this.o & 16) != 0;
    }

    public int a() {
        return this.h;
    }

    public long b() {
        return this.r;
    }

    public long c() {
        return this.c;
    }

    public String d() {
        return this.p;
    }

    public Throwable e() {
        return this.q;
    }

    public Uri f() {
        return this.k;
    }

    public String g() {
        return this.l;
    }

    public int h() {
        return this.o;
    }

    public Map i() {
        return this.m;
    }

    public long j() {
        return this.a;
    }

    public String k() {
        return this.j;
    }

    public String l() {
        return this.b;
    }

    public String m() {
        return this.i;
    }

    public int n() {
        return this.n;
    }

    public String o() {
        Map map = this.m;
        if (map == null) {
            return null;
        }
        String str = (String) map.get("Referer");
        return str == null ? (String) this.m.get("referer") : str;
    }

    public long p() {
        return this.e;
    }

    public int q() {
        return this.f;
    }

    public long r() {
        return this.d;
    }

    public long s() {
        return this.s;
    }

    public String t() {
        return this.g;
    }

    public String toString() {
        return "DownloadTask{id=" + this.a + ", name='" + this.b + "', downloadedSize=" + this.c + ", totalSize=" + this.d + ", speed=" + this.e + ", status=" + this.f + ", url='" + this.g + "', chunks=" + this.h + ", path='" + this.i + "', mimeType='" + this.j + "', fileUri=" + this.k + ", headers='" + this.m + "', priority=" + this.n + ", flags=" + this.o + ", createdAt=" + this.r + ", updatedAt=" + this.s + '}';
    }

    public boolean u() {
        return (this.o & 2) == 2;
    }

    public boolean v() {
        return (this.o & 1) == 1;
    }

    public void w(String str, String str2) {
        if (str == null || str.isEmpty()) {
            return;
        }
        if (str2 == null && this.m == null) {
            return;
        }
        Map map = this.m;
        if (map == null) {
            map = new HashMap();
            this.m = map;
        }
        if (str2 == null) {
            map.remove(str);
        } else {
            map.put(str, str2);
        }
        if (this.m.isEmpty()) {
            this.m = null;
        }
    }

    public void x(int i) {
        this.h = i;
    }

    public void y(long j) {
        this.r = j;
    }

    public void z(long j) {
        this.c = j;
    }
}
