package defpackage;

import com.google.android.gms.internal.measurement.a0;
import com.google.android.gms.internal.measurement.b0;
import com.google.android.gms.internal.measurement.z;
import com.google.android.gms.internal.measurement.zzd;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class kx3 {
    public final k34 a;
    public f54 b;
    public final hs3 c;
    public final hn4 d;

    public kx3() {
        k34 k34Var = new k34();
        this.a = k34Var;
        this.b = k34Var.b.a();
        this.c = new hs3();
        this.d = new hn4();
        k34Var.d.a("internal.registerCallback", new Callable() { // from class: cs3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.c.b();
            }
        });
        k34Var.d.a("internal.eventLogger", new Callable() { // from class: cv3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new wc4(this.c.c);
            }
        });
    }

    public final hs3 a() {
        return this.c;
    }

    public final /* synthetic */ gt3 b() {
        return new sm4(this.d);
    }

    public final void c(a0 a0Var) throws zzd {
        gt3 gt3Var;
        try {
            this.b = this.a.b.a();
            if (this.a.a(this.b, (b0[]) a0Var.F().toArray(new b0[0])) instanceof zs3) {
                throw new IllegalStateException("Program loading failed");
            }
            for (z zVar : a0Var.D().G()) {
                List listF = zVar.F();
                String strE = zVar.E();
                Iterator it = listF.iterator();
                while (it.hasNext()) {
                    xt3 xt3VarA = this.a.a(this.b, (b0) it.next());
                    if (!(xt3VarA instanceof rt3)) {
                        throw new IllegalArgumentException("Invalid rule definition");
                    }
                    f54 f54Var = this.b;
                    if (f54Var.h(strE)) {
                        xt3 xt3VarD = f54Var.d(strE);
                        if (!(xt3VarD instanceof gt3)) {
                            throw new IllegalStateException("Invalid function name: ".concat(String.valueOf(strE)));
                        }
                        gt3Var = (gt3) xt3VarD;
                    } else {
                        gt3Var = null;
                    }
                    if (gt3Var == null) {
                        throw new IllegalStateException("Rule function is undefined: ".concat(String.valueOf(strE)));
                    }
                    gt3Var.a(this.b, Collections.singletonList(xt3VarA));
                }
            }
        } catch (Throwable th) {
            throw new zzd(th);
        }
    }

    public final void d(String str, Callable callable) {
        this.a.d.a(str, callable);
    }

    public final boolean e(gs3 gs3Var) throws zzd {
        try {
            this.c.d(gs3Var);
            this.a.c.g("runtime.counter", new dt3(Double.valueOf(0.0d)));
            this.d.b(this.b.a(), this.c);
            return g() || f();
        } catch (Throwable th) {
            throw new zzd(th);
        }
    }

    public final boolean f() {
        return !this.c.c().isEmpty();
    }

    public final boolean g() {
        hs3 hs3Var = this.c;
        return !hs3Var.b().equals(hs3Var.a());
    }
}
