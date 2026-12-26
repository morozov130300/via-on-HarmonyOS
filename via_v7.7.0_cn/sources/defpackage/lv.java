package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class lv implements fa3 {
    public final String a;
    public final String b;
    public final Bundle c;

    public lv(Bundle bundle) {
        this.c = bundle;
        this.a = bundle.getString("URL", null);
        this.b = bundle.getString("TITLE", null);
    }

    public Bundle a() {
        return this.c;
    }

    public String b() {
        return this.b;
    }

    @Override // defpackage.fa3
    public String getUrl() {
        return this.a;
    }

    public lv(String str) {
        Bundle bundle = new Bundle();
        this.c = bundle;
        bundle.putString("URL", str);
        this.a = str;
        this.b = null;
    }
}
