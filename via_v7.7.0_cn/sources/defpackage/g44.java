package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class g44 {
    public final p54 a;

    public g44(if4 if4Var) {
        this.a = if4Var.b0();
    }

    public final boolean a() {
        try {
            p12 p12VarA = lr3.a(this.a.c());
            if (p12VarA != null) {
                return p12VarA.c("com.android.vending", 128).versionCode >= 80837300;
            }
            this.a.d().v().a("Failed to get PackageManager for Install Referrer Play Store compatibility check");
            return false;
        } catch (Exception e) {
            this.a.d().v().b("Failed to retrieve Play Store version for Install Referrer", e);
            return false;
        }
    }
}
