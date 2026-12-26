package defpackage;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.os.CancellationSignal;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.Fragment;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class pe0 implements qc {
    public final Fragment a;
    public final x1 b;
    public rc d;
    public Executor e = null;
    public final sc c = sc.a();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends a31.c {
        public final /* synthetic */ com.tuyafeng.support.dialog.a a;
        public final /* synthetic */ vw b;

        public a(com.tuyafeng.support.dialog.a aVar, vw vwVar) {
            this.a = aVar;
            this.b = vwVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b extends BiometricPrompt.AuthenticationCallback {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public b(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
        public void onAuthenticationError(int i, CharSequence charSequence) {
            if (i == 11 || i == 14) {
                pe0.this.n(false);
                return;
            }
            if (i == 10 || i == 13) {
                pe0.this.l();
                return;
            }
            pe0 pe0Var = pe0.this;
            if (i == 12) {
                pe0Var.p(this.a, this.b);
            } else {
                pe0Var.m(charSequence.toString());
            }
        }

        @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
        public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
            pe0.this.n(true);
        }
    }

    public pe0(Fragment fragment) {
        this.a = fragment;
        this.b = fragment.t2(new w1(), new o1() { // from class: me0
            @Override // defpackage.o1
            public final void a(Object obj) {
                pe0.d(this.a, (ActivityResult) obj);
            }
        });
    }

    public static /* synthetic */ void c(pe0 pe0Var, vw vwVar) {
        pe0Var.getClass();
        vwVar.a();
        pe0Var.l();
    }

    public static /* synthetic */ void d(pe0 pe0Var, ActivityResult activityResult) {
        pe0Var.getClass();
        if (activityResult.b() == -1) {
            pe0Var.n(true);
        } else {
            pe0Var.m(null);
        }
    }

    @Override // defpackage.qc
    public void a(String str, String str2, rc rcVar) {
        if (rcVar == null) {
            return;
        }
        if (this.c.b()) {
            rcVar.onSuccess();
            return;
        }
        this.d = rcVar;
        if (Build.VERSION.SDK_INT >= 29) {
            k(str, str2);
        } else {
            j(str, str2);
        }
    }

    public final void j(String str, String str2) {
        if (Build.VERSION.SDK_INT >= 23) {
            a31 a31VarB = a31.b(this.a.F());
            if (a31VarB.e() && a31VarB.d()) {
                o(a31VarB, str);
                return;
            }
        }
        p(str, str2);
    }

    public final void k(String str, String str2) {
        Context contextF = this.a.F();
        if (this.e == null) {
            this.e = q20.h(contextF);
        }
        BiometricPrompt.Builder subtitle = ee0.a(contextF).setTitle(str).setSubtitle(str2);
        if (Build.VERSION.SDK_INT >= 30) {
            subtitle.setAllowedAuthenticators(33023);
        } else {
            subtitle.setDeviceCredentialAllowed(true);
        }
        subtitle.build().authenticate(new CancellationSignal(), this.e, new b(str, str2));
    }

    public final void l() {
        rc rcVar = this.d;
        if (rcVar == null) {
            return;
        }
        rcVar.onCancel();
        this.d = null;
    }

    public final void m(String str) {
        rc rcVar = this.d;
        if (rcVar == null) {
            return;
        }
        rcVar.a(str);
        this.d = null;
    }

    public final void n(boolean z) {
        rc rcVar = this.d;
        if (rcVar == null) {
            return;
        }
        rcVar.onSuccess();
        if (z) {
            this.c.c();
        }
        this.d = null;
    }

    public final void o(a31 a31Var, String str) {
        final vw vwVar = new vw();
        final Runnable runnable = new Runnable() { // from class: ne0
            @Override // java.lang.Runnable
            public final void run() {
                pe0.c(this.c, vwVar);
            }
        };
        com.tuyafeng.support.dialog.a aVarB0 = com.tuyafeng.support.dialog.a.m(this.a.F()).l0(str).O(dc2.Qf).V(dc2.U0, new View.OnClickListener() { // from class: oe0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                runnable.run();
            }
        }).b0(new DialogInterface.OnCancelListener() { // from class: le0
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                runnable.run();
            }
        });
        aVarB0.m0();
        if (aVarB0.t()) {
            a31Var.a(null, 0, vwVar, new a(aVarB0, vwVar), null);
        } else {
            l();
        }
    }

    public final void p(String str, String str2) {
        Intent intentCreateConfirmDeviceCredentialIntent;
        KeyguardManager keyguardManager = (KeyguardManager) this.a.F().getSystemService("keyguard");
        if (keyguardManager == null || !keyguardManager.isKeyguardSecure() || (intentCreateConfirmDeviceCredentialIntent = keyguardManager.createConfirmDeviceCredentialIntent(str, str2)) == null) {
            n(false);
        } else {
            this.b.a(intentCreateConfirmDeviceCredentialIntent);
        }
    }
}
