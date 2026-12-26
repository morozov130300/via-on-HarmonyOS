package defpackage;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.measurement.internal.zzlk;
import com.google.android.gms.measurement.internal.zzq;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class gb4 implements Runnable {
    public final /* synthetic */ String c;
    public final /* synthetic */ String e;
    public final /* synthetic */ zzq m;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ ay3 o;
    public final /* synthetic */ tc4 p;

    public gb4(tc4 tc4Var, String str, String str2, zzq zzqVar, boolean z, ay3 ay3Var) {
        this.p = tc4Var;
        this.c = str;
        this.e = str2;
        this.m = zzqVar;
        this.n = z;
        this.o = ay3Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Bundle bundle;
        RemoteException e;
        Bundle bundle2 = new Bundle();
        try {
            try {
                tc4 tc4Var = this.p;
                f24 f24Var = tc4Var.d;
                if (f24Var == null) {
                    tc4Var.a.d().r().c("Failed to get user properties; not connected to service", this.c, this.e);
                    this.p.a.N().G(this.o, bundle2);
                    return;
                }
                c82.h(this.m);
                List<zzlk> listM = f24Var.M(this.c, this.e, this.n, this.m);
                bundle = new Bundle();
                if (listM != null) {
                    for (zzlk zzlkVar : listM) {
                        String str = zzlkVar.o;
                        if (str != null) {
                            bundle.putString(zzlkVar.e, str);
                        } else {
                            Long l = zzlkVar.n;
                            if (l != null) {
                                bundle.putLong(zzlkVar.e, l.longValue());
                            } else {
                                Double d = zzlkVar.q;
                                if (d != null) {
                                    bundle.putDouble(zzlkVar.e, d.doubleValue());
                                }
                            }
                        }
                    }
                }
                try {
                    this.p.E();
                    this.p.a.N().G(this.o, bundle);
                } catch (RemoteException e2) {
                    e = e2;
                    this.p.a.d().r().c("Failed to get user properties; remote exception", this.c, e);
                    this.p.a.N().G(this.o, bundle);
                }
            } catch (Throwable th) {
                th = th;
                bundle2 = bundle;
                this.p.a.N().G(this.o, bundle2);
                throw th;
            }
        } catch (RemoteException e3) {
            bundle = bundle2;
            e = e3;
        } catch (Throwable th2) {
            th = th2;
            this.p.a.N().G(this.o, bundle2);
            throw th;
        }
    }
}
