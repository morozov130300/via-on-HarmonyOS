package defpackage;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class x41 extends ne3 {
    public ne3 e;

    public x41(ne3 ne3Var) {
        if (ne3Var != null) {
            this.e = ne3Var;
        } else {
            py1.a("delegate == null");
            throw null;
        }
    }

    @Override // defpackage.ne3
    public ne3 a() {
        return this.e.a();
    }

    @Override // defpackage.ne3
    public ne3 b() {
        return this.e.b();
    }

    @Override // defpackage.ne3
    public long c() {
        return this.e.c();
    }

    @Override // defpackage.ne3
    public ne3 d(long j) {
        return this.e.d(j);
    }

    @Override // defpackage.ne3
    public boolean e() {
        return this.e.e();
    }

    @Override // defpackage.ne3
    public void f() throws InterruptedIOException {
        this.e.f();
    }

    @Override // defpackage.ne3
    public ne3 g(long j, TimeUnit timeUnit) {
        return this.e.g(j, timeUnit);
    }

    public final ne3 i() {
        return this.e;
    }

    public final x41 j(ne3 ne3Var) {
        if (ne3Var != null) {
            this.e = ne3Var;
            return this;
        }
        py1.a("delegate == null");
        return null;
    }
}
