package kotlin.jvm.internal;

import defpackage.ai1;
import defpackage.bk1;
import defpackage.eg2;
import defpackage.ek1;
import defpackage.x71;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class FunctionReference extends CallableReference implements x71, ek1 {
    private final int arity;
    private final int flags;

    public FunctionReference(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = i2 >> 1;
    }

    @Override // kotlin.jvm.internal.CallableReference
    public bk1 computeReflected() {
        return eg2.a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof FunctionReference) {
            FunctionReference functionReference = (FunctionReference) obj;
            return getName().equals(functionReference.getName()) && getSignature().equals(functionReference.getSignature()) && this.flags == functionReference.flags && this.arity == functionReference.arity && ai1.a(getBoundReceiver(), functionReference.getBoundReceiver()) && ai1.a(getOwner(), functionReference.getOwner());
        }
        if (obj instanceof ek1) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // defpackage.x71
    public int getArity() {
        return this.arity;
    }

    @Override // kotlin.jvm.internal.CallableReference
    public ek1 getReflected() {
        return (ek1) super.getReflected();
    }

    public int hashCode() {
        return (((getOwner() == null ? 0 : getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    @Override // defpackage.ek1
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // defpackage.ek1
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // defpackage.ek1
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // defpackage.ek1
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // kotlin.jvm.internal.CallableReference, defpackage.bk1
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        bk1 bk1VarCompute = compute();
        if (bk1VarCompute != this) {
            return bk1VarCompute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }

    public FunctionReference(int i, Object obj) {
        this(i, obj, null, null, null, 0);
    }

    public FunctionReference(int i) {
        this(i, CallableReference.NO_RECEIVER, null, null, null, 0);
    }
}
