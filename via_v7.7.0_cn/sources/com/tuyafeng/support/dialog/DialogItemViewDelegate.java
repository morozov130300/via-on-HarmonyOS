package com.tuyafeng.support.dialog;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tuyafeng.support.dialog.DialogItemViewDelegate;
import defpackage.ds1;
import defpackage.e00;
import defpackage.fb2;
import defpackage.fc2;
import defpackage.hi1;
import defpackage.kb2;
import defpackage.mb2;
import defpackage.od3;
import defpackage.s20;
import defpackage.sn3;
import defpackage.ub2;
import defpackage.xd3;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class DialogItemViewDelegate extends hi1 {
    public final Mode c;
    public boolean e;
    public boolean m;
    public com.tuyafeng.support.dialog.a.InterfaceC0033a n;
    public com.tuyafeng.support.dialog.a.b o;
    public int p;
    public final BitSet q;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public enum Mode {
        MENU,
        SINGLE,
        MULTIPLE,
        CENTERED_SINGLE
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a extends RecyclerView.d0 {
        public final TextView u;
        public int v;

        public a(View view, TextView textView) {
            super(view);
            this.u = textView;
        }
    }

    public DialogItemViewDelegate(int i, int[] iArr) {
        this.p = -1;
        this.c = Mode.MULTIPLE;
        this.q = new BitSet(i);
        for (int i2 : iArr) {
            if (i2 >= 0 && i2 < i) {
                this.q.set(i2);
            }
        }
    }

    public static /* synthetic */ void p(DialogItemViewDelegate dialogItemViewDelegate, a aVar, View view) {
        int i;
        dialogItemViewDelegate.getClass();
        int iM = aVar.m();
        if (iM == -1) {
            return;
        }
        RecyclerView.Adapter adapterL = aVar.l();
        Mode mode = dialogItemViewDelegate.c;
        if (mode == Mode.MULTIPLE) {
            dialogItemViewDelegate.q.flip(iM);
            adapterL.m(iM);
        } else if (mode == Mode.SINGLE && (i = dialogItemViewDelegate.p) != iM) {
            dialogItemViewDelegate.p = iM;
            if (i >= 0 && i < adapterL.g()) {
                adapterL.m(i);
            }
            adapterL.m(iM);
        }
        dialogItemViewDelegate.n.a(view, iM, aVar.v);
    }

    public static /* synthetic */ boolean q(DialogItemViewDelegate dialogItemViewDelegate, a aVar, View view) {
        dialogItemViewDelegate.getClass();
        int iM = aVar.m();
        return iM != -1 && dialogItemViewDelegate.o.a(view, iM, (long) aVar.v);
    }

    public static List u(String[] strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (int i = 0; i < strArr.length; i++) {
            arrayList.add(new ds1(i, strArr[i]));
        }
        return arrayList;
    }

    public static DialogItemViewDelegate x(int i, com.tuyafeng.support.dialog.a.InterfaceC0033a interfaceC0033a) {
        DialogItemViewDelegate dialogItemViewDelegate = new DialogItemViewDelegate(Mode.SINGLE, i);
        dialogItemViewDelegate.n = interfaceC0033a;
        return dialogItemViewDelegate;
    }

    public int r() {
        if (this.c != Mode.MULTIPLE) {
            return this.p;
        }
        int iNextSetBit = this.q.nextSetBit(0);
        if (iNextSetBit < 0 || this.q.nextSetBit(iNextSetBit + 1) >= 0) {
            return -1;
        }
        return iNextSetBit;
    }

    public int[] s() {
        if (this.c != Mode.MULTIPLE) {
            return new int[]{this.p};
        }
        int[] iArr = new int[this.q.cardinality()];
        int i = 0;
        int iNextSetBit = this.q.nextSetBit(0);
        while (iNextSetBit >= 0) {
            iArr[i] = iNextSetBit;
            iNextSetBit = this.q.nextSetBit(iNextSetBit + 1);
            i++;
        }
        return iArr;
    }

    public boolean t() {
        Mode mode = this.c;
        return mode == Mode.SINGLE || mode == Mode.MULTIPLE;
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void e(a aVar, ds1 ds1Var) {
        int iM;
        Drawable drawableP;
        aVar.v = ds1Var.a;
        int iM2 = aVar.m();
        aVar.u.setText(ds1Var.b);
        if (this.c == Mode.MENU) {
            Context context = aVar.u.getContext();
            if (ds1Var.d) {
                iM = xd3.f(context);
            } else {
                iM = this.e ? xd3.m(context) : xd3.u(context);
            }
            aVar.u.setTextColor(iM);
            int i = ds1Var.c;
            if (i != 0) {
                if (!ds1Var.d && !this.e) {
                    iM = xd3.o(context);
                }
                drawableP = xd3.p(context, i, iM);
            } else {
                drawableP = null;
            }
            aVar.u.setCompoundDrawablesRelative(drawableP, null, null, null);
        }
        TextView textView = aVar.u;
        boolean z = false;
        if (!(textView instanceof CheckBox)) {
            if (this.c == Mode.CENTERED_SINGLE) {
                aVar.a.setSelected(this.p == iM2);
            }
        } else {
            CheckBox checkBox = (CheckBox) textView;
            if (this.c == Mode.MULTIPLE) {
                z = this.q.get(iM2);
            } else if (this.p == iM2) {
                z = true;
            }
            checkBox.setChecked(z);
        }
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public a h(Context context, ViewGroup viewGroup) {
        TextView textView;
        View view;
        int iF = sn3.f(context, 16.0f);
        int iD = s20.d(context, kb2.i);
        if (t()) {
            FrameLayout frameLayout = new FrameLayout(context);
            sn3.P(frameLayout, iF, 0);
            CheckBox checkBox = new CheckBox(context, null, 0, fc2.n);
            checkBox.setId(ub2.m);
            checkBox.setEnabled(false);
            checkBox.setFocusable(false);
            checkBox.setClickable(false);
            checkBox.setButtonDrawable(e00.b(context, fb2.e));
            checkBox.setCompoundDrawablePadding(s20.d(context, kb2.j));
            checkBox.setPaddingRelative(s20.d(context, kb2.g), iD, 0, iD);
            checkBox.setSingleLine();
            checkBox.setEllipsize(TextUtils.TruncateAt.MIDDLE);
            frameLayout.addView(checkBox, -1, -2);
            view = frameLayout;
            textView = checkBox;
        } else {
            TextView textView2 = new TextView(context, null, 0, fc2.n);
            sn3.P(textView2, iF, iD);
            textView2.setCompoundDrawablePadding(iD);
            textView = textView2;
            view = textView2;
        }
        view.setLayoutParams(new RecyclerView.p(-1, -2));
        textView.setTextDirection(5);
        textView.setGravity(8388627);
        od3.d(textView);
        Mode mode = this.c;
        Mode mode2 = Mode.CENTERED_SINGLE;
        if (mode == mode2 || (mode == Mode.MENU && this.m)) {
            textView.setGravity(17);
        }
        view.setBackgroundResource(this.c == mode2 ? mb2.f : mb2.d);
        view.setFocusable(true);
        final a aVar = new a(view, textView);
        view.setOnClickListener(new View.OnClickListener() { // from class: hj0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                DialogItemViewDelegate.p(this.a, aVar, view2);
            }
        });
        if (this.o != null) {
            view.setOnLongClickListener(new View.OnLongClickListener() { // from class: ij0
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    return DialogItemViewDelegate.q(this.a, aVar, view2);
                }
            });
        }
        return aVar;
    }

    public DialogItemViewDelegate(Mode mode, int i) {
        this.c = mode;
        this.p = i;
        this.q = null;
    }
}
