package com.google.android.gms.internal.measurement;

import defpackage.ac4;
import defpackage.ah4;
import defpackage.ai4;
import defpackage.ih4;
import defpackage.jh4;
import defpackage.qg4;
import defpackage.su1;
import defpackage.yd4;
import defpackage.yg4;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class j0 implements yg4 {
    public final qg4 a;
    public final ih4 b;
    public final boolean c;
    public final yd4 d;

    public j0(ih4 ih4Var, yd4 yd4Var, qg4 qg4Var) {
        this.b = ih4Var;
        this.c = yd4Var.c(qg4Var);
        this.d = yd4Var;
        this.a = qg4Var;
    }

    public static j0 j(ih4 ih4Var, yd4 yd4Var, qg4 qg4Var) {
        return new j0(ih4Var, yd4Var, qg4Var);
    }

    @Override // defpackage.yg4
    public final void a(Object obj) {
        this.b.g(obj);
        this.d.b(obj);
    }

    @Override // defpackage.yg4
    public final boolean b(Object obj) {
        this.d.a(obj);
        throw null;
    }

    @Override // defpackage.yg4
    public final int c(Object obj) {
        int iHashCode = this.b.d(obj).hashCode();
        if (!this.c) {
            return iHashCode;
        }
        this.d.a(obj);
        throw null;
    }

    @Override // defpackage.yg4
    public final Object d() {
        qg4 qg4Var = this.a;
        return qg4Var instanceof g0 ? ((g0) qg4Var).o() : qg4Var.g().d();
    }

    @Override // defpackage.yg4
    public final int e(Object obj) {
        ih4 ih4Var = this.b;
        int iB = ih4Var.b(ih4Var.d(obj));
        if (!this.c) {
            return iB;
        }
        this.d.a(obj);
        throw null;
    }

    @Override // defpackage.yg4
    public final void f(Object obj, Object obj2) {
        ah4.b(this.b, obj, obj2);
        if (this.c) {
            this.d.a(obj2);
            throw null;
        }
    }

    @Override // defpackage.yg4
    public final boolean g(Object obj, Object obj2) {
        if (!this.b.d(obj).equals(this.b.d(obj2))) {
            return false;
        }
        if (!this.c) {
            return true;
        }
        this.d.a(obj);
        this.d.a(obj2);
        throw null;
    }

    @Override // defpackage.yg4
    public final void h(Object obj, byte[] bArr, int i, int i2, ac4 ac4Var) {
        g0 g0Var = (g0) obj;
        if (g0Var.zzc == jh4.c()) {
            g0Var.zzc = jh4.f();
        }
        su1.a(obj);
        throw null;
    }

    @Override // defpackage.yg4
    public final void i(Object obj, ai4 ai4Var) {
        this.d.a(obj);
        throw null;
    }
}
