package defpackage;

import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class l80 {
    public final String a;
    public final e11 b;

    public l80(String str, e11 e11Var) {
        this.a = str;
        this.b = e11Var;
    }

    public boolean a() {
        try {
            return b().createNewFile();
        } catch (IOException e) {
            np1.f().e("Error creating marker: " + this.a, e);
            return false;
        }
    }

    public final File b() {
        return this.b.e(this.a);
    }

    public boolean c() {
        return b().exists();
    }

    public boolean d() {
        return b().delete();
    }
}
