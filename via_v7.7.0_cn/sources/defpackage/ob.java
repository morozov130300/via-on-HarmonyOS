package defpackage;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ob extends gj0 {
    @Override // androidx.fragment.app.Fragment
    public void O1() {
        Window window;
        super.O1();
        Dialog dialogW2 = W2();
        if (dialogW2 == null || (window = dialogW2.getWindow()) == null) {
            return;
        }
        int iMin = Math.min(sn3.f(F(), 384.0f), sn3.l(F()) - sn3.f(F(), 72.0f));
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = iMin;
        attributes.gravity = 17;
        window.setAttributes(attributes);
        if (mj0.i(F())) {
            t93.q(window, true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        Dialog dialogW2 = W2();
        if (dialogW2 != null) {
            gf.b(dialogW2.getWindow());
        }
    }

    @Override // defpackage.gj0, androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        d3(1, fc2.f);
    }
}
