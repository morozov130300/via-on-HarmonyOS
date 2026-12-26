package defpackage;

import android.os.RemoteException;
import com.google.android.gms.measurement.internal.zzha;
import com.google.android.gms.measurement.internal.zzq;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class lb4 implements Runnable {
    public final /* synthetic */ AtomicReference c;
    public final /* synthetic */ zzq e;
    public final /* synthetic */ tc4 m;

    public lb4(tc4 tc4Var, AtomicReference atomicReference, zzq zzqVar) {
        this.m = tc4Var;
        this.c = atomicReference;
        this.e = zzqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        synchronized (this.c) {
            try {
                try {
                    boolean zJ = this.m.a.F().q().j(zzha.ANALYTICS_STORAGE);
                    tc4 tc4Var = this.m;
                    if (zJ) {
                        f24 f24Var = tc4Var.d;
                        if (f24Var != null) {
                            c82.h(this.e);
                            this.c.set(f24Var.o(this.e));
                            String str = (String) this.c.get();
                            if (str != null) {
                                this.m.a.I().C(str);
                                this.m.a.F().g.b(str);
                            }
                            this.m.E();
                            atomicReference = this.c;
                            atomicReference.notify();
                            return;
                        }
                        tc4Var.a.d().r().a("Failed to get app instance id");
                        atomicReference2 = this.c;
                    } else {
                        tc4Var.a.d().x().a("Analytics storage consent denied; will not get app instance id");
                        this.m.a.I().C(null);
                        this.m.a.F().g.b(null);
                        this.c.set(null);
                        atomicReference2 = this.c;
                    }
                    atomicReference2.notify();
                } catch (RemoteException e) {
                    this.m.a.d().r().b("Failed to get app instance id", e);
                    atomicReference = this.c;
                }
            } catch (Throwable th) {
                this.c.notify();
                throw th;
            }
        }
    }
}
