package com.tuyafeng.support.dialog;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tuyafeng.support.dialog.a;
import com.tuyafeng.support.utils.FragmentUtils;
import defpackage.ce3;
import defpackage.ds1;
import defpackage.fc2;
import defpackage.gd3;
import defpackage.gf;
import defpackage.hi1;
import defpackage.kb2;
import defpackage.mb2;
import defpackage.mj0;
import defpackage.od3;
import defpackage.r73;
import defpackage.s20;
import defpackage.sn3;
import defpackage.st1;
import defpackage.t93;
import defpackage.ub2;
import defpackage.xd3;
import defpackage.xu;
import defpackage.y33;
import defpackage.yb2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import mark.via.common.widget.MaxHeightLayout;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class a {
    public String A;
    public View.OnClickListener B;
    public DialogInterface.OnDismissListener E;
    public DialogInterface.OnCancelListener F;
    public boolean G;
    public Dialog a;
    public final Context b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public View g;
    public WeakReference h;
    public int i;
    public int j;
    public int k;
    public String l;
    public CharSequence m;
    public String n;
    public Boolean o;
    public boolean p;
    public st1 q;
    public DialogItemViewDelegate s;
    public View t;
    public View u;
    public List v;
    public String w;
    public c x;
    public String y;
    public View.OnClickListener z;
    public int r = 1;
    public boolean C = true;
    public boolean D = true;

    /* JADX INFO: renamed from: com.tuyafeng.support.dialog.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface InterfaceC0033a {
        void a(View view, int i, long j);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface b {
        boolean a(View view, int i, long j);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface c {
        void a(View view, d dVar);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class d {
        public int[] a;
        public boolean b;
        public String[] c;
    }

    public a(Context context) {
        this.b = context;
        View viewFindViewById = s20.a(context).findViewById(R.id.content);
        if (viewFindViewById == null) {
            this.e = 0;
            this.c = sn3.u(context);
            this.d = sn3.v(context);
            this.f = sn3.q(context);
            return;
        }
        this.c = viewFindViewById.getHeight();
        this.d = viewFindViewById.getWidth();
        int[] iArr = new int[2];
        viewFindViewById.getLocationOnScreen(iArr);
        this.e = iArr[0];
        this.f = iArr[1];
    }

    public static /* synthetic */ void c(a aVar, DialogInterface dialogInterface) {
        WeakReference weakReference;
        if (!aVar.t() && (weakReference = aVar.h) != null) {
            r73 r73Var = (r73) weakReference.get();
            if (r73Var != null) {
                r73Var.setGestureEnabled(true);
            }
            aVar.h = null;
        }
        DialogInterface.OnDismissListener onDismissListener = aVar.E;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    public static /* synthetic */ void e(a aVar, InterfaceC0033a interfaceC0033a, DialogItemViewDelegate dialogItemViewDelegate, View view, int i, long j) {
        aVar.getClass();
        if (interfaceC0033a != null) {
            interfaceC0033a.a(view, i, j);
        }
        DialogItemViewDelegate.Mode mode = dialogItemViewDelegate.c;
        if (mode == DialogItemViewDelegate.Mode.MENU || mode == DialogItemViewDelegate.Mode.CENTERED_SINGLE || (mode == DialogItemViewDelegate.Mode.SINGLE && interfaceC0033a != null)) {
            aVar.p();
        }
    }

    public static /* synthetic */ void f(a aVar, View.OnClickListener onClickListener, View view) {
        if (onClickListener != null) {
            aVar.getClass();
            onClickListener.onClick(view);
        }
        aVar.p();
    }

    public static /* synthetic */ void g(a aVar, View view) {
        if (aVar.p && !Boolean.TRUE.equals(aVar.o)) {
            sn3.T(aVar.g.findViewById(ub2.k));
            sn3.T(aVar.g.findViewById(ub2.g2));
        } else {
            c cVar = aVar.x;
            if (cVar != null) {
                cVar.a(view, aVar.q());
            }
            aVar.p();
        }
    }

    public static a m(Context context) {
        return new a(context);
    }

    public static a n(Context context, int i) {
        return new a(new ContextThemeWrapper(context, i));
    }

    public a A(String str, boolean z) {
        this.n = str;
        this.o = Boolean.valueOf(z);
        return this;
    }

    public a B(View view) {
        if (this.u != view) {
            this.v = null;
        }
        this.u = view;
        return this;
    }

    public final a C(List list, final DialogItemViewDelegate dialogItemViewDelegate, final InterfaceC0033a interfaceC0033a) {
        dialogItemViewDelegate.n = new InterfaceC0033a() { // from class: ub3
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i, long j) {
                a.e(this.a, interfaceC0033a, dialogItemViewDelegate, view, i, j);
            }
        };
        u(ds1.class, dialogItemViewDelegate);
        this.s = dialogItemViewDelegate;
        return F(list);
    }

    public a D(int i) {
        this.r = i;
        return this;
    }

    public a E(String[] strArr, InterfaceC0033a interfaceC0033a) {
        return N(strArr, true, interfaceC0033a, null);
    }

    public a F(List list) {
        st1 st1Var = this.q;
        if (st1Var == null) {
            xu.a("Register an item type first");
            return null;
        }
        st1Var.M(list);
        if (list.isEmpty() && this.s == null && this.t == null) {
            TextView textViewB = ce3.b(this.b);
            this.t = textViewB;
            textViewB.setPadding(0, sn3.f(this.b, 12.0f), 0, sn3.f(this.b, 32.0f));
            this.t.setId(R.id.empty);
        }
        if (this.g != null) {
            this.q.l();
            s0((RecyclerView) this.g.findViewById(ub2.W0));
        }
        return this;
    }

    public a G(int i) {
        this.k = i;
        return this;
    }

    public a H(int i) {
        this.i = i;
        return this;
    }

    public a I(List list, InterfaceC0033a interfaceC0033a) {
        return J(list, interfaceC0033a, null);
    }

    public a J(List list, InterfaceC0033a interfaceC0033a, b bVar) {
        return K(list, false, interfaceC0033a, bVar);
    }

    public a K(List list, boolean z, InterfaceC0033a interfaceC0033a, b bVar) {
        DialogItemViewDelegate dialogItemViewDelegate = new DialogItemViewDelegate(DialogItemViewDelegate.Mode.MENU, -1);
        dialogItemViewDelegate.e = z;
        dialogItemViewDelegate.o = bVar;
        return C(list, dialogItemViewDelegate, interfaceC0033a);
    }

    public a L(String[] strArr, InterfaceC0033a interfaceC0033a) {
        return M(strArr, interfaceC0033a, null);
    }

    public a M(String[] strArr, InterfaceC0033a interfaceC0033a, b bVar) {
        return N(strArr, false, interfaceC0033a, bVar);
    }

    public a N(String[] strArr, boolean z, InterfaceC0033a interfaceC0033a, b bVar) {
        return K(DialogItemViewDelegate.u(strArr), z, interfaceC0033a, bVar);
    }

    public a O(int i) {
        return P(this.b.getString(i));
    }

    public a P(CharSequence charSequence) {
        this.m = charSequence;
        return this;
    }

    public a Q(int i) {
        this.j = i;
        return this;
    }

    public a R(int i, int[] iArr) {
        return S(this.b.getResources().getStringArray(i), iArr);
    }

    public a S(String[] strArr, int[] iArr) {
        return T(strArr, iArr, null);
    }

    public a T(String[] strArr, int[] iArr, InterfaceC0033a interfaceC0033a) {
        return C(DialogItemViewDelegate.u(strArr), new DialogItemViewDelegate(strArr.length, iArr), interfaceC0033a);
    }

    public a U(boolean z) {
        this.p = z;
        return this;
    }

    public a V(int i, View.OnClickListener onClickListener) {
        return W(this.b.getString(i), onClickListener);
    }

    public a W(String str, View.OnClickListener onClickListener) {
        this.y = str;
        this.z = onClickListener;
        return this;
    }

    public a X(int i, c cVar) {
        return Y(this.b.getString(i), cVar);
    }

    public a Y(String str, final c cVar) {
        return W(str, cVar == null ? null : new View.OnClickListener() { // from class: vb3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                cVar.a(view, this.a.q());
            }
        });
    }

    public a Z(int i, View.OnClickListener onClickListener) {
        return a0(this.b.getString(i), onClickListener);
    }

    public a a0(String str, View.OnClickListener onClickListener) {
        this.A = str;
        this.B = onClickListener;
        return this;
    }

    public a b0(DialogInterface.OnCancelListener onCancelListener) {
        this.F = onCancelListener;
        return this;
    }

    public a c0(DialogInterface.OnDismissListener onDismissListener) {
        this.E = onDismissListener;
        return this;
    }

    public a d0(int i, c cVar) {
        return e0(this.b.getString(i), cVar);
    }

    public a e0(String str, c cVar) {
        this.w = str;
        this.x = cVar;
        return this;
    }

    public a f0(int i) {
        return g0(this.b.getString(i));
    }

    public a g0(String str) {
        if (str == null || str.isEmpty()) {
            return this;
        }
        LinearLayout linearLayout = new LinearLayout(this.b);
        linearLayout.setOrientation(0);
        ProgressBar progressBar = new ProgressBar(this.b);
        progressBar.setIndeterminate(false);
        progressBar.setIndeterminateDrawable(s20.e(this.b, mb2.i));
        TextView textView = new TextView(this.b);
        int iF = sn3.f(this.b, 4.0f);
        int iF2 = sn3.f(this.b, 16.0f);
        sn3.Q(linearLayout, iF2, iF, iF2, iF);
        sn3.Q(progressBar, 0, 0, 0, 0);
        sn3.Q(textView, iF2, 0, 0, 0);
        gd3.b(textView, fc2.n);
        linearLayout.addView(progressBar);
        linearLayout.addView(textView);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) textView.getLayoutParams();
        layoutParams.gravity = 16;
        textView.setLayoutParams(layoutParams);
        textView.setText(str);
        return B(linearLayout);
    }

    public a h(int i, String str, int i2, int i3) {
        return i(i, str, this.b.getString(i2), i3);
    }

    public a h0(int i, int i2, InterfaceC0033a interfaceC0033a) {
        return j0(this.b.getResources().getStringArray(i), i2, interfaceC0033a);
    }

    public a i(int i, String str, String str2, int i2) {
        ViewGroup viewGroup;
        View view = this.u;
        if (view instanceof ViewGroup) {
            viewGroup = (ViewGroup) view;
        } else {
            LinearLayout linearLayout = new LinearLayout(this.b);
            linearLayout.setOrientation(1);
            this.u = linearLayout;
            viewGroup = linearLayout;
        }
        boolean z = i2 == 1;
        int i3 = z ? -2 : -1;
        EditText editText = new EditText(this.b);
        int iF = sn3.f(this.b, z ? 0.0f : 12.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i3, -2);
        layoutParams.setMargins(iF, 0, iF, iF);
        editText.setLayoutParams(layoutParams);
        editText.setId(i);
        editText.setBackgroundResource(z ? 0 : mb2.g);
        int iF2 = sn3.f(this.b, z ? 0.0f : 8.0f);
        editText.setPaddingRelative(editText.getPaddingStart(), iF2, editText.getPaddingEnd(), iF2);
        editText.setText(str);
        editText.setHint(str2);
        editText.setLines(i2);
        editText.setEllipsize(TextUtils.TruncateAt.END);
        editText.setInputType(!z ? 671745 : 524289);
        editText.setImeOptions(z ? 5 : 1);
        editText.setTextColor(xd3.u(this.b));
        editText.setHintTextColor(xd3.v(this.b));
        od3.m(editText, xd3.w(this.b));
        editText.setGravity(48);
        editText.setSelectAllOnFocus(i2 <= 3);
        od3.h(editText);
        if (z) {
            HorizontalScrollView horizontalScrollView = new HorizontalScrollView(this.b);
            int iF3 = sn3.f(this.b, 16.0f);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
            layoutParams2.setMargins(iF3, 0, iF3, sn3.f(this.b, 12.0f));
            horizontalScrollView.setBackgroundResource(mb2.g);
            sn3.P(horizontalScrollView, 0, sn3.f(this.b, 8.0f));
            horizontalScrollView.setFillViewport(true);
            horizontalScrollView.setHorizontalScrollBarEnabled(false);
            horizontalScrollView.setVerticalScrollBarEnabled(false);
            ce3.g(horizontalScrollView);
            horizontalScrollView.addView(editText);
            viewGroup.addView(horizontalScrollView, layoutParams2);
        } else {
            viewGroup.addView(editText);
        }
        List arrayList = this.v;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.v = arrayList;
        }
        arrayList.add(editText);
        return this;
    }

    public a i0(String[] strArr, int i) {
        return j0(strArr, i, null);
    }

    public a j(String str, String str2, int i) {
        return i(-1, str, str2, i);
    }

    public a j0(String[] strArr, int i, InterfaceC0033a interfaceC0033a) {
        return C(DialogItemViewDelegate.u(strArr), new DialogItemViewDelegate(DialogItemViewDelegate.Mode.SINGLE, i), interfaceC0033a);
    }

    public final void k(WindowManager.LayoutParams layoutParams, Rect rect) {
        int i;
        WindowManager windowManager;
        int i2;
        int iF = sn3.f(this.b, 12.0f);
        int iWidth = rect.width();
        int i3 = rect.left;
        boolean z = iWidth != 0 ? i3 + rect.right >= this.d : i3 > this.d / 2;
        int iCenterY = rect.centerY();
        int i4 = this.c;
        boolean z2 = iCenterY > i4 / 2;
        int i5 = z ? rect.right - layoutParams.width : rect.left;
        int i6 = z2 ? i4 - rect.bottom : rect.top;
        int i7 = this.f;
        if (i7 > 0) {
            if (!z2) {
                i7 = -i7;
            }
            i6 += i7;
        }
        if (t93.a && (i = Build.VERSION.SDK_INT) >= 30 && (windowManager = (WindowManager) this.b.getSystemService(WindowManager.class)) != null) {
            WindowInsets windowInsets = windowManager.getCurrentWindowMetrics().getWindowInsets();
            boolean zIsVisible = windowInsets.isVisible(WindowInsets.Type.statusBars());
            Insets insetsIgnoringVisibility = windowInsets.getInsetsIgnoringVisibility(WindowInsets.Type.systemBars());
            if (z2) {
                if (zIsVisible || i < 35) {
                    i2 = insetsIgnoringVisibility.bottom;
                    i6 -= i2;
                }
            } else if (zIsVisible || i >= 35) {
                i2 = insetsIgnoringVisibility.top;
                i6 -= i2;
            }
        }
        layoutParams.gravity = (z2 ? 80 : 48) | 3;
        layoutParams.windowAnimations = z2 ? fc2.d : fc2.e;
        layoutParams.x = Math.max(iF, Math.min(i5, (this.d - layoutParams.width) - iF));
        layoutParams.y = Math.max(iF, i6);
    }

    public a k0(int i) {
        return l0(this.b.getString(i));
    }

    public final void l(int i, String str, final View.OnClickListener onClickListener) {
        if (str == null) {
            return;
        }
        TextView textView = (TextView) this.g.findViewById(i);
        textView.setVisibility(0);
        textView.setText(str);
        textView.setOnClickListener(new View.OnClickListener() { // from class: wb3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a.f(this.a, onClickListener, view);
            }
        });
    }

    public a l0(String str) {
        this.l = str;
        return this;
    }

    public void m0() {
        q0(null);
    }

    public final void n0(View view, boolean z) {
        if (view == null) {
            m0();
            return;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i = iArr[0] - this.e;
        int height = iArr[1] + (z ? 0 : view.getHeight() / 2);
        q0(new Rect(i, height, view.getWidth() + i, z ? iArr[1] + view.getHeight() : height));
    }

    public final Dialog o(int i, boolean z) {
        LinearLayoutManager linearLayoutManager;
        Dialog dialog = new Dialog(this.b, fc2.f);
        this.g = LayoutInflater.from(this.b).inflate(yb2.l, (ViewGroup) s20.a(this.b).findViewById(R.id.content), false);
        st1 st1Var = this.q;
        boolean z2 = st1Var != null && (this.s == null || st1Var.g() > 0);
        boolean z3 = z && z2;
        if (this.l != null) {
            TextView textView = (TextView) this.g.findViewById(ub2.w2);
            textView.setVisibility(0);
            textView.setText(this.l);
            if (z3) {
                textView.setTextSize(0, s20.d(this.b, kb2.o));
            }
            if (this.G) {
                textView.setGravity(17);
            }
        }
        if (this.m != null) {
            MaxHeightLayout maxHeightLayout = (MaxHeightLayout) this.g.findViewById(ub2.K0);
            maxHeightLayout.setMaxHeight(z2 ? i / 3 : i);
            maxHeightLayout.setVisibility(0);
            TextView textView2 = (TextView) maxHeightLayout.findViewById(ub2.k2);
            textView2.setText(this.m);
            DialogItemViewDelegate dialogItemViewDelegate = this.s;
            if (dialogItemViewDelegate != null && dialogItemViewDelegate.e) {
                textView2.setTextColor(xd3.v(this.b));
            }
            if (z3) {
                textView2.setTextSize(0, s20.d(this.b, kb2.p));
            }
            if (this.q == null && this.u == null) {
                int iF = this.j;
                if (iF <= 0) {
                    iF = sn3.f(this.b, 76.0f);
                }
                maxHeightLayout.setMinimumHeight(iF);
            }
            if (this.m instanceof SpannableString) {
                textView2.setMovementMethod(LinkMovementMethod.getInstance());
            }
            if (this.G) {
                textView2.setGravity(17);
            }
        }
        if (this.q != null) {
            RecyclerView recyclerView = (RecyclerView) this.g.findViewById(ub2.W0);
            MaxHeightLayout maxHeightLayout2 = (MaxHeightLayout) recyclerView.getParent();
            if (this.m != null) {
                i = (i * 2) / 3;
            }
            maxHeightLayout2.setMaxHeight(i);
            maxHeightLayout2.setMinimumHeight(this.j);
            recyclerView.setMinimumHeight(maxHeightLayout2.getMinimumHeight());
            int i2 = this.r;
            Context context = this.b;
            if (i2 > 1) {
                linearLayoutManager = new GridLayoutManager(context, i2);
                int iF2 = sn3.f(this.b, 4.0f);
                recyclerView.setClipToPadding(false);
                int i3 = iF2 * 2;
                recyclerView.setPadding(i3, 0, i3, 0);
                recyclerView.k(new y33(iF2));
            } else {
                linearLayoutManager = new LinearLayoutManager(context);
            }
            recyclerView.setLayoutManager(linearLayoutManager);
            ce3.e(recyclerView);
            ce3.g(recyclerView);
            recyclerView.setWillNotDraw(false);
            recyclerView.setItemAnimator(null);
            DialogItemViewDelegate dialogItemViewDelegate2 = this.s;
            if (dialogItemViewDelegate2 != null) {
                dialogItemViewDelegate2.e |= !TextUtils.isEmpty(this.m);
                DialogItemViewDelegate dialogItemViewDelegate3 = this.s;
                dialogItemViewDelegate3.m = this.G;
                int iR = dialogItemViewDelegate3.r();
                if (iR >= 0 && iR < this.q.g()) {
                    linearLayoutManager.B2(iR, 0);
                }
            }
            recyclerView.setAdapter(this.q);
            s0(recyclerView);
        }
        if (this.u != null) {
            FrameLayout frameLayout = (FrameLayout) this.g.findViewById(ub2.X);
            frameLayout.setVisibility(0);
            frameLayout.addView(this.u);
        }
        if (this.n != null) {
            TextView textView3 = (TextView) this.g.findViewById(ub2.g2);
            textView3.setVisibility(0);
            textView3.setText(this.n);
            if (this.o != null) {
                final CheckBox checkBox = (CheckBox) this.g.findViewById(ub2.k);
                checkBox.setVisibility(0);
                checkBox.setChecked(this.o.booleanValue());
                checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: rb3
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
                        this.a.o = Boolean.valueOf(z4);
                    }
                });
                View viewFindViewById = this.g.findViewById(ub2.G0);
                viewFindViewById.setFocusable(true);
                viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: sb3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        checkBox.toggle();
                    }
                });
            }
        }
        if (this.w != null) {
            TextView textView4 = (TextView) this.g.findViewById(ub2.S1);
            textView4.setVisibility(0);
            textView4.setText(this.w);
            textView4.setOnClickListener(new View.OnClickListener() { // from class: tb3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    a.g(this.a, view);
                }
            });
        }
        l(ub2.Q1, this.y, this.z);
        l(ub2.R1, this.A, this.B);
        od3.f(this.g);
        dialog.setContentView(this.g);
        return dialog;
    }

    public void o0(int i, int i2) {
        q0(new Rect(i, i2, i, i2));
    }

    public void p() {
        Dialog dialog = this.a;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    public void p0(View view) {
        n0(view, false);
    }

    public final d q() {
        d dVar = new d();
        DialogItemViewDelegate dialogItemViewDelegate = this.s;
        if (dialogItemViewDelegate != null && dialogItemViewDelegate.t()) {
            dVar.a = this.s.s();
        }
        List list = this.v;
        if (list != null) {
            dVar.c = new String[list.size()];
            for (int i = 0; i < this.v.size(); i++) {
                dVar.c[i] = ((EditText) this.v.get(i)).getText().toString();
            }
        }
        dVar.b = Boolean.TRUE.equals(this.o);
        return dVar;
    }

    public final void q0(Rect rect) {
        Window window;
        if (t()) {
            return;
        }
        Fragment fragmentD = FragmentUtils.d(this.b);
        if (fragmentD == null || !FragmentUtils.e(fragmentD)) {
            Dialog dialog = this.a;
            if (dialog == null) {
                boolean z = rect != null;
                int iS = s(z);
                int i = this.k;
                if (i <= 0) {
                    int i2 = this.c;
                    i = z ? (i2 * 3) / 5 : (i2 / 7) * 4;
                }
                Dialog dialogO = o(i, z);
                this.a = dialogO;
                dialogO.setCancelable(this.C);
                this.a.setCanceledOnTouchOutside(this.C && this.D);
                this.a.setOnCancelListener(this.F);
                this.a.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: qb3
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        a.c(this.c, dialogInterface);
                    }
                });
                Window window2 = this.a.getWindow();
                if (window2 != null) {
                    WindowManager.LayoutParams attributes = window2.getAttributes();
                    attributes.width = iS;
                    if (z) {
                        attributes.flags &= -3;
                        k(attributes, rect);
                    } else {
                        attributes.gravity = 17;
                    }
                    window2.setAttributes(attributes);
                    if (mj0.i(this.b)) {
                        t93.q(window2, true);
                    }
                    gf.b(window2);
                }
            } else if (rect != null && (window = dialog.getWindow()) != null && window.getAttributes().gravity != 17) {
                WindowManager.LayoutParams attributes2 = window.getAttributes();
                k(attributes2, rect);
                window.setAttributes(attributes2);
            }
            this.a.show();
            r73 r73VarR = sn3.r(fragmentD);
            if (r73VarR == null || !r73VarR.u()) {
                return;
            }
            r73VarR.setGestureEnabled(false);
            this.h = new WeakReference(r73VarR);
        }
    }

    public EditText r(int i) {
        View view = this.u;
        if (view == null) {
            return null;
        }
        return (EditText) view.findViewById(i);
    }

    public void r0(View view) {
        n0(view, true);
    }

    public final int s(boolean z) {
        int iF;
        int iMin = Math.min(this.d, this.c);
        Context context = this.b;
        if (z) {
            iF = Math.min(sn3.f(context, 288.0f), this.v != null ? (iMin / 7) * 5 : (iMin * 3) / 5);
        } else {
            iF = iMin - sn3.f(context, 72.0f);
            int i = this.v != null ? 8 : 6;
            if ((sn3.A(this.b) || this.d > this.c) && iF > sn3.f(this.b, i * 60)) {
                iF = sn3.f(this.b, (i - 1) * 60);
            }
        }
        int i2 = this.i;
        return i2 > 0 ? Math.min(iF, i2) : iF;
    }

    public final void s0(RecyclerView recyclerView) {
        boolean z = this.q.g() == 0;
        recyclerView.setVisibility(z ? 8 : 0);
        View view = this.t;
        if (view != null) {
            if (view.getParent() == null) {
                MaxHeightLayout maxHeightLayout = (MaxHeightLayout) recyclerView.getParent();
                this.t.setMinimumHeight(maxHeightLayout.getMinimumHeight());
                maxHeightLayout.addView(this.t, -1, -1);
            }
            this.t.setVisibility((z && this.s == null) ? 0 : 8);
        }
    }

    public boolean t() {
        Dialog dialog = this.a;
        return dialog != null && dialog.isShowing();
    }

    public boolean t0(List list) {
        DialogItemViewDelegate dialogItemViewDelegate = this.s;
        if (dialogItemViewDelegate == null || dialogItemViewDelegate.c != DialogItemViewDelegate.Mode.MENU) {
            return false;
        }
        F(list);
        return true;
    }

    public a u(Class cls, hi1 hi1Var) {
        st1 st1Var = this.q;
        if (st1Var == null) {
            st1Var = new st1(Collections.EMPTY_LIST);
            this.q = st1Var;
        }
        st1Var.L(cls, hi1Var);
        return this;
    }

    public a v(boolean z) {
        this.C = z;
        return this;
    }

    public a w(boolean z) {
        this.D = z;
        return this;
    }

    public a x(boolean z) {
        this.G = z;
        return this;
    }

    public a y(String[] strArr, int i, InterfaceC0033a interfaceC0033a) {
        return C(DialogItemViewDelegate.u(strArr), new DialogItemViewDelegate(DialogItemViewDelegate.Mode.CENTERED_SINGLE, i), interfaceC0033a);
    }

    public a z(int i, boolean z) {
        return A(this.b.getString(i), z);
    }
}
