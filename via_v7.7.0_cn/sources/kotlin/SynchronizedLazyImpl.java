package kotlin;

import defpackage.eh3;
import defpackage.sk1;
import defpackage.w61;
import defpackage.xe0;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
final class SynchronizedLazyImpl<T> implements sk1, Serializable {
    private volatile Object _value;
    private w61 initializer;
    private final Object lock;

    public SynchronizedLazyImpl(w61 w61Var, Object obj) {
        w61Var.getClass();
        this.initializer = w61Var;
        this._value = eh3.a;
        this.lock = obj == null ? this : obj;
    }

    private final Object writeReplace() {
        return new InitializedLazyImpl(getValue());
    }

    @Override // defpackage.sk1
    public T getValue() {
        T t;
        T t2 = (T) this._value;
        eh3 eh3Var = eh3.a;
        if (t2 != eh3Var) {
            return t2;
        }
        synchronized (this.lock) {
            t = (T) this._value;
            if (t == eh3Var) {
                w61 w61Var = this.initializer;
                w61Var.getClass();
                t = (T) w61Var.invoke();
                this._value = t;
                this.initializer = null;
            }
        }
        return t;
    }

    public boolean isInitialized() {
        return this._value != eh3.a;
    }

    public String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }

    public /* synthetic */ SynchronizedLazyImpl(w61 w61Var, Object obj, int i, xe0 xe0Var) {
        this(w61Var, (i & 2) != 0 ? null : obj);
    }
}
