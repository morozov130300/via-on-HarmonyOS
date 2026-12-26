package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class kv {
    public final Bundle a = new Bundle();

    public static kv b() {
        return new kv();
    }

    public Bundle a() {
        return this.a;
    }

    public kv c(String str, boolean z) {
        this.a.putBoolean(str, z);
        return this;
    }

    public kv d(String str, int i) {
        this.a.putInt(str, i);
        return this;
    }

    public kv e(String str, String str2) {
        this.a.putString(str, str2);
        return this;
    }
}
