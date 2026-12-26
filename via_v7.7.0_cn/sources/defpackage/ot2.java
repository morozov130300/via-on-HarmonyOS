package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ot2 {
    public int a;
    public String b;
    public int c;
    public int d;

    public ot2(int i, String str, int i2, int i3) {
        this.a = i;
        this.b = str;
        this.d = i2;
        this.c = i3;
    }

    public int a() {
        return this.c;
    }

    public String b() {
        return this.b;
    }

    public boolean c() {
        return this.c == 0;
    }

    public boolean d() {
        return this.c == this.d - 1;
    }

    public String toString() {
        return "SectionInfo{id=" + this.a + ", title='" + this.b + "', itemPosition=" + this.c + ", size=" + this.d + '}';
    }
}
