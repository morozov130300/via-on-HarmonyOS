package defpackage;

import com.tuyafeng.wormhole.WebDavException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class tc0 {
    public final int a;
    public final byte[] b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    public /* synthetic */ tc0(int i, byte[] bArr, String str, String str2, String str3, String str4, String str5, int i2, xe0 xe0Var) {
        this(i, (i2 & 2) != 0 ? null : bArr, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? null : str3, (i2 & 32) != 0 ? null : str4, (i2 & 64) != 0 ? null : str5);
    }

    public final void a() throws WebDavException {
        int i = this.a;
        if (200 > i || i >= 300) {
            throw new WebDavException(this, i);
        }
    }

    public final String b() {
        return this.d;
    }

    public final String c() {
        return this.e;
    }

    public final String d() {
        return this.f;
    }

    public final String e() {
        return this.g;
    }

    public final int f() {
        return this.a;
    }

    public final String g() {
        return this.c;
    }

    public final byte[] h() {
        return this.b;
    }

    public tc0(int i, byte[] bArr, String str, String str2, String str3, String str4, String str5) {
        this.a = i;
        this.b = bArr;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
    }
}
