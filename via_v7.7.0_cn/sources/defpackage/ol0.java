package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ol0 {
    public final int a;
    public final yk0 b;

    public ol0(int i, yk0 yk0Var) {
        this.a = i;
        this.b = yk0Var;
    }

    public static ol0 c(yk0 yk0Var) {
        return new ol0(2, yk0Var);
    }

    public static ol0 d() {
        return new ol0(1);
    }

    public yk0 a() {
        return this.b;
    }

    public boolean b() {
        return this.a == 1;
    }

    public String toString() {
        return "DownloadResult{code=" + this.a + ", error=" + this.b + '}';
    }

    public ol0(int i) {
        this(i, null);
    }
}
