package androidx.lifecycle;

import android.os.Bundle;
import defpackage.dn3;
import defpackage.eg2;
import defpackage.o90;
import defpackage.py1;
import defpackage.rg1;
import defpackage.wj2;
import defpackage.xu;
import defpackage.y61;
import defpackage.zj2;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class SavedStateHandleSupport {
    public static final o90.b a = new b();
    public static final o90.b b = new c();
    public static final o90.b c = new a();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a implements o90.b {
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b implements o90.b {
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class c implements o90.b {
    }

    public static final i a(o90 o90Var) {
        o90Var.getClass();
        zj2 zj2Var = (zj2) o90Var.a(a);
        if (zj2Var == null) {
            py1.a("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        dn3 dn3Var = (dn3) o90Var.a(b);
        if (dn3Var == null) {
            py1.a("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle = (Bundle) o90Var.a(c);
        String str = (String) o90Var.a(k.c.c);
        if (str != null) {
            return b(zj2Var, dn3Var, str, bundle);
        }
        py1.a("CreationExtras must have a value by `VIEW_MODEL_KEY`");
        return null;
    }

    public static final i b(zj2 zj2Var, dn3 dn3Var, String str, Bundle bundle) {
        SavedStateHandlesProvider savedStateHandlesProviderD = d(zj2Var);
        wj2 wj2VarE = e(dn3Var);
        i iVar = (i) wj2VarE.j().get(str);
        if (iVar != null) {
            return iVar;
        }
        i iVarA = i.f.a(savedStateHandlesProviderD.a(str), bundle);
        wj2VarE.j().put(str, iVarA);
        return iVarA;
    }

    public static final void c(zj2 zj2Var) {
        zj2Var.getClass();
        Lifecycle.State stateB = zj2Var.e0().b();
        if (stateB != Lifecycle.State.INITIALIZED && stateB != Lifecycle.State.CREATED) {
            py1.a("Failed requirement.");
        } else if (zj2Var.M().c("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            SavedStateHandlesProvider savedStateHandlesProvider = new SavedStateHandlesProvider(zj2Var.M(), (dn3) zj2Var);
            zj2Var.M().g("androidx.lifecycle.internal.SavedStateHandlesProvider", savedStateHandlesProvider);
            zj2Var.e0().a(new SavedStateHandleAttacher(savedStateHandlesProvider));
        }
    }

    public static final SavedStateHandlesProvider d(zj2 zj2Var) {
        zj2Var.getClass();
        androidx.savedstate.a.c cVarC = zj2Var.M().c("androidx.lifecycle.internal.SavedStateHandlesProvider");
        SavedStateHandlesProvider savedStateHandlesProvider = cVarC instanceof SavedStateHandlesProvider ? (SavedStateHandlesProvider) cVarC : null;
        if (savedStateHandlesProvider != null) {
            return savedStateHandlesProvider;
        }
        xu.a("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
        return null;
    }

    public static final wj2 e(dn3 dn3Var) {
        dn3Var.getClass();
        rg1 rg1Var = new rg1();
        rg1Var.a(eg2.b(wj2.class), new y61() { // from class: androidx.lifecycle.SavedStateHandleSupport$savedStateHandlesVM$1$1
            @Override // defpackage.y61
            public final wj2 invoke(o90 o90Var) {
                o90Var.getClass();
                return new wj2();
            }
        });
        return (wj2) new k(dn3Var, rg1Var.b()).b("androidx.lifecycle.internal.SavedStateHandlesVM", wj2.class);
    }
}
