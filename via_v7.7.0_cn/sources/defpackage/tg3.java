package defpackage;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class tg3 extends gk0 {
    public Context b;
    public Uri c;

    public tg3(gk0 gk0Var, Context context, Uri uri) {
        super(gk0Var);
        this.b = context;
        this.c = uri;
    }

    public static Uri h(Context context, Uri uri, String str, String str2) {
        try {
            return DocumentsContract.createDocument(context.getContentResolver(), uri, str, str2);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // defpackage.gk0
    public gk0 a(String str, String str2) {
        Uri uriH = h(this.b, this.c, str, str2);
        if (uriH != null) {
            return new tg3(this, this.b, uriH);
        }
        return null;
    }

    @Override // defpackage.gk0
    public boolean b() {
        try {
            return DocumentsContract.deleteDocument(this.b.getContentResolver(), this.c);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // defpackage.gk0
    public String e() {
        return pk0.b(this.b, this.c);
    }

    @Override // defpackage.gk0
    public Uri f() {
        return this.c;
    }

    @Override // defpackage.gk0
    public boolean g(String str) {
        try {
            Uri uriRenameDocument = DocumentsContract.renameDocument(this.b.getContentResolver(), this.c, str);
            if (uriRenameDocument != null) {
                this.c = uriRenameDocument;
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }
}
