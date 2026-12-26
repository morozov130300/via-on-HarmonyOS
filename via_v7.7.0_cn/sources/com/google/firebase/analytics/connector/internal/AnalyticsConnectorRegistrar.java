package com.google.firebase.analytics.connector.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.d31;
import defpackage.g73;
import defpackage.i10;
import defpackage.jl1;
import defpackage.k3;
import defpackage.ki0;
import defpackage.u00;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<u00> getComponents() {
        return Arrays.asList(u00.e(k3.class).b(ki0.j(d31.class)).b(ki0.j(Context.class)).b(ki0.j(g73.class)).e(new i10() { // from class: tu3
            @Override // defpackage.i10
            public final Object a(c10 c10Var) {
                return l3.c((d31) c10Var.a(d31.class), (Context) c10Var.a(Context.class), (g73) c10Var.a(g73.class));
            }
        }).d().c(), jl1.b("fire-analytics", "21.3.0"));
    }
}
