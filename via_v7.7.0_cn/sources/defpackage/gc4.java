package defpackage;

import android.os.RemoteException;
import com.google.android.gms.measurement.internal.zzq;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class gc4 implements Runnable {
    public final /* synthetic */ String c;
    public final /* synthetic */ String e;
    public final /* synthetic */ zzq m;
    public final /* synthetic */ ay3 n;
    public final /* synthetic */ tc4 o;

    public gc4(tc4 tc4Var, String str, String str2, zzq zzqVar, ay3 ay3Var) {
        this.o = tc4Var;
        this.c = str;
        this.e = str2;
        this.m = zzqVar;
        this.n = ay3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p54 p54Var;
        ArrayList arrayList = new ArrayList();
        try {
            try {
                tc4 tc4Var = this.o;
                f24 f24Var = tc4Var.d;
                if (f24Var == null) {
                    tc4Var.a.d().r().c("Failed to get conditional properties; not connected to service", this.c, this.e);
                    p54Var = this.o.a;
                } else {
                    c82.h(this.m);
                    arrayList = sf4.v(f24Var.D(this.c, this.e, this.m));
                    this.o.E();
                    p54Var = this.o.a;
                }
            } catch (RemoteException e) {
                this.o.a.d().r().d("Failed to get conditional properties; remote exception", this.c, this.e, e);
                p54Var = this.o.a;
            }
            sf4 sf4VarN = p54Var.N();
        } finally {
            this.o.a.N().F(this.n, arrayList);
        }
    }
}
