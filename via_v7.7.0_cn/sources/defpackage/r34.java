package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class r34 extends BroadcastReceiver {
    public final if4 a;
    public boolean b;
    public boolean c;

    public r34(if4 if4Var) {
        c82.h(if4Var);
        this.a = if4Var;
    }

    public final void b() {
        this.a.g();
        this.a.f().h();
        if (this.b) {
            return;
        }
        this.a.c().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        this.c = this.a.X().m();
        this.a.d().v().b("Registering connectivity change receiver. Network connected", Boolean.valueOf(this.c));
        this.b = true;
    }

    public final void c() {
        this.a.g();
        this.a.f().h();
        this.a.f().h();
        if (this.b) {
            this.a.d().v().a("Unregistering connectivity change receiver");
            this.b = false;
            this.c = false;
            try {
                this.a.c().unregisterReceiver(this);
            } catch (IllegalArgumentException e) {
                this.a.d().r().b("Failed to unregister the network broadcast receiver", e);
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        this.a.g();
        String action = intent.getAction();
        this.a.d().v().b("NetworkBroadcastReceiver received action", action);
        boolean zEquals = "android.net.conn.CONNECTIVITY_CHANGE".equals(action);
        if4 if4Var = this.a;
        if (!zEquals) {
            if4Var.d().w().b("NetworkBroadcastReceiver received unknown action", action);
            return;
        }
        boolean zM = if4Var.X().m();
        if (this.c != zM) {
            this.c = zM;
            this.a.f().z(new p34(this, zM));
        }
    }
}
