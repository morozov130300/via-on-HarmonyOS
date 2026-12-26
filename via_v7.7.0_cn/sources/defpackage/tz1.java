package defpackage;

import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class tz1 implements sz1 {
    public ConcurrentLinkedQueue c = null;

    public void a(sz1 sz1Var) {
        if (sz1Var == null) {
            return;
        }
        ConcurrentLinkedQueue concurrentLinkedQueue = this.c;
        if (concurrentLinkedQueue == null) {
            concurrentLinkedQueue = new ConcurrentLinkedQueue();
            this.c = concurrentLinkedQueue;
        }
        if (concurrentLinkedQueue.contains(sz1Var)) {
            return;
        }
        this.c.add(sz1Var);
    }

    public void b(sz1 sz1Var) {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        if (sz1Var == null || (concurrentLinkedQueue = this.c) == null || !concurrentLinkedQueue.remove(sz1Var) || this.c.size() != 0) {
            return;
        }
        this.c = null;
    }

    @Override // defpackage.sz1
    public void v(rl0 rl0Var, int i, int i2) {
        ConcurrentLinkedQueue concurrentLinkedQueue = this.c;
        if (concurrentLinkedQueue == null) {
            return;
        }
        Iterator it = concurrentLinkedQueue.iterator();
        while (it.hasNext()) {
            ((sz1) it.next()).v(rl0Var, i, i2);
        }
    }
}
