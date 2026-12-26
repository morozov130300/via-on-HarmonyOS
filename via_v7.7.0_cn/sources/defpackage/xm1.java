package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class xm1 implements ya {
    public final File a;

    public xm1(File file) {
        this.a = file;
    }

    @Override // defpackage.ya
    public File a(String str) {
        if (str == null || !sa.a.a(str)) {
            return null;
        }
        return new File(this.a, str);
    }

    @Override // defpackage.ya
    public long b(String str) {
        File fileA = a(str);
        if (fileA == null || !fileA.exists()) {
            return 0L;
        }
        return fileA.lastModified();
    }

    @Override // defpackage.ya
    public boolean c() {
        return false;
    }
}
