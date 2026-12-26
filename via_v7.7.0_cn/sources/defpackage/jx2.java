package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class jx2 implements ix2 {
    public final nw2 a;

    public jx2(nw2 nw2Var) {
        this.a = nw2Var;
    }

    @Override // defpackage.ix2
    public int a(String str) {
        str.getClass();
        if (str.equals("appflag")) {
            return m5.b;
        }
        return !str.equals("webflag") ? 31 : 96495257;
    }

    @Override // defpackage.ix2
    public void b(String str) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(str);
        try {
            this.a.l(fileInputStream, new y73(null));
            fileInputStream.close();
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // defpackage.ix2
    public void c(String str, String str2) throws IOException {
        this.a.k(str, str2);
    }

    @Override // defpackage.ix2
    public void d(String str) throws IOException {
        File file = new File(str);
        List listA = this.a.a(new y73(file));
        if (!listA.isEmpty() && file.equals(((ra) listA.get(0)).a()) && file.isFile()) {
            return;
        }
        qy1.a("Cannot export settings");
    }
}
