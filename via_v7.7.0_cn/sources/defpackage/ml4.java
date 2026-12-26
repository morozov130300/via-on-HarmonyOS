package defpackage;

import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ml4 {
    public final Object a = new Object();
    public Queue b;
    public boolean c;

    public final void a(gk4 gk4Var) {
        synchronized (this.a) {
            try {
                Queue arrayDeque = this.b;
                if (arrayDeque == null) {
                    arrayDeque = new ArrayDeque();
                    this.b = arrayDeque;
                }
                arrayDeque.add(gk4Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(xb3 xb3Var) {
        gk4 gk4Var;
        synchronized (this.a) {
            if (this.b != null && !this.c) {
                this.c = true;
                while (true) {
                    synchronized (this.a) {
                        try {
                            gk4Var = (gk4) this.b.poll();
                            if (gk4Var == null) {
                                this.c = false;
                                return;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    gk4Var.a(xb3Var);
                }
            }
        }
    }
}
