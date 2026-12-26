package defpackage;

import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ir3 {
    public final Executor a;
    public final ax0 b;
    public final kr3 c;
    public final x73 d;

    public ir3(Executor executor, ax0 ax0Var, kr3 kr3Var, x73 x73Var) {
        this.a = executor;
        this.b = ax0Var;
        this.c = kr3Var;
        this.d = x73Var;
    }

    public static /* synthetic */ Object a(ir3 ir3Var) {
        Iterator it = ir3Var.b.E().iterator();
        while (it.hasNext()) {
            ir3Var.c.a((kg3) it.next(), 1);
        }
        return null;
    }

    public void c() {
        this.a.execute(new Runnable() { // from class: gr3
            @Override // java.lang.Runnable
            public final void run() {
                ir3 ir3Var = this.c;
                ir3Var.d.e(new x73.a() { // from class: hr3
                    @Override // x73.a
                    public final Object a() {
                        return ir3.a(ir3Var);
                    }
                });
            }
        });
    }
}
