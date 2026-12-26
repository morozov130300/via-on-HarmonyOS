package defpackage;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class pb extends Fragment implements cz1 {
    @Override // androidx.fragment.app.Fragment
    public void J1() {
        View viewX0 = X0();
        if (viewX0 != null) {
            viewX0.setImportantForAccessibility(4);
        }
        super.J1();
    }

    @Override // androidx.fragment.app.Fragment
    public void O1() {
        super.O1();
        View viewX0 = X0();
        if (viewX0 != null) {
            viewX0.setImportantForAccessibility(0);
        }
    }

    @Override // defpackage.cz1
    public void V(boolean z) {
        if (X0() == null) {
            return;
        }
        FragmentManager fragmentManagerI0 = I0();
        fragmentManagerI0.q().n(this).i();
        fragmentManagerI0.q().h(this).i();
    }
}
