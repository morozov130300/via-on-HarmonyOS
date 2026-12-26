package defpackage;

import com.tuyafeng.wormhole.LegacyBackupFormat;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class gz0 implements hc0 {
    public final lk a;

    public gz0(lk lkVar) {
        this.a = lkVar;
    }

    @Override // defpackage.hc0
    public String a() {
        ArrayList arrayList = new ArrayList();
        for (xc1 xc1Var : this.a.h()) {
            if (xc1Var.g() != null && xc1Var.e() != null) {
                arrayList.add(new qa(xc1Var.g(), xc1Var.e(), xc1Var.d()));
            }
        }
        return LegacyBackupFormat.a.r(arrayList);
    }

    @Override // defpackage.hc0
    public boolean b(String str) {
        List<qa> listK;
        if (str == null || (listK = LegacyBackupFormat.a.k(str)) == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (qa qaVar : listK) {
            xc1 xc1Var = new xc1();
            xc1Var.q(qaVar.c());
            xc1Var.o(qaVar.b());
            xc1Var.n(qaVar.a());
            arrayList.add(xc1Var);
        }
        this.a.g(arrayList, false);
        xh3.e().m(true);
        return true;
    }

    @Override // defpackage.hc0
    public String getKey() {
        return "favorite";
    }
}
