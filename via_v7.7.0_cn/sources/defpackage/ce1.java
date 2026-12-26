package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ce1 extends ob {
    public EditText E0;
    public EditText F0;
    public ImageView G0;
    public RecyclerView H0;
    public st1 I0;
    public String J0;
    public String K0;
    public String L0;
    public final qc M0 = new pe0(this);

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends xc0 {
        public a() {
        }

        @Override // defpackage.xc0
        public void a(View view) {
            ce1.this.u3();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b extends gc3 {
        public b() {
        }

        @Override // defpackage.hc3
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public void x(TextView textView, t22 t22Var, int i) {
            textView.setText(t22Var.h());
        }

        @Override // defpackage.gc3
        public void z(TextView textView) {
            super.z(textView);
            textView.setTextColor(xd3.u(textView.getContext()));
            textView.setMaxWidth(sn3.f(textView.getContext(), 120.0f));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c extends xc0 {
        public c() {
        }

        @Override // defpackage.xc0
        public void a(View view) {
            ce1.this.J0 = null;
            ce1.this.K0 = null;
            ce1.this.T2();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class d extends xc0 {
        public d() {
        }

        @Override // defpackage.xc0
        public void a(View view) {
            ce1.this.v3();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class e extends az2 {
        public final /* synthetic */ t22 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context, t22 t22Var) {
            super(context);
            this.b = t22Var;
        }

        public static /* synthetic */ void b(e eVar, t22 t22Var) {
            ce1.this.E0.setText(t22Var.h());
            ce1.this.F0.setText(t22Var.e());
        }

        public static /* synthetic */ t22 c(t22 t22Var) {
            t22 t22VarF = sg1.i().f(t22Var.b());
            if (t22VarF == null) {
                return null;
            }
            if (t22VarF.h() == null && t22VarF.e() == null) {
                return null;
            }
            return t22VarF;
        }

        @Override // defpackage.rc
        public void onSuccess() {
            final t22 t22Var = this.b;
            ((as1) pr1.i(new Callable() { // from class: de1
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return ce1.e.c(t22Var);
                }
            }).o(tk2.c()).l(j4.b()).q(ji2.a(ce1.this.Y0()))).a(new l20() { // from class: ee1
                @Override // defpackage.l20
                public final void accept(Object obj) {
                    ce1.e.b(this.c, (t22) obj);
                }
            }, new qx2());
        }
    }

    public static /* synthetic */ void i3(ce1 ce1Var, String str, Bundle bundle) {
        ce1Var.getClass();
        String string = bundle.getString("id");
        if (string != null) {
            ce1Var.r3(sg1.i().h(string));
        }
        ce1Var.I0().x("passresult");
    }

    public static /* synthetic */ f12 j3(ce1 ce1Var) {
        ce1Var.getClass();
        l42 l42VarI = sg1.i();
        return f12.f(!l42VarI.j() ? l42VarI.e(ce1Var.L0) : null);
    }

    public static /* synthetic */ void k3(ce1 ce1Var, f12 f12Var) {
        ce1Var.getClass();
        if (!f12Var.d()) {
            ce1Var.H0.setVisibility(8);
            ce1Var.G0.setVisibility(8);
            return;
        }
        List list = (List) f12Var.c();
        if (list == null || list.isEmpty()) {
            ce1Var.H0.setVisibility(8);
            return;
        }
        ce1Var.I0.M(list);
        ce1Var.I0.l();
        ce1Var.H0.setVisibility(0);
    }

    private void s3() {
        ((c03) nz2.k(new Callable() { // from class: ae1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ce1.j3(this.c);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: be1
            @Override // defpackage.l20
            public final void accept(Object obj) {
                ce1.k3(this.c, (f12) obj);
            }
        }, new qx2());
    }

    public static ce1 t3(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("url", str);
        ce1 ce1Var = new ce1();
        ce1Var.D2(bundle);
        return ce1Var;
    }

    @Override // defpackage.ob, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        EditText editText = (EditText) view.findViewById(ub2.D);
        this.E0 = editText;
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            editText.setAutofillHints(new String[]{"username"});
        }
        EditText editText2 = (EditText) view.findViewById(ub2.y);
        this.F0 = editText2;
        if (i >= 26) {
            editText2.setAutofillHints(new String[]{"password"});
        }
        this.F0.setInputType(524417);
        sn3.N(this.F0);
        ImageView imageView = (ImageView) view.findViewById(ub2.u0);
        this.G0 = imageView;
        imageView.setImageDrawable(i33.a(F(), mb2.n1));
        this.G0.setOnClickListener(new a());
        RecyclerView recyclerView = (RecyclerView) view.findViewById(ub2.Y0);
        this.H0 = recyclerView;
        recyclerView.setItemAnimator(new androidx.recyclerview.widget.d());
        this.H0.setLayoutManager(new LinearLayoutManager(v0(), 0, false));
        this.H0.k(new y33(sn3.f(v0(), 6.0f), sn3.f(v0(), 4.0f)));
        ce3.e(this.H0);
        this.I0 = new st1(Collections.EMPTY_LIST);
        b bVar = new b();
        bVar.q(new gz1() { // from class: yd1
            @Override // defpackage.gz1
            public final void a(View view2, int i2, Object obj) {
                this.a.r3((t22) obj);
            }
        });
        this.I0.L(t22.class, bVar);
        this.H0.setAdapter(this.I0);
        view.findViewById(ub2.T1).setOnClickListener(new c());
        view.findViewById(ub2.X1).setOnClickListener(new d());
        od3.f(view);
        this.L0 = t0() != null ? t0().getString("url", null) : null;
        s3();
    }

    @Override // defpackage.gj0
    public Dialog Y2(Bundle bundle) {
        Dialog dialogY2 = super.Y2(bundle);
        dialogY2.setCancelable(true);
        dialogY2.setCanceledOnTouchOutside(false);
        return dialogY2;
    }

    @Override // defpackage.gj0, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        Bundle bundle = new Bundle();
        String str = this.J0;
        if (str != null) {
            bundle.putString("username", str);
        }
        String str2 = this.K0;
        if (str2 != null) {
            bundle.putString("password", str2);
        }
        I0().y1("url", bundle);
        super.onDismiss(dialogInterface);
    }

    public final void r3(t22 t22Var) {
        if (t22Var == null) {
            return;
        }
        this.M0.a(U0(dc2.u5), U0(dc2.pf), new e(F(), t22Var));
    }

    public final void u3() {
        I0().z1("passresult", this, new v51() { // from class: zd1
            @Override // defpackage.v51
            public final void a(String str, Bundle bundle) {
                ce1.i3(this.a, str, bundle);
            }
        });
        s32.v3(sj3.a.f(this.L0)).f3(I0(), s32.class.getSimpleName());
    }

    public final void v3() {
        this.J0 = f53.k(this.E0.getText().toString());
        this.K0 = f53.k(this.F0.getText().toString());
        T2();
    }

    @Override // androidx.fragment.app.Fragment
    public View x1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(yb2.d, viewGroup, false);
    }
}
