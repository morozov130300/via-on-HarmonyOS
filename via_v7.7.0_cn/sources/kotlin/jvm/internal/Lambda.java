package kotlin.jvm.internal;

import defpackage.eg2;
import defpackage.x71;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class Lambda<R> implements x71, Serializable {
    private final int arity;

    public Lambda(int i) {
        this.arity = i;
    }

    @Override // defpackage.x71
    public int getArity() {
        return this.arity;
    }

    public String toString() {
        String strE = eg2.e(this);
        strE.getClass();
        return strE;
    }
}
