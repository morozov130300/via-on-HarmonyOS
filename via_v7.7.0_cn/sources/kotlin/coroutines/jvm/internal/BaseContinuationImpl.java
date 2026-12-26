package kotlin.coroutines.jvm.internal;

import defpackage.ad0;
import defpackage.bd0;
import defpackage.bi1;
import defpackage.t20;
import defpackage.x70;
import java.io.Serializable;
import kotlin.Result;
import kotlin.coroutines.b;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class BaseContinuationImpl implements t20, x70, Serializable {
    private final t20 completion;

    public BaseContinuationImpl(t20 t20Var) {
        this.completion = t20Var;
    }

    public t20 create(t20 t20Var) {
        t20Var.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public x70 getCallerFrame() {
        t20 t20Var = this.completion;
        if (t20Var instanceof x70) {
            return (x70) t20Var;
        }
        return null;
    }

    public final t20 getCompletion() {
        return this.completion;
    }

    @Override // defpackage.t20
    public abstract /* synthetic */ b getContext();

    public StackTraceElement getStackTraceElement() {
        return ad0.d(this);
    }

    public abstract Object invokeSuspend(Object obj);

    @Override // defpackage.t20
    public final void resumeWith(Object obj) {
        t20 t20Var = this;
        while (true) {
            bd0.b(t20Var);
            BaseContinuationImpl baseContinuationImpl = (BaseContinuationImpl) t20Var;
            t20 t20Var2 = baseContinuationImpl.completion;
            t20Var2.getClass();
            try {
                Object objInvokeSuspend = baseContinuationImpl.invokeSuspend(obj);
                if (objInvokeSuspend == bi1.b()) {
                    return;
                } else {
                    obj = Result.m9constructorimpl(objInvokeSuspend);
                }
            } catch (Throwable th) {
                Result.a aVar = Result.Companion;
                obj = Result.m9constructorimpl(kotlin.b.a(th));
            }
            baseContinuationImpl.releaseIntercepted();
            if (!(t20Var2 instanceof BaseContinuationImpl)) {
                t20Var2.resumeWith(obj);
                return;
            }
            t20Var = t20Var2;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }

    public t20 create(Object obj, t20 t20Var) {
        t20Var.getClass();
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
