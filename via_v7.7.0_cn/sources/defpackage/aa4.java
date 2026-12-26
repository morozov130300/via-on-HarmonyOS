package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class aa4 implements Runnable {
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Uri e;
    public final /* synthetic */ String m;
    public final /* synthetic */ String n;
    public final /* synthetic */ ba4 o;

    public aa4(ba4 ba4Var, boolean z, Uri uri, String str, String str2) {
        this.o = ba4Var;
        this.c = z;
        this.e = uri;
        this.m = str;
        this.n = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundleV0;
        ba4 ba4Var = this.o;
        boolean z = this.c;
        Uri uri = this.e;
        String str = this.m;
        String str2 = this.n;
        ba4Var.c.h();
        try {
            sf4 sf4VarN = ba4Var.c.a.N();
            ol4.b();
            at3 at3VarZ = ba4Var.c.a.z();
            y14 y14Var = a24.x0;
            boolean zB = at3VarZ.B(null, y14Var);
            if (TextUtils.isEmpty(str2)) {
                bundleV0 = null;
            } else {
                if (!str2.contains("gclid") && !str2.contains("utm_campaign") && !str2.contains("utm_source") && !str2.contains("utm_medium") && !str2.contains("utm_id") && !str2.contains("dclid") && !str2.contains("srsltid")) {
                    if (zB && str2.contains("sfmc_id")) {
                        zB = true;
                    }
                    sf4VarN.a.d().q().a("Activity created with data 'referrer' without required params");
                    bundleV0 = null;
                }
                bundleV0 = sf4VarN.v0(Uri.parse("https://google.com/search?".concat(str2)), zB);
                if (bundleV0 != null) {
                    bundleV0.putString("_cis", "referrer");
                }
            }
            if (z) {
                sf4 sf4VarN2 = ba4Var.c.a.N();
                ol4.b();
                Bundle bundleV1 = sf4VarN2.v0(uri, ba4Var.c.a.z().B(null, y14Var));
                if (bundleV1 != null) {
                    bundleV1.putString("_cis", "intent");
                    if (!bundleV1.containsKey("gclid") && bundleV0 != null && bundleV0.containsKey("gclid")) {
                        bundleV1.putString("_cer", String.format("gclid=%s", bundleV0.getString("gclid")));
                    }
                    ba4Var.c.u(str, "_cmp", bundleV1);
                    ba4Var.c.l.a(str, bundleV1);
                }
            }
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            ba4Var.c.a.d().q().b("Activity created with referrer", str2);
            if (ba4Var.c.a.z().B(null, a24.c0)) {
                da4 da4Var = ba4Var.c;
                if (bundleV0 != null) {
                    da4Var.u(str, "_cmp", bundleV0);
                    ba4Var.c.l.a(str, bundleV0);
                } else {
                    da4Var.a.d().q().b("Referrer does not contain valid parameters", str2);
                }
                ba4Var.c.K("auto", "_ldl", null, true);
                return;
            }
            if (!str2.contains("gclid") || (!str2.contains("utm_campaign") && !str2.contains("utm_source") && !str2.contains("utm_medium") && !str2.contains("utm_term") && !str2.contains("utm_content"))) {
                ba4Var.c.a.d().q().a("Activity created with data 'referrer' without required params");
            } else {
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                ba4Var.c.K("auto", "_ldl", str2, true);
            }
        } catch (RuntimeException e) {
            ba4Var.c.a.d().r().b("Throwable caught in handleReferrerForOnActivityCreated", e);
        }
    }
}
