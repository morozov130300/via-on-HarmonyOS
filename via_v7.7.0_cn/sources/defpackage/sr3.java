package defpackage;

import android.os.Bundle;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class sr3 extends lz3 {
    public final p54 a;
    public final da4 b;

    public sr3(p54 p54Var) {
        super(null);
        c82.h(p54Var);
        this.a = p54Var;
        this.b = p54Var.I();
    }

    @Override // defpackage.ea4
    public final long a() {
        return this.a.N().t0();
    }

    @Override // defpackage.ea4
    public final int b(String str) {
        this.b.Q(str);
        return 25;
    }

    @Override // defpackage.ea4
    public final String e() {
        return this.b.V();
    }

    @Override // defpackage.ea4
    public final String f() {
        return this.b.W();
    }

    @Override // defpackage.ea4
    public final String i() {
        return this.b.X();
    }

    @Override // defpackage.ea4
    public final String j() {
        return this.b.V();
    }

    @Override // defpackage.ea4
    public final List k(String str, String str2) {
        return this.b.Z(str, str2);
    }

    @Override // defpackage.ea4
    public final Map l(String str, String str2, boolean z) {
        return this.b.a0(str, str2, z);
    }

    @Override // defpackage.ea4
    public final void m(Bundle bundle) {
        this.b.D(bundle);
    }

    @Override // defpackage.ea4
    public final void n(String str, String str2, Bundle bundle) {
        this.b.r(str, str2, bundle);
    }

    @Override // defpackage.ea4
    public final void o(String str) {
        this.a.y().l(str, this.a.a().b());
    }

    @Override // defpackage.ea4
    public final void p(String str, String str2, Bundle bundle) {
        this.a.I().o(str, str2, bundle);
    }

    @Override // defpackage.ea4
    public final void q(String str) {
        this.a.y().m(str, this.a.a().b());
    }
}
