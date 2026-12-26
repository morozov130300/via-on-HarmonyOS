package defpackage;

import com.google.android.gms.internal.measurement.b0;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class k34 {
    public final lu3 a;
    public final f54 b;
    public final f54 c;
    public final db4 d;

    public k34() {
        lu3 lu3Var = new lu3();
        this.a = lu3Var;
        f54 f54Var = new f54(null, lu3Var);
        this.c = f54Var;
        this.b = f54Var.a();
        db4 db4Var = new db4();
        this.d = db4Var;
        f54Var.g("require", new vm4(db4Var));
        db4Var.a("internal.platform", new Callable() { // from class: j14
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new en4();
            }
        });
        f54Var.g("runtime.counter", new dt3(Double.valueOf(0.0d)));
    }

    public final xt3 a(f54 f54Var, b0... b0VarArr) {
        xt3 xt3VarA = xt3.d;
        for (b0 b0Var : b0VarArr) {
            xt3VarA = i94.a(b0Var);
            c74.c(this.c);
            if ((xt3VarA instanceof zt3) || (xt3VarA instanceof vt3)) {
                xt3VarA = this.a.a(f54Var, xt3VarA);
            }
        }
        return xt3VarA;
    }
}
