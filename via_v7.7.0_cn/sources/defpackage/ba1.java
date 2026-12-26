package defpackage;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ba1 {
    public static volatile ba1 b;
    public final Set a = new HashSet();

    public static ba1 a() {
        ba1 ba1Var;
        ba1 ba1Var2 = b;
        if (ba1Var2 != null) {
            return ba1Var2;
        }
        synchronized (ba1.class) {
            try {
                ba1Var = b;
                if (ba1Var == null) {
                    ba1Var = new ba1();
                    b = ba1Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ba1Var;
    }

    public Set b() {
        Set setUnmodifiableSet;
        synchronized (this.a) {
            setUnmodifiableSet = Collections.unmodifiableSet(this.a);
        }
        return setUnmodifiableSet;
    }
}
