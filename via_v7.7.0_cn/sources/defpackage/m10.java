package defpackage;

import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class m10 implements o10 {
    public static /* synthetic */ Object b(String str, u00 u00Var, c10 c10Var) {
        try {
            s31.b(str);
            return u00Var.h().a(c10Var);
        } finally {
            s31.a();
        }
    }

    @Override // defpackage.o10
    public List a(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (final u00 u00VarR : componentRegistrar.getComponents()) {
            final String strI = u00VarR.i();
            if (strI != null) {
                u00VarR = u00VarR.r(new i10() { // from class: l10
                    @Override // defpackage.i10
                    public final Object a(c10 c10Var) {
                        return m10.b(strI, u00VarR, c10Var);
                    }
                });
            }
            arrayList.add(u00VarR);
        }
        return arrayList;
    }
}
