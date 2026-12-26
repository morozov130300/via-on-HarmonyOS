package defpackage;

import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.UnderlineSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tuyafeng.support.dialog.a;
import com.tuyafeng.support.utils.FragmentUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class as0 extends zy2 {
    public g30 A0;
    public String D0;
    public int F0;
    public k60 r0;
    public pe3 s0;
    public EditText t0;
    public EditText u0;
    public EditText v0;
    public TextView w0;
    public EditText x0;
    public RecyclerView y0;
    public st1 z0;
    public boolean B0 = false;
    public final List C0 = new ArrayList();
    public boolean E0 = false;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends xc0 {
        public a() {
        }

        @Override // defpackage.xc0
        public void a(View view) {
            as0.this.w3();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b extends xc0 {
        public b() {
        }

        @Override // defpackage.xc0
        public void a(View view) {
            as0.this.r3();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c implements j60.b {
        public c() {
        }

        @Override // j60.b
        public void a(View view, String str, int i) {
            as0.this.E0 = true;
            as0.this.C0.remove(i);
            as0.this.z0.u(i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class d implements sx {
        public boolean a = false;
        public final /* synthetic */ int b;

        public d(int i) {
            this.b = i;
        }

        @Override // defpackage.sx
        public void a(final rx rxVar) {
            if (this.a) {
                return;
            }
            this.a = true;
            as0.this.r0.C();
            if (this.b == as0.this.F0) {
                l7.d(as0.this, new Runnable() { // from class: bs0
                    @Override // java.lang.Runnable
                    public final void run() {
                        as0.this.y3(rxVar);
                    }
                });
            }
        }
    }

    public static /* synthetic */ void Y2(as0 as0Var, boolean z, Boolean bool) {
        as0Var.getClass();
        if (bool.booleanValue()) {
            Bundle bundle = new Bundle();
            bundle.putString("id", as0Var.A0.d());
            as0Var.I0().y1("result", bundle);
            as0Var.s3();
        } else if (z) {
            as0Var.A0 = null;
        }
        as0Var.B0 = false;
    }

    public static /* synthetic */ void Z2(as0 as0Var, TextView textView, ImageView imageView) {
        ce3.k(as0Var.t0);
        ce3.k(as0Var.u0);
        ce3.k(as0Var.v0);
        ce3.k(as0Var.x0);
        sn3.N(as0Var.v0);
        as0Var.w0.setTextColor(xd3.v(as0Var.F()));
        textView.setTextColor(xd3.m(as0Var.F()));
        ce3.n(imageView);
        ce3.d(as0Var.y0);
    }

    public static /* synthetic */ void b3(as0 as0Var, g30 g30Var) {
        as0Var.A0 = g30Var;
        if (g30Var.d() != null) {
            as0Var.s0.setTitle(as0Var.U0(dc2.c4));
        }
        as0Var.t0.setText(g30Var.g());
        as0Var.u0.setText(g30Var.i());
        String strA = u70.a(as0Var.u0.getText().toString());
        as0Var.w0.setVisibility((strA == null || strA.isEmpty()) ? 8 : 0);
        as0Var.v0.setText(g30Var.e());
        as0Var.C0.clear();
        as0Var.C0.addAll(g30Var.f());
        as0Var.z0.l();
        as0Var.D0 = yv0.c(g30Var.g(), g30Var.i(), f53.m(g30Var.e()), "");
        as0Var.E0 = false;
    }

    public static /* synthetic */ void c3(as0 as0Var, Throwable th) {
        as0Var.getClass();
        he3.j(th);
        as0Var.B0 = false;
    }

    public static /* synthetic */ g30 e3(as0 as0Var, String str) {
        as0Var.getClass();
        g30 g30VarC = u70.c(str);
        return g30VarC == null ? as0Var.r0.g(str) : g30VarC;
    }

    public static /* synthetic */ boolean f3(as0 as0Var, View view, int i, KeyEvent keyEvent) {
        as0Var.getClass();
        if (i != 66) {
            return false;
        }
        if (keyEvent.getAction() == 1) {
            as0Var.r3();
        }
        return true;
    }

    public static /* synthetic */ Boolean i3(as0 as0Var, boolean z, g30 g30Var) {
        k60 k60Var = as0Var.r0;
        return Boolean.valueOf(z ? k60Var.f(g30Var) : k60Var.h(as0Var.A0.d(), g30Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s3() {
        super.R2();
    }

    private boolean t3() {
        EditText[] editTextArr = {this.t0, this.u0, this.v0, this.x0};
        String[] strArr = new String[4];
        for (int i = 0; i < 4; i++) {
            strArr[i] = editTextArr[i].getText().toString().trim();
        }
        String strC = yv0.c(strArr[0], strArr[1], strArr[2], strArr[3]);
        return ((this.D0 == null && strC.isEmpty()) || strC.equals(this.D0)) && !this.E0;
    }

    public static Bundle v3(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("id", str);
        return bundle;
    }

    @Override // defpackage.pb, androidx.fragment.app.Fragment
    public void J1() {
        m6.c(this.t0);
        super.J1();
    }

    @Override // defpackage.zy2
    public void R2() {
        x3(true);
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.r0 = sg1.e();
        this.A0 = null;
        od3.f(view);
        this.y0.setItemAnimator(new androidx.recyclerview.widget.d());
        this.y0.setLayoutManager(new LinearLayoutManager(F()));
        this.z0 = new st1(this.C0);
        j60 j60Var = new j60();
        j60Var.v(new c());
        this.z0.L(String.class, j60Var);
        this.y0.setAdapter(this.z0);
        String string = t0() != null ? t0().getString("id") : null;
        if (string == null || string.isEmpty()) {
            return;
        }
        u3(string);
    }

    @Override // defpackage.zy2
    public View V2(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        LinearLayout linearLayout = new LinearLayout(F());
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        linearLayout.setPaddingRelative(0, sn3.f(F(), 12.0f), 0, 0);
        linearLayout.setOrientation(1);
        int iF = sn3.f(F(), 16.0f);
        int iF2 = sn3.f(F(), 10.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(iF, 0, iF, sn3.f(F(), 12.0f));
        rr2 rr2Var = new rr2(F());
        sn3.P(rr2Var, 0, iF2);
        rr2Var.setBackgroundResource(mb2.g);
        EditText editText = rr2Var.getEditText();
        this.t0 = editText;
        od3.h(editText);
        this.t0.setImeOptions(5);
        this.t0.setInputType(524289);
        this.t0.setHint(dc2.Be);
        this.t0.setGravity(16);
        od3.m(this.t0, xd3.w(F()));
        rr2 rr2Var2 = new rr2(F());
        sn3.P(rr2Var2, 0, iF2);
        rr2Var2.setBackgroundResource(mb2.g);
        EditText editText2 = rr2Var2.getEditText();
        this.u0 = editText2;
        od3.h(editText2);
        this.u0.setImeOptions(5);
        this.u0.setInputType(16);
        this.u0.setHint(dc2.Cf);
        this.u0.setGravity(16);
        od3.m(this.u0, xd3.w(F()));
        EditText editText3 = new EditText(F());
        this.v0 = editText3;
        editText3.setPaddingRelative(editText3.getPaddingStart(), iF2, this.v0.getPaddingEnd(), iF2);
        this.v0.setBackgroundResource(mb2.g);
        od3.h(this.v0);
        this.v0.setLines(1);
        this.v0.setMinLines(1);
        this.v0.setMaxLines(1);
        this.v0.setImeOptions(5);
        this.v0.setInputType(129);
        if (Build.VERSION.SDK_INT >= 26) {
            this.v0.setAutofillHints(new String[]{"password"});
        }
        this.v0.setHint(dc2.V);
        this.v0.setGravity(16);
        od3.m(this.v0, xd3.w(F()));
        TextView textView = new TextView(F());
        this.w0 = textView;
        textView.setVisibility(8);
        SpannableString spannableString = new SpannableString(U0(dc2.n9));
        spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 0);
        this.w0.setText(spannableString);
        od3.m(this.w0, xd3.z(F()));
        this.w0.setOnClickListener(new a());
        final TextView textView2 = new TextView(F());
        textView2.setPaddingRelative(iF, sn3.f(F(), 12.0f), iF, sn3.f(F(), 4.0f));
        textView2.setTextSize(0, s20.d(F(), kb2.p));
        textView2.setTypeface(Typeface.DEFAULT_BOLD);
        ce3.o(textView2);
        textView2.setText(dc2.k8);
        LinearLayout linearLayout2 = new LinearLayout(F());
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.bottomMargin = sn3.f(F(), 6.0f);
        linearLayout2.setLayoutParams(layoutParams2);
        linearLayout2.setOrientation(0);
        rr2 rr2Var3 = new rr2(F());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams3.setMarginStart(iF);
        rr2Var3.setLayoutParams(layoutParams3);
        sn3.P(rr2Var3, 0, iF2);
        rr2Var3.setBackgroundResource(mb2.g);
        EditText editText4 = rr2Var3.getEditText();
        this.x0 = editText4;
        od3.h(editText4);
        this.x0.setImeOptions(2);
        this.x0.setInputType(524289);
        this.x0.setHint(dc2.k8);
        this.x0.setGravity(16);
        od3.m(this.x0, xd3.w(F()));
        this.x0.setOnKeyListener(new View.OnKeyListener() { // from class: vr0
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                return as0.f3(this.a, view, i, keyEvent);
            }
        });
        final ImageView imageView = new ImageView(F());
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(sn3.f(F(), 48.0f), sn3.f(F(), 40.0f));
        layoutParams4.gravity = 16;
        layoutParams4.setMarginEnd(sn3.f(F(), 6.0f));
        imageView.setLayoutParams(layoutParams4);
        sn3.P(imageView, sn3.f(F(), 13.0f), 0);
        imageView.setContentDescription(F().getString(dc2.m));
        imageView.setBackgroundResource(mb2.c);
        imageView.setImageDrawable(i33.a(imageView.getContext(), mb2.l));
        imageView.setOnClickListener(new b());
        RecyclerView recyclerView = new RecyclerView(F());
        this.y0 = recyclerView;
        ce3.e(recyclerView);
        linearLayout.addView(rr2Var, new LinearLayout.LayoutParams(layoutParams));
        linearLayout.addView(rr2Var2, new LinearLayout.LayoutParams(layoutParams));
        linearLayout.addView(this.v0, new LinearLayout.LayoutParams(layoutParams));
        linearLayout.addView(this.w0, new LinearLayout.LayoutParams(layoutParams));
        linearLayout2.addView(rr2Var3);
        linearLayout2.addView(imageView);
        linearLayout.addView(textView2, -1, -2);
        linearLayout.addView(linearLayout2);
        linearLayout.addView(this.y0, -1, -1);
        U2(new Runnable() { // from class: wr0
            @Override // java.lang.Runnable
            public final void run() {
                as0.Z2(this.c, textView2, imageView);
            }
        });
        return linearLayout;
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        qe3.a(pe3Var, dc2.x8);
        pe3Var.e(dc2.If, new View.OnClickListener() { // from class: xr0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.z3();
            }
        });
        pe3Var.e(dc2.Rb, new View.OnClickListener() { // from class: yr0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.x3(false);
            }
        });
        this.s0 = pe3Var;
    }

    @Override // defpackage.zy2
    public boolean l() {
        return t3();
    }

    public final void r3() {
        String strTrim = this.x0.getText().toString().trim();
        if (strTrim.isEmpty()) {
            return;
        }
        this.x0.setText("");
        if (this.C0.contains(strTrim)) {
            return;
        }
        this.E0 = true;
        int size = this.C0.size();
        this.C0.add(size, strTrim);
        this.z0.o(size);
    }

    @Override // androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
    }

    public final void u3(final String str) {
        ((c03) nz2.k(new Callable() { // from class: zr0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return as0.e3(this.c, str);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: qr0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                as0.b3(this.c, (g30) obj);
            }
        }, new qx2());
    }

    public final void w3() {
        String strA = u70.a(this.u0.getText().toString());
        if (strA == null || strA.isEmpty()) {
            return;
        }
        uu.S(F(), strA);
    }

    public final void x3(boolean z) {
        if (this.B0) {
            return;
        }
        EditText[] editTextArr = {this.t0, this.u0, this.v0, this.x0};
        String[] strArr = new String[4];
        for (int i = 0; i < 4; i++) {
            strArr[i] = editTextArr[i].getText().toString().trim();
        }
        if (t3()) {
            s3();
            return;
        }
        if (z) {
            com.tuyafeng.support.dialog.a.m(F()).k0(dc2.P8).O(dc2.f2).d0(dc2.Sb, new com.tuyafeng.support.dialog.a.c() { // from class: pr0
                @Override // com.tuyafeng.support.dialog.a.c
                public final void a(View view, a.d dVar) {
                    this.a.x3(false);
                }
            }).V(dc2.E4, new View.OnClickListener() { // from class: rr0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.s3();
                }
            }).m0();
            return;
        }
        for (int i2 = 0; i2 < 4; i2++) {
            if (i2 == 3) {
                if (strArr[i2].isEmpty() && this.z0.g() == 0) {
                    sn3.T(editTextArr[i2]);
                    ab2.i(this.x0);
                    return;
                }
            } else if (strArr[i2].isEmpty()) {
                sn3.T(editTextArr[i2]);
                ab2.i(editTextArr[i2]);
                return;
            }
        }
        this.B0 = true;
        g30 g30Var = this.A0;
        final boolean z2 = g30Var == null || g30Var.d() == null;
        final g30 g30Var2 = new g30();
        if (z2) {
            g30Var2.l(UUID.randomUUID().toString());
            g30Var2.j(System.currentTimeMillis());
            this.A0 = g30Var2;
        } else {
            g30Var2.k(this.A0.c());
            g30Var2.j(this.A0.a());
        }
        g30Var2.p(strArr[0]);
        String strSubstring = strArr[1];
        if (strSubstring.endsWith("/chat/completions")) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 17);
        }
        g30Var2.r(strSubstring);
        g30Var2.m(strArr[2]);
        List listH = this.z0.H();
        String strTrim = this.x0.getText().toString().trim();
        if (!listH.contains(strTrim)) {
            listH.add(strTrim);
        }
        g30Var2.o(listH);
        g30Var2.q(System.currentTimeMillis());
        ((c03) nz2.k(new Callable() { // from class: sr0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return as0.i3(this.c, z2, g30Var2);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: tr0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                as0.Y2(this.c, z2, (Boolean) obj);
            }
        }, new l20() { // from class: ur0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                as0.c3(this.c, (Throwable) obj);
            }
        });
    }

    public final void y3(rx rxVar) {
        if (FragmentUtils.e(this)) {
            return;
        }
        if (rxVar.h()) {
            com.tuyafeng.support.dialog.a.m(F()).k0(dc2.Jf).P(u70.e(F(), rxVar)).d0(dc2.U8, null).m0();
        } else {
            com.tuyafeng.support.dialog.a.m(F()).k0(dc2.If).O(dc2.Kf).d0(dc2.U8, null).m0();
        }
    }

    public final void z3() {
        EditText[] editTextArr = {this.t0, this.u0, this.v0};
        String[] strArr = new String[3];
        for (int i = 0; i < 3; i++) {
            String strTrim = editTextArr[i].getText().toString().trim();
            if (strTrim.isEmpty()) {
                sn3.T(editTextArr[i]);
                ab2.i(editTextArr[i]);
                return;
            }
            strArr[i] = strTrim;
        }
        if (this.z0.g() == 0) {
            ab2.i(this.x0);
            return;
        }
        g30 g30Var = new g30();
        g30Var.l(UUID.randomUUID().toString());
        g30Var.p(strArr[0]);
        g30Var.r(strArr[1]);
        g30Var.m(strArr[2]);
        g30Var.o(this.C0);
        g30Var.j(System.currentTimeMillis());
        g30Var.q(System.currentTimeMillis());
        String str = this.C0.isEmpty() ? null : (String) this.C0.get(0);
        ab2.p(F(), dc2.gg, mb2.H);
        ArrayList arrayList = new ArrayList();
        arrayList.add(px.l("Say 'test'"));
        int i2 = this.F0 + 1;
        this.F0 = i2;
        this.r0.y(arrayList, g30Var, str, new d(i2));
    }
}
