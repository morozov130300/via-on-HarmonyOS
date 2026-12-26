package defpackage;

import com.tuyafeng.wormhole.HttpTextEncoding;
import java.util.Map;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class oe1 {
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final Map e;
    public final String f;
    public final HttpTextEncoding g;

    public /* synthetic */ oe1(String str, String str2, String str3, int i, Map map, String str4, HttpTextEncoding httpTextEncoding, int i2, xe0 xe0Var) {
        this(str, (i2 & 2) != 0 ? "GET" : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? 30000 : i, (i2 & 16) != 0 ? a.h() : map, (i2 & 32) == 0 ? str4 : null, (i2 & 64) != 0 ? HttpTextEncoding.UTF8 : httpTextEncoding);
    }

    public final String a() {
        return this.f;
    }

    public final Map b() {
        return this.e;
    }

    public final String c() {
        return this.b;
    }

    public final HttpTextEncoding d() {
        return this.g;
    }

    public final int e() {
        return this.d;
    }

    public final String f() {
        return this.a;
    }

    public final String g() {
        return this.c;
    }

    public oe1(String str, String str2, String str3, int i, Map map, String str4, HttpTextEncoding httpTextEncoding) {
        str.getClass();
        str2.getClass();
        map.getClass();
        httpTextEncoding.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = i;
        this.e = map;
        this.f = str4;
        this.g = httpTextEncoding;
        if (i > 0) {
            return;
        }
        py1.a("Failed requirement.");
        throw null;
    }
}
