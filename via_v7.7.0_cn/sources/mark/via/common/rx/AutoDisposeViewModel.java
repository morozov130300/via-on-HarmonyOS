package mark.via.common.rx;

import autodispose2.lifecycle.LifecycleEndedException;
import defpackage.iw1;
import defpackage.kc;
import defpackage.p00;
import defpackage.rl1;
import defpackage.vl1;
import defpackage.wm3;
import defpackage.y70;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class AutoDisposeViewModel extends wm3 implements rl1 {
    public static final y70 e = new y70() { // from class: mark.via.common.rx.a
        @Override // defpackage.y70, defpackage.n71
        public final Object apply(Object obj) {
            return AutoDisposeViewModel.j((AutoDisposeViewModel.ViewModelEvent) obj);
        }
    };
    public final kc d = kc.U(ViewModelEvent.CREATED);

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public enum ViewModelEvent {
        CREATED,
        CLEARED
    }

    public static /* synthetic */ ViewModelEvent j(ViewModelEvent viewModelEvent) {
        if (viewModelEvent == ViewModelEvent.CREATED) {
            return ViewModelEvent.CLEARED;
        }
        throw new LifecycleEndedException("Cannot bind to ViewModel lifecycle after onCleared.");
    }

    @Override // defpackage.rl1
    public iw1 b() {
        return this.d.z();
    }

    @Override // defpackage.rl1
    public y70 c() {
        return e;
    }

    @Override // defpackage.fl2
    public p00 d() {
        return vl1.c(this);
    }

    @Override // defpackage.wm3
    public void h() {
        this.d.onNext(ViewModelEvent.CLEARED);
        super.h();
    }

    @Override // defpackage.rl1
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public ViewModelEvent a() {
        return (ViewModelEvent) this.d.V();
    }
}
