package defpackage;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class sz2 extends gk0 {
    public Context b;
    public Uri c;

    public sz2(gk0 gk0Var, Context context, Uri uri) {
        super(gk0Var);
        this.b = context;
        this.c = uri;
    }

    @Override // defpackage.gk0
    public gk0 a(String str, String str2) {
        throw new UnsupportedOperationException();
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
        throw new UnsupportedOperationException();
    }
}
