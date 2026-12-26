package defpackage;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class gp3 {
    public final WebSettingsBoundaryInterface a;

    public gp3(WebSettingsBoundaryInterface webSettingsBoundaryInterface) {
        this.a = webSettingsBoundaryInterface;
    }

    public uj3 a() {
        return vj3.d(this.a.getUserAgentMetadataMap());
    }

    public void b(boolean z) {
        this.a.setAlgorithmicDarkeningAllowed(z);
    }

    public void c(int i) {
        this.a.setForceDark(i);
    }

    public void d(uj3 uj3Var) {
        this.a.setUserAgentMetadataFromMap(vj3.a(uj3Var));
    }

    public void e(int i) {
        this.a.setWebauthnSupport(i);
    }
}
