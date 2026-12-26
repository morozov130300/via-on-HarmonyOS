package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class vk0 {
    public final int a;
    public final uk0 b;
    public final yk0 c;

    public vk0(uk0 uk0Var, int i, yk0 yk0Var) {
        this.b = uk0Var;
        this.a = i;
        this.c = yk0Var;
    }

    public static vk0 d(uk0 uk0Var, yk0 yk0Var) {
        return new vk0(uk0Var, 2, yk0Var);
    }

    public static vk0 e(uk0 uk0Var) {
        return new vk0(uk0Var, 1);
    }

    public uk0 a() {
        return this.b;
    }

    public yk0 b() {
        return this.c;
    }

    public boolean c() {
        return this.a == 2;
    }

    public String toString() {
        return "DownloadChunkResult{code=" + this.a + ", error=" + this.c + '}';
    }

    public vk0(uk0 uk0Var, int i) {
        this(uk0Var, i, null);
    }
}
