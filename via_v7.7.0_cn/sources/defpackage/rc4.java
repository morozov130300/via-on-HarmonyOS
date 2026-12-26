package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class rc4 implements ServiceConnection, qb.a, qb.b {
    public volatile boolean a;
    public volatile p24 b;
    public final /* synthetic */ tc4 c;

    public rc4(tc4 tc4Var) {
        this.c = tc4Var;
    }

    @Override // qb.a
    public final void a(int i) {
        c82.c("MeasurementServiceConnection.onConnectionSuspended");
        this.c.a.d().q().a("Service connection suspended");
        this.c.a.f().z(new pc4(this));
    }

    @Override // qb.b
    public final void b(ConnectionResult connectionResult) {
        c82.c("MeasurementServiceConnection.onConnectionFailed");
        w24 w24VarE = this.c.a.E();
        if (w24VarE != null) {
            w24VarE.w().b("Service connection failed", connectionResult);
        }
        synchronized (this) {
            this.a = false;
            this.b = null;
        }
        this.c.a.f().z(new qc4(this));
    }

    @Override // qb.a
    public final void c(Bundle bundle) {
        c82.c("MeasurementServiceConnection.onConnected");
        synchronized (this) {
            try {
                c82.h(this.b);
                this.c.a.f().z(new nc4(this, (f24) this.b.q()));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.b = null;
                this.a = false;
            }
        }
    }

    public final void e(Intent intent) {
        this.c.h();
        Context contextC = this.c.a.c();
        h20 h20VarB = h20.b();
        synchronized (this) {
            try {
                boolean z = this.a;
                tc4 tc4Var = this.c;
                if (z) {
                    tc4Var.a.d().v().a("Connection attempt already in progress");
                    return;
                }
                tc4Var.a.d().v().a("Using local app measurement service");
                this.a = true;
                h20VarB.a(contextC, intent, this.c.c, 129);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f() {
        this.c.h();
        Context contextC = this.c.a.c();
        synchronized (this) {
            try {
                if (this.a) {
                    this.c.a.d().v().a("Connection attempt already in progress");
                    return;
                }
                if (this.b != null && (this.b.w() || this.b.v())) {
                    this.c.a.d().v().a("Already awaiting connection attempt");
                    return;
                }
                this.b = new p24(contextC, Looper.getMainLooper(), this, this);
                this.c.a.d().v().a("Connecting to remote service");
                this.a = true;
                c82.h(this.b);
                this.b.a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g() {
        if (this.b != null && (this.b.v() || this.b.w())) {
            this.b.e();
        }
        this.b = null;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        c82.c("MeasurementServiceConnection.onServiceConnected");
        synchronized (this) {
            if (iBinder == null) {
                this.a = false;
                this.c.a.d().r().a("Service connected with null binder");
                return;
            }
            f24 c24Var = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    c24Var = iInterfaceQueryLocalInterface instanceof f24 ? (f24) iInterfaceQueryLocalInterface : new c24(iBinder);
                    this.c.a.d().v().a("Bound to IMeasurementService interface");
                } else {
                    this.c.a.d().r().b("Got binder with a wrong descriptor", interfaceDescriptor);
                }
            } catch (RemoteException unused) {
                this.c.a.d().r().a("Service connect failed to get IMeasurementService");
            }
            if (c24Var == null) {
                this.a = false;
                try {
                    h20.b().c(this.c.a.c(), this.c.c);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                this.c.a.f().z(new kc4(this, c24Var));
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        c82.c("MeasurementServiceConnection.onServiceDisconnected");
        this.c.a.d().q().a("Service disconnected");
        this.c.a.f().z(new mc4(this, componentName));
    }
}
