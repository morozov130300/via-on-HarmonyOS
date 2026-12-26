package defpackage;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class v10 implements wj0, yj0 {
    public s02 c;
    public volatile boolean e;

    @Override // defpackage.yj0
    public boolean a(wj0 wj0Var) {
        Objects.requireNonNull(wj0Var, "disposable is null");
        if (!this.e) {
            synchronized (this) {
                try {
                    if (!this.e) {
                        s02 s02Var = this.c;
                        if (s02Var == null) {
                            s02Var = new s02();
                            this.c = s02Var;
                        }
                        s02Var.a(wj0Var);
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
        Objects.requireNonNull(wj0Var, "disposable is null");
        if (this.e) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.e) {
                    return false;
                }
                s02 s02Var = this.c;
                if (s02Var != null && s02Var.e(wj0Var)) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(s02 s02Var) {
        if (s02Var == null) {
            return;
        }
        ArrayList arrayList = null;
        for (Object obj : s02Var.b()) {
            if (obj instanceof wj0) {
                try {
                    ((wj0) obj).dispose();
                } catch (Throwable th) {
                    hx0.b(th);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th);
                }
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
                s02 s02Var = this.c;
                this.c = null;
                d(s02Var);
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
