package defpackage;

import androidx.lifecycle.LiveData;
import java.util.Objects;
import java.util.concurrent.Callable;
import mark.via.common.rx.AutoDisposeViewModel;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class cu2 extends AutoDisposeViewModel {
    public final cj f;
    public final wt1 g = new wt1();
    public String h;

    public cu2(cj cjVar) {
        this.f = cjVar;
    }

    public LiveData m() {
        return this.g;
    }

    public String n() {
        return this.h;
    }

    public void o(final String str) {
        this.h = str;
        c03 c03Var = (c03) nz2.k(new Callable() { // from class: bu2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ri.b(this.c.f.j(), str);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.c(this));
        wt1 wt1Var = this.g;
        Objects.requireNonNull(wt1Var);
        c03Var.a(new gq0(wt1Var), new qx2());
    }

    public void p(String str) {
        this.h = str;
    }
}
