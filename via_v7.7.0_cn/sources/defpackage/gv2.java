package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Result;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.b;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class gv2 extends hv2 implements Iterator, t20 {
    public int c;
    public Object e;
    public Iterator m;
    public t20 n;

    @Override // defpackage.hv2
    public Object a(Object obj, t20 t20Var) {
        this.e = obj;
        this.c = 3;
        this.n = t20Var;
        Object objB = bi1.b();
        if (objB == bi1.b()) {
            bd0.c(t20Var);
        }
        return objB == bi1.b() ? objB : uh3.a;
    }

    public final Throwable b() {
        int i = this.c;
        if (i == 4) {
            return new NoSuchElementException();
        }
        if (i == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.c);
    }

    public final Object c() {
        if (hasNext()) {
            return next();
        }
        throw new NoSuchElementException();
    }

    public final void d(t20 t20Var) {
        this.n = t20Var;
    }

    @Override // defpackage.t20
    public b getContext() {
        return EmptyCoroutineContext.INSTANCE;
    }

    @Override // java.util.Iterator
    public boolean hasNext() throws Throwable {
        while (true) {
            int i = this.c;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2 || i == 3) {
                        return true;
                    }
                    if (i == 4) {
                        return false;
                    }
                    throw b();
                }
                Iterator it = this.m;
                it.getClass();
                if (it.hasNext()) {
                    this.c = 2;
                    return true;
                }
                this.m = null;
            }
            this.c = 5;
            t20 t20Var = this.n;
            t20Var.getClass();
            this.n = null;
            Result.a aVar = Result.Companion;
            t20Var.resumeWith(Result.m9constructorimpl(uh3.a));
        }
    }

    @Override // java.util.Iterator
    public Object next() throws Throwable {
        int i = this.c;
        if (i == 0 || i == 1) {
            return c();
        }
        if (i == 2) {
            this.c = 1;
            Iterator it = this.m;
            it.getClass();
            return it.next();
        }
        if (i != 3) {
            throw b();
        }
        this.c = 0;
        Object obj = this.e;
        this.e = null;
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // defpackage.t20
    public void resumeWith(Object obj) throws Throwable {
        kotlin.b.b(obj);
        this.c = 4;
    }
}
