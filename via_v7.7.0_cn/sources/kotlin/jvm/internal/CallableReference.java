package kotlin.jvm.internal;

import defpackage.bk1;
import defpackage.dk1;
import defpackage.eg2;
import defpackage.fk1;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
import kotlin.jvm.KotlinReflectionNotSupportedError;
import kotlin.reflect.KVisibility;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class CallableReference implements bk1, Serializable {
    public static final Object NO_RECEIVER = NoReceiver.c;
    public transient bk1 c;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private final String signature;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class NoReceiver implements Serializable {
        public static final NoReceiver c = new NoReceiver();

        private Object readResolve() {
            return c;
        }
    }

    public CallableReference(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // defpackage.bk1
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // defpackage.bk1
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public bk1 compute() {
        bk1 bk1Var = this.c;
        if (bk1Var != null) {
            return bk1Var;
        }
        bk1 bk1VarComputeReflected = computeReflected();
        this.c = bk1VarComputeReflected;
        return bk1VarComputeReflected;
    }

    public abstract bk1 computeReflected();

    @Override // defpackage.ak1
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public dk1 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? eg2.c(cls) : eg2.b(cls);
    }

    @Override // defpackage.bk1
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public bk1 getReflected() {
        bk1 bk1VarCompute = compute();
        if (bk1VarCompute != this) {
            return bk1VarCompute;
        }
        throw new KotlinReflectionNotSupportedError();
    }

    @Override // defpackage.bk1
    public fk1 getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // defpackage.bk1
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // defpackage.bk1
    public KVisibility getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // defpackage.bk1
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // defpackage.bk1
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // defpackage.bk1
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // defpackage.bk1
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public CallableReference(Object obj) {
        this(obj, null, null, null, false);
    }

    public CallableReference() {
        this(NO_RECEIVER);
    }
}
