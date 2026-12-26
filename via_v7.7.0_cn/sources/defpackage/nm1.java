package defpackage;

import io.noties.markwon.core.CoreProps;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class nm1 implements z33 {
    @Override // defpackage.z33
    public Object a(uq1 uq1Var, ng2 ng2Var) {
        if (CoreProps.ListItemType.BULLET == CoreProps.a.c(ng2Var)) {
            return new jv(uq1Var.e(), ((Integer) CoreProps.b.c(ng2Var)).intValue());
        }
        return new m12(uq1Var.e(), String.valueOf(CoreProps.c.c(ng2Var)).concat(". "));
    }
}
