package defpackage;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzd;
import com.google.android.gms.measurement.internal.zzac;
import com.google.android.gms.measurement.internal.zzas;
import com.google.android.gms.measurement.internal.zzau;
import com.google.android.gms.measurement.internal.zzlk;
import com.google.android.gms.measurement.internal.zzq;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class r64 extends e24 {
    public final if4 d;
    public Boolean e;
    public String f;

    public r64(if4 if4Var, String str) {
        c82.h(if4Var);
        this.d = if4Var;
        this.f = null;
    }

    @Override // defpackage.f24
    public final void C(zzq zzqVar) {
        d0(zzqVar, false);
        c0(new o64(this, zzqVar));
    }

    @Override // defpackage.f24
    public final List D(String str, String str2, zzq zzqVar) {
        d0(zzqVar, false);
        String str3 = zzqVar.c;
        c82.h(str3);
        try {
            return (List) this.d.f().s(new y54(this, str3, str, str2)).get();
        } catch (InterruptedException | ExecutionException e) {
            this.d.d().r().b("Failed to get conditional user properties", e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // defpackage.f24
    public final void G(long j, String str, String str2, String str3) {
        c0(new p64(this, str2, str3, str, j));
    }

    @Override // defpackage.f24
    public final void L(zzq zzqVar) {
        c82.d(zzqVar.c);
        c82.h(zzqVar.F);
        e64 e64Var = new e64(this, zzqVar);
        c82.h(e64Var);
        if (this.d.f().C()) {
            e64Var.run();
        } else {
            this.d.f().A(e64Var);
        }
    }

    @Override // defpackage.f24
    public final List M(String str, String str2, boolean z, zzq zzqVar) {
        d0(zzqVar, false);
        String str3 = zzqVar.c;
        c82.h(str3);
        try {
            List<pf4> list = (List) this.d.f().s(new v54(this, str3, str, str2)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (pf4 pf4Var : list) {
                if (z || !sf4.Y(pf4Var.c)) {
                    arrayList.add(new zzlk(pf4Var));
                }
            }
            return arrayList;
        } catch (InterruptedException e) {
            e = e;
            this.d.d().r().c("Failed to query user properties. appId", w24.z(zzqVar.c), e);
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e2) {
            e = e2;
            this.d.d().r().c("Failed to query user properties. appId", w24.z(zzqVar.c), e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // defpackage.f24
    public final void O(zzq zzqVar) {
        c82.d(zzqVar.c);
        e0(zzqVar.c, false);
        c0(new b64(this, zzqVar));
    }

    @Override // defpackage.f24
    public final void P(zzac zzacVar, zzq zzqVar) {
        c82.h(zzacVar);
        c82.h(zzacVar.m);
        d0(zzqVar, false);
        zzac zzacVar2 = new zzac(zzacVar);
        zzacVar2.c = zzqVar.c;
        c0(new s54(this, zzacVar2, zzqVar));
    }

    @Override // defpackage.f24
    public final byte[] S(zzau zzauVar, String str) {
        c82.d(str);
        c82.h(zzauVar);
        e0(str, true);
        this.d.d().q().b("Log and bundle. event", this.d.W().d(zzauVar.c));
        long jC = this.d.a().c() / 1000000;
        try {
            byte[] bArr = (byte[]) this.d.f().t(new j64(this, zzauVar, str)).get();
            if (bArr == null) {
                this.d.d().r().b("Log and bundle returned null. appId", w24.z(str));
                bArr = new byte[0];
            }
            this.d.d().q().d("Log and bundle processed. event, size, time_ms", this.d.W().d(zzauVar.c), Integer.valueOf(bArr.length), Long.valueOf((this.d.a().c() / 1000000) - jC));
            return bArr;
        } catch (InterruptedException e) {
            e = e;
            this.d.d().r().d("Failed to log and bundle. appId, event, error", w24.z(str), this.d.W().d(zzauVar.c), e);
            return null;
        } catch (ExecutionException e2) {
            e = e2;
            this.d.d().r().d("Failed to log and bundle. appId, event, error", w24.z(str), this.d.W().d(zzauVar.c), e);
            return null;
        }
    }

    @Override // defpackage.f24
    public final void T(zzlk zzlkVar, zzq zzqVar) {
        c82.h(zzlkVar);
        d0(zzqVar, false);
        c0(new l64(this, zzlkVar, zzqVar));
    }

    public final void X(zzau zzauVar, zzq zzqVar) {
        this.d.e();
        this.d.j(zzauVar, zzqVar);
    }

    public final zzau Y(zzau zzauVar, zzq zzqVar) {
        zzas zzasVar;
        if ("_cmp".equals(zzauVar.c) && (zzasVar = zzauVar.e) != null && zzasVar.c() != 0) {
            String strO = zzauVar.e.o("_cis");
            if ("referrer broadcast".equals(strO) || "referrer API".equals(strO)) {
                this.d.d().u().b("Event has been filtered ", zzauVar.toString());
                return new zzau("_cmpx", zzauVar.e, zzauVar.m, zzauVar.n);
            }
        }
        return zzauVar;
    }

    public final void a0(zzau zzauVar, zzq zzqVar) {
        if (!this.d.Z().C(zzqVar.c)) {
            X(zzauVar, zzqVar);
            return;
        }
        this.d.d().v().b("EES config found for", zzqVar.c);
        v44 v44VarZ = this.d.Z();
        String str = zzqVar.c;
        kx3 kx3Var = TextUtils.isEmpty(str) ? null : (kx3) v44VarZ.j.d(str);
        if4 if4Var = this.d;
        if (kx3Var == null) {
            if4Var.d().v().b("EES not loaded for", zzqVar.c);
            X(zzauVar, zzqVar);
            return;
        }
        try {
            Map mapK = if4Var.g0().K(zzauVar.e.g(), true);
            String strA = k74.a(zzauVar.c);
            if (strA == null) {
                strA = zzauVar.c;
            }
            if (kx3Var.e(new gs3(strA, zzauVar.n, mapK))) {
                if (kx3Var.g()) {
                    this.d.d().v().b("EES edited event", zzauVar.c);
                    X(this.d.g0().C(kx3Var.a().b()), zzqVar);
                } else {
                    X(zzauVar, zzqVar);
                }
                if (kx3Var.f()) {
                    for (gs3 gs3Var : kx3Var.a().c()) {
                        this.d.d().v().b("EES logging created event", gs3Var.d());
                        X(this.d.g0().C(gs3Var), zzqVar);
                    }
                    return;
                }
                return;
            }
        } catch (zzd unused) {
            this.d.d().r().c("EES error. appId, eventName", zzqVar.e, zzauVar.c);
        }
        this.d.d().v().b("EES was not applied to event", zzauVar.c);
        X(zzauVar, zzqVar);
    }

    public final /* synthetic */ void b0(String str, Bundle bundle) {
        mt3 mt3VarV = this.d.V();
        mt3VarV.h();
        mt3VarV.i();
        byte[] bArrJ = mt3VarV.b.g0().D(new wt3(mt3VarV.a, "", str, "dep", 0L, 0L, bundle)).j();
        mt3VarV.a.d().v().c("Saving default event parameters, appId, data size", mt3VarV.a.D().d(str), Integer.valueOf(bArrJ.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("parameters", bArrJ);
        try {
            if (mt3VarV.P().insertWithOnConflict("default_event_params", null, contentValues, 5) == -1) {
                mt3VarV.a.d().r().b("Failed to insert default event parameters (got -1). appId", w24.z(str));
            }
        } catch (SQLiteException e) {
            mt3VarV.a.d().r().c("Error storing default event parameters. appId", w24.z(str), e);
        }
    }

    public final void c0(Runnable runnable) {
        c82.h(runnable);
        if (this.d.f().C()) {
            runnable.run();
        } else {
            this.d.f().z(runnable);
        }
    }

    public final void d0(zzq zzqVar, boolean z) {
        c82.h(zzqVar);
        c82.d(zzqVar.c);
        e0(zzqVar.c, false);
        this.d.h0().M(zzqVar.e, zzqVar.A);
    }

    public final void e0(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            this.d.d().r().a("Measurement Service called without app package");
            throw new SecurityException("Measurement Service called without app package");
        }
        if (z) {
            try {
                Boolean boolValueOf = this.e;
                if (boolValueOf == null) {
                    boolValueOf = Boolean.valueOf("com.google.android.gms".equals(this.f) || qh3.a(this.d.c(), Binder.getCallingUid()) || ra1.a(this.d.c()).c(Binder.getCallingUid()));
                    this.e = boolValueOf;
                }
                if (boolValueOf.booleanValue()) {
                    return;
                }
            } catch (SecurityException e) {
                this.d.d().r().b("Measurement Service called with invalid calling package. appId", w24.z(str));
                throw e;
            }
        }
        if (this.f == null && qa1.f(this.d.c(), Binder.getCallingUid(), str)) {
            this.f = str;
        }
        if (str.equals(this.f)) {
        } else {
            throw new SecurityException(String.format("Unknown calling package name '%s'.", str));
        }
    }

    @Override // defpackage.f24
    public final void g(zzq zzqVar) {
        d0(zzqVar, false);
        c0(new d64(this, zzqVar));
    }

    @Override // defpackage.f24
    public final void h(zzau zzauVar, String str, String str2) {
        c82.h(zzauVar);
        c82.d(str);
        e0(str, true);
        c0(new i64(this, zzauVar, str));
    }

    @Override // defpackage.f24
    public final void i(final Bundle bundle, zzq zzqVar) {
        d0(zzqVar, false);
        final String str = zzqVar.c;
        c82.h(str);
        c0(new Runnable() { // from class: q54
            @Override // java.lang.Runnable
            public final void run() {
                this.c.b0(str, bundle);
            }
        });
    }

    @Override // defpackage.f24
    public final List j(String str, String str2, String str3, boolean z) {
        e0(str, true);
        try {
            List<pf4> list = (List) this.d.f().s(new x54(this, str, str2, str3)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (pf4 pf4Var : list) {
                if (z || !sf4.Y(pf4Var.c)) {
                    arrayList.add(new zzlk(pf4Var));
                }
            }
            return arrayList;
        } catch (InterruptedException e) {
            e = e;
            this.d.d().r().c("Failed to get user properties as. appId", w24.z(str), e);
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e2) {
            e = e2;
            this.d.d().r().c("Failed to get user properties as. appId", w24.z(str), e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // defpackage.f24
    public final void l(zzac zzacVar) {
        c82.h(zzacVar);
        c82.h(zzacVar.m);
        c82.d(zzacVar.c);
        e0(zzacVar.c, true);
        c0(new u54(this, new zzac(zzacVar)));
    }

    @Override // defpackage.f24
    public final List m(zzq zzqVar, boolean z) {
        d0(zzqVar, false);
        String str = zzqVar.c;
        c82.h(str);
        try {
            List<pf4> list = (List) this.d.f().s(new m64(this, str)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (pf4 pf4Var : list) {
                if (z || !sf4.Y(pf4Var.c)) {
                    arrayList.add(new zzlk(pf4Var));
                }
            }
            return arrayList;
        } catch (InterruptedException e) {
            e = e;
            this.d.d().r().c("Failed to get user properties. appId", w24.z(zzqVar.c), e);
            return null;
        } catch (ExecutionException e2) {
            e = e2;
            this.d.d().r().c("Failed to get user properties. appId", w24.z(zzqVar.c), e);
            return null;
        }
    }

    @Override // defpackage.f24
    public final String o(zzq zzqVar) {
        d0(zzqVar, false);
        return this.d.j0(zzqVar);
    }

    @Override // defpackage.f24
    public final void q(zzau zzauVar, zzq zzqVar) {
        c82.h(zzauVar);
        d0(zzqVar, false);
        c0(new g64(this, zzauVar, zzqVar));
    }

    @Override // defpackage.f24
    public final List r(String str, String str2, String str3) {
        e0(str, true);
        try {
            return (List) this.d.f().s(new a64(this, str, str2, str3)).get();
        } catch (InterruptedException | ExecutionException e) {
            this.d.d().r().b("Failed to get conditional user properties as", e);
            return Collections.EMPTY_LIST;
        }
    }
}
