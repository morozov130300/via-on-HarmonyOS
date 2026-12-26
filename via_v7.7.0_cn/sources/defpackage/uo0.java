package defpackage;

import android.os.Bundle;
import android.text.InputFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import androidx.lifecycle.k;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class uo0 extends pb {
    public np0 o0;
    public EditText p0;
    public EditText q0;
    public TextView r0;
    public CheckBox s0;

    public static /* synthetic */ void V2(uo0 uo0Var, wi wiVar) {
        View viewX0 = uo0Var.X0();
        if (viewX0 != null) {
            boolean zF = f53.f(wiVar.c());
            viewX0.findViewById(ub2.V1).setVisibility(zF ? 8 : 0);
            ((TextView) viewX0.findViewById(ub2.w2)).setText(zF ? dc2.g : dc2.d4);
        }
        uo0Var.p0.setText(wiVar.e());
        uo0Var.q0.setText(wiVar.g());
    }

    @Override // androidx.fragment.app.Fragment
    public void S1(final View view, Bundle bundle) {
        super.S1(view, bundle);
        od3.f(view);
        view.post(new Runnable() { // from class: no0
            @Override // java.lang.Runnable
            public final void run() {
                this.c.o0.W(view.getHeight());
            }
        });
        this.p0 = (EditText) view.findViewById(ub2.B);
        EditText editText = (EditText) view.findViewById(ub2.C);
        this.q0 = editText;
        editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Integer.MAX_VALUE)});
        this.r0 = (TextView) view.findViewById(ub2.f2);
        this.s0 = (CheckBox) view.findViewById(ub2.j);
        this.r0.setOnClickListener(new View.OnClickListener() { // from class: oo0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.o0.V(1);
            }
        });
        view.findViewById(ub2.X1).setOnClickListener(new View.OnClickListener() { // from class: po0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.X2();
            }
        });
        view.findViewById(ub2.T1).setOnClickListener(new View.OnClickListener() { // from class: qo0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.o0.x();
            }
        });
        view.findViewById(ub2.V1).setOnClickListener(new View.OnClickListener() { // from class: ro0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.o0.A();
            }
        });
        TextView textView = (TextView) view.findViewById(ub2.w2);
        textView.setTypeface(textView.getTypeface(), 1);
        this.o0.E().g(Y0(), new fx1() { // from class: so0
            @Override // defpackage.fx1
            public final void a(Object obj) {
                uo0.V2(this.a, (wi) obj);
            }
        });
        this.o0.C().g(Y0(), new fx1() { // from class: to0
            @Override // defpackage.fx1
            public final void a(Object obj) {
                uo0 uo0Var = this.a;
                ni niVar = (ni) obj;
                uo0Var.r0.setText(f53.f(niVar.b()) ? uo0Var.U0(dc2.Lb) : niVar.e());
            }
        });
    }

    public final void X2() {
        String strTrim = this.p0.getText().toString().trim();
        String strTrim2 = this.q0.getText().toString().trim();
        if (strTrim.isEmpty()) {
            sn3.T(this.p0);
            ab2.i(this.p0);
        } else if (strTrim2.isEmpty()) {
            sn3.T(this.q0);
            ab2.i(this.q0);
        } else {
            this.o0.S(sj3.a.x(strTrim2, sg1.j().U0()), strTrim, this.s0.isChecked());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        this.o0 = (np0) new k(x2(), sg1.n()).a(np0.class);
    }

    @Override // androidx.fragment.app.Fragment
    public View x1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(yb2.b, viewGroup, false);
    }
}
