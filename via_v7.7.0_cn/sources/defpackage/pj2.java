package defpackage;

import android.content.Context;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class pj2 implements x01 {
    public Context a;

    public pj2(Context context) {
        this.a = context.getApplicationContext();
    }

    @Override // defpackage.x01
    public r01 a(String str) {
        if (str == null || str.isEmpty()) {
            py1.a("File uri can not be null or empty");
            return null;
        }
        Uri uri = Uri.parse(str);
        if (uri != null && uri.getPath() != null) {
            return s01.e(this.a.getContentResolver(), uri);
        }
        py1.a("Invalid uri string");
        return null;
    }
}
