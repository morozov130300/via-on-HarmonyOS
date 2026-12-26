package defpackage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class zy2 extends pb {
    public LinearLayout o0;
    public Runnable p0;
    public final s73 q0 = new a(this);

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends s73 {
        public a(Fragment fragment) {
            super(fragment);
        }

        @Override // defpackage.s73
        public boolean l() {
            return zy2.this.l();
        }

        @Override // defpackage.s73
        public void n() {
            zy2.this.R2();
        }

        @Override // defpackage.s73
        public boolean o() {
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b extends ez1 {
        public b() {
        }

        @Override // defpackage.ez1
        public void a(View view) {
            sn3.J(zy2.this.o0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void A1() {
        this.p0 = null;
        super.A1();
    }

    public void Q2() {
        t93.e(this.o0);
    }

    public void R2() {
        if (I0().V0()) {
            return;
        }
        I0().e1();
    }

    @Override // androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        if (view.findViewById(sn3.a) != null) {
            f0().g().h(Y0(), this.q0);
        }
        Q2();
    }

    public boolean S2() {
        return true;
    }

    public boolean T2() {
        return true;
    }

    public final void U2(Runnable runnable) {
        this.p0 = runnable;
        runnable.run();
    }

    @Override // defpackage.pb, defpackage.cz1
    public void V(boolean z) {
        if (X0() == null) {
            return;
        }
        if (this.p0 == null) {
            super.V(z);
            return;
        }
        this.o0.setBackgroundResource(sn3.t(F()));
        pe3 pe3Var = (pe3) this.o0.findViewById(qe3.a);
        if (pe3Var != null) {
            pe3Var.o();
        }
        this.p0.run();
    }

    public abstract View V2(LayoutInflater layoutInflater, ViewGroup viewGroup);

    public View X2(View view) {
        return sn3.W(this, view, S2());
    }

    public boolean l() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View x1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        LinearLayout linearLayout = new LinearLayout(F());
        this.o0 = linearLayout;
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        this.o0.setOrientation(1);
        if (T2()) {
            pe3 pe3Var = new pe3(F());
            pe3Var.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            pe3Var.setOnClickListener(new b());
            W2(pe3Var);
            this.o0.addView(pe3Var);
        }
        this.o0.addView(V2(layoutInflater, viewGroup));
        return X2(this.o0);
    }

    public void W2(pe3 pe3Var) {
    }
}
