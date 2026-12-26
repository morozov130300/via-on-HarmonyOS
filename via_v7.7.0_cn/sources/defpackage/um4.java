package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class um4 extends cn4 {
    public final Callable f;

    public /* synthetic */ um4(Callable callable, rm4 rm4Var) {
        super();
        this.f = callable;
    }

    @Override // defpackage.cn4
    public final String a() {
        try {
            return (String) this.f.call();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
