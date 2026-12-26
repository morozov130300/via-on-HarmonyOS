package com.google.firebase.installations;

import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import defpackage.ba;
import defpackage.c10;
import defpackage.d31;
import defpackage.fe;
import defpackage.i10;
import defpackage.jl1;
import defpackage.k31;
import defpackage.ki0;
import defpackage.nb1;
import defpackage.o31;
import defpackage.ob1;
import defpackage.u00;
import defpackage.ua2;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    public static /* synthetic */ o31 a(c10 c10Var) {
        return new a((d31) c10Var.a(d31.class), c10Var.c(ob1.class), (ExecutorService) c10Var.h(ua2.a(ba.class, ExecutorService.class)), k31.a((Executor) c10Var.h(ua2.a(fe.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<u00> getComponents() {
        return Arrays.asList(u00.e(o31.class).g(LIBRARY_NAME).b(ki0.j(d31.class)).b(ki0.h(ob1.class)).b(ki0.i(ua2.a(ba.class, ExecutorService.class))).b(ki0.i(ua2.a(fe.class, Executor.class))).e(new i10() { // from class: p31
            @Override // defpackage.i10
            public final Object a(c10 c10Var) {
                return FirebaseInstallationsRegistrar.a(c10Var);
            }
        }).c(), nb1.a(), jl1.b(LIBRARY_NAME, "17.1.3"));
    }
}
