package androidx.lifecycle;

import android.os.Bundle;
import defpackage.ai1;
import defpackage.dn3;
import defpackage.sk1;
import defpackage.w61;
import defpackage.wj2;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class SavedStateHandlesProvider implements androidx.savedstate.a.c {
    public final androidx.savedstate.a a;
    public boolean b;
    public Bundle c;
    public final sk1 d;

    public SavedStateHandlesProvider(androidx.savedstate.a aVar, final dn3 dn3Var) {
        aVar.getClass();
        dn3Var.getClass();
        this.a = aVar;
        this.d = kotlin.a.a(new w61() { // from class: androidx.lifecycle.SavedStateHandlesProvider$viewModel$2
            {
                super(0);
            }

            @Override // defpackage.w61
            public final wj2 invoke() {
                return SavedStateHandleSupport.e(dn3Var);
            }
        });
    }

    public final Bundle a(String str) {
        str.getClass();
        d();
        Bundle bundle = this.c;
        Bundle bundle2 = bundle != null ? bundle.getBundle(str) : null;
        Bundle bundle3 = this.c;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.c;
        if (bundle4 != null && bundle4.isEmpty()) {
            this.c = null;
        }
        return bundle2;
    }

    @Override // androidx.savedstate.a.c
    public Bundle b() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : c().j().entrySet()) {
            String str = (String) entry.getKey();
            Bundle bundleB = ((i) entry.getValue()).c().b();
            if (!ai1.a(bundleB, Bundle.EMPTY)) {
                bundle.putBundle(str, bundleB);
            }
        }
        this.b = false;
        return bundle;
    }

    public final wj2 c() {
        return (wj2) this.d.getValue();
    }

    public final void d() {
        if (this.b) {
            return;
        }
        this.c = this.a.b("androidx.lifecycle.internal.SavedStateHandlesProvider");
        this.b = true;
        c();
    }
}
