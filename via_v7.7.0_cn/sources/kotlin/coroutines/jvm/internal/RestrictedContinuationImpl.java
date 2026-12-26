package kotlin.coroutines.jvm.internal;

import defpackage.py1;
import defpackage.t20;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.b;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class RestrictedContinuationImpl extends BaseContinuationImpl {
    public RestrictedContinuationImpl(t20 t20Var) {
        super(t20Var);
        if (t20Var == null || t20Var.getContext() == EmptyCoroutineContext.INSTANCE) {
            return;
        }
        py1.a("Coroutines with restricted suspension must have EmptyCoroutineContext");
        throw null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl, defpackage.t20
    public b getContext() {
        return EmptyCoroutineContext.INSTANCE;
    }
}
