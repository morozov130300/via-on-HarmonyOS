package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class fc3 extends qu1 {
    public String f;

    public fc3(String str) {
        this.f = str;
    }

    @Override // defpackage.qu1
    public void a(vn3 vn3Var) {
        vn3Var.k(this);
    }

    @Override // defpackage.qu1
    public String k() {
        return "literal=" + this.f;
    }

    public String m() {
        return this.f;
    }

    public void n(String str) {
        this.f = str;
    }
}
