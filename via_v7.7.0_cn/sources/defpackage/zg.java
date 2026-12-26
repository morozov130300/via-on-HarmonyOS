package defpackage;

import com.tuyafeng.wormhole.LegacyBackupFormat;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class zg implements hc0 {
    public final cj a;

    public zg(cj cjVar) {
        this.a = cjVar;
    }

    @Override // defpackage.hc0
    public String a() {
        return LegacyBackupFormat.a.q(mi.f(m22.a(this.a.j(), this.a.w())));
    }

    @Override // defpackage.hc0
    public boolean b(String str) {
        List listJ;
        return (str == null || (listJ = LegacyBackupFormat.a.j(str)) == null || this.a.B(mi.b(listJ)) <= 0) ? false : true;
    }

    @Override // defpackage.hc0
    public String getKey() {
        return "bookmark";
    }
}
