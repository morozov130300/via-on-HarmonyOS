package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ra {
    public File a;
    public String b;

    public ra(File file) {
        this.a = file;
        this.b = file.getName();
    }

    public File a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public ra(File file, String str) {
        this.a = file;
        this.b = str;
    }
}
