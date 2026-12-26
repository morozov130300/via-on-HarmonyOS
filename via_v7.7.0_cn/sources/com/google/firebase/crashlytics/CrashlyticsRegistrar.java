package com.google.firebase.crashlytics;

import com.google.firebase.components.ComponentRegistrar;
import defpackage.c10;
import defpackage.d31;
import defpackage.i10;
import defpackage.j31;
import defpackage.jl1;
import defpackage.k3;
import defpackage.ki0;
import defpackage.m80;
import defpackage.o31;
import defpackage.u00;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    public final j31 b(c10 c10Var) {
        return j31.a((d31) c10Var.a(d31.class), (o31) c10Var.a(o31.class), c10Var.i(m80.class), c10Var.i(k3.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        return Arrays.asList(u00.e(j31.class).g("fire-cls").b(ki0.j(d31.class)).b(ki0.j(o31.class)).b(ki0.a(m80.class)).b(ki0.a(k3.class)).e(new i10() { // from class: r80
            @Override // defpackage.i10
            public final Object a(c10 c10Var) {
                return this.a.b(c10Var);
            }
        }).d().c(), jl1.b("fire-cls", "18.3.7"));
    }
}
