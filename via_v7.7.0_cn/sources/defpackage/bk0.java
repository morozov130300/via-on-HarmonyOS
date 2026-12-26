package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class bk0 implements fv2 {
    public final fv2 a;
    public final y61 b;

    public bk0(fv2 fv2Var, y61 y61Var) {
        fv2Var.getClass();
        y61Var.getClass();
        this.a = fv2Var;
        this.b = y61Var;
    }

    @Override // defpackage.fv2
    public Iterator iterator() {
        return new ak0(this.a.iterator(), this.b);
    }
}
