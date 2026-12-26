package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d;
import com.tuyafeng.support.dialog.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.UUID;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ls0 extends zy2 {
    public k60 r0;
    public r60 s0;
    public EditText t0;
    public EditText u0;
    public String v0;
    public pe3 w0;
    public RecyclerView x0;
    public st1 y0;

    public static /* synthetic */ Boolean a3(ls0 ls0Var) {
        if (ls0Var.s0.d() != null) {
            ls0Var.s0.s(System.currentTimeMillis());
            return Boolean.valueOf(ls0Var.r0.t(ls0Var.s0.d(), ls0Var.s0));
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ls0Var.s0.s(jCurrentTimeMillis);
        ls0Var.s0.m(jCurrentTimeMillis);
        ls0Var.s0.o(UUID.randomUUID().toString());
        if (ls0Var.r0.u(ls0Var.s0)) {
            return Boolean.TRUE;
        }
        ls0Var.s0.o(null);
        return Boolean.FALSE;
    }

    public static /* synthetic */ void c3(ls0 ls0Var, Boolean bool) {
        ls0Var.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("sug_result", ls0Var.s0.d());
        ls0Var.I0().y1("sug_result", bundle);
        ls0Var.h3();
    }

    public static /* synthetic */ void d3(ls0 ls0Var) {
        ce3.k(ls0Var.t0);
        ce3.k(ls0Var.u0);
        ce3.d(ls0Var.x0);
    }

    public static /* synthetic */ void e3(ls0 ls0Var, View view, int i, vl3 vl3Var) {
        ls0Var.getClass();
        ab2.b(ls0Var.F(), vl3Var.b(), dc2.D2);
    }

    public static /* synthetic */ void f3(ls0 ls0Var, f12 f12Var) {
        ls0Var.getClass();
        if (f12Var.d()) {
            ls0Var.s0 = (r60) f12Var.b();
            ls0Var.t0.setText(((r60) f12Var.b()).e());
            ls0Var.u0.setText(((r60) f12Var.b()).a());
            ls0Var.v0 = yv0.c(((r60) f12Var.b()).e(), ((r60) f12Var.b()).a());
            ls0Var.w0.setTitle(ls0Var.U0(dc2.c4));
        } else {
            r60 r60VarK = r60.k("", "");
            ls0Var.s0 = r60VarK;
            r60VarK.o(null);
        }
        ls0Var.m3(ls0Var.s0.g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h3() {
        super.R2();
    }

    private boolean i3() {
        String strC = yv0.c(f53.l(this.t0.getText().toString()).trim(), tk3.h(this.u0.getText().toString()));
        return (this.v0 == null && strC.isEmpty()) || strC.equals(this.v0);
    }

    public static Bundle j3(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("type", i);
        return bundle;
    }

    public static Bundle k3(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("id", str);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l3(boolean z) {
        String strTrim = f53.l(this.t0.getText().toString()).trim();
        String strH = tk3.h(this.u0.getText().toString());
        if (i3()) {
            h3();
            return;
        }
        if (z) {
            a.m(F()).k0(dc2.P8).O(dc2.f2).d0(dc2.Sb, new a.c() { // from class: hs0
                @Override // com.tuyafeng.support.dialog.a.c
                public final void a(View view, a.d dVar) {
                    this.a.l3(false);
                }
            }).V(dc2.E4, new View.OnClickListener() { // from class: is0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.h3();
                }
            }).m0();
            return;
        }
        if (strTrim.isEmpty()) {
            sn3.T(this.t0);
            ab2.i(this.t0);
            return;
        }
        if (strH.isEmpty()) {
            sn3.T(this.u0);
            ab2.i(this.u0);
            return;
        }
        this.s0.p(strTrim);
        this.s0.l(strH);
        r60 r60Var = this.s0;
        r60Var.q(u70.i(strH, r60Var.g()));
        r60 r60Var2 = this.s0;
        r60Var2.n(u70.g(r60Var2.f()));
        ((c03) nz2.k(new Callable() { // from class: js0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ls0.a3(this.c);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: ks0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                ls0.c3(this.c, (Boolean) obj);
            }
        }, new qx2());
    }

    @Override // defpackage.pb, androidx.fragment.app.Fragment
    public void J1() {
        m6.c(this.u0);
        super.J1();
    }

    @Override // defpackage.zy2
    public void R2() {
        l3(true);
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.r0 = sg1.e();
        this.x0.setItemAnimator(new d());
        this.x0.setLayoutManager(new LinearLayoutManager(F()));
        this.y0 = new st1(Collections.EMPTY_LIST);
        wl3 wl3Var = new wl3();
        wl3Var.q(new gz1() { // from class: ds0
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                ls0.e3(this.a, view2, i, (vl3) obj);
            }
        });
        this.y0.L(vl3.class, wl3Var);
        this.y0.L(l82.class, new m82());
        this.x0.setAdapter(this.y0);
        final String string = t0() == null ? null : t0().getString("id");
        if (string != null) {
            ((c03) nz2.k(new Callable() { // from class: es0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return f12.f(this.c.r0.w(string));
                }
            }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: fs0
                @Override // defpackage.l20
                public final void accept(Object obj) {
                    ls0.f3(this.c, (f12) obj);
                }
            }, new c73());
            return;
        }
        r60 r60VarK = (t0() == null ? 1 : t0().getInt("type", 1)) == 1 ? r60.k("", "") : r60.j("", "");
        this.s0 = r60VarK;
        r60VarK.o(null);
        m3(this.s0.g());
    }

    @Override // defpackage.zy2
    public View V2(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        LinearLayout linearLayout = new LinearLayout(F());
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        linearLayout.setPaddingRelative(0, sn3.f(F(), 12.0f), 0, 0);
        linearLayout.setOrientation(1);
        rr2 rr2Var = new rr2(F());
        int iF = sn3.f(F(), 16.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(iF, 0, iF, sn3.f(F(), 12.0f));
        rr2Var.setLayoutParams(layoutParams);
        int iF2 = sn3.f(F(), 8.0f);
        sn3.P(rr2Var, 0, iF2);
        rr2Var.setBackground(s20.e(F(), mb2.g));
        EditText editText = rr2Var.getEditText();
        this.t0 = editText;
        editText.setInputType(1);
        this.t0.setImeOptions(5);
        this.t0.setTextSize(0, xd3.w(F()));
        this.t0.setHint(dc2.Be);
        this.u0 = new EditText(F());
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.setMargins(iF, 0, iF, 0);
        this.u0.setLayoutParams(layoutParams2);
        EditText editText2 = this.u0;
        editText2.setPaddingRelative(editText2.getPaddingStart(), iF2, this.u0.getPaddingEnd(), iF2);
        this.u0.setBackground(s20.e(F(), mb2.g));
        od3.h(this.u0);
        this.u0.setInputType(655361);
        this.u0.setLines(7);
        this.u0.setMaxLines(7);
        this.u0.setMinLines(7);
        this.u0.setTextSize(0, xd3.w(F()));
        this.u0.setHint(dc2.n2);
        this.u0.setHorizontallyScrolling(false);
        this.u0.setGravity(48);
        ce3.p(this.u0, false);
        this.x0 = new RecyclerView(F());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = sn3.f(F(), 18.0f);
        this.x0.setLayoutParams(layoutParams3);
        ce3.e(this.x0);
        linearLayout.addView(rr2Var);
        linearLayout.addView(this.u0);
        linearLayout.addView(this.x0);
        U2(new Runnable() { // from class: cs0
            @Override // java.lang.Runnable
            public final void run() {
                ls0.d3(this.c);
            }
        });
        return linearLayout;
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.a(pe3Var, dc2.x8);
        pe3Var.e(dc2.Rb, new View.OnClickListener() { // from class: gs0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.l3(false);
            }
        });
        this.w0 = pe3Var;
    }

    @Override // defpackage.zy2
    public boolean l() {
        return i3();
    }

    public final void m3(int i) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new l82(U0(dc2.i0)));
        if (i == 1) {
            arrayList.add(new vl3("{{webpage_url}}", U0(dc2.Pf)));
            arrayList.add(new vl3("{{webpage_title}}", U0(dc2.Of)));
            arrayList.add(new vl3("{{webpage_content}}", U0(dc2.Nf)));
        } else {
            arrayList.add(new vl3("{{input}}", U0(dc2.Lf)));
        }
        arrayList.add(new vl3("{{time}}", U0(dc2.Mf)));
        this.y0.M(arrayList);
        this.y0.l();
    }
}
