package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class jh0 implements jb3 {
    public final tl2 a;

    public jh0(tl2 tl2Var) {
        this.a = tl2Var;
    }

    @Override // defpackage.jb3
    public boolean a(String str, int i, boolean z, boolean z2, jb3.a aVar) {
        tl2 tl2Var;
        List<br2> listD;
        boolean z3 = false;
        if (str != null && !str.isEmpty() && !str.startsWith("file://") && (tl2Var = this.a) != null && (listD = tl2Var.D(str, i, z2)) != null && !listD.isEmpty()) {
            for (br2 br2Var : listD) {
                if (z || (br2Var.b() & 2) == 0) {
                    String strH = this.a.H(br2Var);
                    if (strH != null) {
                        aVar.a(strH);
                        z3 = true;
                    }
                }
            }
        }
        return z3;
    }

    @Override // defpackage.jb3
    public tl2 b() {
        return this.a;
    }

    @Override // defpackage.jb3
    public String n() {
        return this.a.n();
    }
}
