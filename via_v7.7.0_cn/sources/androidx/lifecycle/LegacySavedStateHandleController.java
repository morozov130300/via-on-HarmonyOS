package androidx.lifecycle;

import android.os.Bundle;
import defpackage.cn3;
import defpackage.dn3;
import defpackage.ql1;
import defpackage.wm3;
import defpackage.xu;
import defpackage.zj2;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class LegacySavedStateHandleController {
    public static final LegacySavedStateHandleController a = new LegacySavedStateHandleController();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a implements androidx.savedstate.a.InterfaceC0018a {
        @Override // androidx.savedstate.a.InterfaceC0018a
        public void a(zj2 zj2Var) {
            zj2Var.getClass();
            if (!(zj2Var instanceof dn3)) {
                xu.a("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                return;
            }
            cn3 cn3VarA = ((dn3) zj2Var).A();
            androidx.savedstate.a aVarM = zj2Var.M();
            Iterator it = cn3VarA.c().iterator();
            while (it.hasNext()) {
                wm3 wm3VarB = cn3VarA.b((String) it.next());
                wm3VarB.getClass();
                LegacySavedStateHandleController.a(wm3VarB, aVarM, zj2Var.e0());
            }
            if (cn3VarA.c().isEmpty()) {
                return;
            }
            aVarM.h(a.class);
        }
    }

    public static final void a(wm3 wm3Var, androidx.savedstate.a aVar, Lifecycle lifecycle) {
        wm3Var.getClass();
        aVar.getClass();
        lifecycle.getClass();
        SavedStateHandleController savedStateHandleController = (SavedStateHandleController) wm3Var.g("androidx.lifecycle.savedstate.vm.tag");
        if (savedStateHandleController == null || savedStateHandleController.g()) {
            return;
        }
        savedStateHandleController.a(aVar, lifecycle);
        a.c(aVar, lifecycle);
    }

    public static final SavedStateHandleController b(androidx.savedstate.a aVar, Lifecycle lifecycle, String str, Bundle bundle) {
        aVar.getClass();
        lifecycle.getClass();
        str.getClass();
        SavedStateHandleController savedStateHandleController = new SavedStateHandleController(str, i.f.a(aVar.b(str), bundle));
        savedStateHandleController.a(aVar, lifecycle);
        a.c(aVar, lifecycle);
        return savedStateHandleController;
    }

    public final void c(final androidx.savedstate.a aVar, final Lifecycle lifecycle) {
        Lifecycle.State stateB = lifecycle.b();
        if (stateB == Lifecycle.State.INITIALIZED || stateB.isAtLeast(Lifecycle.State.STARTED)) {
            aVar.h(a.class);
        } else {
            lifecycle.a(new d() { // from class: androidx.lifecycle.LegacySavedStateHandleController$tryToAddRecreator$1
                @Override // androidx.lifecycle.d
                public void b(ql1 ql1Var, Lifecycle.Event event) {
                    ql1Var.getClass();
                    event.getClass();
                    if (event == Lifecycle.Event.ON_START) {
                        lifecycle.c(this);
                        aVar.h(LegacySavedStateHandleController.a.class);
                    }
                }
            });
        }
    }
}
