package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class jv0 extends vh1 implements xh1 {
    public final String m;

    public jv0(int i, int i2, String str) {
        super(i, i2);
        this.m = str;
    }

    public String a() {
        return this.m;
    }

    @Override // defpackage.vh1
    public String toString() {
        return super.toString() + "=" + this.m;
    }
}
