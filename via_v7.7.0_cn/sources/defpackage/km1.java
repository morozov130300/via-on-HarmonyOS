package defpackage;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class km1 implements wj0, yj0 {
    public List c;
    public volatile boolean e;

    @Override // defpackage.yj0
    public boolean a(wj0 wj0Var) {
        Objects.requireNonNull(wj0Var, "d is null");
        if (!this.e) {
            synchronized (this) {
                try {
                    if (!this.e) {
                        List linkedList = this.c;
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                            this.c = linkedList;
                        }
                        linkedList.add(wj0Var);
                        return true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        wj0Var.dispose();
        return false;
    }

    @Override // defpackage.yj0
    public boolean b(wj0 wj0Var) {
        if (!c(wj0Var)) {
            return false;
        }
        wj0Var.dispose();
        return true;
    }

    @Override // defpackage.yj0
    public boolean c(wj0 wj0Var) {
        Objects.requireNonNull(wj0Var, "Disposable item is null");
        if (this.e) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.e) {
                    return false;
                }
                List list = this.c;
                if (list != null && list.remove(wj0Var)) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(List list) {
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        ArrayList arrayList = null;
        while (it.hasNext()) {
            try {
                ((wj0) it.next()).dispose();
            } catch (Throwable th) {
                hx0.b(th);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(th);
            }
        }
        if (arrayList != null) {
            if (arrayList.size() != 1) {
                throw new CompositeException(arrayList);
            }
            throw ExceptionHelper.f((Throwable) arrayList.get(0));
        }
    }

    @Override // defpackage.wj0
    public void dispose() {
        if (this.e) {
            return;
        }
        synchronized (this) {
            try {
                if (this.e) {
                    return;
                }
                this.e = true;
                List list = this.c;
                this.c = null;
                d(list);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.wj0
    public boolean isDisposed() {
        return this.e;
    }
}
