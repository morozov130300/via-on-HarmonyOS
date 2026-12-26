package defpackage;

import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class hb0 extends Service {
    public final yy2 c = new yy2();
    public ye1.a e = new a();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends ye1.a {
        public a() {
        }

        @Override // defpackage.ye1
        public boolean A(xe1 xe1Var, Bundle bundle) {
            return Z(xe1Var, X(bundle));
        }

        @Override // defpackage.ye1
        public boolean B(xe1 xe1Var, IBinder iBinder, Bundle bundle) {
            return hb0.this.j(new ib0(xe1Var, X(bundle)), gw0.a(iBinder), bundle);
        }

        @Override // defpackage.ye1
        public boolean F(xe1 xe1Var, Uri uri, int i, Bundle bundle) {
            return hb0.this.g(new ib0(xe1Var, X(bundle)), uri, i, bundle);
        }

        @Override // defpackage.ye1
        public boolean J(xe1 xe1Var, Uri uri) {
            return hb0.this.i(new ib0(xe1Var, null), uri, null, new Bundle());
        }

        @Override // defpackage.ye1
        public boolean K(xe1 xe1Var, Uri uri, Bundle bundle, List list) {
            return hb0.this.d(new ib0(xe1Var, X(bundle)), uri, bundle, list);
        }

        @Override // defpackage.ye1
        public boolean N(xe1 xe1Var, Bundle bundle) {
            return hb0.this.c(new ib0(xe1Var, X(bundle)), bundle);
        }

        @Override // defpackage.ye1
        public boolean Q(xe1 xe1Var, int i, Uri uri, Bundle bundle) {
            return hb0.this.l(new ib0(xe1Var, X(bundle)), i, uri, bundle);
        }

        @Override // defpackage.ye1
        public boolean U(xe1 xe1Var, Bundle bundle) {
            return hb0.this.k(new ib0(xe1Var, X(bundle)), bundle);
        }

        public final PendingIntent X(Bundle bundle) {
            if (bundle == null) {
                return null;
            }
            PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("android.support.customtabs.extra.SESSION_ID");
            bundle.remove("android.support.customtabs.extra.SESSION_ID");
            return pendingIntent;
        }

        public final Uri Y(Bundle bundle) {
            if (bundle == null) {
                return null;
            }
            return Build.VERSION.SDK_INT >= 33 ? (Uri) r4.a(bundle, "target_origin", Uri.class) : (Uri) bundle.getParcelable("target_origin");
        }

        public final boolean Z(xe1 xe1Var, PendingIntent pendingIntent) {
            final ib0 ib0Var = new ib0(xe1Var, pendingIntent);
            try {
                IBinder.DeathRecipient deathRecipient = new IBinder.DeathRecipient() { // from class: gb0
                    @Override // android.os.IBinder.DeathRecipient
                    public final void binderDied() {
                        hb0.this.a(ib0Var);
                    }
                };
                synchronized (hb0.this.c) {
                    xe1Var.asBinder().linkToDeath(deathRecipient, 0);
                    hb0.this.c.put(xe1Var.asBinder(), deathRecipient);
                }
                return hb0.this.e(ib0Var);
            } catch (RemoteException unused) {
                return false;
            }
        }

        @Override // defpackage.ye1
        public boolean d(xe1 xe1Var, Uri uri, Bundle bundle) {
            return hb0.this.i(new ib0(xe1Var, X(bundle)), uri, Y(bundle), bundle);
        }

        @Override // defpackage.ye1
        public int k(xe1 xe1Var, String str, Bundle bundle) {
            return hb0.this.f(new ib0(xe1Var, X(bundle)), str, bundle);
        }

        @Override // defpackage.ye1
        public boolean t(xe1 xe1Var) {
            return Z(xe1Var, null);
        }

        @Override // defpackage.ye1
        public Bundle u(String str, Bundle bundle) {
            return hb0.this.b(str, bundle);
        }

        @Override // defpackage.ye1
        public boolean y(long j) {
            return hb0.this.m(j);
        }
    }

    public boolean a(ib0 ib0Var) {
        try {
            synchronized (this.c) {
                try {
                    IBinder iBinderA = ib0Var.a();
                    if (iBinderA == null) {
                        return false;
                    }
                    iBinderA.unlinkToDeath((IBinder.DeathRecipient) this.c.get(iBinderA), 0);
                    this.c.remove(iBinderA);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (NoSuchElementException unused) {
            return false;
        }
    }

    public abstract Bundle b(String str, Bundle bundle);

    public boolean c(ib0 ib0Var, Bundle bundle) {
        return false;
    }

    public abstract boolean d(ib0 ib0Var, Uri uri, Bundle bundle, List list);

    public abstract boolean e(ib0 ib0Var);

    public abstract int f(ib0 ib0Var, String str, Bundle bundle);

    public abstract boolean g(ib0 ib0Var, Uri uri, int i, Bundle bundle);

    public abstract boolean h(ib0 ib0Var, Uri uri);

    public boolean i(ib0 ib0Var, Uri uri, Uri uri2, Bundle bundle) {
        return h(ib0Var, uri);
    }

    public boolean j(ib0 ib0Var, fw0 fw0Var, Bundle bundle) {
        return false;
    }

    public abstract boolean k(ib0 ib0Var, Bundle bundle);

    public abstract boolean l(ib0 ib0Var, int i, Uri uri, Bundle bundle);

    public abstract boolean m(long j);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.e;
    }
}
