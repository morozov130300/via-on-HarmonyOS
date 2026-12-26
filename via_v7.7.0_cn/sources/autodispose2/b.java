package autodispose2;

import defpackage.ax1;
import defpackage.ex1;
import defpackage.iw1;
import defpackage.p00;
import defpackage.zw1;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class b extends iw1 implements ax1 {
    public final zw1 c;
    public final p00 e;

    public b(zw1 zw1Var, p00 p00Var) {
        this.c = zw1Var;
        this.e = p00Var;
    }

    @Override // defpackage.iw1
    public void H(ex1 ex1Var) {
        this.c.b(new AutoDisposingObserverImpl(this.e, ex1Var));
    }
}
