package defpackage;

import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ku1 extends g5 {
    public final a a;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {
        void H(boolean z, boolean z2, Message message);

        void o(f5 f5Var);
    }

    public ku1(a aVar) {
        this.a = aVar;
    }

    @Override // defpackage.g5
    public boolean b(f5 f5Var) {
        this.a.o(f5Var);
        return true;
    }

    @Override // defpackage.g5
    public boolean e(f5 f5Var, boolean z, boolean z2, Message message) {
        if (f5Var != null && f5Var.isShown() && message != null) {
            this.a.H(z, z2, message);
        }
        return true;
    }
}
