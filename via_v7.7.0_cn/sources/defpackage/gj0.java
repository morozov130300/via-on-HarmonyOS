package defpackage;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.h;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class gj0 extends Fragment implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public boolean A0;
    public boolean B0;
    public boolean C0;
    public Handler o0;
    public boolean x0;
    public Dialog z0;
    public Runnable p0 = new a();
    public DialogInterface.OnCancelListener q0 = new b();
    public DialogInterface.OnDismissListener r0 = new c();
    public int s0 = 0;
    public int t0 = 0;
    public boolean u0 = true;
    public boolean v0 = true;
    public int w0 = -1;
    public fx1 y0 = new d();
    public boolean D0 = false;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            gj0.this.r0.onDismiss(gj0.this.z0);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements DialogInterface.OnCancelListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            if (gj0.this.z0 != null) {
                gj0 gj0Var = gj0.this;
                gj0Var.onCancel(gj0Var.z0);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c implements DialogInterface.OnDismissListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (gj0.this.z0 != null) {
                gj0 gj0Var = gj0.this;
                gj0Var.onDismiss(gj0Var.z0);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class d implements fx1 {
        public d() {
        }

        @Override // defpackage.fx1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ql1 ql1Var) {
            if (ql1Var == null || !gj0.this.v0) {
                return;
            }
            View viewY2 = gj0.this.y2();
            if (viewY2.getParent() != null) {
                xu.a("DialogFragment can not be attached to a container view");
                return;
            }
            if (gj0.this.z0 != null) {
                if (FragmentManager.O0(3)) {
                    Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + gj0.this.z0);
                }
                gj0.this.z0.setContentView(viewY2);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class e extends g51 {
        public final /* synthetic */ g51 c;

        public e(g51 g51Var) {
            this.c = g51Var;
        }

        @Override // defpackage.g51
        public View i(int i) {
            return this.c.o() ? this.c.i(i) : gj0.this.Z2(i);
        }

        @Override // defpackage.g51
        public boolean o() {
            return this.c.o() || gj0.this.a3();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void A1() {
        super.A1();
        Dialog dialog = this.z0;
        if (dialog != null) {
            this.A0 = true;
            dialog.setOnDismissListener(null);
            this.z0.dismiss();
            if (!this.B0) {
                onDismiss(this.z0);
            }
            this.z0 = null;
            this.D0 = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void B1() {
        super.B1();
        if (!this.C0 && !this.B0) {
            this.B0 = true;
        }
        Z0().l(this.y0);
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater C1(Bundle bundle) {
        LayoutInflater layoutInflaterC1 = super.C1(bundle);
        if (this.v0 && !this.x0) {
            b3(bundle);
            if (FragmentManager.O0(2)) {
                Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
            }
            Dialog dialog = this.z0;
            if (dialog != null) {
                return layoutInflaterC1.cloneInContext(dialog.getContext());
            }
        } else if (FragmentManager.O0(2)) {
            String str = "getting layout inflater for DialogFragment " + this;
            if (!this.v0) {
                Log.d("FragmentManager", "mShowsDialog = false: ".concat(str));
                return layoutInflaterC1;
            }
            Log.d("FragmentManager", "mCreatingDialog = true: ".concat(str));
        }
        return layoutInflaterC1;
    }

    @Override // androidx.fragment.app.Fragment
    public void P1(Bundle bundle) {
        super.P1(bundle);
        Dialog dialog = this.z0;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i = this.s0;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.t0;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z = this.u0;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.v0;
        if (!z2) {
            bundle.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.w0;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void Q1() {
        super.Q1();
        Dialog dialog = this.z0;
        if (dialog != null) {
            this.A0 = false;
            dialog.show();
            View decorView = this.z0.getWindow().getDecorView();
            in3.a(decorView, this);
            ln3.a(decorView, this);
            kn3.a(decorView, this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void R1() {
        super.R1();
        Dialog dialog = this.z0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void T1(Bundle bundle) {
        Bundle bundle2;
        super.T1(bundle);
        if (this.z0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.z0.onRestoreInstanceState(bundle2);
    }

    public void T2() {
        V2(false, false, false);
    }

    public void U2() {
        V2(true, false, false);
    }

    public final void V2(boolean z, boolean z2, boolean z3) {
        if (this.B0) {
            return;
        }
        this.B0 = true;
        this.C0 = false;
        Dialog dialog = this.z0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.z0.dismiss();
            if (!z2) {
                if (Looper.myLooper() == this.o0.getLooper()) {
                    onDismiss(this.z0);
                } else {
                    this.o0.post(this.p0);
                }
            }
        }
        this.A0 = true;
        if (this.w0 >= 0) {
            if (z3) {
                I0().f1(this.w0, 1);
            } else {
                I0().d1(this.w0, 1, z);
            }
            this.w0 = -1;
            return;
        }
        h hVarQ = I0().q();
        hVarQ.x(true);
        hVarQ.s(this);
        if (z3) {
            hVarQ.k();
        } else if (z) {
            hVarQ.j();
        } else {
            hVarQ.i();
        }
    }

    public Dialog W2() {
        return this.z0;
    }

    public int X2() {
        return this.t0;
    }

    public Dialog Y2(Bundle bundle) {
        if (FragmentManager.O0(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new f10(F(), X2());
    }

    public View Z2(int i) {
        Dialog dialog = this.z0;
        if (dialog != null) {
            return dialog.findViewById(i);
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void a2(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.a2(layoutInflater, viewGroup, bundle);
        if (this.T != null || this.z0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.z0.onRestoreInstanceState(bundle2);
    }

    public boolean a3() {
        return this.D0;
    }

    public final void b3(Bundle bundle) {
        if (this.v0 && !this.D0) {
            try {
                this.x0 = true;
                Dialog dialogY2 = Y2(bundle);
                this.z0 = dialogY2;
                if (this.v0) {
                    e3(dialogY2, this.s0);
                    Context contextV0 = v0();
                    if (contextV0 instanceof Activity) {
                        this.z0.setOwnerActivity((Activity) contextV0);
                    }
                    this.z0.setCancelable(this.u0);
                    this.z0.setOnCancelListener(this.q0);
                    this.z0.setOnDismissListener(this.r0);
                    this.D0 = true;
                } else {
                    this.z0 = null;
                }
            } finally {
                this.x0 = false;
            }
        }
    }

    public final Dialog c3() {
        Dialog dialogW2 = W2();
        if (dialogW2 != null) {
            return dialogW2;
        }
        qm1.a("DialogFragment ", this, " does not have a Dialog.");
        return null;
    }

    public void d3(int i, int i2) {
        if (FragmentManager.O0(2)) {
            Log.d("FragmentManager", "Setting style and theme for DialogFragment " + this + " to " + i + ", " + i2);
        }
        this.s0 = i;
        if (i == 2 || i == 3) {
            this.t0 = R.style.Theme.Panel;
        }
        if (i2 != 0) {
            this.t0 = i2;
        }
    }

    public void e3(Dialog dialog, int i) {
        if (i != 1 && i != 2) {
            if (i != 3) {
                return;
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.addFlags(24);
            }
        }
        dialog.requestWindowFeature(1);
    }

    public void f3(FragmentManager fragmentManager, String str) {
        this.B0 = false;
        this.C0 = true;
        h hVarQ = fragmentManager.q();
        hVarQ.x(true);
        hVarQ.e(this, str);
        hVarQ.i();
    }

    public void g3(FragmentManager fragmentManager, String str) {
        this.B0 = false;
        this.C0 = true;
        h hVarQ = fragmentManager.q();
        hVarQ.x(true);
        hVarQ.e(this, str);
        hVarQ.k();
    }

    @Override // androidx.fragment.app.Fragment
    public g51 k0() {
        return new e(super.k0());
    }

    @Override // androidx.fragment.app.Fragment
    public void n1(Bundle bundle) {
        super.n1(bundle);
    }

    public void onDismiss(DialogInterface dialogInterface) {
        if (this.A0) {
            return;
        }
        if (FragmentManager.O0(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        V2(true, true, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void q1(Context context) {
        super.q1(context);
        Z0().h(this.y0);
        if (this.C0) {
            return;
        }
        this.B0 = false;
    }

    @Override // androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        this.o0 = new Handler();
        this.v0 = this.J == 0;
        if (bundle != null) {
            this.s0 = bundle.getInt("android:style", 0);
            this.t0 = bundle.getInt("android:theme", 0);
            this.u0 = bundle.getBoolean("android:cancelable", true);
            this.v0 = bundle.getBoolean("android:showsDialog", this.v0);
            this.w0 = bundle.getInt("android:backStackId", -1);
        }
    }

    public void onCancel(DialogInterface dialogInterface) {
    }
}
