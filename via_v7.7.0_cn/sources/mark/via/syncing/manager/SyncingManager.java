package mark.via.syncing.manager;

import defpackage.iw1;
import defpackage.o83;
import defpackage.z73;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public interface SyncingManager {

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public enum Mode {
        AUTO,
        SYNC,
        PUSH,
        PULL
    }

    z73 a();

    iw1 b();

    void c(Mode mode);

    void d(z73 z73Var);

    o83 e(boolean z);

    long f();

    boolean g();

    void h(Callable callable, boolean z);
}
