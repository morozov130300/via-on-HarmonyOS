package defpackage;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class u21 extends lb {
    public static final String v0 = "u21";
    public b s0;
    public EditText t0;
    public TextView u0;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface b {
        void a(boolean z);

        void b(boolean z);

        void c(String str);
    }

    public static /* synthetic */ void X2(u21 u21Var, View view) {
        b bVar = u21Var.s0;
        if (bVar != null) {
            bVar.b(true);
        }
    }

    public static /* synthetic */ void Y2(u21 u21Var, View view) {
        b bVar = u21Var.s0;
        if (bVar != null) {
            bVar.a(false);
        }
    }

    public static /* synthetic */ void Z2(u21 u21Var, View view) {
        b bVar = u21Var.s0;
        if (bVar != null) {
            bVar.a(true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void A1() {
        c3();
        b bVar = this.s0;
        if (bVar != null) {
            bVar.b(false);
            this.s0 = null;
        }
        super.A1();
    }

    @Override // defpackage.lb, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.t0 = (EditText) view.findViewById(w21.m);
        this.u0 = (TextView) view.findViewById(w21.n);
        ImageView imageView = (ImageView) view.findViewById(w21.p);
        ImageView imageView2 = (ImageView) view.findViewById(w21.o);
        ImageView imageView3 = (ImageView) view.findViewById(w21.q);
        this.t0.addTextChangedListener(new a());
        imageView.setOnClickListener(new View.OnClickListener() { // from class: q21
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                u21.Y2(this.a, view2);
            }
        });
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: r21
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                u21.Z2(this.a, view2);
            }
        });
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: s21
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                u21.X2(this.a, view2);
            }
        });
        b3();
    }

    @Override // defpackage.lb
    public CharSequence S2() {
        return U0(dc2.B5);
    }

    @Override // defpackage.lb
    public View T2(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        w21 w21Var = new w21(F());
        w21Var.setLayoutParams(new FrameLayout.LayoutParams(-1, s20.d(F(), kb2.b)));
        w21Var.setClickable(true);
        w21Var.setFocusable(false);
        w21Var.setImportantForAccessibility(2);
        if (bundle == null) {
            w21Var.post(new t21(w21Var));
        }
        return w21Var;
    }

    @Override // defpackage.lb
    public void U2() {
        sn3.G(this.t0);
    }

    public final void b3() {
        if (this.t0 == null) {
            return;
        }
        Bundle bundleT0 = t0();
        if (bundleT0 != null) {
            String string = bundleT0.getString("TEXT", null);
            if (!TextUtils.isEmpty(string)) {
                this.t0.setText(string);
                return;
            }
        }
        Bundle bundleC = xv.d().c("FIND_CACHE");
        if (bundleC == null) {
            return;
        }
        String string2 = bundleC.getString("CACHED_TEXT", "");
        if (string2.isEmpty()) {
            return;
        }
        this.t0.setText(string2);
    }

    public final void c3() {
        if (this.t0 == null) {
            return;
        }
        xv.a().e("FIND_CACHE").f(180).d("CACHED_TEXT", this.t0.getText().toString()).a();
    }

    public void d3(b bVar) {
        EditText editText;
        this.s0 = bVar;
        if (bVar == null || (editText = this.t0) == null) {
            return;
        }
        bVar.c(editText.getText().toString());
    }

    public void e3(int i, int i2, boolean z) {
        EditText editText = this.t0;
        if (editText != null && z) {
            boolean z2 = editText.getText().length() == 0 || i == -1;
            this.u0.setVisibility(z2 ? 8 : 0);
            if (z2) {
                return;
            }
            if (i2 > 0) {
                i++;
            }
            this.u0.setText(String.format(Locale.ROOT, "%1$s/%2$s", Integer.valueOf(i), Integer.valueOf(i2)));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (u21.this.s0 != null) {
                u21.this.s0.c(editable.toString());
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}
