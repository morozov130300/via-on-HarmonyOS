package defpackage;

import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class om4 extends gt3 {
    public final Callable m;

    public om4(String str, Callable callable) {
        super("internal.appMetadata");
        this.m = callable;
    }

    @Override // defpackage.gt3
    public final xt3 a(f54 f54Var, List list) {
        try {
            return i94.b(this.m.call());
        } catch (Exception unused) {
            return xt3.d;
        }
    }
}
