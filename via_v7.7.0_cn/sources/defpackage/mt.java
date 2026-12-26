package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mt implements Callable {
    public final /* synthetic */ qt c;

    public /* synthetic */ mt(qt qtVar) {
        this.c = qtVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.c.J0();
    }
}
