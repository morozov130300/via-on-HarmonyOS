package kotlin.coroutines;

import defpackage.m71;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class EmptyCoroutineContext implements b, Serializable {
    public static final EmptyCoroutineContext INSTANCE = new EmptyCoroutineContext();
    private static final long serialVersionUID = 0;

    private final Object readResolve() {
        return INSTANCE;
    }

    public <R> R fold(R r, m71 m71Var) {
        m71Var.getClass();
        return r;
    }

    @Override // kotlin.coroutines.b
    public <E extends b.a> E get(b.InterfaceC0040b interfaceC0040b) {
        interfaceC0040b.getClass();
        return null;
    }

    public int hashCode() {
        return 0;
    }

    public b minusKey(b.InterfaceC0040b interfaceC0040b) {
        interfaceC0040b.getClass();
        return this;
    }

    public b plus(b bVar) {
        bVar.getClass();
        return bVar;
    }

    public String toString() {
        return "EmptyCoroutineContext";
    }
}
