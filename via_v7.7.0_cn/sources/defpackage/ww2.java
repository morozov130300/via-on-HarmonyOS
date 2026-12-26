package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e;
import com.tuyafeng.support.utils.FragmentUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ww2 extends ag2 {
    public Parcelable A0;
    public uy1 B0;
    public r82 C0;
    public st1 D0;
    public long E0;
    public int F0;
    public zz u0;
    public EditText v0;
    public List w0;
    public List x0;
    public String y0;
    public Parcelable z0;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends uy1 {
        public a(boolean z) {
            super(z);
        }

        @Override // defpackage.uy1
        public void d() {
            ww2.this.R2();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c extends RecyclerView.t {
        public c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void b(RecyclerView recyclerView, int i, int i2) {
            if (i2 == 0 || ww2.this.v0 == null || !ww2.this.v0.hasFocus()) {
                return;
            }
            ww2.this.v0.clearFocus();
            m6.c(ww2.this.v0);
        }
    }

    public ww2() {
        List list = Collections.EMPTY_LIST;
        this.w0 = list;
        this.x0 = list;
        this.y0 = "";
        this.E0 = 0L;
        this.F0 = 0;
    }

    public static /* synthetic */ void c3(ww2 ww2Var, View view, int i, jc3 jc3Var) {
        if (ww2Var.n3()) {
            ww2Var.p3(i);
        } else {
            ww2Var.o3(jc3Var);
        }
    }

    public static /* synthetic */ void d3(ww2 ww2Var, View view) {
        int i;
        ww2Var.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - ww2Var.E0 < 500) {
            i = ww2Var.F0 + 1;
            ww2Var.F0 = i;
        } else {
            ww2Var.F0 = 1;
            i = 1;
        }
        ww2Var.E0 = jElapsedRealtime;
        if (i == 5) {
            ok1 ok1VarS = ww2Var.C0.s();
            ok1VarS.f(true ^ ok1VarS.e());
            ww2Var.C0.n(ok1VarS);
            ww2Var.F0 = 0;
            ww2Var.q3();
        }
    }

    private List m3() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jc3(1, mb2.S1, U0(dc2.Qc)));
        arrayList.add(new jc3(8, mb2.L, U0(dc2.Uc)));
        arrayList.add(new jc3(2, mb2.L0, U0(dc2.Sc)));
        arrayList.add(new jc3(3, mb2.T1, U0(dc2.Oc)));
        arrayList.add(new jc3(9, mb2.L1, U0(dc2.Tc)));
        if (this.C0.s().e()) {
            arrayList.add(new jc3(12, mb2.H0, U0(dc2.M4)));
        }
        arrayList.add(new jc3(5, mb2.G0, U0(dc2.Nc)));
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean n3() {
        return !this.y0.trim().isEmpty();
    }

    private void o3(jc3 jc3Var) {
        this.v0.clearFocus();
        m6.c(this.v0);
        int iD = jc3Var.d();
        if (iD == 1) {
            FragmentUtils.i(this, t91.class);
            return;
        }
        if (iD == 2) {
            FragmentUtils.i(this, x82.class);
            return;
        }
        if (iD == 3) {
            FragmentUtils.i(this, a3.class);
            return;
        }
        if (iD == 5) {
            FragmentUtils.i(this, m.class);
            return;
        }
        if (iD == 8) {
            FragmentUtils.i(this, za0.class);
            return;
        }
        if (iD == 9) {
            FragmentUtils.i(this, qq2.class);
            return;
        }
        if (iD == 10) {
            FragmentUtils.i(this, p23.class);
        } else if (iD == 11) {
            FragmentUtils.i(this, ba2.class);
        } else if (iD == 12) {
            FragmentUtils.i(this, by0.class);
        }
    }

    private void t3(List list) {
        st1 st1Var = this.D0;
        if (st1Var == null) {
            return;
        }
        e.C0016e c0016eB = e.b(new k82(st1Var.H(), list));
        this.D0.M(list);
        c0016eB.c(this.D0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u3() {
        if (n3()) {
            this.x0 = dx2.b(this.w0, this.y0);
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < this.x0.size(); i++) {
                bx2 bx2Var = (bx2) this.x0.get(i);
                arrayList.add(new jc3((-i) - 1, bx2Var.f(), TextUtils.join(" → ", bx2Var.c())));
            }
            t3(arrayList);
            this.u0.setEmpty(arrayList.isEmpty());
        } else {
            this.x0 = Collections.EMPTY_LIST;
            t3(m3());
            this.u0.setEmpty(false);
        }
        this.B0.j(n3() && !f1());
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void A1() {
        s3();
        this.v0 = null;
        this.u0 = null;
        this.D0 = null;
        this.B0 = null;
        super.A1();
    }

    @Override // androidx.fragment.app.Fragment
    public void D1(boolean z) {
        super.D1(z);
        if (this.v0 != null && z) {
            this.B0.j(false);
        }
    }

    @Override // defpackage.pb, androidx.fragment.app.Fragment
    public void J1() {
        s3();
        super.J1();
    }

    @Override // defpackage.pb, androidx.fragment.app.Fragment
    public void O1() {
        super.O1();
        if (f1()) {
            return;
        }
        q3();
    }

    @Override // androidx.fragment.app.Fragment
    public void P1(Bundle bundle) {
        s3();
        bundle.putString("settings_query", this.y0);
        bundle.putParcelable("settings_home_scroll", this.z0);
        bundle.putParcelable("settings_search_scroll", this.A0);
        super.P1(bundle);
    }

    @Override // defpackage.zy2
    public void R2() {
        if (!n3()) {
            super.R2();
            return;
        }
        this.v0.setText("");
        this.v0.clearFocus();
        m6.c(this.v0);
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.C0 = sg1.j();
        st1 st1Var = new st1(Collections.EMPTY_LIST);
        this.D0 = st1Var;
        st1Var.L(jc3.class, new lc3(new gz1() { // from class: uw2
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                ww2.c3(this.a, view2, i, (jc3) obj);
            }
        }));
        this.t0.setItemAnimator(null);
        this.t0.setAdapter(this.D0);
        this.B0 = new a(n3());
        f0().g().h(Y0(), this.B0);
        this.v0.addTextChangedListener(new b());
        this.t0.o(new c());
        u3();
    }

    @Override // defpackage.ag2, defpackage.zy2
    public View V2(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        zz zzVar = new zz(F());
        this.u0 = zzVar;
        zzVar.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.0f));
        this.u0.o.setVisibility(8);
        EditText editText = this.u0.n;
        this.v0 = editText;
        editText.setHint(dc2.ic);
        this.v0.setText(this.y0);
        EditText editText2 = this.v0;
        editText2.setSelection(editText2.length());
        this.u0.setFocusableInTouchMode(true);
        this.u0.requestFocus();
        zz zzVar2 = this.u0;
        this.t0 = zzVar2.c;
        Objects.requireNonNull(zzVar2);
        U2(new t32(zzVar2));
        return this.u0;
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        qe3.a(pe3Var, dc2.Mc);
        View viewFindViewById = pe3Var.findViewById(pe3.o);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: vw2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ww2.d3(this.a, view);
                }
            });
        }
    }

    @Override // defpackage.zy2
    public boolean l() {
        return !n3() && super.l();
    }

    public final void p3(int i) {
        if (i < 0 || i >= this.x0.size() || FragmentUtils.e(this)) {
            return;
        }
        s3();
        this.v0.clearFocus();
        m6.c(this.v0);
        bx2 bx2Var = (bx2) this.x0.get(i);
        Bundle bundleA = bx2Var.a();
        bundleA.putInt("settings_search_target", bx2Var.e());
        FragmentUtils.j(this, bx2Var.d(), bundleA);
    }

    public final void q3() {
        this.w0 = cx2.a(F());
        u3();
        r3();
    }

    public final void r3() {
        Parcelable parcelable = n3() ? this.A0 : this.z0;
        RecyclerView recyclerView = this.t0;
        if (parcelable != null) {
            recyclerView.getLayoutManager().d1(parcelable);
        } else {
            recyclerView.q1(0);
        }
    }

    public final void s3() {
        RecyclerView recyclerView = this.t0;
        if (recyclerView == null || recyclerView.getLayoutManager() == null) {
            return;
        }
        Parcelable parcelableE1 = this.t0.getLayoutManager().e1();
        if (n3()) {
            this.A0 = parcelableE1;
        } else {
            this.z0 = parcelableE1;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        if (bundle != null) {
            this.y0 = bundle.getString("settings_query", "");
            this.z0 = bundle.getParcelable("settings_home_scroll");
            this.A0 = bundle.getParcelable("settings_search_scroll");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements TextWatcher {
        public b() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            if (ww2.this.y0.equals(charSequence.toString())) {
                return;
            }
            ww2.this.s3();
            ww2.this.y0 = charSequence.toString();
            if (ww2.this.n3()) {
                ww2.this.A0 = null;
            }
            ww2.this.u3();
            ww2.this.r3();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}
