package defpackage;

import android.content.pm.PackageManager;
import android.util.Pair;
import com.google.android.gms.measurement.internal.zzha;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class bd4 extends he4 {
    public final Map d;
    public final v34 e;
    public final v34 f;
    public final v34 g;
    public final v34 h;
    public final v34 i;

    public bd4(if4 if4Var) {
        super(if4Var);
        this.d = new HashMap();
        b44 b44VarF = this.a.F();
        b44VarF.getClass();
        this.e = new v34(b44VarF, "last_delete_stale", 0L);
        b44 b44VarF2 = this.a.F();
        b44VarF2.getClass();
        this.f = new v34(b44VarF2, "backoff", 0L);
        b44 b44VarF3 = this.a.F();
        b44VarF3.getClass();
        this.g = new v34(b44VarF3, "last_upload", 0L);
        b44 b44VarF4 = this.a.F();
        b44VarF4.getClass();
        this.h = new v34(b44VarF4, "last_upload_attempt", 0L);
        b44 b44VarF5 = this.a.F();
        b44VarF5.getClass();
        this.i = new v34(b44VarF5, "midnight_offset", 0L);
    }

    @Override // defpackage.he4
    public final boolean l() {
        return false;
    }

    public final Pair m(String str) {
        ad4 ad4Var;
        b3.a aVarA;
        h();
        long jB = this.a.a().b();
        ad4 ad4Var2 = (ad4) this.d.get(str);
        if (ad4Var2 != null && jB < ad4Var2.c) {
            return new Pair(ad4Var2.a, Boolean.valueOf(ad4Var2.b));
        }
        b3.b(true);
        long jR = this.a.z().r(str, a24.c) + jB;
        try {
            long jR2 = this.a.z().r(str, a24.d);
            p54 p54Var = this.a;
            if (jR2 > 0) {
                try {
                    aVarA = b3.a(p54Var.c());
                } catch (PackageManager.NameNotFoundException unused) {
                    if (ad4Var2 != null && jB < ad4Var2.c + jR2) {
                        return new Pair(ad4Var2.a, Boolean.valueOf(ad4Var2.b));
                    }
                    aVarA = null;
                }
            } else {
                aVarA = b3.a(p54Var.c());
            }
            if (aVarA == null) {
                return new Pair("00000000-0000-0000-0000-000000000000", Boolean.FALSE);
            }
            String strA = aVarA.a();
            ad4Var = strA != null ? new ad4(strA, aVarA.b(), jR) : new ad4("", aVarA.b(), jR);
            this.d.put(str, ad4Var);
            b3.b(false);
            return new Pair(ad4Var.a, Boolean.valueOf(ad4Var.b));
        } catch (Exception e) {
            this.a.d().q().b("Unable to get advertising id", e);
            ad4Var = new ad4("", false, jR);
        }
    }

    public final Pair n(String str, i74 i74Var) {
        return i74Var.j(zzha.AD_STORAGE) ? m(str) : new Pair("", Boolean.FALSE);
    }

    public final String o(String str, boolean z) {
        h();
        String str2 = z ? (String) m(str).first : "00000000-0000-0000-0000-000000000000";
        MessageDigest messageDigestT = sf4.t();
        if (messageDigestT == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigestT.digest(str2.getBytes())));
    }
}
