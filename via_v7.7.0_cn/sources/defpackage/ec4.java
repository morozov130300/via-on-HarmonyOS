package defpackage;

import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.measurement.internal.zzq;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ec4 implements Runnable {
    public final /* synthetic */ AtomicReference c;
    public final /* synthetic */ String e;
    public final /* synthetic */ String m;
    public final /* synthetic */ zzq n;
    public final /* synthetic */ tc4 o;

    public ec4(tc4 tc4Var, AtomicReference atomicReference, String str, String str2, String str3, zzq zzqVar) {
        this.o = tc4Var;
        this.c = atomicReference;
        this.e = str2;
        this.m = str3;
        this.n = zzqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        synchronized (this.c) {
            try {
                try {
                    tc4 tc4Var = this.o;
                    f24 f24Var = tc4Var.d;
                    if (f24Var == null) {
                        tc4Var.a.d().r().d("(legacy) Failed to get conditional properties; not connected to service", null, this.e, this.m);
                        this.c.set(Collections.EMPTY_LIST);
                        this.c.notify();
                        return;
                    }
                    if (TextUtils.isEmpty(null)) {
                        c82.h(this.n);
                        this.c.set(f24Var.D(this.e, this.m, this.n));
                    } else {
                        this.c.set(f24Var.r(null, this.e, this.m));
                    }
                    this.o.E();
                    atomicReference = this.c;
                    atomicReference.notify();
                } catch (RemoteException e) {
                    this.o.a.d().r().d("(legacy) Failed to get conditional properties; remote exception", null, this.e, e);
                    this.c.set(Collections.EMPTY_LIST);
                    atomicReference = this.c;
                }
            } catch (Throwable th) {
                this.c.notify();
                throw th;
            }
        }
    }
}
