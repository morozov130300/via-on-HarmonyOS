package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import mark.via.data.preference.VideoGesture;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class v72 extends FrameLayout {
    public static final float[] g0 = {5.0f, 3.0f, 2.0f, 1.5f, 1.25f, 1.0f, 0.75f, 0.5f};
    public float A;
    public final int B;
    public a C;
    public float D;
    public int E;
    public float F;
    public final r82 G;
    public final boolean H;
    public final boolean I;
    public int J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public int a0;
    public int b0;
    public final View c;
    public int c0;
    public int d0;
    public final TextView e;
    public final Runnable e0;
    public final Runnable f0;
    public final ImageView m;
    public final ImageView n;
    public final ImageView o;
    public final ImageView p;
    public final FrameLayout q;
    public final TextView r;
    public final TextView s;
    public final TextView t;
    public Runnable u;
    public Object v;
    public int w;
    public final AudioManager x;
    public final int y;
    public int z;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {
        void a(ValueCallback valueCallback);

        void b(int i);

        void c(float f);

        float d();

        Object e();

        Runnable f(float f, float f2);

        float getDuration();
    }

    public v72(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.w = 0;
        this.A = -1.0f;
        this.F = 1.0f;
        this.J = -1;
        this.e0 = new Runnable() { // from class: p72
            @Override // java.lang.Runnable
            public final void run() {
                this.c.K();
            }
        };
        this.f0 = new Runnable() { // from class: q72
            @Override // java.lang.Runnable
            public final void run() {
                v72.i(this.c);
            }
        };
        boolean zE = p62.e(context);
        this.H = zE;
        this.I = x93.a(context);
        r82 r82VarJ = sg1.j();
        this.G = r82VarJ;
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        this.x = audioManager;
        this.y = audioManager.getStreamMaxVolume(3);
        this.B = 12;
        int iK0 = r82VarJ.k0();
        this.S = iK0 == 1 || iK0 == 2;
        this.R = iK0 == 1;
        this.T = iK0 == 3;
        LayoutInflater.from(context).inflate(yb2.o, (ViewGroup) this, true);
        TextView textView = (TextView) findViewById(ub2.w2);
        this.e = textView;
        View viewFindViewById = findViewById(ub2.D2);
        this.c = viewFindViewById;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-1879048192, 0});
        gradientDrawable.setShape(0);
        sn3.K(viewFindViewById, gradientDrawable);
        ImageView imageView = (ImageView) findViewById(ub2.r0);
        this.m = imageView;
        yn0 yn0VarH = new yn0().c(sn3.f(getContext(), 24.0f)).g(855638016).h(1711276032);
        sn3.K(imageView, yn0VarH.a());
        ImageView imageView2 = (ImageView) findViewById(ub2.y0);
        this.n = imageView2;
        sn3.K(imageView2, yn0VarH.a());
        ImageView imageView3 = (ImageView) findViewById(ub2.w0);
        this.o = imageView3;
        sn3.K(imageView3, yn0VarH.a());
        ImageView imageView4 = (ImageView) findViewById(ub2.n0);
        this.p = imageView4;
        sn3.K(imageView4, yn0VarH.a());
        imageView4.setOnClickListener(new View.OnClickListener() { // from class: r72
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.J(view);
            }
        });
        this.r = (TextView) findViewById(ub2.r2);
        FrameLayout frameLayout = (FrameLayout) findViewById(ub2.a0);
        this.q = frameLayout;
        Q();
        sn3.K(frameLayout, yn0VarH.a());
        TextView textView2 = (TextView) findViewById(ub2.s2);
        this.t = textView2;
        sn3.K(textView2, new yn0().c(sn3.f(getContext(), 8.0f)).g(1493172224).a());
        TextView textView3 = (TextView) findViewById(ub2.g2);
        this.s = textView3;
        sn3.K(textView3, new yn0().c(sn3.f(getContext(), 18.0f)).g(Integer.MIN_VALUE).a());
        frameLayout.setOnClickListener(new View.OnClickListener() { // from class: s72
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                v72.n(this.a, view);
            }
        });
        imageView.setOnClickListener(new View.OnClickListener() { // from class: t72
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.D();
            }
        });
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: u72
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                v72.d(this.a, view);
            }
        });
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: d72
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                v72.l(this.a, view);
            }
        });
        textView.setVisibility(8);
        viewFindViewById.setVisibility(8);
        frameLayout.setVisibility(8);
        imageView.setVisibility(8);
        imageView2.setVisibility(8);
        imageView3.setVisibility(8);
        if (zE && Build.VERSION.SDK_INT >= 26) {
            p62.f(context, 2);
            addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: e72
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                    v72.g(this.a, view, i2, i3, i4, i5, i6, i7, i8, i9);
                }
            });
        }
        B();
    }

    public static /* synthetic */ void b(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i3 - i == i7 - i5 && i4 - i2 == i8 - i6) {
            return;
        }
        nm3.V(view);
    }

    public static /* synthetic */ void d(final v72 v72Var, View view) {
        if (v72Var.H) {
            if (!p62.c(v72Var.getContext())) {
                new q61.b(v72Var.getContext()).m(v72Var).i(s20.e(v72Var.getContext(), mb2.r2)).j(dc2.ta).a().q();
                return;
            }
            if (p62.a(v72Var.getContext())) {
                v72Var.setInPipMode(true);
                a aVar = v72Var.C;
                if (aVar != null) {
                    aVar.a(new ValueCallback() { // from class: g72
                        @Override // android.webkit.ValueCallback
                        public final void onReceiveValue(Object obj) {
                            p62.f(this.a.getContext(), ((Integer) obj).intValue());
                        }
                    });
                }
            }
        }
    }

    public static /* synthetic */ void f(v72 v72Var, View view, int i, long j) {
        v72Var.getClass();
        v72Var.S = i == 1 || i == 2;
        v72Var.R = i == 1;
        v72Var.T = i == 3;
        v72Var.G.m(i);
        v72Var.P();
    }

    public static /* synthetic */ void g(v72 v72Var, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        v72Var.getClass();
        if (i == i5 && i3 == i7 && i2 == i6 && i4 == i8) {
            return;
        }
        Rect rect = new Rect();
        v72Var.getGlobalVisibleRect(rect);
        Activity activityA = s20.a(v72Var.getContext());
        if (activityA != null) {
            activityA.setPictureInPictureParams(z62.a().setSourceRectHint(rect).build());
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0063  */
    /* JADX WARN: Code duplicated, block: B:28:0x0065  */
    /* JADX WARN: Code duplicated, block: B:31:0x0074  */
    public static /* synthetic */ eq3 h(int i, int i2, View view, View view2, eq3 eq3Var) {
        int iC;
        int iMax;
        int iD;
        ViewGroup.LayoutParams layoutParams;
        int i3;
        int i4;
        vj0 vj0VarE = eq3Var.e();
        if (vj0VarE != null && vj0VarE.c() > 0) {
            int height = view2.getHeight() / 2;
            int i5 = i2 + i;
            Iterator it = vj0VarE.a().iterator();
            iMax = 0;
            while (true) {
                if (!it.hasNext()) {
                    iC = 0;
                    break;
                }
                Rect rect = (Rect) it.next();
                if (rect.left < vj0VarE.c() && (i3 = rect.bottom) > height - i5 && (i4 = rect.top) < height + i5) {
                    int iMax2 = Math.max(height - i4, i3 - height);
                    if (rect.height() > i || iMax2 + i5 > height) {
                        iC = vj0VarE.c();
                    } else {
                        iMax = Math.max(iMax, iMax2 * 2);
                    }
                }
            }
            if (vj0VarE == null) {
                iD = 0;
            } else {
                iD = vj0VarE.d();
            }
            view2.setPadding(iC, 0, iD, 0);
            layoutParams = view.getLayoutParams();
            if (layoutParams.height != iMax) {
                layoutParams.height = iMax;
                view.setLayoutParams(layoutParams);
            }
            return eq3Var;
        }
        iC = 0;
        iMax = 0;
        if (vj0VarE == null) {
            iD = 0;
        } else {
            iD = vj0VarE.d();
        }
        view2.setPadding(iC, 0, iD, 0);
        layoutParams = view.getLayoutParams();
        if (layoutParams.height != iMax) {
            layoutParams.height = iMax;
            view.setLayoutParams(layoutParams);
        }
        return eq3Var;
    }

    public static /* synthetic */ void i(v72 v72Var) {
        if (v72Var.isShown()) {
            v72Var.A();
        }
    }

    public static /* synthetic */ void j(v72 v72Var, int[] iArr, View view, int i, long j) {
        r82 r82Var = v72Var.G;
        r82Var.v2(iArr[i] ^ r82Var.c0());
    }

    public static /* synthetic */ void k(v72 v72Var, View view, int i, long j) {
        a aVar = v72Var.C;
        if (aVar != null) {
            float f = g0[i];
            v72Var.F = f;
            aVar.c(f);
            v72Var.r.setText(String.format(Locale.ROOT, "%sX", Float.valueOf(v72Var.F)));
            v72Var.Q();
        }
    }

    public static /* synthetic */ void l(final v72 v72Var, View view) {
        v72Var.t();
        com.tuyafeng.support.dialog.a.n(view.getContext(), fc2.a).H(sn3.f(view.getContext(), 110.0f)).c0(new DialogInterface.OnDismissListener() { // from class: l72
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.c.I();
            }
        }).y(new String[]{v72Var.getContext().getString(dc2.O9), v72Var.getContext().getString(dc2.P9), v72Var.getContext().getString(dc2.Q9), v72Var.getContext().getString(dc2.G5)}, v72Var.G.k0(), new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: m72
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view2, int i, long j) {
                v72.f(this.a, view2, i, j);
            }
        }).r0(view);
    }

    public static /* synthetic */ void n(final v72 v72Var, View view) {
        v72Var.t();
        String[] strArr = new String[g0.length];
        int i = -1;
        int i2 = 0;
        while (true) {
            float[] fArr = g0;
            if (i2 >= fArr.length) {
                com.tuyafeng.support.dialog.a.n(view.getContext(), fc2.a).H(sn3.f(view.getContext(), 78.0f)).c0(new DialogInterface.OnDismissListener() { // from class: n72
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        this.c.I();
                    }
                }).y(strArr, i, new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: o72
                    @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
                    public final void a(View view2, int i3, long j) {
                        v72.k(this.a, view2, i3, j);
                    }
                }).r0(view);
                return;
            }
            strArr[i2] = String.valueOf(fArr[i2]);
            if (fArr[i2] == v72Var.F) {
                i = i2;
            }
            i2++;
        }
    }

    public final void A() {
        View[] viewArr = {this.e, this.c, this.q, this.n, this.m, this.o, this.p};
        for (int i = 0; i < 7; i++) {
            z(viewArr[i]);
        }
    }

    public final void B() {
        View viewFindViewById = findViewById(ub2.V0);
        final View viewFindViewById2 = viewFindViewById.findViewById(ub2.N0);
        final int dimensionPixelSize = getResources().getDimensionPixelSize(kb2.C);
        final int dimensionPixelSize2 = getResources().getDimensionPixelSize(kb2.B);
        viewFindViewById.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: h72
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                v72.b(view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        });
        nm3.e0(viewFindViewById, new ty1() { // from class: i72
            @Override // defpackage.ty1
            public final eq3 a(View view, eq3 eq3Var) {
                return v72.h(dimensionPixelSize, dimensionPixelSize2, viewFindViewById2, view, eq3Var);
            }
        });
    }

    public boolean C() {
        return this.U;
    }

    public final void D() {
        t();
        boolean z = this.P;
        this.P = !z;
        this.m.setImageResource(!z ? mb2.M0 : mb2.l2);
        this.m.setContentDescription(getContext().getString(this.P ? dc2.mf : dc2.M7));
        I();
        P();
    }

    public final void E(float f) {
        float f2 = this.A + f;
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        if (f2 < 0.01d) {
            f2 = 0.01f;
        }
        x93.j(getContext(), f2);
        int i = (int) (f2 * 100.0f);
        this.s.setText(i + "%");
    }

    public final void F(float f) {
        int iMin = (int) (f * Math.min(this.D, 300.0f));
        this.E = iMin;
        this.s.setText(String.format("%s%02d:%02d", iMin >= 0 ? "+" : "-", Integer.valueOf(Math.abs(iMin / 60)), Integer.valueOf(Math.abs(this.E % 60))));
    }

    public final void G(float f) {
        float f2 = this.z;
        int i = this.y;
        float f3 = (f2 / i) + f;
        if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        if (f3 > 1.0f) {
            f3 = 1.0f;
        }
        int i2 = (int) (i * f3);
        this.s.setText(((int) (f3 * 100.0f)) + "%");
        this.x.setStreamVolume(3, i2, 0);
    }

    public void H(int i, int i2) {
        this.Q = i > i2;
        P();
        p62.g(getContext(), i, i2);
    }

    public final void I() {
        if (isShown()) {
            this.r.removeCallbacks(this.f0);
            this.r.postDelayed(this.f0, 3000L);
            y();
        }
    }

    public final void J(View view) {
        int iM = M();
        if (iM == 0) {
            return;
        }
        t();
        Context context = view.getContext();
        int iC0 = this.G.c0();
        int iBitCount = Integer.bitCount(iM);
        String[] strArr = new String[iBitCount];
        final int[] iArr = new int[iBitCount];
        int[] iArr2 = new int[iBitCount];
        int i = 0;
        int i2 = 0;
        for (VideoGesture videoGesture : VideoGesture.values()) {
            int i3 = videoGesture.flag;
            if ((iM & i3) != 0) {
                strArr[i2] = context.getString(videoGesture.label);
                iArr[i2] = i3;
                if ((iC0 & i3) == 0) {
                    iArr2[i] = i2;
                    i++;
                }
                i2++;
            }
        }
        com.tuyafeng.support.dialog.a.n(context, fc2.a).H(sn3.f(context, 220.0f)).T(strArr, Arrays.copyOf(iArr2, i), new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: j72
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view2, int i4, long j) {
                v72.j(this.a, iArr, view2, i4, j);
            }
        }).c0(new DialogInterface.OnDismissListener() { // from class: k72
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.c.I();
            }
        }).r0(view);
    }

    public final void K() {
        a aVar;
        if (this.w != 0 || (w() & VideoGesture.HOLD.flag) == 0 || this.P || this.U || (aVar = this.C) == null) {
            return;
        }
        float f = this.F;
        this.u = aVar.f(f <= 2.5f ? 3.0f : 0.5f + f, f);
        this.t.setVisibility(0);
        v();
    }

    public final void L() {
        removeCallbacks(this.e0);
        if (this.u == null) {
            return;
        }
        this.w = 1;
        this.t.setVisibility(8);
        Runnable runnable = this.u;
        this.u = null;
        runnable.run();
    }

    public final int M() {
        boolean z = this.M;
        return ((z && this.L) ? VideoGesture.HOLD.flag : 0) | (z ? VideoGesture.SEEK.flag : 0) | (this.O ? VideoGesture.BRIGHTNESS.flag : 0) | (this.N ? VideoGesture.VOLUME.flag : 0);
    }

    public final boolean N(View view) {
        if (view.getVisibility() != 0 || !view.isEnabled()) {
            return false;
        }
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        return rect.contains(this.a0, this.b0);
    }

    public final void O(int i) {
        Drawable drawableE;
        if (i != 0) {
            int iF = sn3.f(this.s.getContext(), 24.0f);
            drawableE = s20.e(this.s.getContext(), i);
            if (drawableE != null) {
                drawableE.setBounds(0, 0, iF, iF);
            }
        } else {
            drawableE = null;
        }
        gd3.a(this.s, drawableE, null, null, null);
        x(this.s);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P() {
        int iF;
        if (this.I && isShown()) {
            if (this.T) {
                x93.i(getContext(), this.J);
                return;
            }
            boolean z = this.S ? this.R : this.Q;
            if (this.P) {
                iF = x93.f(getContext());
                if ((z == 0 || (iF != 0 && iF != 8)) && (z != 0 || (iF != 1 && iF != 8))) {
                    iF = !z;
                }
            } else {
                iF = z != 0 ? 6 : 7;
            }
            x93.i(getContext(), iF);
        }
    }

    public final void Q() {
        this.q.setContentDescription(getContext().getString(dc2.Da, Float.valueOf(this.F)));
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            L();
            this.W = false;
        }
        if (this.u != null) {
            if (actionMasked == 1 || actionMasked == 3 || actionMasked == 5) {
                L();
            }
            return true;
        }
        if (actionMasked == 0) {
            removeCallbacks(this.e0);
            this.a0 = (int) motionEvent.getX();
            this.b0 = (int) motionEvent.getY();
            int iF = sn3.f(getContext(), 24.0f);
            if (N(this.m) || N(this.q) || N(this.n) || N(this.o) || N(this.p)) {
                this.w = 1;
            } else if (this.b0 < iF || (i = this.a0) < iF || i >= getWidth() - iF) {
                this.w = 1;
                this.W = (this.P || this.U || w() == 0) ? false : true;
            } else {
                this.c0 = this.a0;
                this.d0 = this.b0;
                this.w = 0;
                if ((w() & VideoGesture.HOLD.flag) != 0 && !this.P && !this.U) {
                    postDelayed(this.e0, ViewConfiguration.getLongPressTimeout());
                }
            }
        } else if (actionMasked == 1) {
            removeCallbacks(this.e0);
            int i2 = this.w;
            if (i2 == 3 || i2 == 2 || i2 == 4) {
                z(this.s);
                if (this.w == 4) {
                    s();
                }
            } else if (i2 == 0) {
                if (this.m.getVisibility() == 0) {
                    t();
                    this.f0.run();
                } else if (this.V) {
                    I();
                }
            }
            this.w = 0;
        } else if (actionMasked == 2) {
            if (Math.abs(motionEvent.getX() - this.a0) > this.B || Math.abs(motionEvent.getY() - this.b0) > this.B) {
                removeCallbacks(this.e0);
            }
            if (this.w == 1) {
                return this.W || super.dispatchTouchEvent(motionEvent);
            }
            int x = ((int) motionEvent.getX()) - this.c0;
            int y = ((int) motionEvent.getY()) - this.d0;
            this.c0 = (int) motionEvent.getX();
            this.d0 = (int) motionEvent.getY();
            if (!this.P && this.w == 0 && (Math.abs(x) > this.B || Math.abs(y) > this.B)) {
                this.w = 1;
                int iW = w();
                if (Math.abs(y) > ((double) Math.abs(x)) * 1.4d) {
                    int width = getWidth();
                    int i3 = this.a0;
                    if ((i3 < width / 3 && (VideoGesture.BRIGHTNESS.flag & iW) != 0) || (i3 > (width * 2) / 3 && (VideoGesture.VOLUME.flag & iW) != 0)) {
                        this.z = this.x.getStreamVolume(3);
                        this.A = this.A == -1.0f ? x93.d(getContext()) : x93.e(getContext());
                        boolean z = this.a0 < getWidth() / 3;
                        this.w = z ? 2 : 3;
                        O(z ? mb2.C : mb2.q2);
                    }
                } else if (Math.abs(x) > Math.abs(y) * 3 && (VideoGesture.SEEK.flag & iW) != 0) {
                    this.w = 4;
                    O(0);
                }
            }
            int i4 = this.w;
            if (i4 == 3 || i4 == 2 || i4 == 4) {
                v();
                if (this.w == 4) {
                    F((this.c0 - this.a0) / getWidth());
                } else {
                    float height = ((this.b0 - this.d0) * 2.0f) / getHeight();
                    if (this.w == 2) {
                        E(height);
                    } else {
                        G(height);
                    }
                }
            }
        } else if (actionMasked == 3 || actionMasked == 5) {
            removeCallbacks(this.e0);
            u();
            z(this.s);
            this.w = 1;
        }
        return this.W || super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        L();
        x93.j(getContext(), -1.0f);
        this.A = -1.0f;
        super.onDetachedFromWindow();
    }

    public final void s() {
        this.C.b(this.E);
        this.E = 0;
    }

    public void setBrightnessGestureEnabled(boolean z) {
        this.O = z;
    }

    public void setControllerCallback(a aVar) {
        Object objE = aVar == null ? null : aVar.e();
        if (this.v != objE) {
            L();
            u();
        }
        this.v = objE;
        this.C = aVar;
        if (aVar == null) {
            setProgressGestureEnabled(false);
            setSpeedAdjustable(false);
            return;
        }
        this.D = aVar.getDuration();
        if (this.u == null) {
            this.F = aVar.d();
        }
        this.r.setText(String.format(Locale.ROOT, "%sX", Float.valueOf(this.F)));
        Q();
        boolean z = this.D > 0.0f;
        setSpeedAdjustable(this.L & z);
        setProgressGestureEnabled(this.M & z);
    }

    public void setInPipMode(boolean z) {
        if (this.U == z) {
            return;
        }
        if (z) {
            L();
        }
        this.U = z;
        if (z) {
            A();
        } else {
            y();
        }
    }

    public void setProgressGestureEnabled(boolean z) {
        this.M = z;
        if (z) {
            return;
        }
        L();
        u();
    }

    public void setSpeedAdjustable(boolean z) {
        this.L = z;
        if (!z) {
            L();
        }
        if (z || this.q.getVisibility() != 0) {
            return;
        }
        this.q.setVisibility(8);
    }

    public void setSystemOrientation(int i) {
        this.J = i;
    }

    public void setTitle(String str) {
        boolean zF = f53.f(str);
        this.K = !zF;
        this.e.setVisibility(!zF ? 8 : 0);
        this.e.setText(str);
    }

    public void setToolbarEnabled(boolean z) {
        t();
        A();
        this.V = z;
    }

    public void setVolumeGestureEnabled(boolean z) {
        this.N = z;
    }

    public final void t() {
        this.r.removeCallbacks(this.f0);
    }

    public final void u() {
        if (this.w == 4) {
            this.w = 1;
            this.E = 0;
            z(this.s);
        }
    }

    public final void v() {
        if (this.W) {
            return;
        }
        this.W = true;
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, this.a0, this.b0, 0);
        super.dispatchTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    public final int w() {
        return M() & (~this.G.c0());
    }

    public final void x(View view) {
        nm3.c(view).b();
        if (view.getVisibility() != 0) {
            view.setAlpha(0.0f);
            view.setVisibility(0);
        } else if (view.getAlpha() == 1.0f) {
            return;
        }
        nm3.c(view).a(1.0f).e(xd3.c()).d(150L).f();
    }

    public final void y() {
        if (!this.V || this.U) {
            return;
        }
        x(this.m);
        if (this.P) {
            z(this.e);
            z(this.c);
            z(this.q);
            z(this.n);
            z(this.o);
            z(this.p);
            return;
        }
        if (this.K) {
            x(this.e);
            x(this.c);
        }
        if (this.L) {
            x(this.q);
        }
        if (this.I) {
            x(this.n);
        }
        if (M() != 0 && this.G.w1()) {
            x(this.p);
        }
        if (this.H) {
            x(this.o);
        }
    }

    public final void z(final View view) {
        if (view == null || view.getVisibility() == 8) {
            return;
        }
        nm3.c(view).a(0.0f).i(new Runnable() { // from class: f72
            @Override // java.lang.Runnable
            public final void run() {
                view.setVisibility(8);
            }
        }).e(xd3.c()).d(150L).f();
    }

    public v72(Context context) {
        this(context, null, 0);
    }
}
