package defpackage;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.tuyafeng.support.dialog.a;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class gv0 extends zy2 {
    public lk r0;
    public int s0 = 0;
    public rw2 t0;
    public EditText u0;
    public EditText v0;
    public String w0;

    public static /* synthetic */ void a3(gv0 gv0Var, Boolean bool) {
        gv0Var.getClass();
        Bundle bundle = new Bundle();
        bundle.putInt("ua_result", gv0Var.t0.d());
        gv0Var.I0().y1("ua_result", bundle);
        gv0Var.i3();
    }

    public static /* synthetic */ void c3(gv0 gv0Var, rw2 rw2Var) {
        gv0Var.t0 = rw2Var;
        gv0Var.u0.setText(rw2Var.g());
        gv0Var.v0.setText(rw2Var.a());
        gv0Var.w0 = yv0.c(rw2Var.g(), rw2Var.a());
    }

    public static /* synthetic */ void d3(gv0 gv0Var) {
        ce3.k(gv0Var.u0);
        ce3.k(gv0Var.v0);
    }

    public static /* synthetic */ boolean e3(Integer num) {
        return num.intValue() > 0;
    }

    public static /* synthetic */ boolean g3(gv0 gv0Var, View view, int i, KeyEvent keyEvent) {
        gv0Var.getClass();
        if (i != 66) {
            return false;
        }
        if (keyEvent.getAction() == 1) {
            gv0Var.l3(false);
        }
        return true;
    }

    public static /* synthetic */ Boolean h3(gv0 gv0Var) {
        if (gv0Var.t0.d() > 0) {
            oh0.d().b(gv0Var.t0.d());
            gv0Var.t0.s(System.currentTimeMillis());
            return Boolean.valueOf(gv0Var.r0.v().g(gv0Var.t0.d(), gv0Var.t0));
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        gv0Var.t0.s(jCurrentTimeMillis);
        gv0Var.t0.p(jCurrentTimeMillis);
        gv0Var.t0.v(1);
        int iB = gv0Var.r0.v().b(gv0Var.t0);
        gv0Var.t0.r(iB);
        return Boolean.valueOf(iB > 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i3() {
        super.R2();
    }

    private boolean j3() {
        String strC = yv0.c(f53.l(this.u0.getText().toString()).trim(), tk3.h(this.v0.getText().toString()));
        return (this.w0 == null && strC.isEmpty()) || strC.equals(this.w0);
    }

    public static Bundle k3(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("id", i);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l3(boolean z) {
        String strTrim = f53.l(this.u0.getText().toString()).trim();
        String strH = tk3.h(this.v0.getText().toString());
        yv0.c(strTrim, strH);
        if (j3()) {
            i3();
            return;
        }
        if (z) {
            a.m(F()).k0(dc2.P8).O(dc2.f2).d0(dc2.Sb, new a.c() { // from class: wu0
                @Override // com.tuyafeng.support.dialog.a.c
                public final void a(View view, a.d dVar) {
                    this.a.l3(false);
                }
            }).V(dc2.E4, new View.OnClickListener() { // from class: xu0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.i3();
                }
            }).m0();
            return;
        }
        if (strTrim.isEmpty()) {
            ab2.i(this.u0);
        } else {
            if (strH.isEmpty()) {
                ab2.i(this.v0);
                return;
            }
            this.t0.u(strTrim);
            this.t0.o(strH);
            ((c03) nz2.k(new Callable() { // from class: yu0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return gv0.h3(this.c);
                }
            }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: zu0
                @Override // defpackage.l20
                public final void accept(Object obj) {
                    gv0.a3(this.c, (Boolean) obj);
                }
            }, new c73());
        }
    }

    @Override // defpackage.pb, androidx.fragment.app.Fragment
    public void J1() {
        m6.c(this.v0);
        super.J1();
    }

    @Override // defpackage.zy2
    public void R2() {
        l3(true);
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.r0 = sg1.f();
        this.t0 = new rw2();
        this.v0.setOnKeyListener(new View.OnKeyListener() { // from class: cv0
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                return gv0.g3(this.a, view2, i, keyEvent);
            }
        });
        ((as1) pr1.j(Integer.valueOf(this.s0)).f(new g82() { // from class: dv0
            @Override // defpackage.g82
            public final boolean test(Object obj) {
                return gv0.e3((Integer) obj);
            }
        }).k(new n71() { // from class: ev0
            @Override // defpackage.n71
            public final Object apply(Object obj) {
                return this.c.r0.v().d(((Integer) obj).intValue());
            }
        }).o(tk2.c()).l(j4.b()).q(ji2.a(Y0()))).a(new l20() { // from class: fv0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                gv0.c3(this.c, (rw2) obj);
            }
        }, new c73());
    }

    @Override // defpackage.zy2
    public View V2(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        LinearLayout linearLayout = new LinearLayout(F());
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        int iF = sn3.f(F(), 16.0f);
        linearLayout.setPaddingRelative(iF, sn3.f(F(), 12.0f), iF, 0);
        linearLayout.setOrientation(1);
        rr2 rr2Var = new rr2(F());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = sn3.f(F(), 12.0f);
        sn3.P(rr2Var, 0, sn3.f(F(), 8.0f));
        rr2Var.setBackground(s20.e(F(), mb2.g));
        EditText editText = rr2Var.getEditText();
        this.u0 = editText;
        editText.setInputType(1);
        this.u0.setImeOptions(5);
        this.u0.setTextSize(0, xd3.w(F()));
        this.u0.setHint(dc2.Be);
        od3.d(this.u0);
        EditText editText2 = new EditText(F());
        this.v0 = editText2;
        sn3.P(editText2, 0, sn3.f(F(), 8.0f));
        this.v0.setBackground(s20.e(F(), mb2.g));
        od3.h(this.v0);
        this.v0.setImeOptions(6);
        this.v0.setInputType(524289);
        this.v0.setLines(5);
        this.v0.setMaxLines(5);
        this.v0.setMinLines(5);
        this.v0.setTextSize(0, xd3.w(F()));
        this.v0.setHint(dc2.w);
        this.v0.setHorizontallyScrolling(false);
        this.v0.setGravity(48);
        ce3.p(this.v0, false);
        od3.d(this.v0);
        linearLayout.addView(rr2Var, layoutParams);
        linearLayout.addView(this.v0, -1, -2);
        U2(new Runnable() { // from class: av0
            @Override // java.lang.Runnable
            public final void run() {
                gv0.d3(this.c);
            }
        });
        return linearLayout;
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.a(pe3Var, this.s0 > 0 ? dc2.c4 : dc2.x8);
        pe3Var.e(dc2.Rb, new View.OnClickListener() { // from class: bv0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.l3(false);
            }
        });
    }

    @Override // defpackage.zy2
    public boolean l() {
        return j3();
    }

    @Override // androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        if (t0() == null) {
            return;
        }
        this.s0 = t0().getInt("id", 0);
    }
}
