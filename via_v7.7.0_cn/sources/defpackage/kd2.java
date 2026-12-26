package defpackage;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class kd2 extends ob {
    public RecyclerView E0;
    public st1 F0;
    public int G0;
    public ld2 H0;
    public long J0;
    public r82 K0;
    public String I0 = null;
    public int L0 = -1;
    public final Handler M0 = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends hc3 {
        public a() {
        }

        @Override // defpackage.hc3, defpackage.fz2
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public TextView v(ViewGroup viewGroup) {
            TextView textViewV = super.v(viewGroup);
            textViewV.setGravity(17);
            int iF = sn3.f(viewGroup.getContext(), 16.0f);
            int iF2 = sn3.f(viewGroup.getContext(), 8.0f);
            textViewV.setPadding(iF, iF2, iF, iF2);
            textViewV.setSingleLine(false);
            return textViewV;
        }

        @Override // defpackage.hc3
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public void x(TextView textView, String str, int i) {
            textView.setText(str);
            int i2 = i == kd2.this.G0 ? 1 : 0;
            od3.e(textView, i2);
            textView.setTextColor(i2 != 0 ? xd3.m(textView.getContext()) : xd3.t(textView.getContext()));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b extends RecyclerView.t {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void a(RecyclerView recyclerView, int i) {
            if (i != 0) {
                if (i == 1) {
                    kd2.this.J0 = -1L;
                }
            } else if (kd2.this.J0 == -1) {
                kd2.this.J0 = SystemClock.elapsedRealtime() + 3000;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c implements lz1 {
        public c() {
        }

        @Override // defpackage.lz1
        public void a(td2 td2Var) {
            if (kd2.this.I0 != null && kd2.this.I0.equals(td2Var.b()) && kd2.this.L0 < 0) {
                kd2.this.K3(td2Var.a(), true);
            }
            if (kd2.this.X0() != null) {
                kd2.this.L3(!td2Var.g() && td2Var.h());
            }
        }
    }

    private void B3() {
        List listA = this.H0.a();
        boolean z = true;
        if (listA.isEmpty()) {
            D3(true);
            return;
        }
        td2 td2Var = (td2) listA.get(0);
        L3(!td2Var.g() && td2Var.h());
        this.I0 = td2Var.b();
        if (td2Var.d() != null) {
            this.F0.M(new ArrayList(td2Var.d()));
            this.F0.l();
            K3(td2Var.a(), false);
        }
        if (td2Var.d() != null && !td2Var.d().isEmpty()) {
            z = false;
        }
        D3(z);
    }

    public static kd2 C3() {
        return new kd2();
    }

    public static /* synthetic */ void j3(kd2 kd2Var, View view) {
        LinearLayout linearLayout = (LinearLayout) kd2Var.y2().findViewById(ub2.I0);
        boolean z = linearLayout.findViewById(ub2.b1).getVisibility() == 8;
        int childCount = linearLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = linearLayout.getChildAt(i);
            int id = childAt.getId();
            if (id == ub2.r2) {
                TextView textView = (TextView) childAt;
                textView.setTypeface(z ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
                textView.setTextColor(z ? xd3.m(kd2Var.F()) : xd3.u(kd2Var.F()));
            } else if (!(z && id == ub2.b1) && (z || id == ub2.b1)) {
                childAt.setVisibility(8);
            } else {
                childAt.setVisibility(0);
                childAt.setAlpha(0.0f);
                nm3.c(childAt).a(1.0f).d(200L).f();
            }
        }
    }

    public static /* synthetic */ void l3(kd2 kd2Var, View view) {
        kd2Var.getClass();
        Intent intentE = rh1.e();
        try {
            kd2Var.E3(true);
            kd2Var.L2(intentE);
        } catch (Exception unused) {
            kd2Var.J3(kd2Var.U0(dc2.x9));
        }
    }

    public static /* synthetic */ boolean n3(kd2 kd2Var, View view, int i, String str) {
        kd2Var.getClass();
        kd2Var.J0 = SystemClock.elapsedRealtime() + 3000;
        td2 td2VarE = kd2Var.H0.e(kd2Var.I0);
        ab2.b(kd2Var.F(), td2VarE == null ? null : td2VarE.c(i), dc2.D2);
        return true;
    }

    @Override // defpackage.gj0, androidx.fragment.app.Fragment
    public void A1() {
        this.M0.removeCallbacksAndMessages(null);
        super.A1();
    }

    public final void D3(boolean z) {
        View viewX0 = X0();
        if (viewX0 == null) {
            return;
        }
        viewX0.findViewById(ub2.Z1).setVisibility(z ? 0 : 8);
        viewX0.findViewById(ub2.I0).setVisibility(z ? 8 : 0);
        viewX0.findViewById(ub2.Z0).setVisibility(z ? 8 : 0);
    }

    public final void E3(boolean z) {
        td2 td2VarE = this.H0.e(this.I0);
        if (td2VarE == null) {
            return;
        }
        if (td2VarE.h()) {
            vc2.a(F(), null);
        } else {
            if (z) {
                return;
            }
            if (td2VarE.g()) {
                td2VarE.i(0);
            }
            vc2.b(F(), td2VarE.b());
        }
    }

    public final void F3() {
        td2 td2VarE = this.H0.e(this.I0);
        if (td2VarE == null || td2VarE.d() == null || td2VarE.d().isEmpty()) {
            return;
        }
        this.J0 = 0L;
        I3(Math.max(0, Math.min(td2VarE.d().size() - 1, this.L0)));
        this.L0 = -1;
    }

    public final void G3() {
        int i = this.L0;
        if (i < 0) {
            i = this.G0;
            this.L0 = i;
        }
        int i2 = i + 1;
        this.L0 = i2;
        K3(i2, true);
        this.M0.removeCallbacksAndMessages(null);
        this.M0.postDelayed(new jd2(this), 300L);
    }

    public final void H3() {
        int i = this.L0;
        if (i < 0) {
            i = this.G0;
            this.L0 = i;
        }
        int iMax = Math.max(0, i - 1);
        this.L0 = iMax;
        K3(iMax, true);
        this.M0.removeCallbacksAndMessages(null);
        this.M0.postDelayed(new jd2(this), 300L);
    }

    public final void I3(int i) {
        vc2.c(F(), this.I0, i);
    }

    public final void J3(String str) {
        new q61.b(F()).h(mb2.r2).k(str).a().q();
    }

    public final void K3(int i, boolean z) {
        int i2 = this.G0;
        if (i == i2) {
            return;
        }
        this.G0 = i;
        if (i2 >= 0 && i2 < this.F0.g()) {
            this.F0.m(i2);
        }
        int i3 = this.G0;
        if (i3 < 0 || i3 >= this.F0.g()) {
            return;
        }
        this.F0.m(this.G0);
        if (this.J0 < 0 || SystemClock.elapsedRealtime() <= this.J0) {
            return;
        }
        RecyclerView recyclerView = this.E0;
        if (z) {
            recyclerView.post(new Runnable() { // from class: hd2
                @Override // java.lang.Runnable
                public final void run() {
                    kd2 kd2Var = this.c;
                    kd2Var.E0.y1(kd2Var.G0);
                }
            });
        } else {
            recyclerView.post(new Runnable() { // from class: id2
                @Override // java.lang.Runnable
                public final void run() {
                    kd2 kd2Var = this.c;
                    kd2Var.E0.q1(kd2Var.G0);
                }
            });
        }
    }

    public final void L3(boolean z) {
        View viewX0 = X0();
        if (viewX0 == null) {
            return;
        }
        ImageView imageView = (ImageView) viewX0.findViewById(ub2.v0);
        imageView.setImageDrawable(i33.a(F(), z ? mb2.o1 : mb2.r1));
        imageView.setContentDescription(U0(z ? dc2.D3 : dc2.E3));
    }

    @Override // defpackage.ob, androidx.fragment.app.Fragment
    public void O1() {
        super.O1();
        int iMin = Math.min((sn3.l(F()) * 4) / 5, sn3.f(F(), 450.0f));
        int iMin2 = Math.min((sn3.l(F()) * 4) / 5, sn3.f(F(), 600.0f));
        if (W2() == null || W2().getWindow() == null) {
            return;
        }
        W2().getWindow().setLayout(iMin, iMin2);
    }

    @Override // defpackage.ob, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.E0 = (RecyclerView) view.findViewById(ub2.Z0);
        this.F0 = new st1(Collections.EMPTY_LIST);
        a aVar = new a();
        aVar.q(new gz1() { // from class: ad2
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                this.a.I3(i);
            }
        });
        aVar.r(new hz1() { // from class: bd2
            @Override // defpackage.hz1
            public final boolean a(View view2, int i, Object obj) {
                return kd2.n3(this.a, view2, i, (String) obj);
            }
        });
        this.F0.L(String.class, aVar);
        this.E0.setLayoutManager(new LinearLayoutManager(F()));
        ce3.e(this.E0);
        ce3.g(this.E0);
        this.E0.setItemAnimator(null);
        this.E0.setAdapter(this.F0);
        this.E0.o(new b());
        this.H0.h(new c());
        ImageView imageView = (ImageView) view.findViewById(ub2.x0);
        imageView.setImageDrawable(i33.a(F(), mb2.G1));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: cd2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.H3();
            }
        });
        ImageView imageView2 = (ImageView) view.findViewById(ub2.k0);
        imageView2.setImageDrawable(i33.a(F(), mb2.i0));
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: dd2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.G3();
            }
        });
        view.findViewById(ub2.v0).setOnClickListener(new View.OnClickListener() { // from class: ed2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.E3(false);
            }
        });
        ImageView imageView3 = (ImageView) view.findViewById(ub2.A0);
        imageView3.setImageDrawable(i33.a(F(), mb2.R1));
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: fd2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                kd2.l3(this.a, view2);
            }
        });
        TextView textView = (TextView) view.findViewById(ub2.r2);
        od3.d(textView);
        SeekBar seekBar = (SeekBar) view.findViewById(ub2.b1);
        ce3.h(seekBar);
        textView.setOnClickListener(new View.OnClickListener() { // from class: gd2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                kd2.j3(this.a, view2);
            }
        });
        seekBar.setMax(13);
        float fL = this.K0.L();
        seekBar.setProgress(Math.max(0, ((int) (fL / 0.25f)) - 1));
        textView.setText(String.format(Locale.ROOT, "%.2fx", Float.valueOf(fL)));
        seekBar.setOnSeekBarChangeListener(new d(textView));
        B3();
    }

    @Override // defpackage.ob, defpackage.gj0, androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        this.H0 = dg0.n(F());
        this.K0 = sg1.j();
    }

    @Override // androidx.fragment.app.Fragment
    public View x1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(yb2.f, viewGroup, false);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class d implements SeekBar.OnSeekBarChangeListener {
        public final /* synthetic */ TextView a;

        public d(TextView textView) {
            this.a = textView;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            this.a.setText(String.format(Locale.ROOT, "%.2fx", Float.valueOf((i + 1) * 0.25f)));
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            float progress = (seekBar.getProgress() + 1) * 0.25f;
            kd2.this.K0.p0(progress);
            kd2.this.H0.g().g(progress);
            td2 td2VarE = kd2.this.H0.e(kd2.this.I0);
            if (td2VarE == null || !td2VarE.h()) {
                return;
            }
            kd2 kd2Var = kd2.this;
            kd2Var.I3(kd2Var.G0);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }
    }
}
