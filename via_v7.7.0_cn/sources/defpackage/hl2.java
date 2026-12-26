package defpackage;

import autodispose2.OutsideScopeException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class hl2 {
    public static /* synthetic */ p00 a(fl2 fl2Var) {
        try {
            return fl2Var.d();
        } catch (OutsideScopeException e) {
            l20 l20VarA = x7.a();
            if (l20VarA == null) {
                return g00.f(e);
            }
            l20VarA.accept(e);
            return g00.c();
        }
    }

    public static g00 b(final fl2 fl2Var) {
        return g00.e(new k73() { // from class: gl2
            @Override // defpackage.k73
            public final Object get() {
                return hl2.a(fl2Var);
            }
        });
    }
}
