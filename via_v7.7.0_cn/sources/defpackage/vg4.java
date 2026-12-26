package defpackage;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class vg4 {
    public static final vg4 c = new vg4();
    public final ConcurrentMap b = new ConcurrentHashMap();
    public final zg4 a = new kg4();

    public static vg4 a() {
        return c;
    }

    public final yg4 b(Class cls) {
        nf4.c(cls, "messageType");
        yg4 yg4Var = (yg4) this.b.get(cls);
        if (yg4Var != null) {
            return yg4Var;
        }
        yg4 yg4VarA = this.a.a(cls);
        nf4.c(cls, "messageType");
        nf4.c(yg4VarA, "schema");
        yg4 yg4Var2 = (yg4) this.b.putIfAbsent(cls, yg4VarA);
        return yg4Var2 == null ? yg4VarA : yg4Var2;
    }
}
