package io.reactivex.rxjava3.disposables;

import defpackage.wj0;
import defpackage.y71;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {
    public static wj0 a() {
        return EmptyDisposable.INSTANCE;
    }

    public static wj0 b() {
        return c(y71.b);
    }

    public static wj0 c(Runnable runnable) {
        Objects.requireNonNull(runnable, "run is null");
        return new RunnableDisposable(runnable);
    }
}
