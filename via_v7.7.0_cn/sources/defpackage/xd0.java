package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class xd0 {
    public final byte[] a;
    public int b;
    public final String c;
    public final List d;
    public final String e;
    public Object f;
    public final int g;
    public final int h;
    public final int i;

    public xd0(byte[] bArr, String str, List list, String str2, int i, int i2, int i3) {
        this.a = bArr;
        this.b = bArr == null ? 0 : bArr.length * 8;
        this.c = str;
        this.d = list;
        this.e = str2;
        this.g = i2;
        this.h = i;
        this.i = i3;
    }

    public List a() {
        return this.d;
    }

    public String b() {
        return this.e;
    }

    public Object c() {
        return this.f;
    }

    public byte[] d() {
        return this.a;
    }

    public int e() {
        return this.g;
    }

    public int f() {
        return this.h;
    }

    public int g() {
        return this.i;
    }

    public String h() {
        return this.c;
    }

    public boolean i() {
        return this.g >= 0 && this.h >= 0;
    }

    public void j(Object obj) {
        this.f = obj;
    }
}
