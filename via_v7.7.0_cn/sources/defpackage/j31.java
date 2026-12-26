package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class j31 {
    public final k80 a;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements u20 {
        @Override // defpackage.u20
        public Object a(xb3 xb3Var) {
            if (xb3Var.k()) {
                return null;
            }
            np1.f().e("Error fetching settings.", xb3Var.g());
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements Callable {
        public final /* synthetic */ boolean c;
        public final /* synthetic */ k80 e;
        public final /* synthetic */ com.google.firebase.crashlytics.internal.settings.a m;

        public b(boolean z, k80 k80Var, com.google.firebase.crashlytics.internal.settings.a aVar) {
            this.c = z;
            this.e = k80Var;
            this.m = aVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void call() {
            if (!this.c) {
                return null;
            }
            this.e.g(this.m);
            return null;
        }
    }

    public j31(k80 k80Var) {
        this.a = k80Var;
    }

    public static j31 a(d31 d31Var, o31 o31Var, rh0 rh0Var, rh0 rh0Var2) {
        Context contextJ = d31Var.j();
        String packageName = contextJ.getPackageName();
        np1.f().g("Initializing Firebase Crashlytics " + k80.i() + " for " + packageName);
        e11 e11Var = new e11(contextJ);
        xb0 xb0Var = new xb0(d31Var);
        if1 if1Var = new if1(contextJ, packageName, o31Var, xb0Var);
        p80 p80Var = new p80(rh0Var);
        p3 p3Var = new p3(rh0Var2);
        k80 k80Var = new k80(d31Var, if1Var, p80Var, xb0Var, p3Var.e(), p3Var.d(), e11Var, nx0.c("Crashlytics Exception Handler"));
        String strC = d31Var.n().c();
        String strO = CommonUtils.o(contextJ);
        List<gv> listL = CommonUtils.l(contextJ);
        np1.f().b("Mapping file ID is: " + strO);
        for (gv gvVar : listL) {
            np1.f().b(String.format("Build id for %s on %s: %s", gvVar.c(), gvVar.a(), gvVar.b()));
        }
        try {
            l5 l5VarA = l5.a(contextJ, if1Var, strC, strO, listL, new bj0(contextJ));
            np1.f().i("Installer package name is: " + l5VarA.d);
            ExecutorService executorServiceC = nx0.c("com.google.firebase.crashlytics.startup");
            com.google.firebase.crashlytics.internal.settings.a aVarL = com.google.firebase.crashlytics.internal.settings.a.l(contextJ, strC, if1Var, new pe1(), l5VarA.f, l5VarA.g, e11Var, xb0Var);
            aVarL.p(executorServiceC).e(executorServiceC, new a());
            dc3.c(executorServiceC, new b(k80Var.n(l5VarA, aVarL), k80Var, aVarL));
            return new j31(k80Var);
        } catch (PackageManager.NameNotFoundException e) {
            np1.f().e("Error retrieving app package info.", e);
            return null;
        }
    }
}
