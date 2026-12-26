package defpackage;

import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class rz1 implements qz1 {
    public ConcurrentLinkedQueue c = null;

    @Override // defpackage.qz1
    public void S(rl0 rl0Var, long j, long j2) {
        ConcurrentLinkedQueue concurrentLinkedQueue = this.c;
        if (concurrentLinkedQueue == null) {
            return;
        }
        Iterator it = concurrentLinkedQueue.iterator();
        while (it.hasNext()) {
            ((qz1) it.next()).S(rl0Var, j, j2);
        }
    }

    public void a(qz1 qz1Var) {
        if (qz1Var == null) {
            return;
        }
        ConcurrentLinkedQueue concurrentLinkedQueue = this.c;
        if (concurrentLinkedQueue == null) {
            concurrentLinkedQueue = new ConcurrentLinkedQueue();
            this.c = concurrentLinkedQueue;
        }
        if (concurrentLinkedQueue.contains(qz1Var)) {
            return;
        }
        this.c.add(qz1Var);
    }

    public void b(qz1 qz1Var) {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        if (qz1Var == null || (concurrentLinkedQueue = this.c) == null || !concurrentLinkedQueue.remove(qz1Var) || this.c.size() != 0) {
            return;
        }
        this.c = null;
    }
}
