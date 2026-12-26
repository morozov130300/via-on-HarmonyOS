package defpackage;

import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class fi2 {
    public final Set a = new LinkedHashSet();

    public synchronized void a(ei2 ei2Var) {
        this.a.remove(ei2Var);
    }

    public synchronized void b(ei2 ei2Var) {
        this.a.add(ei2Var);
    }

    public synchronized boolean c(ei2 ei2Var) {
        return this.a.contains(ei2Var);
    }
}
