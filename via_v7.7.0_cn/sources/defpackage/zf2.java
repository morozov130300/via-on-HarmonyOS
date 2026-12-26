package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class zf2 extends ob {
    public st1 E0;
    public RecyclerView F0;
    public TextView G0;
    public TextView H0;

    @Override // defpackage.ob, androidx.fragment.app.Fragment
    public void O1() {
        super.O1();
        int iL = (sn3.l(F()) * 4) / 5;
        int iMin = Math.min(iL, sn3.f(F(), 450.0f));
        int iMin2 = Math.min(iL, sn3.f(F(), 600.0f));
        if (W2() == null || W2().getWindow() == null) {
            return;
        }
        W2().getWindow().setLayout(iMin, iMin2);
    }

    @Override // defpackage.ob, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        ce3.e(this.F0);
        ce3.a(this.F0);
        this.E0 = new st1(new ArrayList());
        this.F0.setLayoutManager(new LinearLayoutManager(F()));
        this.F0.setAdapter(this.E0);
    }

    public void h3(List list) {
        this.E0.M(list);
        this.E0.l();
        boolean zIsEmpty = list.isEmpty();
        this.F0.setVisibility(zIsEmpty ? 8 : 0);
        this.G0.setVisibility(zIsEmpty ? 0 : 8);
    }

    @Override // androidx.fragment.app.Fragment
    public View x1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = layoutInflater.getContext();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, sn3.f(context, 6.0f), 0, 0);
        int iD = s20.d(context, kb2.d);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout.addView(linearLayout2, -1, iD);
        TextView textView = new TextView(context, null, 0, fc2.l);
        this.H0 = textView;
        textView.setId(ub2.w2);
        this.H0.setGravity(16);
        this.H0.setTextDirection(5);
        od3.d(this.H0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1, 1.0f);
        int iF = sn3.f(context, 16.0f);
        layoutParams.rightMargin = iF;
        layoutParams.leftMargin = iF;
        linearLayout2.addView(this.H0, layoutParams);
        ImageView imageView = new ImageView(context);
        imageView.setId(ub2.g0);
        imageView.setBackgroundResource(mb2.e);
        imageView.setImageTintList(ColorStateList.valueOf(xd3.o(context)));
        int iF2 = sn3.f(context, 14.0f);
        imageView.setPadding(iF2, iF2, iF2, iF2);
        imageView.setVisibility(4);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iD, iD);
        int iF3 = sn3.f(context, 2.0f);
        layoutParams2.rightMargin = iF3;
        layoutParams2.leftMargin = iF3;
        linearLayout2.addView(imageView, layoutParams2);
        RecyclerView recyclerView = new RecyclerView(context);
        this.F0 = recyclerView;
        recyclerView.setId(R.id.list);
        linearLayout.addView(this.F0, -1, -1);
        TextView textView2 = new TextView(context);
        this.G0 = textView2;
        textView2.setTextColor(xd3.v(context));
        this.G0.setTextSize(0, xd3.x(context));
        this.G0.setGravity(17);
        this.G0.setPadding(0, 0, 0, sn3.f(context, 24.0f));
        this.G0.setVisibility(8);
        ce3.f(this.G0);
        od3.d(this.G0);
        linearLayout.addView(this.G0, -1, -1);
        return linearLayout;
    }
}
