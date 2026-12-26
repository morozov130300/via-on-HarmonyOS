package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ec3 {
    public g03 a;
    public long b;
    public int c;

    public ec3(g03 g03Var, long j, int i) {
        this.a = g03Var;
        this.b = j;
        this.c = i;
    }

    public int a() {
        return this.c;
    }

    public g03 b() {
        return this.a;
    }

    public boolean c() {
        return this.b > 0 && System.currentTimeMillis() > this.b;
    }

    public ec3(g03 g03Var) {
        this(g03Var, 0L, 0);
    }
}
