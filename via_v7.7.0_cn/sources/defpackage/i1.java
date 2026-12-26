package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class i1 {
    public int a;
    public String b;
    public int c;

    public i1(int i, String str, int i2) {
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    public int a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public int c() {
        return this.c;
    }

    public String toString() {
        return "ActionItem{id=" + this.a + ", title=" + this.b + ", type=" + this.c + '}';
    }

    public i1(int i, String str) {
        this(i, str, 0);
    }
}
