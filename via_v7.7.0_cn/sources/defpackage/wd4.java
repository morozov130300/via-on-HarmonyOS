package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class wd4 {
    public static volatile wd4 b;
    public static final wd4 c = new wd4(true);
    public final Map a = Collections.EMPTY_MAP;

    public wd4(boolean z) {
    }

    public static wd4 a() {
        wd4 wd4Var = b;
        if (wd4Var != null) {
            return wd4Var;
        }
        synchronized (wd4.class) {
            try {
                wd4 wd4Var2 = b;
                if (wd4Var2 != null) {
                    return wd4Var2;
                }
                wd4 wd4VarA = je4.a(wd4.class);
                b = wd4VarA;
                return wd4VarA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final qe4 b(qg4 qg4Var, int i) {
        su1.a(this.a.get(new ud4(qg4Var, i)));
        return null;
    }
}
