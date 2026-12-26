package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Pair;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.measurement.internal.zzac;
import com.google.android.gms.measurement.internal.zzau;
import com.google.android.gms.measurement.internal.zzlk;
import com.google.android.gms.measurement.internal.zzq;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class tc4 extends l34 {
    public final rc4 c;
    public f24 d;
    public volatile Boolean e;
    public final st3 f;
    public final be4 g;
    public final List h;
    public final st3 i;

    public tc4(p54 p54Var) {
        super(p54Var);
        this.h = new ArrayList();
        this.g = new be4(p54Var.a());
        this.c = new rc4(this);
        this.f = new sb4(this, p54Var);
        this.i = new vb4(this, p54Var);
    }

    public static /* bridge */ /* synthetic */ void M(tc4 tc4Var, ComponentName componentName) {
        tc4Var.h();
        if (tc4Var.d != null) {
            tc4Var.d = null;
            tc4Var.a.d().v().b("Disconnected from device MeasurementService", componentName);
            tc4Var.h();
            tc4Var.P();
        }
    }

    public final boolean A() {
        h();
        i();
        return !B() || this.a.N().q0() >= ((Integer) a24.j0.a(null)).intValue();
    }

    public final boolean B() {
        h();
        i();
        if (this.e == null) {
            h();
            i();
            b44 b44VarF = this.a.F();
            b44VarF.h();
            boolean z = false;
            Boolean boolValueOf = !b44VarF.o().contains("use_service") ? null : Boolean.valueOf(b44VarF.o().getBoolean("use_service", false));
            boolean z2 = true;
            if (boolValueOf == null || !boolValueOf.booleanValue()) {
                this.a.b();
                if (this.a.B().o() == 1) {
                    z = true;
                } else {
                    this.a.d().v().a("Checking service availability");
                    int iR0 = this.a.N().r0(12451000);
                    if (iR0 == 0) {
                        this.a.d().v().a("Service available");
                    } else if (iR0 != 1) {
                        if (iR0 == 2) {
                            this.a.d().q().a("Service container out of date");
                            if (this.a.N().q0() >= 17443) {
                                z = boolValueOf == null;
                            }
                        } else if (iR0 == 3) {
                            this.a.d().w().a("Service disabled");
                        } else if (iR0 != 9) {
                            p54 p54Var = this.a;
                            if (iR0 != 18) {
                                p54Var.d().w().b("Unexpected service status", Integer.valueOf(iR0));
                            } else {
                                p54Var.d().w().a("Service updating");
                            }
                        } else {
                            this.a.d().w().a("Service invalid");
                        }
                        z2 = false;
                    } else {
                        this.a.d().v().a("Service missing");
                    }
                    z = true;
                }
                if (!z && this.a.z().G()) {
                    this.a.d().r().a("No way to upload. Consider using the full version of Analytics");
                } else if (z2) {
                    b44 b44VarF2 = this.a.F();
                    b44VarF2.h();
                    SharedPreferences.Editor editorEdit = b44VarF2.o().edit();
                    editorEdit.putBoolean("use_service", z);
                    editorEdit.apply();
                }
                z2 = z;
            }
            this.e = Boolean.valueOf(z2);
        }
        return this.e.booleanValue();
    }

    public final zzq C(boolean z) {
        Pair pairA;
        this.a.b();
        h24 h24VarB = this.a.B();
        String str = null;
        if (z) {
            w24 w24VarD = this.a.d();
            if (w24VarD.a.F().d != null && (pairA = w24VarD.a.F().d.a()) != null && pairA != b44.y) {
                str = String.valueOf(pairA.second) + ":" + ((String) pairA.first);
            }
        }
        return h24VarB.q(str);
    }

    public final void D() {
        h();
        this.a.d().v().b("Processing queued up service tasks", Integer.valueOf(this.h.size()));
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            try {
                ((Runnable) it.next()).run();
            } catch (RuntimeException e) {
                this.a.d().r().b("Task exception while flushing queue", e);
            }
        }
        this.h.clear();
        this.i.b();
    }

    public final void E() {
        h();
        this.g.b();
        st3 st3Var = this.f;
        this.a.z();
        st3Var.d(((Long) a24.L.a(null)).longValue());
    }

    public final void F(Runnable runnable) {
        h();
        if (z()) {
            runnable.run();
            return;
        }
        long size = this.h.size();
        this.a.z();
        if (size >= 1000) {
            this.a.d().r().a("Discarding data. Max runnable queue size reached");
            return;
        }
        this.h.add(runnable);
        this.i.d(60000L);
        P();
    }

    public final boolean G() {
        this.a.b();
        return true;
    }

    public final Boolean J() {
        return this.e;
    }

    public final void O() {
        h();
        i();
        zzq zzqVarC = C(true);
        this.a.C().r();
        F(new nb4(this, zzqVarC));
    }

    public final void P() {
        h();
        i();
        if (z()) {
            return;
        }
        if (B()) {
            this.c.f();
            return;
        }
        if (this.a.z().G()) {
            return;
        }
        this.a.b();
        List<ResolveInfo> listQueryIntentServices = this.a.c().getPackageManager().queryIntentServices(new Intent().setClassName(this.a.c(), "com.google.android.gms.measurement.AppMeasurementService"), 65536);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            this.a.d().r().a("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            return;
        }
        Intent intent = new Intent("com.google.android.gms.measurement.START");
        Context contextC = this.a.c();
        this.a.b();
        intent.setComponent(new ComponentName(contextC, "com.google.android.gms.measurement.AppMeasurementService"));
        this.c.e(intent);
    }

    public final void Q() {
        h();
        i();
        this.c.g();
        try {
            h20.b().c(this.a.c(), this.c);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.d = null;
    }

    public final void R(ay3 ay3Var) {
        h();
        i();
        F(new mb4(this, C(false), ay3Var));
    }

    public final void S(AtomicReference atomicReference) {
        h();
        i();
        F(new lb4(this, atomicReference, C(false)));
    }

    public final void T(ay3 ay3Var, String str, String str2) {
        h();
        i();
        F(new gc4(this, str, str2, C(false), ay3Var));
    }

    public final void U(AtomicReference atomicReference, String str, String str2, String str3) {
        h();
        i();
        F(new ec4(this, atomicReference, null, str2, str3, C(false)));
    }

    public final void V(ay3 ay3Var, String str, String str2, boolean z) {
        h();
        i();
        F(new gb4(this, str, str2, C(false), z, ay3Var));
    }

    public final void W(AtomicReference atomicReference, String str, String str2, String str3, boolean z) {
        h();
        i();
        F(new ic4(this, atomicReference, null, str2, str3, C(false), z));
    }

    @Override // defpackage.l34
    public final boolean n() {
        return false;
    }

    public final void o(zzau zzauVar, String str) {
        c82.h(zzauVar);
        h();
        i();
        G();
        F(new bc4(this, true, C(true), this.a.C().v(zzauVar), zzauVar, str));
    }

    public final void p(ay3 ay3Var, zzau zzauVar, String str) {
        h();
        i();
        if (this.a.N().r0(12451000) == 0) {
            F(new ub4(this, zzauVar, str, ay3Var));
        } else {
            this.a.d().w().a("Not bundling data. Service unavailable or out of date");
            this.a.N().H(ay3Var, new byte[0]);
        }
    }

    public final void q() {
        h();
        i();
        zzq zzqVarC = C(false);
        G();
        this.a.C().q();
        F(new jb4(this, zzqVarC));
    }

    public final void r(f24 f24Var, AbstractSafeParcelable abstractSafeParcelable, zzq zzqVar) {
        int size;
        h();
        i();
        G();
        this.a.z();
        int i = 0;
        int i2 = 100;
        while (i < 1001 && i2 == 100) {
            ArrayList arrayList = new ArrayList();
            List listP = this.a.C().p(100);
            if (listP != null) {
                arrayList.addAll(listP);
                size = listP.size();
            } else {
                size = 0;
            }
            if (abstractSafeParcelable != null && size < 100) {
                arrayList.add(abstractSafeParcelable);
            }
            int size2 = arrayList.size();
            for (int i3 = 0; i3 < size2; i3++) {
                AbstractSafeParcelable abstractSafeParcelable2 = (AbstractSafeParcelable) arrayList.get(i3);
                if (abstractSafeParcelable2 instanceof zzau) {
                    try {
                        f24Var.q((zzau) abstractSafeParcelable2, zzqVar);
                    } catch (RemoteException e) {
                        this.a.d().r().b("Failed to send event to the service", e);
                    }
                } else if (abstractSafeParcelable2 instanceof zzlk) {
                    try {
                        f24Var.T((zzlk) abstractSafeParcelable2, zzqVar);
                    } catch (RemoteException e2) {
                        this.a.d().r().b("Failed to send user property to the service", e2);
                    }
                } else if (abstractSafeParcelable2 instanceof zzac) {
                    try {
                        f24Var.P((zzac) abstractSafeParcelable2, zzqVar);
                    } catch (RemoteException e3) {
                        this.a.d().r().b("Failed to send conditional user property to the service", e3);
                    }
                } else {
                    this.a.d().r().a("Discarding data. Unrecognized parcel type.");
                }
            }
            i++;
            i2 = size;
        }
    }

    public final void s(zzac zzacVar) {
        c82.h(zzacVar);
        h();
        i();
        this.a.b();
        F(new dc4(this, true, C(true), this.a.C().u(zzacVar), new zzac(zzacVar), zzacVar));
    }

    public final void t(boolean z) {
        h();
        i();
        if (z) {
            G();
            this.a.C().q();
        }
        if (A()) {
            F(new zb4(this, C(false)));
        }
    }

    public final void u(oa4 oa4Var) {
        h();
        i();
        F(new ob4(this, oa4Var));
    }

    public final void v(Bundle bundle) {
        h();
        i();
        F(new qb4(this, C(false), bundle));
    }

    public final void w() {
        h();
        i();
        F(new xb4(this, C(true)));
    }

    public final void x(f24 f24Var) {
        h();
        c82.h(f24Var);
        this.d = f24Var;
        E();
        D();
    }

    public final void y(zzlk zzlkVar) {
        h();
        i();
        G();
        F(new hb4(this, C(true), this.a.C().w(zzlkVar), zzlkVar));
    }

    public final boolean z() {
        h();
        i();
        return this.d != null;
    }
}
