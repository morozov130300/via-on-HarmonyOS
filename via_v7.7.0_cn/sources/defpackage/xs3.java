package defpackage;

import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class xs3 implements ts3 {
    public final Object a = new Object();
    public final int b;
    public final xm4 c;
    public int d;
    public int e;
    public int f;
    public Exception g;
    public boolean h;

    public xs3(int i, xm4 xm4Var) {
        this.b = i;
        this.c = xm4Var;
    }

    private final void a() {
        int i = this.d;
        int i2 = this.e;
        int i3 = i + i2 + this.f;
        int i4 = this.b;
        if (i3 == i4) {
            if (this.g == null) {
                boolean z = this.h;
                xm4 xm4Var = this.c;
                if (z) {
                    xm4Var.p();
                    return;
                } else {
                    xm4Var.o(null);
                    return;
                }
            }
            this.c.n(new ExecutionException(i2 + " out of " + i4 + " underlying tasks failed", this.g));
        }
    }

    @Override // defpackage.yy1
    public final void b() {
        synchronized (this.a) {
            this.f++;
            this.h = true;
            a();
        }
    }

    @Override // defpackage.fz1
    public final void c(Exception exc) {
        synchronized (this.a) {
            this.e++;
            this.g = exc;
            a();
        }
    }

    @Override // defpackage.nz1
    public final void onSuccess(Object obj) {
        synchronized (this.a) {
            this.d++;
            a();
        }
    }
}
