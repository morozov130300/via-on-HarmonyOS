package com.google.android.gms.internal.measurement;

import defpackage.ai4;
import defpackage.ih4;
import defpackage.jh4;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class k0 extends ih4 {
    @Override // defpackage.ih4
    public final /* synthetic */ int a(Object obj) {
        return ((jh4) obj).a();
    }

    @Override // defpackage.ih4
    public final /* synthetic */ int b(Object obj) {
        return ((jh4) obj).b();
    }

    @Override // defpackage.ih4
    public final /* bridge */ /* synthetic */ Object c(Object obj) {
        g0 g0Var = (g0) obj;
        jh4 jh4Var = g0Var.zzc;
        if (jh4Var != jh4.c()) {
            return jh4Var;
        }
        jh4 jh4VarF = jh4.f();
        g0Var.zzc = jh4VarF;
        return jh4VarF;
    }

    @Override // defpackage.ih4
    public final /* synthetic */ Object d(Object obj) {
        return ((g0) obj).zzc;
    }

    @Override // defpackage.ih4
    public final /* bridge */ /* synthetic */ Object e(Object obj, Object obj2) {
        if (!jh4.c().equals(obj2)) {
            if (jh4.c().equals(obj)) {
                return jh4.e((jh4) obj, (jh4) obj2);
            }
            ((jh4) obj).d((jh4) obj2);
        }
        return obj;
    }

    @Override // defpackage.ih4
    public final /* bridge */ /* synthetic */ void f(Object obj, int i, long j) {
        ((jh4) obj).j(i << 3, Long.valueOf(j));
    }

    @Override // defpackage.ih4
    public final void g(Object obj) {
        ((g0) obj).zzc.h();
    }

    @Override // defpackage.ih4
    public final /* synthetic */ void h(Object obj, Object obj2) {
        ((g0) obj).zzc = (jh4) obj2;
    }

    @Override // defpackage.ih4
    public final /* synthetic */ void i(Object obj, ai4 ai4Var) {
        ((jh4) obj).k(ai4Var);
    }
}
