package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import com.tuyafeng.support.dialog.a;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class vu0 extends zy2 {
    public pe3 r0;
    public EditText s0;
    public String t0;

    public static /* synthetic */ void b3(vu0 vu0Var, ScrollView scrollView) {
        ce3.k(vu0Var.s0);
        ce3.i(scrollView);
    }

    public static Bundle c3(String str, String str2, String str3, boolean z) {
        Bundle bundle = new Bundle();
        if (str != null && !str.isEmpty()) {
            bundle.putString("title", str);
        }
        if (str2 != null && !str2.isEmpty()) {
            bundle.putString("text", str2);
        }
        if (str3 != null && !str3.isEmpty()) {
            bundle.putString("placeholder", str3);
        }
        if (z) {
            bundle.putBoolean("code", true);
        }
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d3() {
        super.R2();
    }

    private boolean e3() {
        return yv0.c(this.s0.getText().toString()).equals(this.t0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f3(boolean z) {
        String string = this.s0.getText().toString();
        yv0.c(string);
        if (e3()) {
            if (!z) {
                Bundle bundle = new Bundle();
                bundle.putString("text", string);
                I0().y1("edit_text_result", bundle);
            }
            d3();
            return;
        }
        if (z) {
            a.m(F()).k0(dc2.P8).O(dc2.f2).d0(dc2.Sb, new a.c() { // from class: ru0
                @Override // com.tuyafeng.support.dialog.a.c
                public final void a(View view, a.d dVar) {
                    this.a.f3(false);
                }
            }).V(dc2.E4, new View.OnClickListener() { // from class: su0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.d3();
                }
            }).m0();
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("text", string);
        I0().y1("edit_text_result", bundle2);
        d3();
    }

    @Override // defpackage.pb, androidx.fragment.app.Fragment
    public void J1() {
        EditText editText = this.s0;
        if (editText != null) {
            m6.c(editText);
        }
        super.J1();
    }

    @Override // defpackage.zy2
    public void R2() {
        f3(true);
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        Bundle bundleT0 = t0();
        boolean z = false;
        if (bundleT0 != null) {
            this.r0.setTitle(bundleT0.getString("title"));
            String string = bundleT0.getString("text");
            String string2 = bundleT0.getString("placeholder");
            this.s0.setText(string);
            this.s0.setHint(string2);
            this.t0 = yv0.c(string);
            z = bundleT0.getBoolean("code", false);
        } else {
            this.t0 = "";
        }
        ce3.p(this.s0, z);
        if (z) {
            EditText editText = this.s0;
            editText.setInputType(editText.getInputType() | 524288);
            this.s0.setTypeface(Typeface.MONOSPACE);
        }
    }

    @Override // defpackage.zy2
    public View V2(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Context contextF = F();
        EditText editText = new EditText(contextF);
        this.s0 = editText;
        editText.setBackgroundColor(0);
        int iF = sn3.f(contextF, 16.0f);
        sn3.P(this.s0, iF, iF);
        od3.h(this.s0);
        if (Build.VERSION.SDK_INT >= 26) {
            this.s0.setImportantForAutofill(2);
        }
        this.s0.setInputType(131073);
        this.s0.setTextSize(0, xd3.w(contextF));
        this.s0.setGravity(48);
        final yy0 yy0Var = new yy0(contextF);
        yy0Var.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        yy0Var.setFillViewport(true);
        ce3.g(yy0Var);
        yy0Var.addView(this.s0, -1, -2);
        U2(new Runnable() { // from class: tu0
            @Override // java.lang.Runnable
            public final void run() {
                vu0.b3(this.c, yy0Var);
            }
        });
        return yy0Var;
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.b(pe3Var, U0(dc2.rf));
        pe3Var.e(dc2.Rb, new View.OnClickListener() { // from class: uu0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.f3(false);
            }
        });
        this.r0 = pe3Var;
    }

    @Override // defpackage.zy2
    public boolean l() {
        return e3();
    }
}
