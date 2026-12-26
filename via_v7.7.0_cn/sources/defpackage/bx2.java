package defpackage;

import android.os.Bundle;
import java.util.LinkedHashSet;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class bx2 {
    public final String a;
    public final String b;
    public final kk1[] c;
    public final String[] d;
    public final Class e;
    public final Bundle f;
    public final int g;

    public bx2(String str, String str2, String[] strArr, Class cls, Bundle bundle, int i, String... strArr2) {
        this.a = str;
        this.b = str2;
        this.d = (String[]) strArr.clone();
        this.e = cls;
        this.f = bundle == null ? null : new Bundle(bundle);
        this.g = i;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        kk1.a(linkedHashSet, str2, true);
        if (strArr2 != null) {
            for (String str3 : strArr2) {
                kk1.a(linkedHashSet, str3, false);
            }
        }
        this.c = (kk1[]) linkedHashSet.toArray(new kk1[0]);
    }

    public static String h(String str) {
        return str == null ? "" : str.trim().toLowerCase(Locale.ROOT);
    }

    public Bundle a() {
        return this.f == null ? new Bundle() : new Bundle(this.f);
    }

    public String b() {
        return this.a;
    }

    public String[] c() {
        return (String[]) this.d.clone();
    }

    public Class d() {
        return this.e;
    }

    public int e() {
        return this.g;
    }

    public String f() {
        return this.b;
    }

    public boolean g(String str) {
        for (kk1 kk1Var : this.c) {
            if (kk1Var.c(str)) {
                return true;
            }
        }
        return false;
    }
}
