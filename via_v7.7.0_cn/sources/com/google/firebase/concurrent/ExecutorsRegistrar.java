package com.google.firebase.concurrent;

import android.os.Build;
import android.os.StrictMode;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.concurrent.UiExecutor;
import defpackage.ba;
import defpackage.c10;
import defpackage.ei0;
import defpackage.fe;
import defpackage.i10;
import defpackage.kb0;
import defpackage.ph3;
import defpackage.q92;
import defpackage.tk1;
import defpackage.u00;
import defpackage.ua2;
import defpackage.wl1;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {
    public static final tk1 a = new tk1(new q92() { // from class: qx0
        @Override // defpackage.q92
        public final Object get() {
            return ExecutorsRegistrar.m(Executors.newFixedThreadPool(4, ExecutorsRegistrar.k("Firebase Background", 10, ExecutorsRegistrar.i())));
        }
    });
    public static final tk1 b = new tk1(new q92() { // from class: rx0
        @Override // defpackage.q92
        public final Object get() {
            return ExecutorsRegistrar.m(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), ExecutorsRegistrar.k("Firebase Lite", 0, ExecutorsRegistrar.l())));
        }
    });
    public static final tk1 c = new tk1(new q92() { // from class: sx0
        @Override // defpackage.q92
        public final Object get() {
            return ExecutorsRegistrar.m(Executors.newCachedThreadPool(ExecutorsRegistrar.j("Firebase Blocking", 11)));
        }
    });
    public static final tk1 d = new tk1(new q92() { // from class: tx0
        @Override // defpackage.q92
        public final Object get() {
            return Executors.newSingleThreadScheduledExecutor(ExecutorsRegistrar.j("Firebase Scheduler", 0));
        }
    });

    public static /* synthetic */ ScheduledExecutorService a(c10 c10Var) {
        return (ScheduledExecutorService) b.get();
    }

    public static /* synthetic */ ScheduledExecutorService e(c10 c10Var) {
        return (ScheduledExecutorService) c.get();
    }

    public static /* synthetic */ ScheduledExecutorService g(c10 c10Var) {
        return (ScheduledExecutorService) a.get();
    }

    public static StrictMode.ThreadPolicy i() {
        StrictMode.ThreadPolicy.Builder builderDetectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        int i = Build.VERSION.SDK_INT;
        if (i >= 23) {
            builderDetectNetwork.detectResourceMismatches();
            if (i >= 26) {
                builderDetectNetwork.detectUnbufferedIo();
            }
        }
        return builderDetectNetwork.penaltyLog().build();
    }

    public static ThreadFactory j(String str, int i) {
        return new kb0(str, i, null);
    }

    public static ThreadFactory k(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        return new kb0(str, i, threadPolicy);
    }

    public static StrictMode.ThreadPolicy l() {
        return new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build();
    }

    public static ScheduledExecutorService m(ExecutorService executorService) {
        return new ei0(executorService, (ScheduledExecutorService) d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        return Arrays.asList(u00.d(ua2.a(ba.class, ScheduledExecutorService.class), ua2.a(ba.class, ExecutorService.class), ua2.a(ba.class, Executor.class)).e(new i10() { // from class: ux0
            @Override // defpackage.i10
            public final Object a(c10 c10Var) {
                return ExecutorsRegistrar.g(c10Var);
            }
        }).c(), u00.d(ua2.a(fe.class, ScheduledExecutorService.class), ua2.a(fe.class, ExecutorService.class), ua2.a(fe.class, Executor.class)).e(new i10() { // from class: vx0
            @Override // defpackage.i10
            public final Object a(c10 c10Var) {
                return ExecutorsRegistrar.e(c10Var);
            }
        }).c(), u00.d(ua2.a(wl1.class, ScheduledExecutorService.class), ua2.a(wl1.class, ExecutorService.class), ua2.a(wl1.class, Executor.class)).e(new i10() { // from class: wx0
            @Override // defpackage.i10
            public final Object a(c10 c10Var) {
                return ExecutorsRegistrar.a(c10Var);
            }
        }).c(), u00.c(ua2.a(ph3.class, Executor.class)).e(new i10() { // from class: xx0
            @Override // defpackage.i10
            public final Object a(c10 c10Var) {
                return UiExecutor.INSTANCE;
            }
        }).c());
    }
}
