package defpackage;

import android.app.PendingIntent;
import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ib0 {
    public final xe1 a;
    public final PendingIntent b;
    public final fb0 c;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends fb0 {
        public a() {
        }
    }

    public ib0(xe1 xe1Var, PendingIntent pendingIntent) {
        if (xe1Var == null && pendingIntent == null) {
            xu.a("CustomTabsSessionToken must have either a session id or a callback (or both).");
            throw null;
        }
        this.a = xe1Var;
        this.b = pendingIntent;
        this.c = xe1Var == null ? null : new a();
    }

    public IBinder a() {
        xe1 xe1Var = this.a;
        if (xe1Var == null) {
            return null;
        }
        return xe1Var.asBinder();
    }

    public final IBinder b() {
        xe1 xe1Var = this.a;
        if (xe1Var != null) {
            return xe1Var.asBinder();
        }
        xu.a("CustomTabSessionToken must have valid binder or pending session");
        return null;
    }

    public PendingIntent c() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ib0)) {
            return false;
        }
        ib0 ib0Var = (ib0) obj;
        PendingIntent pendingIntentC = ib0Var.c();
        PendingIntent pendingIntent = this.b;
        if ((pendingIntent == null) != (pendingIntentC == null)) {
            return false;
        }
        return pendingIntent != null ? pendingIntent.equals(pendingIntentC) : b().equals(ib0Var.b());
    }

    public int hashCode() {
        PendingIntent pendingIntent = this.b;
        return pendingIntent != null ? pendingIntent.hashCode() : b().hashCode();
    }
}
