package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import defpackage.ak2;
import defpackage.l4;
import defpackage.o90;
import defpackage.py1;
import defpackage.wm3;
import defpackage.xu;
import defpackage.zj2;
import java.lang.reflect.Constructor;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class j extends k.d implements k.b {
    public Application a;
    public final k.b b;
    public Bundle c;
    public Lifecycle d;
    public androidx.savedstate.a e;

    public j(Application application, zj2 zj2Var, Bundle bundle) {
        zj2Var.getClass();
        this.e = zj2Var.M();
        this.d = zj2Var.e0();
        this.c = bundle;
        this.a = application;
        this.b = application != null ? k.a.e.b(application) : new k.a();
    }

    @Override // androidx.lifecycle.k.b
    public wm3 a(Class cls) {
        cls.getClass();
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return d(canonicalName, cls);
        }
        py1.a("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override // androidx.lifecycle.k.b
    public wm3 b(Class cls, o90 o90Var) {
        cls.getClass();
        o90Var.getClass();
        String str = (String) o90Var.a(k.c.c);
        if (str == null) {
            xu.a("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        if (o90Var.a(SavedStateHandleSupport.a) == null || o90Var.a(SavedStateHandleSupport.b) == null) {
            if (this.d != null) {
                return d(str, cls);
            }
            xu.a("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        Application application = (Application) o90Var.a(k.a.g);
        boolean zIsAssignableFrom = l4.class.isAssignableFrom(cls);
        Constructor constructorC = (!zIsAssignableFrom || application == null) ? ak2.c(cls, ak2.b) : ak2.c(cls, ak2.a);
        if (constructorC == null) {
            return this.b.b(cls, o90Var);
        }
        return (!zIsAssignableFrom || application == null) ? ak2.d(cls, constructorC, SavedStateHandleSupport.a(o90Var)) : ak2.d(cls, constructorC, application, SavedStateHandleSupport.a(o90Var));
    }

    @Override // androidx.lifecycle.k.d
    public void c(wm3 wm3Var) {
        wm3Var.getClass();
        if (this.d != null) {
            androidx.savedstate.a aVar = this.e;
            aVar.getClass();
            Lifecycle lifecycle = this.d;
            lifecycle.getClass();
            LegacySavedStateHandleController.a(wm3Var, aVar, lifecycle);
        }
    }

    public final wm3 d(String str, Class cls) {
        wm3 wm3VarD;
        Application application;
        str.getClass();
        cls.getClass();
        Lifecycle lifecycle = this.d;
        if (lifecycle == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = l4.class.isAssignableFrom(cls);
        Constructor constructorC = (!zIsAssignableFrom || this.a == null) ? ak2.c(cls, ak2.b) : ak2.c(cls, ak2.a);
        if (constructorC == null) {
            return this.a != null ? this.b.a(cls) : k.c.a.a().a(cls);
        }
        androidx.savedstate.a aVar = this.e;
        aVar.getClass();
        SavedStateHandleController savedStateHandleControllerB = LegacySavedStateHandleController.b(aVar, lifecycle, str, this.c);
        if (!zIsAssignableFrom || (application = this.a) == null) {
            wm3VarD = ak2.d(cls, constructorC, savedStateHandleControllerB.e());
        } else {
            application.getClass();
            wm3VarD = ak2.d(cls, constructorC, application, savedStateHandleControllerB.e());
        }
        wm3VarD.i("androidx.lifecycle.savedstate.vm.tag", savedStateHandleControllerB);
        return wm3VarD;
    }
}
