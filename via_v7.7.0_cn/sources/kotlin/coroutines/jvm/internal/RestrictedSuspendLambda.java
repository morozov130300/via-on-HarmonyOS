package kotlin.coroutines.jvm.internal;

import defpackage.eg2;
import defpackage.t20;
import defpackage.x71;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class RestrictedSuspendLambda extends RestrictedContinuationImpl implements x71 {
    private final int arity;

    public RestrictedSuspendLambda(int i, t20 t20Var) {
        super(t20Var);
        this.arity = i;
    }

    @Override // defpackage.x71
    public int getArity() {
        return this.arity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        String strD = eg2.d(this);
        strD.getClass();
        return strD;
    }

    public RestrictedSuspendLambda(int i) {
        this(i, null);
    }
}
