package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class vy0 extends qj2 {
    public final HashMap o = new HashMap();

    public boolean contains(Object obj) {
        return this.o.containsKey(obj);
    }

    @Override // defpackage.qj2
    public qj2.c f(Object obj) {
        return (qj2.c) this.o.get(obj);
    }

    @Override // defpackage.qj2
    public Object n(Object obj, Object obj2) {
        qj2.c cVarF = f(obj);
        if (cVarF != null) {
            return cVarF.e;
        }
        this.o.put(obj, k(obj, obj2));
        return null;
    }

    @Override // defpackage.qj2
    public Object o(Object obj) {
        Object objO = super.o(obj);
        this.o.remove(obj);
        return objO;
    }

    public Map.Entry p(Object obj) {
        if (contains(obj)) {
            return ((qj2.c) this.o.get(obj)).n;
        }
        return null;
    }
}
