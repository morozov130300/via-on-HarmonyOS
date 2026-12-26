package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.gms.common.zzo;
import com.google.android.gms.common.zzq;
import com.google.android.gms.common.zzs;
import com.google.android.gms.dynamite.DynamiteModule;
import java.security.MessageDigest;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class gh4 {
    public static volatile ys3 e;
    public static Context g;
    public static final ve4 a = new o34(fb4.Y("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"));
    public static final ve4 b = new j54(fb4.Y("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"));
    public static final ve4 c = new f74(fb4.Y("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"));
    public static final ve4 d = new k94(fb4.Y("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"));
    public static final Object f = new Object();

    public static cn4 a(String str, fb4 fb4Var, boolean z, boolean z2) {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            return f(str, fb4Var, z, z2);
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }

    public static cn4 b(String str, boolean z, boolean z2, boolean z3) {
        return g(str, z, false, false, true);
    }

    public static /* synthetic */ String c(boolean z, String str, fb4 fb4Var) {
        String str2 = (z || !f(str, fb4Var, true, false).a) ? "not allowed" : "debug cert rejected";
        MessageDigest messageDigestB = k4.b("SHA-256");
        c82.h(messageDigestB);
        return String.format("%s: pkg=%s, sha256=%s, atk=%s, ver=%s", str2, str, yb1.a(messageDigestB.digest(fb4Var.Z())), Boolean.valueOf(z), "12451000.false");
    }

    public static synchronized void d(Context context) {
        if (g != null) {
            Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
        } else if (context != null) {
            g = context.getApplicationContext();
        }
    }

    public static boolean e() {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            try {
                h();
                return e.f();
            } finally {
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            }
        } catch (RemoteException | DynamiteModule.LoadingException e2) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            return false;
        }
    }

    public static cn4 f(final String str, final fb4 fb4Var, final boolean z, boolean z2) {
        try {
            h();
            c82.h(g);
            try {
                return e.p(new zzs(str, fb4Var, z, z2), ew1.Z(g.getPackageManager())) ? cn4.b() : new um4(new Callable() { // from class: n14
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return gh4.c(z, str, fb4Var);
                    }
                }, null);
            } catch (RemoteException e2) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
                return cn4.d("module call", e2);
            }
        } catch (DynamiteModule.LoadingException e3) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e3);
            return cn4.d("module init: ".concat(String.valueOf(e3.getMessage())), e3);
        }
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [android.os.IBinder, ff1] */
    public static cn4 g(String str, boolean z, boolean z2, boolean z3, boolean z4) {
        cn4 cn4VarD;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            c82.h(g);
            try {
                h();
                zzo zzoVar = new zzo(str, z, false, ew1.Z(g), false);
                try {
                    zzq zzqVarZ = z4 ? e.z(zzoVar) : e.H(zzoVar);
                    if (zzqVarZ.f()) {
                        cn4VarD = cn4.f(zzqVarZ.g());
                    } else {
                        String strC = zzqVarZ.c();
                        PackageManager.NameNotFoundException nameNotFoundException = zzqVarZ.h() == 4 ? new PackageManager.NameNotFoundException() : null;
                        if (strC == null) {
                            strC = "error checking package certificate";
                        }
                        cn4VarD = cn4.g(zzqVarZ.g(), zzqVarZ.h(), strC, nameNotFoundException);
                    }
                } catch (RemoteException e2) {
                    Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
                    cn4VarD = cn4.d("module call", e2);
                }
            } catch (DynamiteModule.LoadingException e3) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e3);
                cn4VarD = cn4.d("module init: ".concat(String.valueOf(e3.getMessage())), e3);
            }
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            return cn4VarD;
        } catch (Throwable th) {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            throw th;
        }
    }

    public static void h() {
        if (e != null) {
            return;
        }
        c82.h(g);
        synchronized (f) {
            try {
                if (e == null) {
                    e = us3.X(DynamiteModule.d(g, DynamiteModule.f, "com.google.android.gms.googlecertificates").c("com.google.android.gms.common.GoogleCertificatesImpl"));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
