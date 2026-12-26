package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.lifecycle.k;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class a93 extends pb {
    public e93 o0;
    public EditText p0;
    public EditText q0;
    public EditText r0;

    private void V2(String str) {
        new q61.b(F()).h(mb2.r2).k(str).a().q();
    }

    @Override // androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        od3.f(view);
        view.findViewById(ub2.N1).setOnClickListener(new View.OnClickListener() { // from class: w83
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.o0.x(1);
            }
        });
        this.p0 = (EditText) view.findViewById(ub2.C);
        this.q0 = (EditText) view.findViewById(ub2.D);
        EditText editText = (EditText) view.findViewById(ub2.y);
        this.r0 = editText;
        sn3.N(editText);
        ao3 ao3VarN = this.o0.n();
        boolean zIsEmpty = TextUtils.isEmpty(ao3VarN.d());
        this.p0.setText(ao3VarN.c());
        this.q0.setText(ao3VarN.f());
        this.r0.setText("");
        this.r0.setHint(zIsEmpty ? U0(dc2.ea) : U0(dc2.ka));
        view.findViewById(ub2.T1).setOnClickListener(new View.OnClickListener() { // from class: x83
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.o0.l();
            }
        });
        view.findViewById(ub2.X1).setOnClickListener(new View.OnClickListener() { // from class: y83
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.U2();
            }
        });
        View viewFindViewById = view.findViewById(ub2.j2);
        viewFindViewById.setVisibility(zIsEmpty ? 8 : 0);
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: z83
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                a93 a93Var = this.a;
                a93Var.o0.t(a93Var.p0.getText().toString().trim(), a93Var.q0.getText().toString().trim());
            }
        });
    }

    public final void U2() {
        String strTrim = this.p0.getText().toString().trim();
        if (strTrim.isEmpty()) {
            sn3.T(this.p0);
            V2(V0(dc2.j7, this.p0.getHint()));
            return;
        }
        String strTrim2 = this.q0.getText().toString().trim();
        if (strTrim2.isEmpty()) {
            sn3.T(this.q0);
            V2(V0(dc2.j7, this.q0.getHint()));
            return;
        }
        String strTrim3 = this.r0.getText().toString().trim();
        if (strTrim3.isEmpty()) {
            ao3 ao3VarN = this.o0.n();
            if (TextUtils.isEmpty(ao3VarN.d()) || !dw1.a(ao3VarN.c(), mo3.a.c(strTrim)) || !dw1.a(ao3VarN.f(), strTrim2)) {
                sn3.T(this.r0);
                V2(V0(dc2.j7, this.r0.getHint()));
                return;
            }
            strTrim3 = ao3VarN.d();
        }
        this.o0.u(strTrim, strTrim2, strTrim3);
    }

    @Override // androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        if (H0() != null) {
            this.o0 = (e93) new k(H0()).a(e93.class);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View x1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(yb2.i, viewGroup, false);
    }
}
