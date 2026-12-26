package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class e44 implements ServiceConnection {
    public final String a;
    public final /* synthetic */ g44 b;

    public e44(g44 g44Var, String str) {
        this.b = g44Var;
        this.a = str;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (iBinder == null) {
            this.b.a.d().w().a("Install Referrer connection returned with null binder");
            return;
        }
        try {
            mw3 mw3VarX = kw3.X(iBinder);
            g44 g44Var = this.b;
            if (mw3VarX == null) {
                g44Var.a.d().w().a("Install Referrer Service implementation was not found");
            } else {
                g44Var.a.d().v().a("Install Referrer Service connected");
                this.b.a.f().z(new d44(this, mw3VarX, this));
            }
        } catch (RuntimeException e) {
            this.b.a.d().w().b("Exception occurred while calling Install Referrer API", e);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.b.a.d().v().a("Install Referrer Service disconnected");
    }
}
