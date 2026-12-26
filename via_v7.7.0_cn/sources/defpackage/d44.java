package defpackage;

import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class d44 implements Runnable {
    public final /* synthetic */ mw3 c;
    public final /* synthetic */ ServiceConnection e;
    public final /* synthetic */ e44 m;

    public d44(e44 e44Var, mw3 mw3Var, ServiceConnection serviceConnection) {
        this.m = e44Var;
        this.c = mw3Var;
        this.e = serviceConnection;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x011b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0132  */
    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundleX;
        e44 e44Var = this.m;
        g44 g44Var = e44Var.b;
        String str = e44Var.a;
        mw3 mw3Var = this.c;
        ServiceConnection serviceConnection = this.e;
        g44Var.a.f().h();
        Bundle bundle = new Bundle();
        bundle.putString("package_name", str);
        try {
            bundleX = mw3Var.x(bundle);
            if (bundleX == null) {
                g44Var.a.d().r().a("Install Referrer Service returned a null response");
                bundleX = null;
            }
        } catch (Exception e) {
            g44Var.a.d().r().b("Exception occurred while retrieving the Install Referrer", e.getMessage());
        }
        g44Var.a.f().h();
        p54.t();
        if (bundleX != null) {
            long j = bundleX.getLong("install_begin_timestamp_seconds", 0L) * 1000;
            if (j == 0) {
                g44Var.a.d().w().a("Service response is missing Install Referrer install timestamp");
            } else {
                String string = bundleX.getString("install_referrer");
                if (string == null || string.isEmpty()) {
                    g44Var.a.d().r().a("No referrer defined in Install Referrer response");
                } else {
                    g44Var.a.d().v().b("InstallReferrer API result", string);
                    sf4 sf4VarN = g44Var.a.N();
                    Uri uri = Uri.parse("?".concat(string));
                    ol4.b();
                    Bundle bundleV0 = sf4VarN.v0(uri, g44Var.a.z().B(null, a24.y0));
                    if (bundleV0 == null) {
                        g44Var.a.d().r().a("No campaign params defined in Install Referrer result");
                    } else {
                        String string2 = bundleV0.getString("medium");
                        if (string2 == null || "(not set)".equalsIgnoreCase(string2) || "organic".equalsIgnoreCase(string2)) {
                            if (j == g44Var.a.F().f.a()) {
                                g44Var.a.d().v().a("Logging Install Referrer campaign from module while it may have already been logged.");
                            }
                            if (g44Var.a.o()) {
                                g44Var.a.F().f.b(j);
                                g44Var.a.d().v().b("Logging Install Referrer campaign from gmscore with ", "referrer API v2");
                                bundleV0.putString("_cis", "referrer API v2");
                                g44Var.a.I().t("auto", "_cmp", bundleV0, str);
                            }
                        } else {
                            long j2 = bundleX.getLong("referrer_click_timestamp_seconds", 0L) * 1000;
                            if (j2 == 0) {
                                g44Var.a.d().r().a("Install Referrer is missing click timestamp for ad campaign");
                            } else {
                                bundleV0.putLong("click_timestamp", j2);
                                if (j == g44Var.a.F().f.a()) {
                                    g44Var.a.d().v().a("Logging Install Referrer campaign from module while it may have already been logged.");
                                }
                                if (g44Var.a.o()) {
                                    g44Var.a.F().f.b(j);
                                    g44Var.a.d().v().b("Logging Install Referrer campaign from gmscore with ", "referrer API v2");
                                    bundleV0.putString("_cis", "referrer API v2");
                                    g44Var.a.I().t("auto", "_cmp", bundleV0, str);
                                }
                            }
                        }
                    }
                }
            }
        }
        h20.b().c(g44Var.a.c(), serviceConnection);
    }
}
