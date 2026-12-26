package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class y73 implements ya {
    public final File a;

    public y73(File file) {
        this.a = file;
    }

    @Override // defpackage.ya
    public File a(String str) {
        if ("settings.txt".equals(str)) {
            return this.a;
        }
        return null;
    }

    @Override // defpackage.ya
    public long b(String str) {
        return 0L;
    }

    @Override // defpackage.ya
    public boolean c() {
        return true;
    }
}
