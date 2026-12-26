package defpackage;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.d;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class wu2 extends ag2 {
    public static final String y0 = "wu2";
    public pe3 u0;
    public st1 v0;
    public boolean w0 = false;
    public int x0 = -1;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends yx {
        public a(boolean z) {
            super(z);
        }

        @Override // defpackage.yx, defpackage.hi1
        /* JADX INFO: renamed from: t */
        public void e(mz2 mz2Var, wx wxVar) {
            super.e(mz2Var, wxVar);
            Context contextP = mz2Var.P();
            Drawable drawableA = a12.a(contextP, wxVar.d());
            Drawable colorDrawable = drawableA == null ? new ColorDrawable(0) : e00.f(drawableA.mutate(), xd3.o(contextP));
            int dimensionPixelSize = contextP.getResources().getDimensionPixelSize(kb2.f);
            colorDrawable.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            TextView textView = (TextView) mz2Var.Q(xx.c);
            textView.setCompoundDrawablePadding(sn3.f(contextP, 12.0f));
            textView.setCompoundDrawablesRelative(colorDrawable, null, null, null);
        }
    }

    public static /* synthetic */ void d3(wu2 wu2Var, View view, int i, wx wxVar) {
        wu2Var.i3(i);
        if (wu2Var.w0) {
            wu2Var.h3();
        }
    }

    private void e3() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        arrayList.add(new wx(0, U0(dc2.E9), false));
        arrayList.add(new l82(U0(dc2.oe)));
        int[] iArr = {5, 10, 11, 12, 13, 9, 16, 27};
        for (int i2 = 0; i2 < 8; i2++) {
            int i3 = iArr[i2];
            arrayList.add(new wx(i3, a12.b(F(), i3), false));
        }
        arrayList.add(new l82(U0(dc2.l5)));
        int[] iArr2 = {7, 30, 8, 23, 28, 26, 14, 15, 24, 25, 29};
        for (int i4 = 0; i4 < 11; i4++) {
            int i5 = iArr2[i4];
            arrayList.add(new wx(i5, a12.b(F(), i5), false));
        }
        arrayList.add(new l82(U0(dc2.v)));
        int i6 = new int[]{4}[0];
        arrayList.add(new wx(i6, a12.b(F(), i6), false));
        arrayList.add(new l82(U0(dc2.Ig)));
        int[] iArr3 = {19, 1, 20, 6, 17, 18, 2, 3};
        for (int i7 = 0; i7 < 8; i7++) {
            int i8 = iArr3[i7];
            arrayList.add(new wx(i8, a12.b(F(), i8), false));
        }
        this.v0.M(arrayList);
        this.v0.l();
        int i9 = t0() == null ? 0 : t0().getInt("id", 0);
        this.w0 = t0() != null && t0().getBoolean("disposable", false);
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            Object obj = arrayList.get(i10);
            if ((obj instanceof wx) && ((wx) obj).d() == i9) {
                i = i10;
                break;
            }
        }
        i3(i);
        this.t0.q1(i);
        if (this.w0) {
            return;
        }
        this.u0.e(dc2.Rb, new View.OnClickListener() { // from class: vu2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.h3();
            }
        });
    }

    public static Bundle f3(int i, boolean z) {
        Bundle bundle = new Bundle();
        if (i >= 0) {
            bundle.putInt("id", i);
        }
        if (z) {
            bundle.putBoolean("disposable", true);
        }
        return bundle;
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.t0.setLayoutManager(new LinearLayoutManager(F()));
        this.t0.setItemAnimator(new d());
        this.v0 = new st1(Collections.EMPTY_LIST);
        a aVar = new a(true);
        aVar.q(new gz1() { // from class: uu2
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                wu2.d3(this.a, view2, i, (wx) obj);
            }
        });
        this.v0.L(wx.class, aVar);
        this.v0.L(l82.class, new m82());
        this.t0.setAdapter(this.v0);
        e3();
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.b(pe3Var, U0(dc2.Ec));
        this.u0 = pe3Var;
    }

    public final boolean g3() {
        int i = this.x0;
        if (i < 0 || i >= this.v0.g()) {
            return false;
        }
        Object obj = this.v0.H().get(this.x0);
        if (!(obj instanceof wx)) {
            return false;
        }
        I0().y1(y0, kv.b().d("id", ((wx) obj).d()).a());
        return true;
    }

    public final void h3() {
        if (g3()) {
            f0().onBackPressed();
        }
    }

    public final void i3(int i) {
        if (this.x0 == i || i < 0 || i >= this.v0.g()) {
            return;
        }
        int i2 = this.x0;
        this.x0 = i;
        if (i2 >= 0) {
            Object obj = this.v0.H().get(i2);
            if (obj instanceof wx) {
                ((wx) obj).k(false);
                this.v0.m(i2);
            }
        }
        Object obj2 = this.v0.H().get(i);
        if (obj2 instanceof wx) {
            ((wx) obj2).k(true);
            this.v0.m(i);
        }
    }
}
