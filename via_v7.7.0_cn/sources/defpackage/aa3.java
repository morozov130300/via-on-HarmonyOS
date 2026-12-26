package defpackage;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class aa3 {
    public String a;
    public String b;
    public String c;
    public String d;
    public int e;
    public long f;
    public transient long g;

    public aa3(String str) {
        this.a = str;
    }

    public long a() {
        return this.g;
    }

    public String b() {
        return this.d;
    }

    public int c() {
        return this.e;
    }

    public String d() {
        return this.a;
    }

    public long e() {
        return this.f;
    }

    public String f() {
        return this.c;
    }

    public String g() {
        return this.b;
    }

    public void h() {
        this.e &= -8;
        this.g = SystemClock.elapsedRealtime();
    }

    public void i(String str) {
        this.d = str;
    }

    public void j(int i) {
        this.e = i;
        if ((i & 2) != 0) {
            this.g = 0L;
        }
    }

    public void k(String str) {
        this.a = str;
    }

    public void l(long j) {
        this.f = j;
    }

    public void m(String str) {
        this.c = str;
    }

    public void n(String str) {
        this.b = str;
    }

    public aa3() {
    }
}
