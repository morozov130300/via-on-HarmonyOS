package defpackage;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class a2 {
    public static String b(Context context, Uri uri, String str, String str2) {
        return d(context, uri, t11.w(context, "content"), str, str2);
    }

    public static pr1 c(final Context context, final Uri uri, final String str, final String str2) {
        return pr1.i(new Callable() { // from class: z1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return a2.b(context, uri, str, str2);
            }
        }).o(tk2.c());
    }

    public static String d(Context context, Uri uri, String str, String str2, String str3) {
        String strB;
        if (uri == null || str == null || str.isEmpty() || str2 == null || str2.isEmpty() || (strB = t11.B(context, uri)) == null || strB.isEmpty()) {
            return null;
        }
        int iLastIndexOf = strB.lastIndexOf(46);
        if (iLastIndexOf >= 0) {
            str3 = strB.substring(iLastIndexOf);
        }
        if (str3 == null) {
            str3 = "";
        }
        File file = new File(str);
        if (!file.exists() && !file.mkdirs()) {
            return null;
        }
        if (!file.isFile() || file.delete()) {
            return t11.b(context, uri, new File(file, str2.concat(str3)));
        }
        return null;
    }
}
