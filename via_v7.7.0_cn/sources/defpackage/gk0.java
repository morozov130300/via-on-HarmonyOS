package defpackage;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class gk0 {
    public final gk0 a;

    public gk0(gk0 gk0Var) {
        this.a = gk0Var;
    }

    public static gk0 c(Context context, Uri uri) {
        return new sz2(null, context, uri);
    }

    public static gk0 d(Context context, Uri uri) {
        return new tg3(null, context, DocumentsContract.buildDocumentUriUsingTree(uri, DocumentsContract.getTreeDocumentId(uri)));
    }

    public abstract gk0 a(String str, String str2);

    public abstract boolean b();

    public abstract String e();

    public abstract Uri f();

    public abstract boolean g(String str);
}
