package com.google.firebase.installations;

import android.text.TextUtils;
import com.google.firebase.installations.a;
import com.google.firebase.installations.local.PersistedInstallation;
import com.google.firebase.installations.remote.InstallationResponse;
import com.google.firebase.installations.remote.TokenResult;
import com.google.firebase.installations.remote.c;
import defpackage.c82;
import defpackage.d31;
import defpackage.dc3;
import defpackage.o31;
import defpackage.pf1;
import defpackage.pl3;
import defpackage.q92;
import defpackage.qc2;
import defpackage.r90;
import defpackage.su1;
import defpackage.t43;
import defpackage.tk1;
import defpackage.xb3;
import defpackage.yb3;
import defpackage.z91;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class a implements o31 {
    public static final Object m = new Object();
    public static final ThreadFactory n = new ThreadFactoryC0026a();
    public final d31 a;
    public final c b;
    public final PersistedInstallation c;
    public final pl3 d;
    public final tk1 e;
    public final qc2 f;
    public final Object g;
    public final ExecutorService h;
    public final Executor i;
    public String j;
    public Set k;
    public final List l;

    /* JADX INFO: renamed from: com.google.firebase.installations.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class ThreadFactoryC0026a implements ThreadFactory {
        public final AtomicInteger c = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, String.format("firebase-installations-executor-%d", Integer.valueOf(this.c.getAndIncrement())));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[TokenResult.ResponseCode.values().length];
            b = iArr;
            try {
                iArr[TokenResult.ResponseCode.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[TokenResult.ResponseCode.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[TokenResult.ResponseCode.AUTH_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[InstallationResponse.ResponseCode.values().length];
            a = iArr2;
            try {
                iArr2[InstallationResponse.ResponseCode.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[InstallationResponse.ResponseCode.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public a(final d31 d31Var, q92 q92Var, ExecutorService executorService, Executor executor) {
        this(executorService, executor, d31Var, new c(d31Var.j(), q92Var), new PersistedInstallation(d31Var), pl3.c(), new tk1(new q92() { // from class: l31
            @Override // defpackage.q92
            public final Object get() {
                return a.c(d31Var);
            }
        }), new qc2());
    }

    public static /* synthetic */ pf1 c(d31 d31Var) {
        return new pf1(d31Var);
    }

    public static a m() {
        return n(d31.l());
    }

    public static a n(d31 d31Var) {
        c82.b(d31Var != null, "Null is not a valid value of FirebaseApp.");
        return (a) d31Var.i(o31.class);
    }

    public final xb3 d() {
        yb3 yb3Var = new yb3();
        e(new z91(yb3Var));
        return yb3Var.a();
    }

    public final void e(t43 t43Var) {
        synchronized (this.g) {
            this.l.add(t43Var);
        }
    }

    public final void f(boolean z) {
        com.google.firebase.installations.local.b bVarU;
        com.google.firebase.installations.local.b bVarO = o();
        try {
            if (bVarO.i() || bVarO.l()) {
                bVarU = u(bVarO);
            } else {
                if (!z && !this.d.f(bVarO)) {
                    return;
                }
                bVarU = h(bVarO);
            }
            r(bVarU);
            y(bVarO, bVarU);
            if (bVarU.k()) {
                x(bVarU.d());
            }
            if (bVarU.i()) {
                v(new FirebaseInstallationsException(FirebaseInstallationsException.Status.BAD_CONFIG));
            } else if (bVarU.j()) {
                v(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
            } else {
                w(bVarU);
            }
        } catch (FirebaseInstallationsException e) {
            v(e);
        }
    }

    public final void g(final boolean z) {
        com.google.firebase.installations.local.b bVarP = p();
        if (z) {
            bVarP = bVarP.p();
        }
        w(bVarP);
        this.i.execute(new Runnable() { // from class: n31
            @Override // java.lang.Runnable
            public final void run() {
                this.c.f(z);
            }
        });
    }

    @Override // defpackage.o31
    public xb3 getId() {
        s();
        String strK = k();
        if (strK != null) {
            return dc3.e(strK);
        }
        xb3 xb3VarD = d();
        this.h.execute(new Runnable() { // from class: m31
            @Override // java.lang.Runnable
            public final void run() {
                this.c.g(false);
            }
        });
        return xb3VarD;
    }

    public final com.google.firebase.installations.local.b h(com.google.firebase.installations.local.b bVar) throws FirebaseInstallationsException {
        TokenResult tokenResultE = this.b.e(i(), bVar.d(), q(), bVar.f());
        int i = b.b[tokenResultE.b().ordinal()];
        if (i == 1) {
            return bVar.o(tokenResultE.c(), tokenResultE.d(), this.d.b());
        }
        if (i == 2) {
            return bVar.q("BAD CONFIG");
        }
        if (i != 3) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
        }
        x(null);
        return bVar.r();
    }

    public String i() {
        return this.a.n().b();
    }

    public String j() {
        return this.a.n().c();
    }

    public final synchronized String k() {
        return this.j;
    }

    public final pf1 l() {
        return (pf1) this.e.get();
    }

    public final com.google.firebase.installations.local.b o() {
        com.google.firebase.installations.local.b bVarD;
        synchronized (m) {
            try {
                r90 r90VarA = r90.a(this.a.j(), "generatefid.lock");
                try {
                    bVarD = this.c.d();
                    if (r90VarA != null) {
                        r90VarA.b();
                    }
                } catch (Throwable th) {
                    if (r90VarA != null) {
                        r90VarA.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bVarD;
    }

    public final com.google.firebase.installations.local.b p() {
        com.google.firebase.installations.local.b bVarD;
        synchronized (m) {
            try {
                r90 r90VarA = r90.a(this.a.j(), "generatefid.lock");
                try {
                    bVarD = this.c.d();
                    if (bVarD.j()) {
                        bVarD = this.c.b(bVarD.t(t(bVarD)));
                    }
                    if (r90VarA != null) {
                        r90VarA.b();
                    }
                } catch (Throwable th) {
                    if (r90VarA != null) {
                        r90VarA.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bVarD;
    }

    public String q() {
        return this.a.n().e();
    }

    public final void r(com.google.firebase.installations.local.b bVar) {
        synchronized (m) {
            try {
                r90 r90VarA = r90.a(this.a.j(), "generatefid.lock");
                try {
                    this.c.b(bVar);
                    if (r90VarA != null) {
                        r90VarA.b();
                    }
                } catch (Throwable th) {
                    if (r90VarA != null) {
                        r90VarA.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void s() {
        c82.e(j(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        c82.e(q(), "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        c82.e(i(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        c82.b(pl3.h(j()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        c82.b(pl3.g(i()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    public final String t(com.google.firebase.installations.local.b bVar) {
        if ((!this.a.m().equals("CHIME_ANDROID_SDK") && !this.a.u()) || !bVar.m()) {
            return this.f.a();
        }
        String strF = l().f();
        return TextUtils.isEmpty(strF) ? this.f.a() : strF;
    }

    public final com.google.firebase.installations.local.b u(com.google.firebase.installations.local.b bVar) throws FirebaseInstallationsException {
        InstallationResponse installationResponseD = this.b.d(i(), bVar.d(), q(), j(), (bVar.d() == null || bVar.d().length() != 11) ? null : l().i());
        int i = b.a[installationResponseD.e().ordinal()];
        if (i == 1) {
            return bVar.s(installationResponseD.c(), installationResponseD.d(), this.d.b(), installationResponseD.b().c(), installationResponseD.b().d());
        }
        if (i == 2) {
            return bVar.q("BAD CONFIG");
        }
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
    }

    public final void v(Exception exc) {
        synchronized (this.g) {
            try {
                Iterator it = this.l.iterator();
                while (it.hasNext()) {
                    if (((t43) it.next()).a(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void w(com.google.firebase.installations.local.b bVar) {
        synchronized (this.g) {
            try {
                Iterator it = this.l.iterator();
                while (it.hasNext()) {
                    if (((t43) it.next()).b(bVar)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void x(String str) {
        this.j = str;
    }

    public final synchronized void y(com.google.firebase.installations.local.b bVar, com.google.firebase.installations.local.b bVar2) {
        if (this.k.size() != 0 && !TextUtils.equals(bVar.d(), bVar2.d())) {
            Iterator it = this.k.iterator();
            if (it.hasNext()) {
                su1.a(it.next());
                bVar2.d();
                throw null;
            }
        }
    }

    public a(ExecutorService executorService, Executor executor, d31 d31Var, c cVar, PersistedInstallation persistedInstallation, pl3 pl3Var, tk1 tk1Var, qc2 qc2Var) {
        this.g = new Object();
        this.k = new HashSet();
        this.l = new ArrayList();
        this.a = d31Var;
        this.b = cVar;
        this.c = persistedInstallation;
        this.d = pl3Var;
        this.e = tk1Var;
        this.f = qc2Var;
        this.h = executorService;
        this.i = executor;
    }
}
