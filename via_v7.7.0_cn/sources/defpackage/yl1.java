package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class yl1 extends qu1 {
    public String f;
    public String g;

    public yl1(String str, String str2) {
        this.f = str;
        this.g = str2;
    }

    @Override // defpackage.qu1
    public void a(vn3 vn3Var) {
        vn3Var.x(this);
    }

    @Override // defpackage.qu1
    public String k() {
        return "destination=" + this.f + ", title=" + this.g;
    }

    public String m() {
        return this.f;
    }
}
