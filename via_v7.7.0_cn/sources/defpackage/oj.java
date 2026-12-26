package defpackage;

import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class oj implements nj {
    public final cj a;
    public final String b;
    public m22 c;

    public oj(cj cjVar, jo3 jo3Var) {
        this.a = cjVar;
        this.b = new File(jo3Var.b(jo3Var.d() + "bookmarks.html")).getName();
    }

    @Override // defpackage.nj
    public void a(List list, String str) {
        this.a.n(this.c, mi.b(list), this.b, str);
    }

    @Override // defpackage.nj
    public List b() {
        m22 m22VarP = this.a.p();
        this.c = m22VarP;
        return mi.f(m22VarP);
    }

    @Override // defpackage.nj
    public boolean c(String str) {
        return this.a.r(this.b, str);
    }
}
