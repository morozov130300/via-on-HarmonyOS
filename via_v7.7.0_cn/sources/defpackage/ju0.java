package defpackage;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tuyafeng.support.dialog.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ju0 extends zy2 {
    public lk r0;
    public int s0 = 0;
    public rw2 t0;
    public EditText u0;
    public EditText v0;
    public EditText w0;
    public String x0;
    public r82 y0;
    public Map z0;

    public static /* synthetic */ Boolean Y2(ju0 ju0Var) {
        if (ju0Var.t0.d() > 0) {
            ju0Var.t0.s(System.currentTimeMillis());
            return Boolean.valueOf(ju0Var.r0.v().g(ju0Var.t0.d(), ju0Var.t0));
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ju0Var.t0.s(jCurrentTimeMillis);
        ju0Var.t0.p(jCurrentTimeMillis);
        ju0Var.t0.v(2);
        int iB = ju0Var.r0.v().b(ju0Var.t0);
        ju0Var.t0.r(iB);
        return Boolean.valueOf(iB > 0);
    }

    public static /* synthetic */ void Z2(ju0 ju0Var, TextView textView) {
        ce3.k(ju0Var.u0);
        ce3.k(ju0Var.v0);
        ce3.k(ju0Var.w0);
        textView.setTextColor(xd3.v(ju0Var.F()));
        if (ju0Var.s0 < 0) {
            ju0Var.u0.setTextColor(xd3.v(ju0Var.F()));
        }
    }

    public static /* synthetic */ boolean d3(ju0 ju0Var, View view, int i, KeyEvent keyEvent) {
        ju0Var.getClass();
        if (i != 66) {
            return false;
        }
        if (keyEvent.getAction() == 1) {
            ju0Var.m3(false);
        }
        return true;
    }

    public static /* synthetic */ void f3(ju0 ju0Var, String str, Boolean bool) {
        ju0Var.getClass();
        if (bool.booleanValue()) {
            ju0Var.n3(ju0Var.t0.d(), str);
        }
    }

    public static /* synthetic */ boolean g3(ju0 ju0Var, TextView textView, int i, KeyEvent keyEvent) {
        if (i == 6) {
            ju0Var.m3(false);
            return true;
        }
        ju0Var.getClass();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j3() {
        super.R2();
    }

    private boolean k3() {
        String strTrim = f53.l(this.u0.getText().toString()).trim();
        String strTrim2 = this.s0 < 0 ? null : this.v0.getText().toString().trim();
        if (strTrim2 != null && !strTrim2.isEmpty() && strTrim2.indexOf(58) < 0) {
            strTrim2 = sj3.a.x(strTrim2, null);
        }
        String strC = yv0.c(strTrim, strTrim2, ns2.d(this.w0.getText().toString()));
        return (this.x0 == null && strC.isEmpty()) || strC.equals(this.x0);
    }

    public static Bundle l3(int i, List list) {
        Bundle bundle = new Bundle();
        bundle.putInt("id", i);
        ArrayList<Integer> arrayList = new ArrayList<>();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            rw2 rw2Var = (rw2) it.next();
            if (rw2Var.d() > 0) {
                arrayList.add(Integer.valueOf(rw2Var.d()));
            }
        }
        bundle.putIntegerArrayList("custom_ids", arrayList);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m3(boolean z) {
        String strTrim = f53.l(this.u0.getText().toString()).trim();
        String strTrim2 = this.s0 < 0 ? null : this.v0.getText().toString().trim();
        if (strTrim2 != null && !strTrim2.isEmpty() && strTrim2.indexOf(58) < 0) {
            strTrim2 = sj3.a.x(strTrim2, null);
        }
        if (k3()) {
            j3();
            return;
        }
        if (z) {
            a.m(F()).k0(dc2.P8).O(dc2.f2).d0(dc2.Sb, new a.c() { // from class: bu0
                @Override // com.tuyafeng.support.dialog.a.c
                public final void a(View view, a.d dVar) {
                    this.a.m3(false);
                }
            }).V(dc2.E4, new View.OnClickListener() { // from class: cu0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.j3();
                }
            }).m0();
            return;
        }
        final String strD = ns2.d(this.w0.getText().toString());
        if (!ns2.c(strD)) {
            sn3.T(this.w0);
            ab2.p(F(), dc2.Ac, mb2.r2);
            return;
        }
        if (!strD.equals(this.z0.get(Integer.valueOf(this.s0))) && this.z0.containsValue(strD)) {
            sn3.T(this.w0);
            ab2.p(F(), dc2.zc, mb2.r2);
            return;
        }
        int i = this.s0;
        if (i < 0) {
            n3(i, strD);
            return;
        }
        if (strTrim.isEmpty()) {
            ab2.i(this.u0);
            return;
        }
        if (strTrim2 == null || strTrim2.isEmpty()) {
            ab2.i(this.v0);
            return;
        }
        if (strTrim2.length() >= 10) {
            String lowerCase = strTrim2.toLowerCase(Locale.ROOT);
            if (lowerCase.contains("via.search") || lowerCase.contains("v://search") || lowerCase.contains("via://search")) {
                ab2.p(F(), dc2.Ef, mb2.r2);
                return;
            }
        }
        this.t0.u(strTrim);
        this.t0.o(strTrim2);
        ((c03) nz2.k(new Callable() { // from class: du0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ju0.Y2(this.c);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: eu0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                ju0.f3(this.c, strD, (Boolean) obj);
            }
        }, new qx2());
    }

    @Override // defpackage.pb, androidx.fragment.app.Fragment
    public void J1() {
        EditText editText = this.w0;
        m6.c((editText == null || !editText.hasFocus()) ? this.v0 : this.w0);
        super.J1();
    }

    @Override // defpackage.zy2
    public void R2() {
        m3(true);
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        ArrayList<Integer> integerArrayList;
        super.S1(view, bundle);
        this.r0 = sg1.f();
        this.y0 = sg1.j();
        ArrayList arrayList = new ArrayList(hs2.b());
        if (t0() != null && (integerArrayList = t0().getIntegerArrayList("custom_ids")) != null) {
            arrayList.addAll(integerArrayList);
        }
        this.z0 = ns2.f(this.y0, arrayList);
        this.t0 = new rw2();
        this.v0.setOnKeyListener(new View.OnKeyListener() { // from class: fu0
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                return ju0.d3(this.a, view2, i, keyEvent);
            }
        });
        this.w0.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: gu0
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return ju0.g3(this.a, textView, i, keyEvent);
            }
        });
        int i = this.s0;
        if (i == 0) {
            return;
        }
        if (i >= 0) {
            ((as1) pr1.i(new Callable() { // from class: hu0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    ju0 ju0Var = this.c;
                    return ju0Var.r0.v().d(ju0Var.s0);
                }
            }).o(tk2.c()).l(j4.b()).q(ji2.a(Y0()))).a(new l20() { // from class: iu0
                @Override // defpackage.l20
                public final void accept(Object obj) {
                    this.c.i3((rw2) obj);
                }
            }, new qx2());
        } else if (arrayList.contains(Integer.valueOf(i))) {
            i3(rw2.i(this.s0, hs2.d(F(), this.s0)));
        } else {
            I0().c1();
        }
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
        this.v0.setHint(dc2.Cf);
        this.v0.setHorizontallyScrolling(false);
        this.v0.setGravity(48);
        ce3.p(this.v0, false);
        od3.d(this.v0);
        this.w0 = new EditText(F());
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = sn3.f(F(), 12.0f);
        int iF2 = sn3.f(F(), 8.0f);
        EditText editText3 = this.w0;
        editText3.setPaddingRelative(editText3.getPaddingStart(), iF2, this.w0.getPaddingEnd(), iF2);
        this.w0.setBackground(s20.e(F(), mb2.g));
        this.w0.setSingleLine(true);
        this.w0.setInputType(524289);
        this.w0.setImeOptions(6);
        this.w0.setHint(dc2.xc);
        this.w0.setTextSize(0, xd3.w(F()));
        od3.d(this.w0);
        final TextView textView = new TextView(F());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = sn3.f(F(), 6.0f);
        textView.setText(dc2.yc);
        textView.setTextSize(0, xd3.z(F()));
        od3.d(textView);
        linearLayout.addView(rr2Var, layoutParams);
        linearLayout.addView(this.v0, -1, -2);
        linearLayout.addView(this.w0, layoutParams2);
        linearLayout.addView(textView, layoutParams3);
        if (this.s0 < 0) {
            this.u0.setEnabled(false);
            this.v0.setVisibility(8);
            this.w0.setImeOptions(6);
        }
        U2(new Runnable() { // from class: zt0
            @Override // java.lang.Runnable
            public final void run() {
                ju0.Z2(this.c, textView);
            }
        });
        return linearLayout;
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.a(pe3Var, this.s0 != 0 ? dc2.c4 : dc2.x8);
        pe3Var.e(dc2.Rb, new View.OnClickListener() { // from class: au0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.m3(false);
            }
        });
    }

    public final void i3(rw2 rw2Var) {
        this.t0 = rw2Var;
        this.u0.setText(rw2Var.g());
        this.v0.setText(rw2Var.a());
        String strM = f53.m((String) this.z0.get(Integer.valueOf(this.s0)));
        this.w0.setText(strM);
        this.x0 = yv0.c(rw2Var.g(), rw2Var.a(), strM);
    }

    @Override // defpackage.zy2
    public boolean l() {
        return k3();
    }

    public final void n3(int i, String str) {
        ns2.g(this.y0, i, str);
        Bundle bundle = new Bundle();
        bundle.putInt("engine_result", i);
        I0().y1("engine_result", bundle);
        j3();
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
