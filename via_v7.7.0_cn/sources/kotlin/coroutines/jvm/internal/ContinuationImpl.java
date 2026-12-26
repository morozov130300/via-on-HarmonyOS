package kotlin.coroutines.jvm.internal;

import defpackage.r00;
import defpackage.t20;
import kotlin.coroutines.a;
import kotlin.coroutines.b;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ContinuationImpl extends BaseContinuationImpl {
    private final b _context;
    public transient t20 c;

    public ContinuationImpl(t20 t20Var) {
        this(t20Var, t20Var != null ? t20Var.getContext() : null);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl, defpackage.t20
    public b getContext() {
        b bVar = this._context;
        bVar.getClass();
        return bVar;
    }

    public final t20 intercepted() {
        t20 t20Var = this.c;
        if (t20Var != null) {
            return t20Var;
        }
        getContext().get(a.b);
        this.c = this;
        return this;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public void releaseIntercepted() {
        t20 t20Var = this.c;
        if (t20Var == null || t20Var == this) {
            this.c = r00.c;
        } else {
            getContext().get(a.b);
            throw null;
        }
    }

    public ContinuationImpl(t20 t20Var, b bVar) {
        super(t20Var);
        this._context = bVar;
    }
}
