package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class og2 implements ng2 {
    public final Map a = new HashMap(3);

    @Override // defpackage.ng2
    public Object a(i92 i92Var) {
        return this.a.get(i92Var);
    }

    @Override // defpackage.ng2
    public void b(i92 i92Var, Object obj) {
        Map map = this.a;
        if (obj == null) {
            map.remove(i92Var);
        } else {
            map.put(i92Var, obj);
        }
    }
}
