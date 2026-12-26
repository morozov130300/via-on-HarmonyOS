package defpackage;

import java.util.concurrent.Executor;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class hg0 implements rk2 {
    public static final Logger f = Logger.getLogger(pg3.class.getName());
    public final kr3 a;
    public final Executor b;
    public final z9 c;
    public final ax0 d;
    public final x73 e;

    public hg0(Executor executor, z9 z9Var, kr3 kr3Var, ax0 ax0Var, x73 x73Var) {
        this.b = executor;
        this.c = z9Var;
        this.a = kr3Var;
        this.d = ax0Var;
        this.e = x73Var;
    }

    public static /* synthetic */ Object b(hg0 hg0Var, kg3 kg3Var, rw0 rw0Var) {
        hg0Var.d.Q(kg3Var, rw0Var);
        hg0Var.a.a(kg3Var, 1);
        return null;
    }

    public static /* synthetic */ void c(final hg0 hg0Var, final kg3 kg3Var, sg3 sg3Var, rw0 rw0Var) {
        hg0Var.getClass();
        try {
            jg3 jg3VarA = hg0Var.c.a(kg3Var.b());
            if (jg3VarA == null) {
                String str = String.format("Transport backend '%s' is not registered", kg3Var.b());
                f.warning(str);
                sg3Var.a(new IllegalArgumentException(str));
            } else {
                final rw0 rw0VarB = jg3VarA.b(rw0Var);
                hg0Var.e.e(new x73.a() { // from class: gg0
                    @Override // x73.a
                    public final Object a() {
                        return hg0.b(this.a, kg3Var, rw0VarB);
                    }
                });
                sg3Var.a(null);
            }
        } catch (Exception e) {
            f.warning("Error scheduling event " + e.getMessage());
            sg3Var.a(e);
        }
    }

    @Override // defpackage.rk2
    public void a(final kg3 kg3Var, final rw0 rw0Var, final sg3 sg3Var) {
        this.b.execute(new Runnable() { // from class: fg0
            @Override // java.lang.Runnable
            public final void run() {
                hg0.c(this.c, kg3Var, sg3Var, rw0Var);
            }
        });
    }
}
