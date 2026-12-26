package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class zd extends yd {
    public final rd[] a;
    public int b = -1;
    public int c = -1;
    public boolean d = false;

    public zd(rd... rdVarArr) {
        this.a = rdVarArr;
    }

    @Override // defpackage.yd
    public yd a(int i) {
        this.c = i;
        return this;
    }

    @Override // defpackage.yd
    public yd b(int i) {
        this.b = i;
        return this;
    }

    @Override // defpackage.yd
    public yd e() {
        this.d = true;
        return this;
    }

    public rd[] f() {
        return this.a;
    }

    public int g() {
        return this.c;
    }

    public int h() {
        return this.b;
    }

    public boolean i() {
        return this.d;
    }
}
