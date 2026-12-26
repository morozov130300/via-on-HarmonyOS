package mark.via.browser;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.ClipData;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.MailTo;
import android.net.Uri;
import android.net.http.SslCertificate;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.os.SystemClock;
import android.print.PrintAttributes;
import android.print.PrintManager;
import android.text.Html;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.DragEvent;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.animation.AccelerateInterpolator;
import android.webkit.JavascriptInterface;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.tuyafeng.support.dialog.a;
import com.tuyafeng.support.utils.FragmentUtils;
import defpackage.a00;
import defpackage.a03;
import defpackage.aa3;
import defpackage.ab2;
import defpackage.ac;
import defpackage.ap0;
import defpackage.as1;
import defpackage.ax1;
import defpackage.b13;
import defpackage.ba3;
import defpackage.bb2;
import defpackage.be;
import defpackage.be0;
import defpackage.bj;
import defpackage.c03;
import defpackage.c5;
import defpackage.c73;
import defpackage.cc1;
import defpackage.ce3;
import defpackage.cj;
import defpackage.cm3;
import defpackage.co;
import defpackage.cz0;
import defpackage.cz1;
import defpackage.d5;
import defpackage.db2;
import defpackage.dc2;
import defpackage.df3;
import defpackage.dh2;
import defpackage.dl3;
import defpackage.ds1;
import defpackage.e00;
import defpackage.e2;
import defpackage.ej0;
import defpackage.ep3;
import defpackage.eq3;
import defpackage.et1;
import defpackage.f12;
import defpackage.f20;
import defpackage.f5;
import defpackage.f51;
import defpackage.f53;
import defpackage.fa3;
import defpackage.fb2;
import defpackage.fb3;
import defpackage.fc2;
import defpackage.fe1;
import defpackage.fh1;
import defpackage.fl0;
import defpackage.fu;
import defpackage.fu1;
import defpackage.g03;
import defpackage.g43;
import defpackage.g5;
import defpackage.gg1;
import defpackage.gg3;
import defpackage.gl1;
import defpackage.gs1;
import defpackage.gx;
import defpackage.gz1;
import defpackage.he3;
import defpackage.hf2;
import defpackage.hs2;
import defpackage.i1;
import defpackage.i22;
import defpackage.i33;
import defpackage.ib2;
import defpackage.im3;
import defpackage.iw1;
import defpackage.j2;
import defpackage.j4;
import defpackage.ja0;
import defpackage.jb3;
import defpackage.je2;
import defpackage.ji2;
import defpackage.jz1;
import defpackage.k52;
import defpackage.ka;
import defpackage.kb2;
import defpackage.kb3;
import defpackage.kq;
import defpackage.kr0;
import defpackage.ku;
import defpackage.ku1;
import defpackage.kv;
import defpackage.l20;
import defpackage.l23;
import defpackage.l7;
import defpackage.l73;
import defpackage.lk0;
import defpackage.lu1;
import defpackage.lv;
import defpackage.m20;
import defpackage.m22;
import defpackage.m43;
import defpackage.m5;
import defpackage.m6;
import defpackage.ma;
import defpackage.mb2;
import defpackage.mb3;
import defpackage.mj0;
import defpackage.ms2;
import defpackage.n4;
import defpackage.ng0;
import defpackage.ni;
import defpackage.ni3;
import defpackage.nj3;
import defpackage.nl0;
import defpackage.nm3;
import defpackage.nq;
import defpackage.ny0;
import defpackage.nz2;
import defpackage.o03;
import defpackage.o1;
import defpackage.o20;
import defpackage.od3;
import defpackage.oi3;
import defpackage.or0;
import defpackage.ou0;
import defpackage.ou1;
import defpackage.oz1;
import defpackage.p13;
import defpackage.p23;
import defpackage.p60;
import defpackage.p62;
import defpackage.pe2;
import defpackage.pe3;
import defpackage.pg2;
import defpackage.pi3;
import defpackage.pk2;
import defpackage.pq1;
import defpackage.pr1;
import defpackage.pv;
import defpackage.q01;
import defpackage.q03;
import defpackage.q61;
import defpackage.q73;
import defpackage.qj3;
import defpackage.qk3;
import defpackage.ql1;
import defpackage.qq2;
import defpackage.qt;
import defpackage.qx2;
import defpackage.r11;
import defpackage.r82;
import defpackage.rf3;
import defpackage.rh1;
import defpackage.rj1;
import defpackage.ro1;
import defpackage.rw2;
import defpackage.s20;
import defpackage.s33;
import defpackage.s61;
import defpackage.sg1;
import defpackage.sj3;
import defpackage.sl2;
import defpackage.sn3;
import defpackage.so3;
import defpackage.sy2;
import defpackage.t11;
import defpackage.t93;
import defpackage.ta2;
import defpackage.tk2;
import defpackage.tk3;
import defpackage.to3;
import defpackage.ty1;
import defpackage.u1;
import defpackage.u21;
import defpackage.u4;
import defpackage.u51;
import defpackage.ub2;
import defpackage.ud3;
import defpackage.ue3;
import defpackage.uh3;
import defpackage.uq;
import defpackage.ut;
import defpackage.uu;
import defpackage.uy1;
import defpackage.v1;
import defpackage.v51;
import defpackage.v70;
import defpackage.vd3;
import defpackage.vj0;
import defpackage.vp3;
import defpackage.vr2;
import defpackage.vu;
import defpackage.w03;
import defpackage.w21;
import defpackage.w71;
import defpackage.wa3;
import defpackage.wb0;
import defpackage.wb2;
import defpackage.wc1;
import defpackage.wd1;
import defpackage.wf1;
import defpackage.wg2;
import defpackage.wi;
import defpackage.wk3;
import defpackage.wr2;
import defpackage.wt0;
import defpackage.ww2;
import defpackage.x1;
import defpackage.x52;
import defpackage.x93;
import defpackage.xc;
import defpackage.xc0;
import defpackage.xc1;
import defpackage.xc3;
import defpackage.xd3;
import defpackage.xh3;
import defpackage.xi0;
import defpackage.xo2;
import defpackage.xt1;
import defpackage.xv;
import defpackage.y6;
import defpackage.y61;
import defpackage.yg;
import defpackage.yn0;
import defpackage.yz;
import defpackage.yz0;
import defpackage.z30;
import defpackage.zq2;
import defpackage.zt;
import defpackage.zw;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Callable;
import mark.via.Shell;
import mark.via.browser.d;
import mark.via.common.util.LocalNetworkPermission;
import mark.via.common.widget.GestureTouchEvent;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class d extends Fragment implements cz1, vu, oz1, ComponentCallbacks2, jz1, wk3.a, s61.a, ku1.a, ac.a, ud3.a, be.a, u51 {
    public LinearLayout A0;
    public ViewGroup B0;
    public zt C0;
    public ut D0;
    public BroadcastReceiver F0;
    public r11 G0;
    public a03 H0;
    public ep3.a H1;
    public a03 I0;
    public String[] I1;
    public mark.via.browser.e K0;
    public long K1;
    public c5 L0;
    public pe3 L1;
    public f20 M0;
    public GestureDetector N0;
    public DownloadController O0;
    public wd1 P0;
    public jb3 Q0;
    public sl2 R0;
    public PageImageActions S0;
    public int U0;
    public String f1;
    public mark.via.browser.a i1;
    public ReadAloudController j1;
    public ReadModeController k1;
    public qt o0;
    public r82 p0;
    public nq q0;
    public kq r0;
    public FrameLayout s0;
    public ValueAnimator s1;
    public ProgressBar t0;
    public boolean t1;
    public s61 u0;
    public ny0 v0;
    public int v1;
    public ue3 w0;
    public int[] w1;
    public fu x0;
    public GestureTouchEvent x1;
    public LinearLayout y0;
    public ku z0;
    public final PassController E0 = new PassController(this, new co(this));
    public final x1 J0 = t2(new v1(), new o1() { // from class: no
        @Override // defpackage.o1
        public final void a(Object obj) {
            d.O4(this.a, (Boolean) obj);
        }
    });
    public long T0 = 0;
    public boolean V0 = false;
    public int W0 = -1;
    public int X0 = -1;
    public boolean Y0 = false;
    public boolean Z0 = false;
    public boolean a1 = false;
    public boolean b1 = false;
    public final ColorDrawable c1 = new ColorDrawable(0);
    public long d1 = -1;
    public WeakReference e1 = null;
    public final FreeSelectController g1 = new FreeSelectController(this);
    public int h1 = 0;
    public boolean l1 = false;
    public boolean m1 = false;
    public mb3.a n1 = null;
    public boolean o1 = false;
    public final uy1 p1 = new k(true);
    public boolean q1 = true;
    public float r1 = 0.0f;
    public boolean u1 = false;
    public boolean y1 = false;
    public int z1 = 0;
    public boolean A1 = false;
    public boolean B1 = false;
    public boolean C1 = false;
    public final xc0 D1 = new c();
    public boolean E1 = false;
    public final View.OnLongClickListener F1 = new e();
    public final LocalNetworkPermission G1 = new LocalNetworkPermission(this);
    public final x1 J1 = t2(new u1(), new o1() { // from class: yo
        @Override // defpackage.o1
        public final void a(Object obj) {
            d.s3(this.a, (Map) obj);
        }
    });

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements GestureTouchEvent.b {
        public a() {
        }

        @Override // mark.via.common.widget.GestureTouchEvent.b
        public boolean a() {
            return d.this.q1;
        }

        @Override // mark.via.common.widget.GestureTouchEvent.b
        public void b() {
            d.this.D8();
        }

        @Override // mark.via.common.widget.GestureTouchEvent.b
        public void c(View view, int i) {
            if (i == 1) {
                ((ImageView) view).setImageDrawable(i33.a(d.this.F(), mb2.t));
            } else {
                if (i != 2) {
                    return;
                }
                ((ImageView) view).setImageDrawable(i33.a(d.this.F(), mb2.v0));
            }
        }

        @Override // mark.via.common.widget.GestureTouchEvent.b
        public boolean d(View view) {
            return ((f5) view).m();
        }

        @Override // mark.via.common.widget.GestureTouchEvent.b
        public void e(boolean z) {
            d.this.Y6(z);
        }

        @Override // mark.via.common.widget.GestureTouchEvent.b
        public int f(View view) {
            int i = 0;
            if (!d.this.y1 || (d.this.o1 && d.this.l1 && !d.this.q1)) {
                return 0;
            }
            f5 f5Var = (f5) view;
            boolean z = (f5Var.canScrollHorizontally(1) || f5Var.canScrollHorizontally(-1)) ? false : true;
            int i2 = (z && d.this.B6()) ? 1 : 0;
            if (z && d.this.C6()) {
                i = 2;
            }
            return i2 | i;
        }

        @Override // mark.via.common.widget.GestureTouchEvent.b
        public boolean g() {
            return d.this.p0.k2() == 1;
        }

        @Override // mark.via.common.widget.GestureTouchEvent.b
        public void h(int i) {
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                d.this.l7();
            } else {
                boolean z = d.this.o1;
                d dVar = d.this;
                if (z) {
                    dVar.S7();
                } else {
                    dVar.k7();
                }
            }
        }

        @Override // mark.via.common.widget.GestureTouchEvent.b
        public void i(float f) {
            d.this.c9(f);
        }

        @Override // mark.via.common.widget.GestureTouchEvent.b
        public void j(boolean z) {
            d.this.z6(z);
        }

        @Override // mark.via.common.widget.GestureTouchEvent.b
        public boolean k(View view) {
            int iK2 = d.this.p0.k2();
            return ((iK2 != 1 && (iK2 != 2 || d.this.r1 >= 1.0f)) || d.this.X0 != 1 || d.this.A1 || d.this.l1 || d.this.G7() || ((cm3) view).r()) ? false : true;
        }

        @Override // mark.via.common.widget.GestureTouchEvent.b
        public int l() {
            return Math.max(d.this.A0.getHeight(), d.this.y0.getHeight());
        }

        @Override // mark.via.common.widget.GestureTouchEvent.b
        public float m() {
            return d.this.r1;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements ut.d {
        public b() {
        }

        @Override // ut.d
        public boolean a(rw2 rw2Var) {
            String strI7 = d.this.i7();
            m22 m22VarH = d.this.D0.h(strI7);
            if (rw2Var == null || m22VarH == null || TextUtils.isEmpty((CharSequence) m22VarH.b)) {
                return false;
            }
            String str = (String) m22VarH.b;
            vr2 vr2VarC = hs2.c(rw2Var.d(), rw2Var.a());
            String strE = vr2VarC.e(d.this.o0.Z0(strI7));
            d5 d5VarD = d.this.d();
            if (d5VarD != null) {
                List listZ = d5VarD.z();
                for (int size = listZ.size() - 1; size >= 0; size--) {
                    if (str.equalsIgnoreCase(pi3.a.h((String) listZ.get(size), strE)) && d5VarD.q(size)) {
                        return true;
                    }
                }
            }
            final String strI = pi3.a.i(strE, str);
            if (strI.isEmpty()) {
                return false;
            }
            if (!sj3.a.v(strI)) {
                com.tuyafeng.support.dialog.a.m(d.this.F()).k0(dc2.e7).P(strI).d0(dc2.u2, new com.tuyafeng.support.dialog.a.c() { // from class: kp
                    @Override // com.tuyafeng.support.dialog.a.c
                    public final void a(View view, a.d dVar) {
                        ab2.b(d.this.F(), strI, dc2.D2);
                    }
                }).V(dc2.U0, null).m0();
                return false;
            }
            wg2.a().g(vr2VarC.c());
            d.this.o0.k0(str);
            d.this.L7(strI);
            return true;
        }

        @Override // ut.d
        public void b() {
            FragmentUtils.i(d.this, ms2.class);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c extends xc0 {
        public c() {
        }

        @Override // defpackage.xc0
        public void a(View view) {
            int id = view.getId();
            if (id == ku.x) {
                if (d.this.r7()) {
                    return;
                }
                if (!d.this.z0.m() || d.this.p0.u().o()) {
                    d.this.x9();
                    return;
                } else {
                    d.this.k1.s();
                    return;
                }
            }
            if (id == ku.z) {
                boolean zN = d.this.z0.n();
                d dVar = d.this;
                if (zN) {
                    dVar.q8();
                    return;
                }
                boolean zL = dVar.z0.l();
                d dVar2 = d.this;
                if (zL) {
                    dVar2.B9();
                    return;
                } else {
                    dVar2.G8();
                    return;
                }
            }
            if (id == ku.A) {
                d.this.r7();
                d.this.x8();
                return;
            }
            if (id == ku.y) {
                d.this.o0.r1();
                return;
            }
            if (id == fu.r) {
                d.this.k7();
                return;
            }
            if (id == fu.s) {
                d.this.l7();
                return;
            }
            if (id == fu.v) {
                d.this.r9();
                return;
            }
            if (id == fu.u) {
                d.this.B8(23);
                return;
            }
            if (id != fu.t) {
                if (id == ub2.c) {
                    d.this.B8(5);
                    return;
                } else {
                    if (id == ub2.C2) {
                        d.this.r7();
                        return;
                    }
                    return;
                }
            }
            if (d.this.r7()) {
                return;
            }
            d5 d5VarD = d.this.L0.d();
            d dVar3 = d.this;
            if (d5VarD != null) {
                dVar3.o0.R0();
            } else {
                dVar3.o0.f1(null, true);
            }
        }
    }

    /* JADX INFO: renamed from: mark.via.browser.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class C0042d implements SeekBar.OnSeekBarChangeListener {
        public WeakReference a = null;
        public final /* synthetic */ TextView b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ String d;

        public C0042d(TextView textView, boolean z, String str) {
            this.b = textView;
            this.c = z;
            this.d = str;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            int i2 = (i * 5) + 50;
            this.b.setText(String.format(Locale.ROOT, "%d%%", Integer.valueOf(i2)));
            WeakReference weakReference = this.a;
            WebView webView = weakReference != null ? (WebView) weakReference.get() : null;
            if (webView != null) {
                webView.getSettings().setTextZoom(i2);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            f5 f5VarG = d.this.G();
            if (f5VarG == null || sj3.a.m(f5VarG.getUrl())) {
                this.a = null;
            } else {
                this.a = new WeakReference(f5VarG);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            int progress = (seekBar.getProgress() * 5) + 50;
            boolean z = this.c;
            d dVar = d.this;
            if (z) {
                dVar.o0.N1(this.d, progress);
            } else {
                dVar.p0.E(progress);
            }
            xh3.e().o(true);
            d.this.o0.i1(false);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class e implements View.OnLongClickListener {
        public e() {
        }

        public static /* synthetic */ void a(e eVar, View view) {
            d.this.r7();
            d dVar = d.this;
            dVar.y8(ab2.f(dVar.F()));
        }

        public static /* synthetic */ void d(e eVar, List list, int i, View view, int i2, long j) {
            eVar.getClass();
            rw2 rw2Var = (rw2) list.get(i2);
            if (rw2Var.d() == i) {
                return;
            }
            if (hs2.g(rw2Var.d())) {
                d.this.p0.g1(rw2Var.a());
            }
            d.this.p0.r(rw2Var.d());
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            int id = view.getId();
            if (id == fu.v) {
                d dVar = d.this;
                dVar.B8(dVar.p0.o1());
            } else if (id == fu.u) {
                d dVar2 = d.this;
                dVar2.B8(dVar2.p0.d0());
            } else if (id == fu.t) {
                d dVar3 = d.this;
                dVar3.B8(dVar3.p0.z());
            } else if (id == fu.s) {
                d dVar4 = d.this;
                dVar4.B8(dVar4.p0.V1());
            } else if (id == fu.r) {
                d dVar5 = d.this;
                dVar5.B8(dVar5.p0.g0());
            } else if (id == ku.y) {
                d.this.r7();
                d.this.o0.q1();
            } else {
                int i = 0;
                if (id == ku.A) {
                    final String strI7 = d.this.i7();
                    if (!TextUtils.isEmpty(strI7) && !to3.k(d.this.F(), strI7)) {
                        i = 1;
                    }
                    gs1 gs1VarC = gs1.c(d.this.F());
                    if (i != 0) {
                        gs1VarC.b(new ds1(1, d.this.U0(dc2.z2)), new View.OnClickListener() { // from class: lp
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                ab2.a(d.this.F(), strI7);
                            }
                        });
                    }
                    gs1VarC.b(new ds1(2, d.this.U0(dc2.pa)), new View.OnClickListener() { // from class: mp
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            d.e.a(this.a, view2);
                        }
                    });
                    gs1VarC.b(new ds1(3, d.this.U0(dc2.qa)), new View.OnClickListener() { // from class: np
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            d.this.C8();
                        }
                    });
                    gs1VarC.d(d.this.z0);
                } else if (id == ku.x) {
                    final List listE = hs2.e(d.this.F());
                    int size = listE.size();
                    String[] strArr = new String[size];
                    final int iC1 = d.this.p0.C1();
                    int i2 = -1;
                    while (i < size) {
                        strArr[i] = ((rw2) listE.get(i)).g();
                        if (((rw2) listE.get(i)).d() == iC1) {
                            i2 = i;
                        }
                        i++;
                    }
                    com.tuyafeng.support.dialog.a.m(d.this.F()).k0(dc2.pc).j0(strArr, i2, new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: op
                        @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
                        public final void a(View view2, int i3, long j) {
                            d.e.d(this.a, listE, iC1, view2, i3, j);
                        }
                    }).m0();
                }
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class f implements w03.b {
        public f() {
        }

        @Override // w03.b
        public void a() {
            d.this.r7();
            d.this.P9();
        }

        @Override // w03.b
        public void b() {
            d.this.r7();
            d.this.w9();
        }

        @Override // w03.b
        public void c() {
            d.this.r7();
            d dVar = d.this;
            dVar.u9(dVar.i7());
        }

        @Override // w03.b
        public void d() {
            d.this.r7();
            d dVar = d.this;
            dVar.h9(dVar.i7());
        }

        @Override // w03.b
        public void e() {
            d.this.r7();
            d dVar = d.this;
            dVar.t9(dVar.i7());
        }

        @Override // w03.b
        public void f() {
            d.this.r7();
            d.this.k1.r();
        }

        @Override // w03.b
        public void g() {
            d.this.k1.k();
        }

        @Override // w03.b
        public void h() {
            d.this.r7();
            d.this.u8();
        }

        @Override // w03.b
        public void i(boolean z) {
            d.this.r7();
            d dVar = d.this;
            if (z) {
                dVar.k1.s();
            } else {
                dVar.k1.p();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class g implements pq1.a {
        public g() {
        }

        @Override // pq1.a
        public void a() {
            if (d.this.i1 != null) {
                d.this.i1.k();
            } else {
                j2.a.i(d.this.j7());
            }
        }

        @Override // pq1.a
        public void b() {
            if (d.this.i1 != null) {
                d.this.i1.i();
            } else {
                j2.a.h(d.this.j7());
            }
        }

        @Override // pq1.a
        public void c(boolean z) {
            mark.via.browser.a aVar = d.this.i1;
            d dVar = d.this;
            if (aVar != null) {
                dVar.i1.j(z);
                return;
            }
            d5 d5VarP = dVar.L0.p(d.this.h1);
            if (d5VarP != null) {
                d5VarP.o().evaluateJavascript(j2.a.d(z), null);
            }
        }

        @Override // pq1.a
        public void d() {
            mark.via.browser.a aVar = d.this.i1;
            d dVar = d.this;
            if (aVar != null) {
                dVar.i1.m();
                d.this.i1 = null;
            } else {
                d5 d5VarP = dVar.L0.p(d.this.h1);
                if (d5VarP != null) {
                    j2.a.a(new n4(d5VarP.o()));
                }
            }
            d.this.r7();
            d.this.h1 = 0;
        }

        @Override // pq1.a
        public void e() {
            if (d.this.i1 != null) {
                d.this.i1.d();
            } else {
                j2.a.b(d.this.j7());
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class h implements u21.b {
        public h() {
        }

        @Override // u21.b
        public void a(boolean z) {
            d.this.W6(z);
        }

        @Override // u21.b
        public void b(boolean z) {
            d.this.X6("");
            if (z) {
                d.this.r7();
                m6.c(d.this.q0);
            }
        }

        @Override // u21.b
        public void c(String str) {
            d.this.X6(str);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class i implements fb3.c {
        public i() {
        }

        @Override // fb3.c
        public void a(int i) {
            if (i < 0 || i >= d.this.i()) {
                return;
            }
            d.this.r7();
            d dVar = d.this;
            dVar.Q6((d5) dVar.c().get(i));
        }

        @Override // fb3.c
        public void b(int i, int i2) {
            if (i2 == 4 || ((i2 == 1 && i != d.this.f()) || ((i2 == 2 && d.this.f() > i) || (i2 == 3 && d.this.f() < i)))) {
                d.this.r7();
            }
            d.this.L6(i, i2);
        }

        @Override // fb3.c
        public void c(oz1 oz1Var) {
            d.this.L0.n(oz1Var);
        }

        @Override // fb3.c
        public void d() {
            d.this.o0.f1(null, true);
        }

        @Override // fb3.c
        public void e(int i) {
            d.this.o0.z0(i);
        }

        @Override // fb3.c
        public boolean f(int i, int i2) {
            return d.this.L0.q(i, i2);
        }

        @Override // fb3.c
        public void g(oz1 oz1Var) {
            d.this.L0.m(oz1Var);
        }

        @Override // fb3.c
        public void h(int i) {
            d.this.o0.V1(i);
            d.this.r7();
        }

        @Override // fb3.c
        public void i() {
            d.this.l8();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class j implements mark.via.browser.a.InterfaceC0041a {
        public j() {
        }

        @Override // mark.via.browser.a.InterfaceC0041a
        public void a(String str) {
            pq1 pq1Var = (pq1) d.this.u0().n0(pq1.u0);
            if (pq1Var != null) {
                pq1Var.c3(str);
            }
        }

        @Override // mark.via.browser.a.InterfaceC0041a
        public void b(String str, String str2) {
            d.this.o0.g0(str, str2);
            d.this.r7();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class k extends uy1 {
        public k(boolean z) {
            super(z);
        }

        @Override // defpackage.uy1
        public void d() {
            d.this.S7();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class l implements ReadModeController.a {
        public l() {
        }

        @Override // mark.via.browser.ReadModeController.a
        public void a(int i, boolean z) {
            d.this.H9(i, z);
        }

        @Override // mark.via.browser.ReadModeController.a
        public void b(boolean z) {
            d.this.z0.t(z);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class m extends b13 {
        public final /* synthetic */ Drawable n;
        public final /* synthetic */ Context o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(boolean z, Drawable drawable, Context context) {
            super(z);
            this.n = drawable;
            this.o = context;
        }

        @Override // defpackage.b13
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public void x(wf1 wf1Var, aa3 aa3Var) {
            cz0.e(wf1Var, aa3Var.g(), this.n);
            wf1Var.setText(pi3.a.d(aa3Var.f(), aa3Var.g(), this.o.getString(dc2.rf), 256));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class n extends BroadcastReceiver {
        public n() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            f5 f5VarG = d.this.G();
            if (f5VarG == null) {
                return;
            }
            if ("mark.via.MEDIA_PLAY".equals(action)) {
                im3.p(f5VarG).A(new ValueCallback() { // from class: pp
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        p62.f(d.this.v0(), ((Integer) obj).intValue());
                    }
                });
            } else if ("mark.via.MEDIA_REWIND".equals(action) || "mark.via.MEDIA_FASTFORWARD".equals(action)) {
                im3.p(f5VarG).b("mark.via.MEDIA_REWIND".equals(action) ? -15 : 15);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class o extends AnimatorListenerAdapter {
        public final /* synthetic */ ValueAnimator a;
        public final /* synthetic */ boolean b;

        public o(ValueAnimator valueAnimator, boolean z) {
            this.a = valueAnimator;
            this.b = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (d.this.s1 == this.a) {
                d.this.s1 = null;
                d.this.Y6(this.b);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class p extends GestureDetector.SimpleOnGestureListener {
        public p() {
        }

        public static /* synthetic */ void a(p pVar, mark.via.browser.e eVar, f5 f5Var, String str, int i, int i2, String str2, String str3, String str4) {
            if (d.this.K0 == eVar && d.this.G() == f5Var && TextUtils.equals(str, f5Var.getUrl())) {
                d.this.M7(i, i2, str2, str3, str4, false);
            }
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            final f5 f5VarG = d.this.G();
            if (f5VarG == null) {
                return;
            }
            final String url = f5VarG.getUrl();
            final int rawX = (int) motionEvent.getRawX();
            final int rawY = (int) motionEvent.getRawY();
            final mark.via.browser.e eVar = new mark.via.browser.e();
            d.this.K0 = eVar;
            eVar.a(new mark.via.browser.e.a() { // from class: qp
                @Override // mark.via.browser.e.a
                public final void a(String str, String str2, String str3) {
                    d.p.a(this.a, eVar, f5VarG, url, rawX, rawY, str, str2, str3);
                }
            });
            f5VarG.requestFocusNodeHref(eVar.obtainMessage());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class q extends g5 {
        public q() {
        }

        public static /* synthetic */ void J(q qVar, int i, String str, View view) {
            d5 d5VarD = d.this.d();
            if (d5VarD == null || d5VarD.getId() != i) {
                return;
            }
            d5VarD.u(str);
        }

        @Override // defpackage.g5
        public void D(f5 f5Var, String str) {
            if (f5Var == d.this.G()) {
                d.this.E0.E();
            }
        }

        @Override // defpackage.g5
        public void E(f5 f5Var, int i) {
            d.this.j1.p(f5Var);
            if ((i & 6) != 0) {
                im3.p(f5Var).w();
            }
        }

        @Override // defpackage.g5
        public void G(f5 f5Var, int i) {
            if ((i & 6) != 0) {
                im3.p(f5Var).y();
            }
        }

        @Override // defpackage.g5
        public boolean n(f5 f5Var, qj3 qj3Var) {
            if (d.this.H7()) {
                return true;
            }
            if (qj3Var.a() == 0) {
                return false;
            }
            final String strB = qj3Var.b();
            String url = f5Var.getUrl();
            sj3 sj3Var = sj3.a;
            if (!sj3Var.u(url) || !sj3Var.u(strB) || d.this.o0.Y0(url)) {
                return false;
            }
            String strC = sj3Var.c(url);
            String strC2 = sj3Var.c(strB);
            if (!strC.isEmpty() && strC2.equalsIgnoreCase(strC)) {
                return false;
            }
            if (!d.this.l1()) {
                return true;
            }
            final int id = d.this.d() != null ? d.this.d().getId() : -1;
            boolean zIsEmpty = strC2.isEmpty();
            d dVar = d.this;
            ab2.t(d.this.f0(), zIsEmpty ? dVar.U0(dc2.Q) : dVar.V0(dc2.R, strC2), mb2.v0, dc2.S, new View.OnClickListener() { // from class: rp
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    d.q.J(this.a, id, strB, view);
                }
            });
            return true;
        }

        @Override // defpackage.g5
        public void p(f5 f5Var, String str, Bitmap bitmap) {
            d.this.j1.p(f5Var);
            if (lk0.u()) {
                mark.via.browser.a.e(f5Var).m();
            }
            if (f5Var == d.this.G() && d.this.H7()) {
                d.this.r7();
            }
            d.this.O0.H(f5Var);
            im3.p(f5Var).m();
            if (f5Var == d.this.G()) {
                d.this.E0.E();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class r implements r11.a {
        public r() {
        }

        @Override // r11.a
        public void a(Intent intent, a03 a03Var) {
            d.this.H0 = null;
            d.this.N2(intent, 111);
            d.this.H0 = a03Var;
        }

        @Override // r11.a
        public void b(a03 a03Var) {
            d.this.I0 = a03Var;
            d.this.J0.a("android.permission.CAMERA");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class s implements mb3.a {
        public s() {
        }

        public static /* synthetic */ void d(s sVar, int i, String str, boolean z) {
            if (i < 0 || i > d.this.i()) {
                i = d.this.f() + 1;
            }
            d.this.o0.d1(str, z, i);
        }

        @Override // mb3.a
        public void a(String str, String str2) {
            if (str2 == null || str2.startsWith("text/") || "text".equalsIgnoreCase(str2)) {
                ab2.c(d.this.F(), str, null);
            }
        }

        @Override // mb3.a
        public void b(String str, String str2) {
            int iLastIndexOf;
            d.this.O0.K(new fl0.b().k(d.this.p0.B1()).c("attachment").g((str2 == null || str2.isEmpty() || (iLastIndexOf = str2.lastIndexOf(46)) < 0) ? null : et1.c(str2.substring(iLastIndexOf + 1), "application/octet-stream")).d(0L).j(str).e(str2).f(f53.f(str2)).b());
        }

        @Override // mb3.a
        public void c(final String str, final boolean z, final int i) {
            if (str == null || str.isEmpty()) {
                return;
            }
            l7.c(d.this.f0(), new Runnable() { // from class: sp
                @Override // java.lang.Runnable
                public final void run() {
                    d.s.d(this.c, i, str, z);
                }
            });
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class t implements lu1 {
        public final WebView a;
        public final lk0 b;

        public t(WebView webView) {
            this.a = webView;
            this.b = lk0.i(webView);
        }

        public static /* synthetic */ void a(final t tVar, final String str, final String str2) {
            if (d.this.X0() == null) {
                return;
            }
            com.tuyafeng.support.dialog.a.m(d.this.F()).k0(dc2.P7).P(d.this.F().getResources().getString(dc2.a2) + "(" + str + ")").d0(dc2.U8, new com.tuyafeng.support.dialog.a.c() { // from class: yp
                @Override // com.tuyafeng.support.dialog.a.c
                public final void a(View view, a.d dVar) {
                    d.t.d(this.a, str2, str, view, dVar);
                }
            }).V(dc2.U0, null).m0();
        }

        public static /* synthetic */ void d(t tVar, String str, String str2, View view, com.tuyafeng.support.dialog.a.d dVar) {
            d.this.o0.g0(str, str2);
            d.this.r7();
            d5 d5VarP = d.this.L0.p(d.this.h1);
            if (d5VarP != null) {
                j2.a.f(new n4(d5VarP.o()), str2);
            }
        }

        public static /* synthetic */ void e(t tVar, String str, String str2, long j, String str3) {
            if (d.this.X0() == null || !lk0.m(tVar.a)) {
                return;
            }
            mark.via.browser.a.e(tVar.a).f(str, str2, j, str3);
        }

        public static /* synthetic */ void f(t tVar, String str) {
            if (tVar.a == d.this.G() && to3.i(tVar.a.getContext(), tVar.a.getUrl())) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    if (!"requestSuggestions".equals(jSONObject.optString("action")) || jSONObject.has("document")) {
                        return;
                    }
                    d.this.o0.z1(tVar.a, jSONObject.getString("text"));
                } catch (JSONException unused) {
                }
            }
        }

        public static /* synthetic */ void g(t tVar, String str, String str2) {
            if (d.this.X0() == null || d.this.S0.z(str, str2)) {
                return;
            }
            d.this.O0.B(str, str2);
        }

        public static /* synthetic */ void j(t tVar, String str, JSONObject jSONObject) {
            if (tVar.a == d.this.G() && str.equals(tVar.b.c)) {
                d.this.E0.J(jSONObject);
            }
        }

        public static /* synthetic */ void k(t tVar, String str, String str2, JSONObject jSONObject) {
            if (d.this.X0() == null) {
                return;
            }
            str.getClass();
            switch (str) {
                case "videoState":
                    im3 im3VarP = im3.p(tVar.a);
                    im3VarP.D(str2, jSONObject);
                    if (tVar.a == d.this.G() && d.this.u0 != null && d.this.u0.L()) {
                        p62.f(d.this.v0(), im3VarP.r());
                        break;
                    }
                    break;
                case "updateDownloadFilename":
                    d.this.O0.y(tVar.a, str2, jSONObject);
                    break;
                case "freeSelect":
                    d.this.g1.z(tVar.a, str2, jSONObject);
                    break;
                case "frameUnload":
                    tVar.b.w(str2);
                    im3.p(tVar.a).x(str2);
                    mark.via.browser.a.e(tVar.a).h(str2);
                    d.this.g1.A(str2);
                    d.this.O0.J(tVar.a, str2);
                    break;
                case "blobUrl":
                    d.this.O0.w(tVar.a, str2, jSONObject);
                    break;
                case "markerReady":
                    mark.via.browser.a.e(tVar.a).g(str2);
                    break;
                case "pageText":
                    i22.h(tVar.a, jSONObject);
                    break;
            }
        }

        public static /* synthetic */ void o(t tVar, JSONObject jSONObject) {
            pq1 pq1Var;
            if (d.this.X0() == null || (pq1Var = (pq1) d.this.u0().n0(pq1.u0)) == null) {
                return;
            }
            pq1Var.c3(jSONObject.optString("filter"));
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @JavascriptInterface
        public String call(String str, String str2) {
            if (str != null && str2 != null) {
                boolean zEquals = str.equals(ng0.a);
                boolean zEquals2 = str.equals(d.this.f1);
                if (!zEquals && !zEquals2 && !this.b.a.equals(str)) {
                    return "null";
                }
                try {
                    final JSONObject jSONObject = new JSONObject(str2);
                    String strOptString = jSONObject.optString("action");
                    switch (strOptString.hashCode()) {
                        case -1748734780:
                            if (strOptString.equals("takeCommand")) {
                                return this.b.v(str, jSONObject.getString("request"), jSONObject.getString("document"), jSONObject.optString("origin"));
                            }
                            break;
                        case -1331591982:
                            if (strOptString.equals("getScripts")) {
                                return this.b.j(str, new Callable() { // from class: xp
                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        d.t tVar = this.c;
                                        JSONObject jSONObject2 = jSONObject;
                                        return d.this.R0.R(tVar.a, tVar.b, jSONObject2.getString("url"), jSONObject2.getInt("stage"), jSONObject2.getBoolean("main"), jSONObject2.getBoolean("blocked"), jSONObject2.getString("document"));
                                    }
                                });
                            }
                            break;
                        case -958017036:
                            if (!strOptString.equals("translationSettings") || !zEquals) {
                                return "null";
                            }
                            j4.b().d(new Runnable() { // from class: wp
                                @Override // java.lang.Runnable
                                public final void run() {
                                    d.this.w8(jSONObject);
                                }
                            });
                            return "true";
                        case -914591931:
                            return (strOptString.equals("blobDownload") && zEquals2) ? Boolean.toString(d.this.O0.E(jSONObject)) : "null";
                        case -782435943:
                            return (strOptString.equals("getSettings") && this.b.a.equals(str)) ? Integer.toString(this.b.r()) : "null";
                        case 988837789:
                            if (strOptString.equals("startDocument")) {
                                return this.b.s(str, jSONObject.getString("document"), jSONObject.getBoolean("main"));
                            }
                            break;
                        case 1338635573:
                            if (strOptString.equals("finishUsers")) {
                                this.b.h(this.a, str, jSONObject.getString("document"), jSONObject.getInt("stage"), jSONObject.getJSONArray("failed"));
                                return "null";
                            }
                            break;
                    }
                } catch (JSONException unused) {
                }
            }
            return "null";
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:101:0x01ad A[Catch: JSONException -> 0x023f, TryCatch #0 {JSONException -> 0x023f, blocks: (B:17:0x0043, B:21:0x0063, B:40:0x00b5, B:24:0x006c, B:26:0x0074, B:28:0x007e, B:31:0x0086, B:33:0x00a0, B:44:0x00c6, B:47:0x00ce, B:58:0x00ea, B:60:0x00f0, B:62:0x00fb, B:66:0x0106, B:68:0x010e, B:71:0x011a, B:73:0x012b, B:75:0x0133, B:77:0x0146, B:79:0x014e, B:82:0x0156, B:84:0x0164, B:87:0x016c, B:89:0x0177, B:91:0x017f, B:95:0x018f, B:94:0x018b, B:97:0x019a, B:99:0x01a2, B:101:0x01ad, B:103:0x01b5, B:105:0x01c7, B:107:0x01cf, B:110:0x01dc, B:112:0x01e7, B:114:0x01ef, B:116:0x020c, B:118:0x0212, B:120:0x0226, B:122:0x022e, B:125:0x0235, B:51:0x00d8, B:53:0x00de, B:36:0x00a9, B:42:0x00c0), top: B:128:0x0043 }] */
        /* JADX WARN: Code duplicated, block: B:103:0x01b5 A[Catch: JSONException -> 0x023f, TryCatch #0 {JSONException -> 0x023f, blocks: (B:17:0x0043, B:21:0x0063, B:40:0x00b5, B:24:0x006c, B:26:0x0074, B:28:0x007e, B:31:0x0086, B:33:0x00a0, B:44:0x00c6, B:47:0x00ce, B:58:0x00ea, B:60:0x00f0, B:62:0x00fb, B:66:0x0106, B:68:0x010e, B:71:0x011a, B:73:0x012b, B:75:0x0133, B:77:0x0146, B:79:0x014e, B:82:0x0156, B:84:0x0164, B:87:0x016c, B:89:0x0177, B:91:0x017f, B:95:0x018f, B:94:0x018b, B:97:0x019a, B:99:0x01a2, B:101:0x01ad, B:103:0x01b5, B:105:0x01c7, B:107:0x01cf, B:110:0x01dc, B:112:0x01e7, B:114:0x01ef, B:116:0x020c, B:118:0x0212, B:120:0x0226, B:122:0x022e, B:125:0x0235, B:51:0x00d8, B:53:0x00de, B:36:0x00a9, B:42:0x00c0), top: B:128:0x0043 }] */
        /* JADX WARN: Code duplicated, block: B:105:0x01c7 A[Catch: JSONException -> 0x023f, TryCatch #0 {JSONException -> 0x023f, blocks: (B:17:0x0043, B:21:0x0063, B:40:0x00b5, B:24:0x006c, B:26:0x0074, B:28:0x007e, B:31:0x0086, B:33:0x00a0, B:44:0x00c6, B:47:0x00ce, B:58:0x00ea, B:60:0x00f0, B:62:0x00fb, B:66:0x0106, B:68:0x010e, B:71:0x011a, B:73:0x012b, B:75:0x0133, B:77:0x0146, B:79:0x014e, B:82:0x0156, B:84:0x0164, B:87:0x016c, B:89:0x0177, B:91:0x017f, B:95:0x018f, B:94:0x018b, B:97:0x019a, B:99:0x01a2, B:101:0x01ad, B:103:0x01b5, B:105:0x01c7, B:107:0x01cf, B:110:0x01dc, B:112:0x01e7, B:114:0x01ef, B:116:0x020c, B:118:0x0212, B:120:0x0226, B:122:0x022e, B:125:0x0235, B:51:0x00d8, B:53:0x00de, B:36:0x00a9, B:42:0x00c0), top: B:128:0x0043 }] */
        /* JADX WARN: Code duplicated, block: B:107:0x01cf A[Catch: JSONException -> 0x023f, TryCatch #0 {JSONException -> 0x023f, blocks: (B:17:0x0043, B:21:0x0063, B:40:0x00b5, B:24:0x006c, B:26:0x0074, B:28:0x007e, B:31:0x0086, B:33:0x00a0, B:44:0x00c6, B:47:0x00ce, B:58:0x00ea, B:60:0x00f0, B:62:0x00fb, B:66:0x0106, B:68:0x010e, B:71:0x011a, B:73:0x012b, B:75:0x0133, B:77:0x0146, B:79:0x014e, B:82:0x0156, B:84:0x0164, B:87:0x016c, B:89:0x0177, B:91:0x017f, B:95:0x018f, B:94:0x018b, B:97:0x019a, B:99:0x01a2, B:101:0x01ad, B:103:0x01b5, B:105:0x01c7, B:107:0x01cf, B:110:0x01dc, B:112:0x01e7, B:114:0x01ef, B:116:0x020c, B:118:0x0212, B:120:0x0226, B:122:0x022e, B:125:0x0235, B:51:0x00d8, B:53:0x00de, B:36:0x00a9, B:42:0x00c0), top: B:128:0x0043 }] */
        /* JADX WARN: Code duplicated, block: B:109:0x01db  */
        /* JADX WARN: Code duplicated, block: B:110:0x01dc A[Catch: JSONException -> 0x023f, TryCatch #0 {JSONException -> 0x023f, blocks: (B:17:0x0043, B:21:0x0063, B:40:0x00b5, B:24:0x006c, B:26:0x0074, B:28:0x007e, B:31:0x0086, B:33:0x00a0, B:44:0x00c6, B:47:0x00ce, B:58:0x00ea, B:60:0x00f0, B:62:0x00fb, B:66:0x0106, B:68:0x010e, B:71:0x011a, B:73:0x012b, B:75:0x0133, B:77:0x0146, B:79:0x014e, B:82:0x0156, B:84:0x0164, B:87:0x016c, B:89:0x0177, B:91:0x017f, B:95:0x018f, B:94:0x018b, B:97:0x019a, B:99:0x01a2, B:101:0x01ad, B:103:0x01b5, B:105:0x01c7, B:107:0x01cf, B:110:0x01dc, B:112:0x01e7, B:114:0x01ef, B:116:0x020c, B:118:0x0212, B:120:0x0226, B:122:0x022e, B:125:0x0235, B:51:0x00d8, B:53:0x00de, B:36:0x00a9, B:42:0x00c0), top: B:128:0x0043 }] */
        /* JADX WARN: Code duplicated, block: B:112:0x01e7 A[Catch: JSONException -> 0x023f, TryCatch #0 {JSONException -> 0x023f, blocks: (B:17:0x0043, B:21:0x0063, B:40:0x00b5, B:24:0x006c, B:26:0x0074, B:28:0x007e, B:31:0x0086, B:33:0x00a0, B:44:0x00c6, B:47:0x00ce, B:58:0x00ea, B:60:0x00f0, B:62:0x00fb, B:66:0x0106, B:68:0x010e, B:71:0x011a, B:73:0x012b, B:75:0x0133, B:77:0x0146, B:79:0x014e, B:82:0x0156, B:84:0x0164, B:87:0x016c, B:89:0x0177, B:91:0x017f, B:95:0x018f, B:94:0x018b, B:97:0x019a, B:99:0x01a2, B:101:0x01ad, B:103:0x01b5, B:105:0x01c7, B:107:0x01cf, B:110:0x01dc, B:112:0x01e7, B:114:0x01ef, B:116:0x020c, B:118:0x0212, B:120:0x0226, B:122:0x022e, B:125:0x0235, B:51:0x00d8, B:53:0x00de, B:36:0x00a9, B:42:0x00c0), top: B:128:0x0043 }] */
        /* JADX WARN: Code duplicated, block: B:114:0x01ef A[Catch: JSONException -> 0x023f, TryCatch #0 {JSONException -> 0x023f, blocks: (B:17:0x0043, B:21:0x0063, B:40:0x00b5, B:24:0x006c, B:26:0x0074, B:28:0x007e, B:31:0x0086, B:33:0x00a0, B:44:0x00c6, B:47:0x00ce, B:58:0x00ea, B:60:0x00f0, B:62:0x00fb, B:66:0x0106, B:68:0x010e, B:71:0x011a, B:73:0x012b, B:75:0x0133, B:77:0x0146, B:79:0x014e, B:82:0x0156, B:84:0x0164, B:87:0x016c, B:89:0x0177, B:91:0x017f, B:95:0x018f, B:94:0x018b, B:97:0x019a, B:99:0x01a2, B:101:0x01ad, B:103:0x01b5, B:105:0x01c7, B:107:0x01cf, B:110:0x01dc, B:112:0x01e7, B:114:0x01ef, B:116:0x020c, B:118:0x0212, B:120:0x0226, B:122:0x022e, B:125:0x0235, B:51:0x00d8, B:53:0x00de, B:36:0x00a9, B:42:0x00c0), top: B:128:0x0043 }] */
        /* JADX WARN: Code duplicated, block: B:116:0x020c A[Catch: JSONException -> 0x023f, TryCatch #0 {JSONException -> 0x023f, blocks: (B:17:0x0043, B:21:0x0063, B:40:0x00b5, B:24:0x006c, B:26:0x0074, B:28:0x007e, B:31:0x0086, B:33:0x00a0, B:44:0x00c6, B:47:0x00ce, B:58:0x00ea, B:60:0x00f0, B:62:0x00fb, B:66:0x0106, B:68:0x010e, B:71:0x011a, B:73:0x012b, B:75:0x0133, B:77:0x0146, B:79:0x014e, B:82:0x0156, B:84:0x0164, B:87:0x016c, B:89:0x0177, B:91:0x017f, B:95:0x018f, B:94:0x018b, B:97:0x019a, B:99:0x01a2, B:101:0x01ad, B:103:0x01b5, B:105:0x01c7, B:107:0x01cf, B:110:0x01dc, B:112:0x01e7, B:114:0x01ef, B:116:0x020c, B:118:0x0212, B:120:0x0226, B:122:0x022e, B:125:0x0235, B:51:0x00d8, B:53:0x00de, B:36:0x00a9, B:42:0x00c0), top: B:128:0x0043 }] */
        /* JADX WARN: Code duplicated, block: B:118:0x0212 A[Catch: JSONException -> 0x023f, TryCatch #0 {JSONException -> 0x023f, blocks: (B:17:0x0043, B:21:0x0063, B:40:0x00b5, B:24:0x006c, B:26:0x0074, B:28:0x007e, B:31:0x0086, B:33:0x00a0, B:44:0x00c6, B:47:0x00ce, B:58:0x00ea, B:60:0x00f0, B:62:0x00fb, B:66:0x0106, B:68:0x010e, B:71:0x011a, B:73:0x012b, B:75:0x0133, B:77:0x0146, B:79:0x014e, B:82:0x0156, B:84:0x0164, B:87:0x016c, B:89:0x0177, B:91:0x017f, B:95:0x018f, B:94:0x018b, B:97:0x019a, B:99:0x01a2, B:101:0x01ad, B:103:0x01b5, B:105:0x01c7, B:107:0x01cf, B:110:0x01dc, B:112:0x01e7, B:114:0x01ef, B:116:0x020c, B:118:0x0212, B:120:0x0226, B:122:0x022e, B:125:0x0235, B:51:0x00d8, B:53:0x00de, B:36:0x00a9, B:42:0x00c0), top: B:128:0x0043 }] */
        /* JADX WARN: Code duplicated, block: B:120:0x0226 A[Catch: JSONException -> 0x023f, TryCatch #0 {JSONException -> 0x023f, blocks: (B:17:0x0043, B:21:0x0063, B:40:0x00b5, B:24:0x006c, B:26:0x0074, B:28:0x007e, B:31:0x0086, B:33:0x00a0, B:44:0x00c6, B:47:0x00ce, B:58:0x00ea, B:60:0x00f0, B:62:0x00fb, B:66:0x0106, B:68:0x010e, B:71:0x011a, B:73:0x012b, B:75:0x0133, B:77:0x0146, B:79:0x014e, B:82:0x0156, B:84:0x0164, B:87:0x016c, B:89:0x0177, B:91:0x017f, B:95:0x018f, B:94:0x018b, B:97:0x019a, B:99:0x01a2, B:101:0x01ad, B:103:0x01b5, B:105:0x01c7, B:107:0x01cf, B:110:0x01dc, B:112:0x01e7, B:114:0x01ef, B:116:0x020c, B:118:0x0212, B:120:0x0226, B:122:0x022e, B:125:0x0235, B:51:0x00d8, B:53:0x00de, B:36:0x00a9, B:42:0x00c0), top: B:128:0x0043 }] */
        /* JADX WARN: Code duplicated, block: B:122:0x022e A[Catch: JSONException -> 0x023f, TryCatch #0 {JSONException -> 0x023f, blocks: (B:17:0x0043, B:21:0x0063, B:40:0x00b5, B:24:0x006c, B:26:0x0074, B:28:0x007e, B:31:0x0086, B:33:0x00a0, B:44:0x00c6, B:47:0x00ce, B:58:0x00ea, B:60:0x00f0, B:62:0x00fb, B:66:0x0106, B:68:0x010e, B:71:0x011a, B:73:0x012b, B:75:0x0133, B:77:0x0146, B:79:0x014e, B:82:0x0156, B:84:0x0164, B:87:0x016c, B:89:0x0177, B:91:0x017f, B:95:0x018f, B:94:0x018b, B:97:0x019a, B:99:0x01a2, B:101:0x01ad, B:103:0x01b5, B:105:0x01c7, B:107:0x01cf, B:110:0x01dc, B:112:0x01e7, B:114:0x01ef, B:116:0x020c, B:118:0x0212, B:120:0x0226, B:122:0x022e, B:125:0x0235, B:51:0x00d8, B:53:0x00de, B:36:0x00a9, B:42:0x00c0), top: B:128:0x0043 }] */
        /* JADX WARN: Code duplicated, block: B:46:0x00cc  */
        /* JADX WARN: Code duplicated, block: B:47:0x00ce A[Catch: JSONException -> 0x023f, TryCatch #0 {JSONException -> 0x023f, blocks: (B:17:0x0043, B:21:0x0063, B:40:0x00b5, B:24:0x006c, B:26:0x0074, B:28:0x007e, B:31:0x0086, B:33:0x00a0, B:44:0x00c6, B:47:0x00ce, B:58:0x00ea, B:60:0x00f0, B:62:0x00fb, B:66:0x0106, B:68:0x010e, B:71:0x011a, B:73:0x012b, B:75:0x0133, B:77:0x0146, B:79:0x014e, B:82:0x0156, B:84:0x0164, B:87:0x016c, B:89:0x0177, B:91:0x017f, B:95:0x018f, B:94:0x018b, B:97:0x019a, B:99:0x01a2, B:101:0x01ad, B:103:0x01b5, B:105:0x01c7, B:107:0x01cf, B:110:0x01dc, B:112:0x01e7, B:114:0x01ef, B:116:0x020c, B:118:0x0212, B:120:0x0226, B:122:0x022e, B:125:0x0235, B:51:0x00d8, B:53:0x00de, B:36:0x00a9, B:42:0x00c0), top: B:128:0x0043 }] */
        /* JADX WARN: Code duplicated, block: B:49:0x00d4  */
        /* JADX WARN: Code duplicated, block: B:50:0x00d6  */
        /* JADX WARN: Code duplicated, block: B:51:0x00d8 A[Catch: JSONException -> 0x023f, TryCatch #0 {JSONException -> 0x023f, blocks: (B:17:0x0043, B:21:0x0063, B:40:0x00b5, B:24:0x006c, B:26:0x0074, B:28:0x007e, B:31:0x0086, B:33:0x00a0, B:44:0x00c6, B:47:0x00ce, B:58:0x00ea, B:60:0x00f0, B:62:0x00fb, B:66:0x0106, B:68:0x010e, B:71:0x011a, B:73:0x012b, B:75:0x0133, B:77:0x0146, B:79:0x014e, B:82:0x0156, B:84:0x0164, B:87:0x016c, B:89:0x0177, B:91:0x017f, B:95:0x018f, B:94:0x018b, B:97:0x019a, B:99:0x01a2, B:101:0x01ad, B:103:0x01b5, B:105:0x01c7, B:107:0x01cf, B:110:0x01dc, B:112:0x01e7, B:114:0x01ef, B:116:0x020c, B:118:0x0212, B:120:0x0226, B:122:0x022e, B:125:0x0235, B:51:0x00d8, B:53:0x00de, B:36:0x00a9, B:42:0x00c0), top: B:128:0x0043 }] */
        /* JADX WARN: Code duplicated, block: B:53:0x00de A[Catch: JSONException -> 0x023f, TryCatch #0 {JSONException -> 0x023f, blocks: (B:17:0x0043, B:21:0x0063, B:40:0x00b5, B:24:0x006c, B:26:0x0074, B:28:0x007e, B:31:0x0086, B:33:0x00a0, B:44:0x00c6, B:47:0x00ce, B:58:0x00ea, B:60:0x00f0, B:62:0x00fb, B:66:0x0106, B:68:0x010e, B:71:0x011a, B:73:0x012b, B:75:0x0133, B:77:0x0146, B:79:0x014e, B:82:0x0156, B:84:0x0164, B:87:0x016c, B:89:0x0177, B:91:0x017f, B:95:0x018f, B:94:0x018b, B:97:0x019a, B:99:0x01a2, B:101:0x01ad, B:103:0x01b5, B:105:0x01c7, B:107:0x01cf, B:110:0x01dc, B:112:0x01e7, B:114:0x01ef, B:116:0x020c, B:118:0x0212, B:120:0x0226, B:122:0x022e, B:125:0x0235, B:51:0x00d8, B:53:0x00de, B:36:0x00a9, B:42:0x00c0), top: B:128:0x0043 }] */
        /* JADX WARN: Code duplicated, block: B:55:0x00e4  */
        /* JADX WARN: Code duplicated, block: B:56:0x00e6 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:57:0x00e8  */
        /* JADX WARN: Code duplicated, block: B:60:0x00f0 A[Catch: JSONException -> 0x023f, TryCatch #0 {JSONException -> 0x023f, blocks: (B:17:0x0043, B:21:0x0063, B:40:0x00b5, B:24:0x006c, B:26:0x0074, B:28:0x007e, B:31:0x0086, B:33:0x00a0, B:44:0x00c6, B:47:0x00ce, B:58:0x00ea, B:60:0x00f0, B:62:0x00fb, B:66:0x0106, B:68:0x010e, B:71:0x011a, B:73:0x012b, B:75:0x0133, B:77:0x0146, B:79:0x014e, B:82:0x0156, B:84:0x0164, B:87:0x016c, B:89:0x0177, B:91:0x017f, B:95:0x018f, B:94:0x018b, B:97:0x019a, B:99:0x01a2, B:101:0x01ad, B:103:0x01b5, B:105:0x01c7, B:107:0x01cf, B:110:0x01dc, B:112:0x01e7, B:114:0x01ef, B:116:0x020c, B:118:0x0212, B:120:0x0226, B:122:0x022e, B:125:0x0235, B:51:0x00d8, B:53:0x00de, B:36:0x00a9, B:42:0x00c0), top: B:128:0x0043 }] */
        /* JADX WARN: Code duplicated, block: B:62:0x00fb A[Catch: JSONException -> 0x023f, TRY_LEAVE, TryCatch #0 {JSONException -> 0x023f, blocks: (B:17:0x0043, B:21:0x0063, B:40:0x00b5, B:24:0x006c, B:26:0x0074, B:28:0x007e, B:31:0x0086, B:33:0x00a0, B:44:0x00c6, B:47:0x00ce, B:58:0x00ea, B:60:0x00f0, B:62:0x00fb, B:66:0x0106, B:68:0x010e, B:71:0x011a, B:73:0x012b, B:75:0x0133, B:77:0x0146, B:79:0x014e, B:82:0x0156, B:84:0x0164, B:87:0x016c, B:89:0x0177, B:91:0x017f, B:95:0x018f, B:94:0x018b, B:97:0x019a, B:99:0x01a2, B:101:0x01ad, B:103:0x01b5, B:105:0x01c7, B:107:0x01cf, B:110:0x01dc, B:112:0x01e7, B:114:0x01ef, B:116:0x020c, B:118:0x0212, B:120:0x0226, B:122:0x022e, B:125:0x0235, B:51:0x00d8, B:53:0x00de, B:36:0x00a9, B:42:0x00c0), top: B:128:0x0043 }] */
        /* JADX WARN: Code duplicated, block: B:66:0x0106 A[Catch: JSONException -> 0x023f, TRY_ENTER, TryCatch #0 {JSONException -> 0x023f, blocks: (B:17:0x0043, B:21:0x0063, B:40:0x00b5, B:24:0x006c, B:26:0x0074, B:28:0x007e, B:31:0x0086, B:33:0x00a0, B:44:0x00c6, B:47:0x00ce, B:58:0x00ea, B:60:0x00f0, B:62:0x00fb, B:66:0x0106, B:68:0x010e, B:71:0x011a, B:73:0x012b, B:75:0x0133, B:77:0x0146, B:79:0x014e, B:82:0x0156, B:84:0x0164, B:87:0x016c, B:89:0x0177, B:91:0x017f, B:95:0x018f, B:94:0x018b, B:97:0x019a, B:99:0x01a2, B:101:0x01ad, B:103:0x01b5, B:105:0x01c7, B:107:0x01cf, B:110:0x01dc, B:112:0x01e7, B:114:0x01ef, B:116:0x020c, B:118:0x0212, B:120:0x0226, B:122:0x022e, B:125:0x0235, B:51:0x00d8, B:53:0x00de, B:36:0x00a9, B:42:0x00c0), top: B:128:0x0043 }] */
        /* JADX WARN: Code duplicated, block: B:68:0x010e A[Catch: JSONException -> 0x023f, TryCatch #0 {JSONException -> 0x023f, blocks: (B:17:0x0043, B:21:0x0063, B:40:0x00b5, B:24:0x006c, B:26:0x0074, B:28:0x007e, B:31:0x0086, B:33:0x00a0, B:44:0x00c6, B:47:0x00ce, B:58:0x00ea, B:60:0x00f0, B:62:0x00fb, B:66:0x0106, B:68:0x010e, B:71:0x011a, B:73:0x012b, B:75:0x0133, B:77:0x0146, B:79:0x014e, B:82:0x0156, B:84:0x0164, B:87:0x016c, B:89:0x0177, B:91:0x017f, B:95:0x018f, B:94:0x018b, B:97:0x019a, B:99:0x01a2, B:101:0x01ad, B:103:0x01b5, B:105:0x01c7, B:107:0x01cf, B:110:0x01dc, B:112:0x01e7, B:114:0x01ef, B:116:0x020c, B:118:0x0212, B:120:0x0226, B:122:0x022e, B:125:0x0235, B:51:0x00d8, B:53:0x00de, B:36:0x00a9, B:42:0x00c0), top: B:128:0x0043 }] */
        /* JADX WARN: Code duplicated, block: B:70:0x0118  */
        /* JADX WARN: Code duplicated, block: B:71:0x011a A[Catch: JSONException -> 0x023f, TryCatch #0 {JSONException -> 0x023f, blocks: (B:17:0x0043, B:21:0x0063, B:40:0x00b5, B:24:0x006c, B:26:0x0074, B:28:0x007e, B:31:0x0086, B:33:0x00a0, B:44:0x00c6, B:47:0x00ce, B:58:0x00ea, B:60:0x00f0, B:62:0x00fb, B:66:0x0106, B:68:0x010e, B:71:0x011a, B:73:0x012b, B:75:0x0133, B:77:0x0146, B:79:0x014e, B:82:0x0156, B:84:0x0164, B:87:0x016c, B:89:0x0177, B:91:0x017f, B:95:0x018f, B:94:0x018b, B:97:0x019a, B:99:0x01a2, B:101:0x01ad, B:103:0x01b5, B:105:0x01c7, B:107:0x01cf, B:110:0x01dc, B:112:0x01e7, B:114:0x01ef, B:116:0x020c, B:118:0x0212, B:120:0x0226, B:122:0x022e, B:125:0x0235, B:51:0x00d8, B:53:0x00de, B:36:0x00a9, B:42:0x00c0), top: B:128:0x0043 }] */
        /* JADX WARN: Code duplicated, block: B:73:0x012b A[Catch: JSONException -> 0x023f, TryCatch #0 {JSONException -> 0x023f, blocks: (B:17:0x0043, B:21:0x0063, B:40:0x00b5, B:24:0x006c, B:26:0x0074, B:28:0x007e, B:31:0x0086, B:33:0x00a0, B:44:0x00c6, B:47:0x00ce, B:58:0x00ea, B:60:0x00f0, B:62:0x00fb, B:66:0x0106, B:68:0x010e, B:71:0x011a, B:73:0x012b, B:75:0x0133, B:77:0x0146, B:79:0x014e, B:82:0x0156, B:84:0x0164, B:87:0x016c, B:89:0x0177, B:91:0x017f, B:95:0x018f, B:94:0x018b, B:97:0x019a, B:99:0x01a2, B:101:0x01ad, B:103:0x01b5, B:105:0x01c7, B:107:0x01cf, B:110:0x01dc, B:112:0x01e7, B:114:0x01ef, B:116:0x020c, B:118:0x0212, B:120:0x0226, B:122:0x022e, B:125:0x0235, B:51:0x00d8, B:53:0x00de, B:36:0x00a9, B:42:0x00c0), top: B:128:0x0043 }] */
        /* JADX WARN: Code duplicated, block: B:75:0x0133 A[Catch: JSONException -> 0x023f, TryCatch #0 {JSONException -> 0x023f, blocks: (B:17:0x0043, B:21:0x0063, B:40:0x00b5, B:24:0x006c, B:26:0x0074, B:28:0x007e, B:31:0x0086, B:33:0x00a0, B:44:0x00c6, B:47:0x00ce, B:58:0x00ea, B:60:0x00f0, B:62:0x00fb, B:66:0x0106, B:68:0x010e, B:71:0x011a, B:73:0x012b, B:75:0x0133, B:77:0x0146, B:79:0x014e, B:82:0x0156, B:84:0x0164, B:87:0x016c, B:89:0x0177, B:91:0x017f, B:95:0x018f, B:94:0x018b, B:97:0x019a, B:99:0x01a2, B:101:0x01ad, B:103:0x01b5, B:105:0x01c7, B:107:0x01cf, B:110:0x01dc, B:112:0x01e7, B:114:0x01ef, B:116:0x020c, B:118:0x0212, B:120:0x0226, B:122:0x022e, B:125:0x0235, B:51:0x00d8, B:53:0x00de, B:36:0x00a9, B:42:0x00c0), top: B:128:0x0043 }] */
        /* JADX WARN: Code duplicated, block: B:77:0x0146 A[Catch: JSONException -> 0x023f, TryCatch #0 {JSONException -> 0x023f, blocks: (B:17:0x0043, B:21:0x0063, B:40:0x00b5, B:24:0x006c, B:26:0x0074, B:28:0x007e, B:31:0x0086, B:33:0x00a0, B:44:0x00c6, B:47:0x00ce, B:58:0x00ea, B:60:0x00f0, B:62:0x00fb, B:66:0x0106, B:68:0x010e, B:71:0x011a, B:73:0x012b, B:75:0x0133, B:77:0x0146, B:79:0x014e, B:82:0x0156, B:84:0x0164, B:87:0x016c, B:89:0x0177, B:91:0x017f, B:95:0x018f, B:94:0x018b, B:97:0x019a, B:99:0x01a2, B:101:0x01ad, B:103:0x01b5, B:105:0x01c7, B:107:0x01cf, B:110:0x01dc, B:112:0x01e7, B:114:0x01ef, B:116:0x020c, B:118:0x0212, B:120:0x0226, B:122:0x022e, B:125:0x0235, B:51:0x00d8, B:53:0x00de, B:36:0x00a9, B:42:0x00c0), top: B:128:0x0043 }] */
        /* JADX WARN: Code duplicated, block: B:79:0x014e A[Catch: JSONException -> 0x023f, TryCatch #0 {JSONException -> 0x023f, blocks: (B:17:0x0043, B:21:0x0063, B:40:0x00b5, B:24:0x006c, B:26:0x0074, B:28:0x007e, B:31:0x0086, B:33:0x00a0, B:44:0x00c6, B:47:0x00ce, B:58:0x00ea, B:60:0x00f0, B:62:0x00fb, B:66:0x0106, B:68:0x010e, B:71:0x011a, B:73:0x012b, B:75:0x0133, B:77:0x0146, B:79:0x014e, B:82:0x0156, B:84:0x0164, B:87:0x016c, B:89:0x0177, B:91:0x017f, B:95:0x018f, B:94:0x018b, B:97:0x019a, B:99:0x01a2, B:101:0x01ad, B:103:0x01b5, B:105:0x01c7, B:107:0x01cf, B:110:0x01dc, B:112:0x01e7, B:114:0x01ef, B:116:0x020c, B:118:0x0212, B:120:0x0226, B:122:0x022e, B:125:0x0235, B:51:0x00d8, B:53:0x00de, B:36:0x00a9, B:42:0x00c0), top: B:128:0x0043 }] */
        /* JADX WARN: Code duplicated, block: B:84:0x0164 A[Catch: JSONException -> 0x023f, TryCatch #0 {JSONException -> 0x023f, blocks: (B:17:0x0043, B:21:0x0063, B:40:0x00b5, B:24:0x006c, B:26:0x0074, B:28:0x007e, B:31:0x0086, B:33:0x00a0, B:44:0x00c6, B:47:0x00ce, B:58:0x00ea, B:60:0x00f0, B:62:0x00fb, B:66:0x0106, B:68:0x010e, B:71:0x011a, B:73:0x012b, B:75:0x0133, B:77:0x0146, B:79:0x014e, B:82:0x0156, B:84:0x0164, B:87:0x016c, B:89:0x0177, B:91:0x017f, B:95:0x018f, B:94:0x018b, B:97:0x019a, B:99:0x01a2, B:101:0x01ad, B:103:0x01b5, B:105:0x01c7, B:107:0x01cf, B:110:0x01dc, B:112:0x01e7, B:114:0x01ef, B:116:0x020c, B:118:0x0212, B:120:0x0226, B:122:0x022e, B:125:0x0235, B:51:0x00d8, B:53:0x00de, B:36:0x00a9, B:42:0x00c0), top: B:128:0x0043 }] */
        /* JADX WARN: Code duplicated, block: B:89:0x0177 A[Catch: JSONException -> 0x023f, TryCatch #0 {JSONException -> 0x023f, blocks: (B:17:0x0043, B:21:0x0063, B:40:0x00b5, B:24:0x006c, B:26:0x0074, B:28:0x007e, B:31:0x0086, B:33:0x00a0, B:44:0x00c6, B:47:0x00ce, B:58:0x00ea, B:60:0x00f0, B:62:0x00fb, B:66:0x0106, B:68:0x010e, B:71:0x011a, B:73:0x012b, B:75:0x0133, B:77:0x0146, B:79:0x014e, B:82:0x0156, B:84:0x0164, B:87:0x016c, B:89:0x0177, B:91:0x017f, B:95:0x018f, B:94:0x018b, B:97:0x019a, B:99:0x01a2, B:101:0x01ad, B:103:0x01b5, B:105:0x01c7, B:107:0x01cf, B:110:0x01dc, B:112:0x01e7, B:114:0x01ef, B:116:0x020c, B:118:0x0212, B:120:0x0226, B:122:0x022e, B:125:0x0235, B:51:0x00d8, B:53:0x00de, B:36:0x00a9, B:42:0x00c0), top: B:128:0x0043 }] */
        /* JADX WARN: Code duplicated, block: B:91:0x017f A[Catch: JSONException -> 0x023f, TryCatch #0 {JSONException -> 0x023f, blocks: (B:17:0x0043, B:21:0x0063, B:40:0x00b5, B:24:0x006c, B:26:0x0074, B:28:0x007e, B:31:0x0086, B:33:0x00a0, B:44:0x00c6, B:47:0x00ce, B:58:0x00ea, B:60:0x00f0, B:62:0x00fb, B:66:0x0106, B:68:0x010e, B:71:0x011a, B:73:0x012b, B:75:0x0133, B:77:0x0146, B:79:0x014e, B:82:0x0156, B:84:0x0164, B:87:0x016c, B:89:0x0177, B:91:0x017f, B:95:0x018f, B:94:0x018b, B:97:0x019a, B:99:0x01a2, B:101:0x01ad, B:103:0x01b5, B:105:0x01c7, B:107:0x01cf, B:110:0x01dc, B:112:0x01e7, B:114:0x01ef, B:116:0x020c, B:118:0x0212, B:120:0x0226, B:122:0x022e, B:125:0x0235, B:51:0x00d8, B:53:0x00de, B:36:0x00a9, B:42:0x00c0), top: B:128:0x0043 }] */
        /* JADX WARN: Code duplicated, block: B:93:0x0189  */
        /* JADX WARN: Code duplicated, block: B:94:0x018b A[Catch: JSONException -> 0x023f, TryCatch #0 {JSONException -> 0x023f, blocks: (B:17:0x0043, B:21:0x0063, B:40:0x00b5, B:24:0x006c, B:26:0x0074, B:28:0x007e, B:31:0x0086, B:33:0x00a0, B:44:0x00c6, B:47:0x00ce, B:58:0x00ea, B:60:0x00f0, B:62:0x00fb, B:66:0x0106, B:68:0x010e, B:71:0x011a, B:73:0x012b, B:75:0x0133, B:77:0x0146, B:79:0x014e, B:82:0x0156, B:84:0x0164, B:87:0x016c, B:89:0x0177, B:91:0x017f, B:95:0x018f, B:94:0x018b, B:97:0x019a, B:99:0x01a2, B:101:0x01ad, B:103:0x01b5, B:105:0x01c7, B:107:0x01cf, B:110:0x01dc, B:112:0x01e7, B:114:0x01ef, B:116:0x020c, B:118:0x0212, B:120:0x0226, B:122:0x022e, B:125:0x0235, B:51:0x00d8, B:53:0x00de, B:36:0x00a9, B:42:0x00c0), top: B:128:0x0043 }] */
        /* JADX WARN: Code duplicated, block: B:97:0x019a A[Catch: JSONException -> 0x023f, TryCatch #0 {JSONException -> 0x023f, blocks: (B:17:0x0043, B:21:0x0063, B:40:0x00b5, B:24:0x006c, B:26:0x0074, B:28:0x007e, B:31:0x0086, B:33:0x00a0, B:44:0x00c6, B:47:0x00ce, B:58:0x00ea, B:60:0x00f0, B:62:0x00fb, B:66:0x0106, B:68:0x010e, B:71:0x011a, B:73:0x012b, B:75:0x0133, B:77:0x0146, B:79:0x014e, B:82:0x0156, B:84:0x0164, B:87:0x016c, B:89:0x0177, B:91:0x017f, B:95:0x018f, B:94:0x018b, B:97:0x019a, B:99:0x01a2, B:101:0x01ad, B:103:0x01b5, B:105:0x01c7, B:107:0x01cf, B:110:0x01dc, B:112:0x01e7, B:114:0x01ef, B:116:0x020c, B:118:0x0212, B:120:0x0226, B:122:0x022e, B:125:0x0235, B:51:0x00d8, B:53:0x00de, B:36:0x00a9, B:42:0x00c0), top: B:128:0x0043 }] */
        /* JADX WARN: Code duplicated, block: B:99:0x01a2 A[Catch: JSONException -> 0x023f, TryCatch #0 {JSONException -> 0x023f, blocks: (B:17:0x0043, B:21:0x0063, B:40:0x00b5, B:24:0x006c, B:26:0x0074, B:28:0x007e, B:31:0x0086, B:33:0x00a0, B:44:0x00c6, B:47:0x00ce, B:58:0x00ea, B:60:0x00f0, B:62:0x00fb, B:66:0x0106, B:68:0x010e, B:71:0x011a, B:73:0x012b, B:75:0x0133, B:77:0x0146, B:79:0x014e, B:82:0x0156, B:84:0x0164, B:87:0x016c, B:89:0x0177, B:91:0x017f, B:95:0x018f, B:94:0x018b, B:97:0x019a, B:99:0x01a2, B:101:0x01ad, B:103:0x01b5, B:105:0x01c7, B:107:0x01cf, B:110:0x01dc, B:112:0x01e7, B:114:0x01ef, B:116:0x020c, B:118:0x0212, B:120:0x0226, B:122:0x022e, B:125:0x0235, B:51:0x00d8, B:53:0x00de, B:36:0x00a9, B:42:0x00c0), top: B:128:0x0043 }] */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x00af, code lost:
        
            if (r15.equals("requestPassword") != false) goto L38;
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @android.webkit.JavascriptInterface
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void send(final java.lang.String r14, final java.lang.String r15) {
            /*
                Method dump skipped, instruction units count: 640
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: mark.via.browser.d.t.send(java.lang.String, java.lang.String):void");
        }
    }

    public static /* synthetic */ boolean A3(d dVar, String[] strArr, View view, int i2, long j2) {
        ab2.a(dVar.F(), strArr[i2]);
        return true;
    }

    public static /* synthetic */ void A4(d dVar, String str, String str2, Bundle bundle) {
        dVar.getClass();
        int i2 = bundle.getInt("changed", 0);
        if ((i2 & 2) != 0) {
            dVar.p9(true, i2);
        } else if ((i2 & 1) != 0) {
            dVar.o0.s1(str);
        }
        dVar.I0().x("result");
    }

    public static /* synthetic */ void B3(final d dVar, View view, com.tuyafeng.support.dialog.a.d dVar2) {
        dVar.getClass();
        if (e00.e(dVar2.c, 1)) {
            return;
        }
        m5 m5VarU = dVar.p0.u();
        boolean zP = m5VarU.p();
        boolean z = dVar2.b;
        if (zP != z) {
            m5VarU.H(z);
            dVar.p0.N1(m5VarU);
        }
        ((ax1) dVar.o0.L1(t11.n(dVar2.c[0]), dVar2.b).N(ji2.b(dVar.Y0(), Lifecycle.Event.ON_DESTROY))).a(new l20() { // from class: el
            @Override // defpackage.l20
            public final void accept(Object obj) {
                d.e4(this.c, (Boolean) obj);
            }
        }, new qx2());
    }

    public static /* synthetic */ void B4(d dVar, int i2, View view, int i3, long j2) {
        int i4;
        if (i3 == i2) {
            dVar.getClass();
            return;
        }
        dVar.p0.L0(i3 + 1);
        int iE0 = dVar.p0.e0();
        if (iE0 == 2) {
            i4 = 10;
        } else if (iE0 != 3) {
            i4 = iE0 != 4 ? 2 : 0;
        } else {
            i4 = 1;
        }
        x93.i(dVar.F(), i4);
        ab2.s(dVar.F(), dVar.V0(dc2.v7, dVar.U0(dc2.N9), e00.c(dVar.F(), db2.f, i3)), mb2.H1);
    }

    public static /* synthetic */ wi C3(String str, String str2) {
        wi wiVarA = sg1.d().a(str);
        if (wiVarA != null) {
            return wiVarA;
        }
        wi wiVar = new wi();
        wiVar.n(str);
        wiVar.l(str2);
        return wiVar;
    }

    public static /* synthetic */ void C4(d dVar, List list, View view, com.tuyafeng.support.dialog.a.d dVar2) {
        int iF = dVar.f() + 1;
        int size = list.size();
        int i2 = 0;
        while (i2 < size) {
            dVar.o0.d1((String) list.get(i2), i2 == size + (-1), iF);
            i2++;
            iF++;
        }
    }

    public static /* synthetic */ void D3(d dVar, Activity activity) {
        dVar.getClass();
        int iB = uu.B(activity);
        he3.a("on network changed, current: %d", Integer.valueOf(iB));
        dVar.O0.G(iB);
        boolean z = 2 != iB;
        if (z != dVar.p0.f2().x()) {
            dVar.p0.f2().W(z);
            dVar.o0.h1();
        }
    }

    public static /* synthetic */ void E3(d dVar, f5 f5Var, String str, String str2) {
        if (dVar.G() == null) {
            return;
        }
        vp3.g(f5Var, dl3.a.j(dVar.Q0.n(), str, str2));
    }

    public static /* synthetic */ void E4(d dVar, String str, Bundle bundle) {
        dVar.getClass();
        String string = bundle.getString("input", null);
        if (!TextUtils.isEmpty(string)) {
            if (bundle.getInt("input_action", 0) == 2) {
                dVar.S8(bundle.getString("input_query", string), bundle.getInt("input_engine"));
            } else if (string.startsWith("VIA-SWITCH-TAB:")) {
                try {
                    int i2 = Integer.parseInt(string.substring(15));
                    qt qtVar = dVar.o0;
                    qtVar.V1(qtVar.C0(i2));
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            } else {
                dVar.R8(string);
            }
        }
        dVar.I0().x("input");
    }

    private void E7() {
        RelativeLayout relativeLayout = this.q0.c;
        this.B0 = relativeLayout;
        this.j1.o(relativeLayout);
        Window window = f0().getWindow();
        if (window != null) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 29) {
                window.setNavigationBarContrastEnforced(false);
            }
            window.setStatusBarColor(0);
            window.setNavigationBarColor(0);
            if (i2 >= 28) {
                window.setNavigationBarDividerColor(0);
            }
        }
        this.q0.n.setOnClickListener(this.D1);
        nq nqVar = this.q0;
        this.A0 = nqVar.p;
        this.y0 = nqVar.q;
        this.s0 = nqVar.e;
        this.t0 = nqVar.m;
        C7();
        D7();
    }

    public static /* synthetic */ boolean F3(final d dVar, final String str, final Intent intent, View view) {
        com.tuyafeng.support.dialog.a.m(dVar.F()).k0(dc2.c9).P(str).d0(dc2.a9, new com.tuyafeng.support.dialog.a.c() { // from class: kl
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view2, a.d dVar2) {
                this.a.A9(intent);
            }
        }).V(dc2.U0, null).Z(dc2.z2, new View.OnClickListener() { // from class: ll
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ab2.a(this.a.F(), str);
            }
        }).m0();
        return true;
    }

    public static /* synthetic */ void F4(d dVar, View view) {
        String strI7 = dVar.i7();
        if (strI7 == null || strI7.isEmpty()) {
            return;
        }
        rh1.k(dVar.F(), strI7);
    }

    public static /* synthetic */ void H3(xo2 xo2Var, String str) {
        if ("null".equals(str)) {
            return;
        }
        if (str.length() >= 2) {
            str = str.substring(1, str.length() - 1).replace("\\\"", "\"");
        }
        xo2Var.n3(str);
    }

    public static /* synthetic */ String I3(d dVar, String str) {
        wd1 wd1Var = dVar.P0;
        if (wd1Var == null) {
            return null;
        }
        return wd1Var.K(str);
    }

    public static /* synthetic */ void J4(d dVar, String str, View view, com.tuyafeng.support.dialog.a.d dVar2) {
        dVar.getClass();
        pg2 pg2Var = pg2.a;
        final fe1 fe1VarA = pg2Var.a(str, dVar.g7(), pg2Var.b(dVar2.a[0]), dVar2.c[0], ro1.g());
        if (fe1VarA == null) {
            return;
        }
        l7.b(new Runnable() { // from class: ml
            @Override // java.lang.Runnable
            public final void run() {
                fe1VarA.a();
            }
        });
        ab2.o(dVar.F(), dc2.kb);
    }

    public static /* synthetic */ void K4(d dVar) {
        boolean zE1 = dVar.p0.E1();
        boolean z = !zE1;
        dVar.p0.c(z);
        dVar.Z8(z);
        ab2.s(dVar.F(), dVar.V0(!zE1 ? dc2.i7 : dc2.h7, dVar.U0(dc2.P5)), !zE1 ? mb2.w0 : mb2.b0);
    }

    public static /* synthetic */ void L3(d dVar, int i2) {
        if (i2 < 0) {
            dVar.getClass();
        } else if (i2 < dVar.i()) {
            dVar.Q6((d5) dVar.c().get(i2));
        }
    }

    public static /* synthetic */ void M3(d dVar, FragmentManager fragmentManager, String str, Bundle bundle) {
        dVar.getClass();
        int i2 = bundle.getInt("id", 0);
        int i3 = bundle.getInt("flags", 0);
        if (i2 != 0) {
            if ((i3 & 2) != 0) {
                dVar.a8(i2, i3);
            } else if ((i3 & 1) != 0) {
                dVar.Z7(i2, i3);
            }
        }
        fragmentManager.x("menu_result");
    }

    public static /* synthetic */ String M4(d dVar, String str, String str2) {
        if (str != null) {
            xc1 xc1VarF7 = dVar.f7(str);
            if (xc1VarF7 == null) {
                return null;
            }
            return xc1VarF7.g();
        }
        dVar.getClass();
        wi wiVarU = sg1.d().u(str2);
        if (wiVarU == null) {
            return null;
        }
        return wiVarU.g();
    }

    public static /* synthetic */ void N4(d dVar, String[] strArr, View view, int i2, long j2) {
        dVar.getClass();
        dVar.A6(strArr[i2], dVar.g7());
    }

    public static /* synthetic */ void O3(d dVar) {
        dVar.v0.setAlpha(0.0f);
        dVar.v0.setVisibility(0);
    }

    public static /* synthetic */ void O4(d dVar, Boolean bool) {
        a03 a03Var = dVar.I0;
        dVar.I0 = null;
        if (a03Var != null) {
            a03Var.a(bool);
        }
    }

    public static /* synthetic */ void Q2(WeakReference weakReference, Integer num) {
        uq uqVar = (uq) weakReference.get();
        if (uqVar == null || !uqVar.d1()) {
            return;
        }
        uqVar.v3(num.intValue());
    }

    public static /* synthetic */ void Q4(d dVar, List list, View view, com.tuyafeng.support.dialog.a.d dVar2) {
        int iF = dVar.f() + 1;
        int size = list.size();
        int i2 = 0;
        while (i2 < size) {
            dVar.o0.d1((String) list.get(i2), i2 == size + (-1), iF);
            i2++;
            iF++;
        }
    }

    public static /* synthetic */ void R2(d dVar) {
        dVar.getClass();
        zq2.f(sg1.f(), dVar.Q0.b());
    }

    public static /* synthetic */ zw R3(d dVar, boolean z, String str, String str2, int i2, int i3) {
        Bitmap bitmapC;
        dVar.getClass();
        if (z) {
            bitmapC = BitmapFactory.decodeFile(str);
        } else {
            bitmapC = xc.c(str2, i2, i3);
            he3.a("using file does not exists, load from original picture", new Object[0]);
        }
        if (bitmapC == null) {
            return null;
        }
        return new zw(dVar.O0(), bitmapC);
    }

    public static /* synthetic */ void R4(d dVar, String str, Bundle bundle) {
        dVar.o0.u1();
        dVar.u0().x(str);
    }

    public static /* synthetic */ List S2(d dVar) {
        int[] iArrP = f53.p(f53.m(dVar.p0.x()), ',');
        int iC1 = dVar.p0.C1();
        List listE = hs2.e(dVar.F());
        for (int size = listE.size() - 1; size >= 0; size--) {
            int iD = ((rw2) listE.get(size)).d();
            if (iC1 != iD && y6.b(iArrP, iD)) {
                listE.remove(size);
            }
        }
        return listE;
    }

    public static /* synthetic */ void S4(d dVar, boolean z, int i2, DialogInterface dialogInterface) {
        if (z) {
            dVar.v8(i2 | 4);
        } else {
            dVar.getClass();
        }
    }

    public static /* synthetic */ void T2(final d dVar, zw zwVar) {
        dVar.getClass();
        he3.a("init home view done", new Object[0]);
        dVar.q0.setWindowBackgroundImage(zwVar);
        dVar.s0.post(new Runnable() { // from class: ao
            @Override // java.lang.Runnable
            public final void run() {
                this.c.I9();
            }
        });
    }

    public static /* synthetic */ void T4(final d dVar, String str, String str2, int i2, int i3, int i4, List list, final xc1 xc1Var, String str3, String str4, f5 f5Var, String str5, View view, int i5, long j2) {
        dVar.getClass();
        int i6 = (int) j2;
        if (i6 == 0 || i6 == 1) {
            dVar.o0.e1(str, i6 == 1);
            return;
        }
        if (i6 == 2) {
            dVar.o0.g1(str2, true);
            return;
        }
        if (i6 == 3) {
            Context contextF = dVar.F();
            if (i2 == 6) {
                str = str.substring(str.indexOf("://") + 3);
            }
            ab2.a(contextF, str);
            return;
        }
        if (i6 == 6) {
            dVar.S0.C(str2);
            return;
        }
        if (i6 == 7) {
            dVar.S0.G(str2, i3, i4, list);
            return;
        }
        if (i6 == 8) {
            dVar.T6();
            return;
        }
        if (i6 == 14) {
            dVar.l9(wt0.I3(xc1Var.c()));
            return;
        }
        if (i6 == 15) {
            mj0.d(dVar.F(), i3, i4, xc1Var.e(), new Runnable() { // from class: pl
                @Override // java.lang.Runnable
                public final void run() {
                    d.j3(this.c, xc1Var);
                }
            });
            return;
        }
        if (i6 == 29) {
            if (str4 != null) {
                ab2.b(dVar.F(), str4.trim(), dc2.D2);
                return;
            }
            return;
        }
        switch (i6) {
            case 19:
                dVar.A6(str, dVar.h7(str));
                break;
            case 20:
                dVar.O0.K(new fl0.b().j(str).k(dVar.p0.B1()).c("attachment").d(-1L).b());
                break;
            case 21:
                ab2.g(dVar.F(), dc2.k1, dc2.b2, new com.tuyafeng.support.dialog.a.c() { // from class: ql
                    @Override // com.tuyafeng.support.dialog.a.c
                    public final void a(View view2, a.d dVar2) {
                        this.a.o0.s0();
                    }
                });
                break;
            case 22:
                StringBuilder sb = new StringBuilder();
                String strH7 = dVar.h7(str3);
                if (strH7 != null && !strH7.isEmpty()) {
                    sb.append(dVar.U0(dc2.U9));
                    sb.append("\n");
                    sb.append(strH7);
                }
                if (str3 != null && !str3.isEmpty()) {
                    if (sb.length() > 0) {
                        sb.append("\n\n");
                    }
                    sb.append(dVar.U0(dc2.V9));
                    sb.append("\n");
                    sb.append(str3);
                }
                if (str != null && !str.isEmpty()) {
                    if (sb.length() > 0) {
                        sb.append("\n\n");
                    }
                    sb.append(dVar.U0(dc2.T9));
                    sb.append("\n");
                    sb.append(str);
                }
                ab2.l(dVar.F(), dc2.S9, sb.toString());
                break;
            case 23:
                dVar.N7();
                break;
            case 24:
            case 25:
                qt qtVar = dVar.o0;
                if (i6 == 24) {
                    qtVar.i0(str);
                } else {
                    qtVar.x1(str);
                }
                ab2.s(dVar.F(), dVar.V0(i6 == 24 ? dc2.Mb : dc2.Nb, sj3.a.g(str)), i6 == 24 ? mb2.z : mb2.j2);
                break;
            case 26:
            case 27:
                qt qtVar2 = dVar.o0;
                if (i6 == 26) {
                    qtVar2.j0(str);
                } else {
                    qtVar2.y1(str);
                }
                ab2.s(dVar.F(), dVar.V0(i6 == 26 ? dc2.Mb : dc2.Nb, str.substring(str.indexOf("://") + 3)), i6 == 26 ? mb2.A : mb2.k2);
                break;
            default:
                switch (i6) {
                    case 31:
                        rh1.k(dVar.F(), str);
                        break;
                    case 32:
                        dVar.o8();
                        break;
                    case 33:
                        dVar.S0.H(str2);
                        break;
                    case 34:
                        dVar.S0.E(str2);
                        break;
                    case 35:
                        if (dVar.G() == f5Var && TextUtils.equals(str3, dVar.i7())) {
                            dVar.g1.B(dVar.G(), i3, i4, dVar.f1);
                            break;
                        }
                        break;
                    case 36:
                        dVar.M7(i3, i4, str5, str2, str4, true);
                        break;
                    case 37:
                        FragmentUtils.i(dVar, or0.class);
                        break;
                    case 38:
                        dVar.P6(str2);
                        break;
                    case 39:
                        dVar.S0.w(str2);
                        break;
                }
                break;
        }
    }

    public static /* synthetic */ void U4(d dVar, List list, int i2, xt1 xt1Var, o03 o03Var, String str, boolean z, String str2, String[] strArr, View view, int i3, long j2) {
        dVar.getClass();
        rw2 rw2Var = (rw2) list.get(i3);
        if (rw2Var.d() == i2) {
            return;
        }
        if (xt1Var != null) {
            xt1Var.a0(rw2Var.d());
            if (xt1Var.r()) {
                o03Var.b(str);
            } else {
                o03Var.e(str, xt1Var);
            }
        } else {
            r82 r82Var = dVar.p0;
            if (z) {
                r82Var.w2(rw2Var.d());
            } else {
                r82Var.D(rw2Var.d());
            }
        }
        dVar.o0.i1(true);
        if (!to3.k(dVar.F(), str2)) {
            String strG = sj3.a.g(str2);
            if (!TextUtils.isEmpty(strG) && !"pan.baidu.com".equalsIgnoreCase(strG) && !"yun.baidu.com".equalsIgnoreCase(strG) && !"eyun.baidu.com".equalsIgnoreCase(strG)) {
                dVar.G8();
            }
        }
        ab2.s(dVar.F(), dVar.V0(dc2.v7, dVar.U0(dc2.w), strArr[i3]), mb2.n2);
        dVar.r7();
    }

    public static /* synthetic */ void V4(d dVar, String str, String str2, View view, int i2, long j2) {
        dVar.getClass();
        dVar.o0.e1(j2 == 1 ? rf3.a.a(str, str2) : rf3.a.c(str, str2), true);
    }

    public static /* synthetic */ void Y2(d dVar, String str, Bundle bundle) {
        dVar.getClass();
        List<ni3> listA = oi3.a(bundle);
        if (listA != null && !listA.isEmpty()) {
            for (ni3 ni3Var : listA) {
                int iB = ni3Var.b();
                if (iB == 1) {
                    dVar.o0.f1(ni3Var.a(), true);
                } else if (iB == 2) {
                    dVar.o0.f1(ni3Var.a(), false);
                } else if (iB != 3) {
                    dVar.R8(ni3Var.a());
                } else {
                    dVar.h(new lv(ni3Var.a()), dVar.o0.O0(), false);
                }
            }
        }
        dVar.I0().x("result");
    }

    public static /* synthetic */ boolean Y3(d dVar, View view, DragEvent dragEvent) {
        dVar.getClass();
        int action = dragEvent.getAction();
        if (action == 3) {
            nm3.c(view).a(1.0f).d(180L).f();
            return dVar.m7(dragEvent.getClipData());
        }
        if (action != 4) {
            if (action == 5) {
                nm3.c(view).a(0.3f).d(100L).f();
                return true;
            }
            if (action != 6) {
                return true;
            }
        }
        nm3.c(view).a(1.0f).d(100L).f();
        return true;
    }

    public static /* synthetic */ void Y4(d dVar, List list) {
        dVar.getClass();
        int size = list.size();
        ut utVar = dVar.D0;
        if (size <= 1) {
            if (utVar != null) {
                dVar.e9(false);
                return;
            }
            return;
        }
        if (utVar == null) {
            dVar.A7();
        }
        if (dVar.D0 != null) {
            Collections.sort(list, new wr2(dVar.p0.y1()));
            dVar.D0.l(list, null);
            dVar.K9(dVar.i7());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y8(int i2, int i3, boolean z) {
        u21 u21Var = (u21) u0().n0(u21.v0);
        if (u21Var == null) {
            return;
        }
        u21Var.e3(i2, i3, z);
    }

    public static /* synthetic */ void Z3(d dVar, wi wiVar) {
        dVar.getClass();
        if (wiVar.c() != null) {
            dVar.g9(ap0.m3(wiVar.c()));
        } else {
            dVar.g9(ap0.o3(wiVar.g(), wiVar.e()));
        }
    }

    private void Z6() {
        nm3.e0(this.B0, new ty1() { // from class: jn
            @Override // defpackage.ty1
            public final eq3 a(View view, eq3 eq3Var) {
                return d.r4(this.a, view, eq3Var);
            }
        });
    }

    public static /* synthetic */ f12 a4(String str, String str2) {
        cj cjVarD = sg1.d();
        ni niVarD = cjVarD.d(str);
        if (niVarD == null) {
            niVarD = cjVarD.h(str2);
        }
        return f12.f(niVarD);
    }

    public static /* synthetic */ void b3(d dVar, f12 f12Var) {
        dVar.getClass();
        dVar.i8(f12Var.d() ? ((ni) f12Var.b()).b() : null);
    }

    public static /* synthetic */ void c3(d dVar, FragmentManager fragmentManager, Fragment fragment) {
        if (fragment instanceof fb3) {
            dVar.d8((fb3) fragment);
            return;
        }
        if (fragment instanceof u21) {
            dVar.R7((u21) fragment);
            return;
        }
        if (fragment instanceof nl0) {
            ((nl0) fragment).q3(dVar.O0);
            return;
        }
        if (fragment instanceof xo2) {
            dVar.b8((xo2) fragment);
            return;
        }
        if (fragment instanceof pq1) {
            dVar.Y7((pq1) fragment);
            return;
        }
        if (fragment instanceof w03) {
            dVar.c8((w03) fragment);
        } else if (fragment instanceof uq) {
            dVar.P7((uq) fragment);
        } else {
            dVar.getClass();
        }
    }

    public static /* synthetic */ void c4(d dVar, String str, Bundle bundle) {
        dVar.u0().x("menu_result");
        if (bundle.getInt("action", 0) != 0) {
            FragmentUtils.i(dVar, p60.class);
        }
    }

    public static /* synthetic */ void d3(d dVar, String str, Bundle bundle) {
        dVar.getClass();
        if (bundle.getString("id") != null) {
            dVar.o0.u1();
        }
        dVar.I0().x("bookmarkDialogResult2");
    }

    public static /* synthetic */ void e3(d dVar, FragmentManager fragmentManager, int i2, String str, Bundle bundle) {
        dVar.getClass();
        fragmentManager.x(str);
        vp3.g(dVar.L0.r(i2), "window.dispatchEvent(new CustomEvent(" + JSONObject.quote(ng0.b) + ",{detail:" + bundle.getString(str) + "}));");
    }

    public static /* synthetic */ void e4(final d dVar, Boolean bool) {
        dVar.getClass();
        if (bool.booleanValue()) {
            ab2.q(dVar.f0(), dc2.Yb, mb2.I1, dc2.Xf, new View.OnClickListener() { // from class: ol
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.s8();
                }
            });
        }
    }

    public static /* synthetic */ void f3(final d dVar) {
        final f51 f51VarP0 = dVar.p0();
        if (f51VarP0 == null) {
            return;
        }
        f51VarP0.runOnUiThread(new Runnable() { // from class: ro
            @Override // java.lang.Runnable
            public final void run() {
                d.D3(this.c, f51VarP0);
            }
        });
    }

    public static /* synthetic */ void f4(d dVar) {
        dVar.t1 = false;
        if (nm3.F(dVar.B0)) {
            nm3.V(dVar.B0);
        }
    }

    public static /* synthetic */ void g3(d dVar, f5 f5Var, String str) {
        if (f5Var == dVar.G() && TextUtils.equals(f5Var.getUrl(), str)) {
            f5Var.reload();
        }
    }

    public static /* synthetic */ void g4(d dVar, boolean z) {
        if (dVar.d1()) {
            dVar.F9();
            if (!dVar.o1) {
                dVar.o0.O1(z);
                return;
            }
            Intent intent = dVar.f0().getIntent();
            if (intent != null) {
                dVar.o0.n1(intent);
            }
        }
    }

    public static /* synthetic */ void i3(d dVar, com.tuyafeng.support.dialog.a aVar, View view, int i2, aa3 aa3Var) {
        dVar.getClass();
        aVar.p();
        String strD = aa3Var.d();
        dVar.o0.C1(new String[]{strD}, strD);
    }

    public static /* synthetic */ void i4(d dVar, f5 f5Var, String str, String str2) {
        if (f5Var == dVar.G() && TextUtils.equals(str, f5Var.getUrl()) && !"true".equals(str2)) {
            dVar.o0.X1();
        }
    }

    public static /* synthetic */ void j3(d dVar, xc1 xc1Var) {
        dVar.getClass();
        sg1.f().c(xc1Var.c());
        xh3.e().m(true);
        dVar.o0.u1();
    }

    public static /* synthetic */ void k4(d dVar, View view, com.tuyafeng.support.dialog.a.d dVar2) {
        dVar.getClass();
        if (dVar2.b) {
            m5 m5VarU = dVar.p0.u();
            m5VarU.C(false);
            dVar.p0.N1(m5VarU);
        }
        dVar.f0().finish();
    }

    public static /* synthetic */ void l4(d dVar, f5 f5Var, String str, String str2, String str3) {
        if (f5Var == dVar.G() && TextUtils.equals(str, f5Var.getUrl()) && !sj3.a.q(str3)) {
            gl1 gl1Var = gl1.a;
            if (gl1Var.d(str3) == null) {
                if (str2 != null || gl1Var.a(str3) == null) {
                    dVar.L7(str3);
                }
            }
        }
    }

    public static /* synthetic */ void m3(d dVar, int i2, String[] strArr, View view, int i3, long j2) {
        if (i3 == i2) {
            dVar.getClass();
            return;
        }
        so3 so3VarF2 = dVar.p0.f2();
        if (i3 == 0) {
            so3VarF2.Q(false);
            so3VarF2.P(true);
        } else if (i3 == 1) {
            so3VarF2.Q(false);
            so3VarF2.P(false);
        } else if (i3 == 2) {
            so3VarF2.Q(true);
            so3VarF2.P(true);
        }
        dVar.p0.T1(so3VarF2);
        dVar.o0.i1(true);
        ab2.s(dVar.F(), strArr[i3], mb2.D0);
    }

    public static /* synthetic */ void m4(f5 f5Var, String str, WebView.WebViewTransport webViewTransport, Message message) {
        f5Var.setTag(ac.d, Boolean.TRUE);
        f5Var.setReferer(str);
        webViewTransport.setWebView(f5Var);
        message.sendToTarget();
    }

    public static /* synthetic */ void n4(d dVar, f12 f12Var) {
        dVar.getClass();
        dVar.i8(f12Var.d() ? ((ni) f12Var.b()).b() : null);
    }

    public static /* synthetic */ void o4(d dVar, Map map, View view, int i2, long j2) {
        dVar.getClass();
        int i3 = (int) j2;
        PendingIntent pendingIntent = (PendingIntent) map.get(Integer.valueOf(i3));
        if (pendingIntent != null) {
            dVar.U8(pendingIntent);
        }
        String strI7 = dVar.i7();
        switch (i3) {
            case 990:
                if (strI7 != null && !strI7.isEmpty()) {
                    rh1.k(dVar.F(), strI7);
                    break;
                }
                break;
            case 992:
                if (strI7 != null && !strI7.isEmpty()) {
                    ab2.a(dVar.F(), strI7);
                    break;
                }
                break;
            case 993:
                dVar.B8(14);
                break;
            case 994:
                dVar.B8(6);
                break;
            case 995:
                if (strI7 != null && !strI7.isEmpty()) {
                    uu.P(dVar.F(), strI7);
                    dVar.f0().finish();
                    break;
                }
                break;
            case 996:
                dVar.B8(15);
                break;
            case 997:
                if (strI7 != null && !strI7.isEmpty()) {
                    dVar.u9(strI7);
                    break;
                }
                break;
            case 998:
                dVar.z8(strI7);
                break;
            case 999:
                dVar.G8();
                break;
        }
    }

    public static /* synthetic */ void q4(d dVar, FragmentManager fragmentManager, String str, Bundle bundle) {
        dVar.getClass();
        fragmentManager.x(str);
        dVar.o0.t1();
    }

    public static /* synthetic */ void r3(d dVar, ValueAnimator valueAnimator) {
        if (dVar.d1()) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            dVar.q0.f(iIntValue, valueAnimator.getAnimatedFraction() != 1.0f);
            dVar.y0.setBackgroundColor(iIntValue);
            ut utVar = dVar.D0;
            if (utVar != null) {
                utVar.setBackgroundColor(iIntValue);
            }
        }
    }

    public static /* synthetic */ eq3 r4(d dVar, View view, eq3 eq3Var) {
        dVar.r0.b(eq3Var);
        int iG = eq3.m.g() | eq3.m.b();
        eq3.b bVar = new eq3.b(eq3Var);
        if (!dVar.r0.h()) {
            iG |= eq3.m.c();
            bVar.e(eq3.m.c(), false);
        }
        fh1 fh1Var = fh1.e;
        eq3 eq3VarA = bVar.b(iG, fh1Var).a();
        t93.v(eq3Var);
        if (!t93.i(eq3Var, view)) {
            dVar.a7(view, eq3Var, true);
            return eq3VarA;
        }
        fh1 fh1VarF = eq3Var.f(eq3.m.b());
        if (fh1Var.equals(fh1VarF)) {
            dVar.a7(view, eq3Var, false);
            return eq3VarA;
        }
        if (!dVar.p0.E1() && dVar.l1) {
            if (Resources.getSystem().getConfiguration().orientation == 2) {
                view.setPadding(fh1VarF.a, 0, fh1VarF.c, 0);
            } else {
                view.setPadding(0, fh1VarF.b, 0, fh1VarF.d);
            }
            dVar.A0.setPadding(0, 0, 0, 0);
            dVar.y0.setPadding(0, 0, 0, 0);
            dVar.w0.setPadding(0, 0, 0, 0);
            return eq3VarA;
        }
        vj0 vj0VarE = eq3Var.e();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (vj0VarE != null && measuredWidth > 0 && measuredHeight > 0) {
            boolean z = Build.VERSION.SDK_INT <= 30 ? dVar.A1 : eq3Var.f(eq3.m.c()).d > 0;
            List<Rect> listA = vj0VarE.a();
            int[] iArr = {0, 0, 0, 0};
            int[] iArr2 = {0, 0, 0, 0};
            int iF = sn3.f(view.getContext(), 16.0f);
            for (Rect rect : listA) {
                if (rect.top <= iF) {
                    int i2 = rect.left;
                    int i3 = iF * 2;
                    int i4 = rect.right;
                    if (i2 < i3) {
                        iArr[0] = Math.max(iArr[0], i4);
                    } else if (i4 >= measuredWidth - i3) {
                        iArr[2] = Math.max(iArr[2], measuredWidth - i2);
                    }
                    iArr[1] = Math.max(iArr[1], rect.bottom);
                } else if (!z && rect.bottom >= measuredHeight - iF) {
                    int i5 = rect.left;
                    int i6 = iF * 2;
                    int i7 = rect.right;
                    if (i5 < i6) {
                        iArr2[0] = Math.max(iArr2[0], i7);
                    } else if (i7 >= measuredWidth - i6) {
                        iArr2[2] = Math.max(iArr2[2], measuredWidth - i5);
                    }
                    iArr2[3] = Math.max(iArr2[3], measuredHeight - rect.top);
                }
            }
            if (!dVar.b1 || dVar.C0 == null || (dVar.W0 != 1 ? iArr2[3] >= (dVar.y0.getMeasuredHeight() / 2) * 3 : iArr[1] >= (dVar.A0.getMeasuredHeight() / 2) * 3)) {
                dVar.A0.setPadding(iArr[0], 0, iArr[2], 0);
                dVar.y0.setPadding(iArr2[0], 0, iArr2[2], 0);
                dVar.w0.setPadding(0, 0, 0, 0);
            } else {
                dVar.A0.setPadding(0, 0, 0, 0);
                dVar.y0.setPadding(0, 0, 0, 0);
                int i8 = dVar.W0;
                ue3 ue3Var = dVar.w0;
                if (i8 == 1) {
                    ue3Var.setPadding(iArr[0], 0, iArr[2], 0);
                } else {
                    ue3Var.setPadding(iArr2[0], 0, iArr2[2], 0);
                }
            }
            view.setPadding(0, 0, 0, 0);
        }
        return eq3VarA;
    }

    public static /* synthetic */ void s3(d dVar, Map map) {
        if (dVar.H1 == null) {
            dVar.I1 = null;
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : dVar.I1) {
            if (s20.g(dVar.F(), str)) {
                arrayList.add(str);
            }
        }
        dVar.H1.a((String[]) arrayList.toArray(new String[0]), false);
        dVar.H1 = null;
        dVar.I1 = null;
    }

    public static /* synthetic */ void t3(final d dVar, String str, String str2, Integer num) {
        dVar.getClass();
        if (num.intValue() != -1 && (!ej0.i("HUAWEI") || dVar.p0.N2() >= 1)) {
            ou0.v3(str, str2).f3(dVar.u0(), null);
            return;
        }
        r82 r82Var = dVar.p0;
        r82Var.Z0(r82Var.N2() + 1);
        com.tuyafeng.support.dialog.a.m(dVar.F()).k0(dc2.o).O(dc2.t8).d0(dc2.Mc, new com.tuyafeng.support.dialog.a.c() { // from class: hl
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar2) {
                wy2.g(this.a.F());
            }
        }).V(dc2.U0, null).m0();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003c  */
    public static /* synthetic */ void t4(d dVar, String str, Bundle bundle) {
        d5 d5VarD = dVar.d();
        if (d5VarD != null && bundle.containsKey("qrcode")) {
            String string = bundle.getString("qrcode", "");
            sj3 sj3Var = sj3.a;
            if (sj3Var.v(string)) {
                String strX = sj3Var.x(string, dVar.p0.U0());
                if (sj3Var.u(strX) || sj3Var.m(strX) || sj3Var.l(strX)) {
                    d5VarD.u(strX);
                } else {
                    d5VarD.u(sj3Var.a(string, dVar.U0(dc2.Pa)));
                }
            } else {
                d5VarD.u(sj3Var.a(string, dVar.U0(dc2.Pa)));
            }
        }
        dVar.I0().x("qrcode");
    }

    public static /* synthetic */ void u4(com.tuyafeng.support.dialog.a aVar, List list) {
        if (aVar.t()) {
            aVar.F(list);
        }
    }

    public static /* synthetic */ uh3 v3(d dVar, String str, String str2, String str3, int i2, String str4) {
        dVar.getClass();
        z30.r3(str, new v70(str2, str3, str4), i2).f3(dVar.u0(), null);
        return null;
    }

    public static /* synthetic */ void v4(WeakReference weakReference, Integer num) {
        w03 w03Var = (w03) weakReference.get();
        if (w03Var == null || !w03Var.d1()) {
            return;
        }
        w03Var.h3(num.intValue());
    }

    public static /* synthetic */ void w3(d dVar, String str, String str2, View view) {
        dVar.getClass();
        if (uu.q(str)) {
            ab2.s(dVar.F(), dVar.V0(dc2.t2, str2), mb2.N);
        }
    }

    public static /* synthetic */ void w4(d dVar, DialogInterface dialogInterface) {
        d5 d5VarD = dVar.L0.d();
        if (d5VarD != null) {
            d5VarD.n();
        }
    }

    public static /* synthetic */ void x3(d dVar, View view, com.tuyafeng.support.dialog.a.d dVar2) {
        int i2 = dVar.i();
        if (i2 <= 0) {
            return;
        }
        int[] iArr = new int[i2];
        int i3 = i2 - 1;
        int i4 = 0;
        while (i3 >= 0) {
            iArr[i4] = i3;
            i3--;
            i4++;
        }
        dVar.K6(iArr);
    }

    public static /* synthetic */ void y3(d dVar, ValueAnimator valueAnimator) {
        dVar.getClass();
        dVar.c9(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static /* synthetic */ void y4(d dVar, Fragment fragment, ql1 ql1Var, Lifecycle.Event event) {
        dVar.getClass();
        if (event == Lifecycle.Event.ON_START) {
            dVar.r0.e();
            dVar.q0.setDescendantFocusability(393216);
            dVar.q0.clearFocus();
            dVar.N9((nj3) fragment);
            return;
        }
        if (event == Lifecycle.Event.ON_DESTROY) {
            nq nqVar = dVar.q0;
            if (nqVar != null) {
                nqVar.setDescendantFocusability(262144);
                if (dVar.j1()) {
                    dVar.r0.d();
                }
            }
            if (dVar.D0 != null) {
                dVar.e9(true);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void A1() {
        mark.via.browser.a aVar = this.i1;
        if (aVar != null) {
            aVar.m();
            this.i1 = null;
        }
        this.G0.X();
        this.G0 = null;
        this.H0 = null;
        this.I0 = null;
        this.u0.J();
        this.u0 = null;
        ny0 ny0Var = this.v0;
        if (ny0Var != null) {
            ny0Var.animate().cancel();
            this.v0 = null;
            this.u1 = false;
        }
        M8();
        this.r0.e();
        nm3.e0(this.B0, null);
        this.A0.removeAllViews();
        this.y0.removeAllViews();
        this.W0 = -1;
        this.s0.removeAllViews();
        this.L0.g();
        this.o0.l1();
        super.A1();
    }

    public final void A6(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Intent intentH = rh1.h(str, str2);
        if (q01.q(intentH.getData())) {
            return;
        }
        String strS0 = this.p0.s0();
        if (strS0 == null || strS0.isEmpty()) {
            rh1.j(F(), intentH);
            return;
        }
        intentH.setPackage(strS0);
        if (rh1.j(F(), intentH)) {
            return;
        }
        intentH.setPackage(null);
        rh1.j(F(), intentH);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0064  */
    public final void A7() {
        int i2;
        if (this.D0 != null) {
            return;
        }
        this.D0 = new ut(F());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, sn3.f(F(), 40.0f));
        layoutParams.addRule(2, ub2.E1);
        boolean z = true;
        layoutParams.alignWithParent = true;
        this.D0.setLayoutParams(layoutParams);
        boolean zE = this.p0.e();
        int i3 = this.U0;
        boolean z2 = i3 == 0;
        ka kaVarE2 = this.p0.E2();
        if (zE) {
            z = false;
        } else if (!z2 || !kaVarE2.c()) {
            if (!sn3.y(z2 ? this.p0.Y() : i3)) {
                z = false;
            }
        } else if (!kaVarE2.d()) {
            z = false;
        }
        Context contextF = F();
        int i4 = R.color.white;
        if (zE) {
            i2 = ib2.j;
        } else {
            i2 = z ? ib2.i : R.color.white;
        }
        int iB = s20.b(contextF, i2);
        Context contextF2 = F();
        if (zE) {
            i4 = ib2.g;
        } else if (z) {
            i4 = ib2.f;
        }
        this.D0.k(iB, s20.b(contextF2, i4));
        this.D0.setBackgroundColor(i3);
        this.D0.l(Collections.EMPTY_LIST, null);
        this.D0.setCallback(new b());
    }

    public final void A8(final Message message) {
        final f5 f5VarO;
        if (message == null) {
            return;
        }
        final WebView.WebViewTransport webViewTransport = (WebView.WebViewTransport) message.obj;
        if (webViewTransport == null) {
            message.sendToTarget();
            return;
        }
        final String strI7 = i7();
        this.o0.e1("", true);
        d5 d5VarH0 = this.o0.H0();
        if (d5VarH0 == null || (f5VarO = d5VarH0.o()) == null) {
            message.sendToTarget();
        } else {
            f5VarO.post(new Runnable() { // from class: jl
                @Override // java.lang.Runnable
                public final void run() {
                    d.m4(f5VarO, strI7, webViewTransport, message);
                }
            });
        }
    }

    public final boolean A9(Intent intent) {
        try {
            L2(intent);
            return true;
        } catch (Exception unused) {
            ab2.p(F(), dc2.x9, mb2.r2);
            return false;
        }
    }

    @Override // ac.a
    public boolean B(View view, MotionEvent motionEvent) {
        if (view == null) {
            return false;
        }
        if (this.x1 == null) {
            this.x1 = new GestureTouchEvent(this.q0.r, H6());
        }
        if (this.g1.x(view, motionEvent)) {
            return false;
        }
        this.x1.h(view, motionEvent);
        if (!this.l1) {
            this.N0.onTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void B1() {
        I0().o1(this);
        F().unregisterComponentCallbacks(this);
        super.B1();
    }

    public final boolean B6() {
        d5 d5VarD = this.L0.d();
        if (d5VarD != null) {
            return d5VarD.i() || !to3.m(F(), d5VarD.getUrl());
        }
        return false;
    }

    public final void B7() {
        this.f1 = UUID.randomUUID().toString();
        this.Q0 = kb3.c();
        l7.b(new Runnable() { // from class: to
            @Override // java.lang.Runnable
            public final void run() {
                d.R2(this.c);
            }
        });
    }

    public final void B8(int i2) {
        switch (i2) {
            case 1:
                G8();
                break;
            case 2:
            case 3:
                uu.U(G(), i2 != 2 ? 1 : 0);
                break;
            case 4:
                s9();
                x8();
                break;
            case 5:
                this.o0.f1(null, true);
                break;
            case 6:
                x6();
                break;
            case 7:
            case 8:
                r8(i2 == 7);
                break;
            case 9:
                this.o0.y0();
                break;
            case 10:
            case 11:
                int iI0 = this.o0.I0() + (i2 == 10 ? -1 : 1);
                int i3 = this.L0.i();
                if (i3 > 1) {
                    this.o0.V1((iI0 + i3) % i3);
                }
                r7();
                break;
            case 12:
            case 13:
                if (i2 != 12) {
                    l7();
                } else {
                    k7();
                }
                break;
            case 14:
                if (!r7()) {
                    m9();
                }
                break;
            case 15:
                E9();
                break;
            case 16:
                K8();
                break;
            case 17:
            case 18:
                uu.U(G(), i2 != 17 ? 3 : 2);
                break;
            case 19:
                this.o0.M1();
                break;
            case 20:
                this.o0.g2();
                break;
            case 21:
            case 22:
                W6(i2 == 21);
                break;
            case 23:
                if (!r7()) {
                    y9();
                }
                break;
            case 24:
                F8();
                break;
            case 25:
                this.k1.x();
                break;
            case 26:
                FragmentUtils.i(this, ww2.class);
                break;
            case 27:
                Q6(d());
                break;
            case 28:
                n8();
                break;
            case 29:
                m8();
                break;
            case 30:
                g8();
                break;
        }
    }

    public final void B9() {
        d5 d5VarD = this.L0.d();
        if (r7() || d5VarD == null) {
            return;
        }
        if (d5VarD.p()) {
            d5VarD.r();
        } else {
            w(100);
        }
    }

    @Override // wk3.a
    public void C(String str) {
        int iIndexOf;
        String strF = g43.f(str);
        G9(strF);
        this.z0.s(URLUtil.isHttpsUrl(strF), !this.o0.T1());
        int iB1 = this.p0.b1();
        if (this.b1 && iB1 == 0) {
            iB1 = 2;
        }
        K9(strF);
        pe3 pe3Var = this.L1;
        if (pe3Var != null) {
            pe3Var.setTitle(sj3.a.g(strF));
        }
        if (iB1 == 0 || TextUtils.isEmpty(strF) || to3.k(F(), strF)) {
            return;
        }
        String strE = uu.E(strF);
        if (iB1 == 2) {
            String strG = sj3.a.g(strE);
            if (strG != null && !strG.isEmpty()) {
                strE = strG;
            }
        } else if (URLUtil.isNetworkUrl(strE) && (iIndexOf = (strE = strE.substring(strE.indexOf("://") + 3)).indexOf(47)) == strE.length() - 1) {
            strE = strE.substring(0, iIndexOf);
        }
        this.z0.setTitle(strE);
    }

    public final boolean C6() {
        d5 d5VarD = this.L0.d();
        return (d5VarD != null && d5VarD.m()) || this.o0.S0();
    }

    public final void C7() {
        if (this.w0 == null) {
            ue3 ue3Var = new ue3(this, this.p0, new m20() { // from class: bl
                @Override // defpackage.m20
                public final void accept(Object obj) {
                    this.a.B8(((Integer) obj).intValue());
                }
            });
            this.w0 = ue3Var;
            ue3Var.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            fu fuVar = new fu(F());
            this.x0 = fuVar;
            fuVar.setLayoutParams(new FrameLayout.LayoutParams(-1, s20.d(F(), kb2.b)));
            this.w0.addView(this.x0);
            this.x0.setOnItemClickListener(this.D1);
            this.x0.setOnItemLongClickListener(this.F1);
        }
    }

    public final void C8() {
        String strF = ab2.f(F());
        if (strF == null || strF.isEmpty()) {
            return;
        }
        final List listF = pi3.a.f(strF);
        if (listF.size() > 1) {
            com.tuyafeng.support.dialog.a.m(F()).k0(dc2.P8).P(strF).L((String[]) listF.toArray(new String[0]), new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: po
                @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
                public final void a(View view, int i2, long j2) {
                    this.a.o0.e1((String) listF.get(i2), true);
                }
            }).d0(dc2.b9, new com.tuyafeng.support.dialog.a.c() { // from class: qo
                @Override // com.tuyafeng.support.dialog.a.c
                public final void a(View view, a.d dVar) {
                    d.Q4(this.a, listF, view, dVar);
                }
            }).V(dc2.U0, null).m0();
            return;
        }
        if (!listF.isEmpty()) {
            strF = (String) listF.get(0);
        }
        R8(strF);
    }

    public final void C9(boolean z) {
        xh3.e().j(true);
        f0().setTheme(z ? fc2.a : fc2.b);
        r7();
        this.U0 = sn3.D(this.U0);
        if (to3.i(F(), i7())) {
            H9(0, false);
        } else {
            H9(e00.a(F(), fb2.c), false);
        }
        O9(this.W0);
        int i2 = sn3.y(this.p0.Y()) ? 128 : 64;
        if (!z) {
            i2 = 0;
        }
        this.q0.setWindowFilterColor(Color.argb(Math.max(i2, (int) ((this.p0.E2().b() / 100.0f) * 255.0f)), 0, 0, 0));
        this.o0.t1();
        this.o0.j1(false, true);
        this.j1.s(true);
        PassController passController = this.E0;
        ViewGroup viewGroup = this.B0;
        View view = this.D0;
        if (view == null) {
            view = this.q0;
        }
        passController.K(viewGroup, view);
        this.q0.setNightModeEnabled(z);
        if (this.p0.V()) {
            return;
        }
        FrameLayout frameLayout = this.s0;
        frameLayout.dispatchConfigurationChanged(frameLayout.getResources().getConfiguration());
    }

    @Override // defpackage.oz1
    public void D(int i2, int i3, int i4) {
        zt ztVar = this.C0;
        if (ztVar == null) {
            return;
        }
        ztVar.u(i2, i3);
        this.C0.w(i4);
    }

    @Override // androidx.fragment.app.Fragment
    public void D1(boolean z) {
        super.D1(z);
        if (!z) {
            O8();
            return;
        }
        P8();
        int iB = xd3.b(F());
        t93.u(F(), iB);
        t93.t(F(), iB);
    }

    public final void D6() {
        ValueAnimator valueAnimator = this.s1;
        if (valueAnimator != null) {
            this.s1 = null;
            valueAnimator.cancel();
        }
    }

    public final void D7() {
        if (this.z0 == null) {
            ku kuVar = new ku(F());
            this.z0 = kuVar;
            kuVar.setLayoutParams(new LinearLayout.LayoutParams(-1, s20.d(F(), kb2.O)));
            this.z0.setOnItemClickListener(this.D1);
            this.z0.setOnItemLongClickListener(this.F1);
            this.z0.setOnDragListener(new View.OnDragListener() { // from class: dp
                @Override // android.view.View.OnDragListener
                public final boolean onDrag(View view, DragEvent dragEvent) {
                    return d.Y3(this.a, view, dragEvent);
                }
            });
            this.U0 = -1;
        }
    }

    public final void D8() {
        D6();
        E6();
        this.A0.setVisibility(0);
        this.y0.setVisibility(0);
        c9(this.r1);
    }

    public final void D9() {
        boolean zE = this.p0.e();
        he3.a("current night mode: %s", Boolean.valueOf(zE));
        if (!l1()) {
            C9(zE);
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.B0, "alpha", 0.2f, 1.0f);
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        C9(zE);
        objectAnimatorOfFloat.start();
    }

    @Override // defpackage.oz1
    public void E(int i2) {
        O7();
        zt ztVar = this.C0;
        if (ztVar == null) {
            return;
        }
        ztVar.v(i2);
    }

    public final void E6() {
        nm3.c(this.s0).b();
        nm3.c(this.A0).b();
        nm3.c(this.y0).b();
        nm3.c(this.t0).b();
        nm3.c(this.q0.o).b();
        ut utVar = this.D0;
        if (utVar != null) {
            nm3.c(utVar).b();
        }
    }

    public final void E8() {
        J6(G());
    }

    public final void E9() {
        final f5 f5VarG = G();
        if (f5VarG == null) {
            this.o0.X1();
            return;
        }
        if (!URLUtil.isNetworkUrl(f5VarG.getUrl())) {
            this.o0.X1();
        } else if (!f5VarG.getSettings().getJavaScriptEnabled()) {
            k9();
        } else {
            final String url = f5VarG.getUrl();
            f5VarG.evaluateJavascript(rf3.a.d(this.Q0.n()), new ValueCallback() { // from class: jm
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    d.i4(this.a, f5VarG, url, (String) obj);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0060  */
    /* JADX WARN: Code duplicated, block: B:27:0x0062  */
    public final void F6(int i2, boolean z, boolean z2) {
        boolean z3;
        int i3;
        he3.a("change color: %s, %s", Integer.toHexString(i2), String.valueOf(z));
        WeakReference weakReference = this.e1;
        if (weakReference != null) {
            Animator animator = (Animator) weakReference.get();
            if (animator != null && animator.isRunning()) {
                animator.cancel();
            }
            this.e1 = null;
        }
        boolean z4 = i2 == 0;
        boolean zE = this.p0.e();
        ka kaVarE2 = this.p0.E2();
        if (zE) {
            z3 = false;
        } else if (!z4 || !kaVarE2.c()) {
            if (sn3.y(z4 ? this.p0.Y() : i2)) {
                z3 = true;
            } else {
                z3 = false;
            }
        } else if (kaVarE2.d()) {
            z3 = true;
        } else {
            z3 = false;
        }
        Context contextF = F();
        int i4 = R.color.white;
        if (zE) {
            i3 = ib2.j;
        } else {
            i3 = z3 ? ib2.i : R.color.white;
        }
        int iB = s20.b(contextF, i3);
        Context contextF2 = F();
        if (zE) {
            i4 = ib2.g;
        } else if (z3) {
            i4 = ib2.f;
        }
        int iB2 = s20.b(contextF2, i4);
        this.x0.setAccentColor(iB2);
        this.z0.p(iB2, iB);
        zt ztVar = this.C0;
        if (ztVar != null) {
            ztVar.x(iB2, iB);
        }
        ut utVar = this.D0;
        if (utVar != null) {
            utVar.k(iB2, iB);
        }
        pe3 pe3Var = this.L1;
        if (pe3Var != null) {
            pe3Var.setContentColor(iB);
        }
        this.c1.setColor(Color.argb((!zE || z2) ? 0 : this.p0.g2(), 0, 0, 0));
        boolean zS = t93.s(f0(), z3);
        boolean zR = t93.r(f0(), z3);
        Window window = f0().getWindow();
        if (window != null) {
            window.setStatusBarColor((!z3 || zS) ? 0 : Color.argb(51, 0, 0, 0));
            int iArgb = (!z3 || zR) ? 0 : Color.argb(51, 0, 0, 0);
            int i5 = Build.VERSION.SDK_INT;
            if (i5 < 29 && !z4) {
                iArgb = (!z3 || zR) ? i2 : sn3.C(i2, -16777216, 0.2f);
            }
            window.setNavigationBarColor(iArgb);
            if (i5 >= 28) {
                window.setNavigationBarDividerColor(iArgb);
            }
        }
        int i6 = this.U0;
        this.U0 = i2;
        this.V0 = z2;
        if (i6 == i2) {
            z = false;
        }
        if (z) {
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(i6), Integer.valueOf(i2));
            valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: wm
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    d.r3(this.a, valueAnimator);
                }
            });
            valueAnimatorOfObject.setDuration(O0().getInteger(wb2.a));
            valueAnimatorOfObject.start();
            this.e1 = new WeakReference(valueAnimatorOfObject);
            return;
        }
        this.q0.f(i2, false);
        this.y0.setBackgroundColor(i2);
        ut utVar2 = this.D0;
        if (utVar2 != null) {
            utVar2.setBackgroundColor(i2);
        }
    }

    public final void F7() {
        B7();
        this.O0.D();
        this.Z0 = sn3.A(F());
        this.z1 = O0().getConfiguration().orientation;
        this.N0 = new GestureDetector(f0(), new p());
        be0 be0Var = new be0(F(), new f5.e() { // from class: fo
            @Override // f5.e
            public final f5 a(Context context) {
                return new cm3(context);
            }
        });
        this.L0 = be0Var;
        be0Var.o(new q());
        this.L0.o(new wk3(this.p0, this, this.g1));
        this.L0.o(new dh2());
        this.L0.o(new be(fu1.c(), this));
        r11 r11Var = new r11(F(), new r());
        this.G0 = r11Var;
        this.L0.o(r11Var);
        s61 s61Var = new s61(f0(), this.p0, this);
        this.u0 = s61Var;
        this.L0.o(s61Var);
        this.L0.o(new ku1(this));
        this.L0.o(new ac(sg1.k(), this.p0, this));
        this.L0.o(new m43(this.p0));
        this.n1 = new s();
        sl2 sl2Var = new sl2(this, this.Q0, this.f1, this.k1);
        this.R0 = sl2Var;
        this.L0.o(sl2Var);
        this.L0.o(new rj1());
        wd1 wd1Var = this.P0;
        if (wd1Var == null) {
            final PassController passController = this.E0;
            Objects.requireNonNull(passController);
            wd1Var = new wd1(this, new wd1.a() { // from class: mark.via.browser.c
                @Override // wd1.a
                public final void a(String str, String str2, String str3) {
                    passController.D(str, str2, str3);
                }
            });
            this.P0 = wd1Var;
        }
        this.L0.o(wd1Var);
        this.L0.o(new ud3(vd3.c(), this.p0, this));
        this.L0.o(new ep3(F(), sg1.k(), this.p0, new ep3.b() { // from class: go
            @Override // ep3.b
            public final void a(String[] strArr, ep3.a aVar) {
                this.a.J8(strArr, aVar);
            }
        }));
        this.L0.n(this);
    }

    public final void F8() {
        f5 f5VarG = G();
        if (f5VarG == null || !f5VarG.isShown()) {
            return;
        }
        if (this.o0.a1(f5VarG.getUrl())) {
            this.j1.r(f5VarG);
        } else {
            ab2.p(F(), dc2.X0, mb2.r2);
        }
    }

    public final void F9() {
        G9(i7());
    }

    @Override // s61.a
    public f5 G() {
        d5 d5VarD = d();
        if (d5VarD == null) {
            return null;
        }
        return d5VarD.o();
    }

    public final o20 G6(int i2) {
        return o20.f().g(i2).j(d7()).i(this.V0 && p7());
    }

    public final boolean G7() {
        s61 s61Var = this.u0;
        return s61Var != null && s61Var.K();
    }

    public final void G8() {
        d5 d5VarD = this.L0.d();
        if (r7() || d5VarD == null) {
            return;
        }
        vd3.c().e(d5VarD.getUrl());
        d5VarD.c();
    }

    public final void G9(String str) {
        this.p1.j(!(x93.g(F()) && f9(str)));
    }

    @Override // ku1.a
    public void H(boolean z, boolean z2, final Message message) {
        if (H7()) {
            message.sendToTarget();
            return;
        }
        String strI7 = i7();
        String strU0 = null;
        if (!this.o0.S1(null, strI7)) {
            if (this.p0.f2().h() && !z2) {
                strU0 = U0(dc2.Fa);
            } else if (sj3.a.u(strI7) && !this.o0.Y0(strI7)) {
                strU0 = U0(dc2.Q);
            }
        }
        if (strU0 == null) {
            A8(message);
        } else {
            if (!l1()) {
                message.sendToTarget();
                return;
            }
            q61.b bVarE = new q61.b(f0()).h(mb2.k1).k(strU0).b(dc2.S).e(new View.OnClickListener() { // from class: wo
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.A8(message);
                }
            });
            Objects.requireNonNull(message);
            bVarE.g(new q61.c() { // from class: xo
                @Override // q61.c
                public final void onCancel() {
                    message.sendToTarget();
                }
            }).a().q();
        }
    }

    public final GestureTouchEvent.b H6() {
        return new a();
    }

    public final boolean H7() {
        return this.h1 > 0;
    }

    public final void H8(boolean z) {
        d5 d5VarD = this.L0.d();
        if (r7() || d5VarD == null) {
            return;
        }
        String strM = xi0.a.m(d5VarD.getUrl(), z | this.Z0);
        if (strM == null || strM.isEmpty()) {
            d5VarD.c();
        } else {
            vd3.c().e(strM);
            d5VarD.u(strM);
        }
    }

    public final void H9(int i2, boolean z) {
        if (this.U0 == 0) {
            z = false;
        }
        if (i2 != 0) {
            if (!this.p0.s2() || this.p0.e()) {
                i2 = xd3.b(F());
            } else if (Color.alpha(i2) < 255) {
                i2 = yz.c(i2, xd3.b(F()));
            }
            if (i2 != this.U0 || this.V0) {
                F6(i2, z, false);
                return;
            }
            return;
        }
        if (!p7()) {
            i2 = this.p0.Y();
            if (i2 == -1) {
                i2 = e00.a(F(), fb2.c);
            } else if (this.p0.e()) {
                i2 = sn3.C(-16777216, i2, 0.5f);
            }
        }
        if (i2 == this.U0 && this.V0) {
            return;
        }
        F6(i2, z, true);
    }

    @Override // defpackage.vu
    public void I(Runnable runnable) {
        l7.d(this, runnable);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007e  */
    public final void I6(boolean z) {
        int i2;
        zt ztVar = this.C0;
        boolean z2 = false;
        if (z == (ztVar != null)) {
            return;
        }
        if (!z) {
            ztVar.setOnTabItemClickListener(null);
            this.C0.setOnNewTabButtonClickListener(null);
            this.C0.setOnDeleteItemClickListener(null);
            this.C0.setOnMoveTabListener(null);
            this.C0.setOnDeleteTabsListener(null);
            this.C0.setOnDuplicateTabListener(null);
            this.C0 = null;
            return;
        }
        zt ztVar2 = new zt(F());
        this.C0 = ztVar2;
        ztVar2.setLayoutParams(new LinearLayout.LayoutParams(-1, s20.d(F(), kb2.F)));
        boolean zE = this.p0.e();
        int iY = this.U0;
        boolean z3 = iY == 0;
        ka kaVarE2 = this.p0.E2();
        if (!zE) {
            if (!z3 || !kaVarE2.c()) {
                if (z3) {
                    iY = this.p0.Y();
                }
                if (sn3.y(iY)) {
                    z2 = true;
                }
            } else if (kaVarE2.d()) {
                z2 = true;
            }
        }
        Context contextF = F();
        int i3 = R.color.white;
        if (zE) {
            i2 = ib2.j;
        } else {
            i2 = z2 ? ib2.i : R.color.white;
        }
        int iB = s20.b(contextF, i2);
        Context contextF2 = F();
        if (zE) {
            i3 = ib2.g;
        } else if (z2) {
            i3 = ib2.f;
        }
        this.C0.x(iB, s20.b(contextF2, i3));
        this.C0.setTabs(this.L0.c());
        this.C0.setOnDeleteItemClickListener(new zt.d() { // from class: jp
            @Override // zt.d
            public final void a(int i4) {
                this.a.o0.z0(i4);
            }
        });
        this.C0.setOnNewTabButtonClickListener(new zt.h() { // from class: cl
            @Override // zt.h
            public final void onClick(View view) {
                this.a.o0.f1(null, true);
            }
        });
        this.C0.setOnTabItemClickListener(new zt.i() { // from class: nl
            @Override // zt.i
            public final void a(int i4) {
                this.a.o0.V1(i4);
            }
        });
        this.C0.setOnMoveTabListener(new zt.g() { // from class: wl
            @Override // zt.g
            public final boolean onMove(int i4, int i5) {
                return this.a.L0.q(i4, i5);
            }
        });
        this.C0.setOnDeleteTabsListener(new zt.e() { // from class: xl
            @Override // zt.e
            public final void b(int i4, int i5) {
                this.a.L6(i4, i5);
            }
        });
        this.C0.setOnDuplicateTabListener(new zt.f() { // from class: yl
            @Override // zt.f
            public final void a(int i4) {
                d.L3(this.a, i4);
            }
        });
    }

    public final boolean I7() {
        return I0().u0() == 0;
    }

    public final void I8() {
        final String strI7 = i7();
        if (sj3.a.u(strI7)) {
            com.tuyafeng.support.dialog.a.m(F()).k0(dc2.jb).i0(new String[]{U0(dc2.db), U0(dc2.bb), U0(dc2.cb)}, -1).j("", U0(dc2.gb), 1).d0(dc2.U8, new com.tuyafeng.support.dialog.a.c() { // from class: oo
                @Override // com.tuyafeng.support.dialog.a.c
                public final void a(View view, a.d dVar) {
                    d.J4(this.a, strI7, view, dVar);
                }
            }).V(dc2.U0, null).m0();
        }
    }

    public final void I9() {
        if (to3.i(F(), i7())) {
            he3.a("is in home page, change color for homepage", new Object[0]);
            this.U0 = sn3.D(this.U0);
            b0(0);
        }
    }

    @Override // wk3.a
    public void J(int i2) {
        int iE = this.L0.e(i2);
        if (iE < 0) {
            return;
        }
        x(this.L0.k(iE), iE);
        Fragment fragmentM0 = u0().m0(ub2.W);
        if (fragmentM0 instanceof fb3) {
            ((fb3) fragmentM0).i3(iE);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void J1() {
        M8();
        this.o0.m1();
        if (this.A1) {
            m6.c(this.q0);
        }
        this.r0.e();
        s61 s61Var = this.u0;
        if (s61Var == null || !s61Var.L()) {
            this.L0.f();
        }
        super.J1();
    }

    public final void J6(WebView webView) {
        if (webView == null) {
            return;
        }
        Context contextF0 = f0();
        if (contextF0 instanceof Shell) {
            contextF0 = ((Shell) f0()).Y();
        }
        PrintManager printManager = (PrintManager) s20.f(contextF0, PrintManager.class);
        if (printManager == null) {
            ab2.p(F(), dc2.x9, mb2.r2);
            return;
        }
        String title = webView.getTitle();
        if (title == null || title.isEmpty()) {
            title = sj3.a.g(webView.getUrl());
        }
        if (title == null || title.isEmpty()) {
            title = String.format(Locale.getDefault(), "%s - %s", U0(dc2.rf), ro1.d());
        }
        try {
            printManager.print(title, webView.createPrintDocumentAdapter(title), new PrintAttributes.Builder().build());
        } catch (Exception unused) {
            ab2.p(F(), dc2.x9, mb2.r2);
        }
    }

    public final void J7() {
        I0().z1("input", this, new v51() { // from class: mo
            @Override // defpackage.v51
            public final void a(String str, Bundle bundle) {
                d.E4(this.a, str, bundle);
            }
        });
    }

    public final void J8(String[] strArr, ep3.a aVar) {
        if (strArr == null || strArr.length == 0) {
            aVar.a(new String[0], false);
            return;
        }
        String[] strArr2 = new String[strArr.length];
        int i2 = 0;
        for (String str : strArr) {
            if (!s20.g(F(), str)) {
                strArr2[i2] = str;
                i2++;
            }
        }
        String[] strArr3 = (String[]) Arrays.copyOf(strArr2, i2);
        if (strArr3.length == 0) {
            aVar.a(strArr, false);
            return;
        }
        this.H1 = aVar;
        this.I1 = strArr;
        try {
            this.J1.a(strArr3);
        } catch (Exception e2) {
            he3.j(e2);
        }
    }

    public final void J9() {
        if (f1()) {
            return;
        }
        final String strD = this.p0.d();
        File file = (strD == null || strD.isEmpty()) ? null : new File(strD);
        if (file == null || !file.exists()) {
            he3.a("no background image, use default color", new Object[0]);
            if (p7()) {
                this.q0.f(e00.a(F(), fb2.c), false);
                this.q0.setWindowBackgroundImage(null);
                I9();
                return;
            }
            return;
        }
        final String strB = ma.b(F());
        File file2 = new File(strB);
        final boolean zExists = file2.exists();
        long jLastModified = file2.lastModified() + ((long) this.p0.E2().a());
        final int iO = sn3.o(F());
        final int iM = sn3.m(F());
        if (zExists && jLastModified == this.d1) {
            he3.a("init home view, no changed", new Object[0]);
            return;
        }
        this.d1 = jLastModified;
        ((as1) pr1.i(new Callable() { // from class: dm
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return d.R3(this.c, zExists, strB, strD, iO, iM);
            }
        }).o(tk2.c()).l(j4.b()).q(ji2.a(Y0()))).a(new l20() { // from class: em
            @Override // defpackage.l20
            public final void accept(Object obj) {
                d.T2(this.c, (zw) obj);
            }
        }, new c73());
        if (zExists) {
            return;
        }
        l7.b(new Runnable() { // from class: fm
            @Override // java.lang.Runnable
            public final void run() {
                ma.c(this.c.F(), strD);
            }
        });
    }

    @Override // ac.a
    public mb3 K(WebView webView) {
        return new mb3(webView, this.Q0, this.n1);
    }

    @Override // androidx.fragment.app.Fragment
    public void K1(boolean z) {
        super.K1(z);
        s61 s61Var = this.u0;
        if (s61Var != null) {
            s61Var.N(z);
        }
        LinearLayout linearLayout = this.A0;
        if (z) {
            linearLayout.setVisibility(8);
            this.y0.setVisibility(8);
            return;
        }
        linearLayout.setVisibility(0);
        this.y0.setVisibility(0);
        f5 f5VarG = G();
        if (f5VarG != null) {
            f5VarG.onPause();
        }
    }

    public final void K6(int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            return;
        }
        if (iArr.length == 1) {
            this.o0.z0(iArr[0]);
            return;
        }
        he3.a("delete tabs: %s", Arrays.toString(iArr));
        ArrayList arrayList = new ArrayList();
        int iF = f();
        boolean z = false;
        for (int i2 : iArr) {
            if (i2 == iF) {
                z = true;
            }
            d5 d5VarK = this.L0.k(i2);
            if (d5VarK != null) {
                arrayList.add(d5VarK);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.o0.I1(arrayList);
        if (z) {
            int i3 = iArr[iArr.length - 1] - 1;
            int i4 = i();
            if (i3 < 0) {
                i3 = iArr[0];
                int i5 = i3 + 1;
                if (i5 >= i4) {
                    int length = iArr.length;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= length) {
                            i3 = -1;
                            break;
                        } else {
                            if (i3 != iArr[i6]) {
                                break;
                            }
                            i3--;
                            i6++;
                        }
                    }
                } else {
                    i3 = i5;
                }
            }
            if (i3 >= 0) {
                this.L0.j(i3);
            } else {
                this.o0.d1("", false, i4);
                if (this.L0.j(i4)) {
                    this.o0.R0();
                }
            }
        }
        for (int i7 : iArr) {
            this.L0.b(i7);
        }
    }

    public final void K7() {
        I0().z1("result", this, new v51() { // from class: fn
            @Override // defpackage.v51
            public final void a(String str, Bundle bundle) {
                d.Y2(this.a, str, bundle);
            }
        });
    }

    public final void K8() {
        com.tuyafeng.support.dialog.a.m(F()).k0(dc2.B1).O(dc2.S1).d0(dc2.A1, new com.tuyafeng.support.dialog.a.c() { // from class: ym
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                d.x3(this.a, view, dVar);
            }
        }).V(dc2.u7, null).m0();
    }

    public final void K9(String str) {
        ut utVar = this.D0;
        if (utVar == null) {
            return;
        }
        boolean z = !this.l1 && utVar.m(str);
        if (z == (this.D0.getParent() != null)) {
            return;
        }
        if (z) {
            int i2 = this.D0.getLayoutParams().height;
            this.B0.addView(this.D0, Math.max(this.B0.indexOfChild(this.q0), 0) + 1);
            this.s0.setPadding(0, 0, 0, i2);
        } else {
            this.s0.setPadding(0, 0, 0, 0);
            ViewParent parent = this.D0.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.D0);
            }
        }
    }

    @Override // ac.a
    public boolean L() {
        return !this.g1.t() && this.m1;
    }

    public final void L6(int i2, int i3) {
        ArrayList arrayList = new ArrayList();
        if (i3 == 4 || i3 == 2 || i3 == 1) {
            int i4 = i3 == 4 ? 0 : i2 + 1;
            for (int i5 = i() - 1; i5 >= i4; i5--) {
                arrayList.add(Integer.valueOf(i5));
            }
        }
        if (i3 == 3 || i3 == 1) {
            for (int i6 = i2 - 1; i6 >= 0; i6--) {
                arrayList.add(Integer.valueOf(i6));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        K6(y6.d(arrayList));
    }

    public final void L7(String str) {
        d5 d5VarD = this.L0.d();
        if (r7() || d5VarD == null || str == null || str.isEmpty()) {
            return;
        }
        d5VarD.u(str);
    }

    public final void L8() {
        ViewGroup viewGroup;
        if (Build.VERSION.SDK_INT < 30 || this.X0 != 1 || this.t1 || (viewGroup = this.B0) == null) {
            return;
        }
        this.t1 = true;
        viewGroup.postOnAnimation(new Runnable() { // from class: cm
            @Override // java.lang.Runnable
            public final void run() {
                d.f4(this.c);
            }
        });
    }

    public final void L9() {
        int i2 = (this.o1 || (!this.l1 && this.p0.k2() <= 0)) ? 0 : 1;
        if (this.X0 == i2) {
            return;
        }
        M8();
        if (i2 != 0) {
            boolean z = this.p0.t0() == 2;
            this.s0.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            if (this.A0.getVisibility() == 0) {
                this.s0.setTranslationY(z ? 0.0f : this.A0.getHeight());
            }
        } else {
            Y6(true);
            this.A0.setVisibility(0);
            this.y0.setVisibility(0);
            this.s0.setTranslationY(0.0f);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(3, this.A0.getId());
            layoutParams.addRule(2, this.y0.getId());
            this.s0.setLayoutParams(layoutParams);
        }
        this.X0 = i2;
        if (i2 != 0) {
            L8();
        }
    }

    public final void M6() {
        GestureTouchEvent gestureTouchEvent = this.x1;
        if (gestureTouchEvent != null) {
            gestureTouchEvent.j();
        }
        this.d1 = -1L;
        if (G7() || !d1() || k1()) {
            return;
        }
        X8(this.p0.t0(), this.p0.u().t());
    }

    /* JADX WARN: Code duplicated, block: B:109:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:152:0x034e  */
    /* JADX WARN: Code duplicated, block: B:154:0x035d  */
    /* JADX WARN: Code duplicated, block: B:156:0x036b  */
    /* JADX WARN: Code duplicated, block: B:157:0x0376  */
    /* JADX WARN: Code duplicated, block: B:161:0x037f A[LOOP:0: B:153:0x035b->B:161:0x037f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:163:0x0384  */
    /* JADX WARN: Code duplicated, block: B:165:0x038a  */
    /* JADX WARN: Code duplicated, block: B:167:0x039e  */
    /* JADX WARN: Code duplicated, block: B:169:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:170:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:172:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:174:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:176:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:180:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:183:0x0382 A[EDGE_INSN: B:183:0x0382->B:162:0x0382 BREAK  A[LOOP:0: B:153:0x035b->B:161:0x037f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:? A[RETURN, SYNTHETIC] */
    public final void M7(final int i2, final int i3, final String str, final String str2, final String str3, boolean z) {
        boolean z2;
        int size;
        ArrayList arrayList;
        ArrayList arrayList2;
        int size2;
        final f5 f5VarG = G();
        final String strI7 = i7();
        final int iC = to3.c(F(), strI7);
        String strD = gl1.a.d(str);
        final xc1 xc1VarF7 = (iC != 1 || strD == null) ? null : f7(strD);
        String strG = xc1VarF7 != null ? xc1VarF7.g() : g43.f(str);
        this.m1 = !TextUtils.isEmpty(strG);
        if (iC == 0 && str2 != null) {
            P6(str2);
            return;
        }
        if (f5VarG != null) {
            if (TextUtils.isEmpty(strG) && TextUtils.isEmpty(str2)) {
                return;
            }
            if (iC == 1 && xc1VarF7 == null && (strD != null || "via://bookmarks".equals(str) || strI7.equals(strG))) {
                return;
            }
            if (str2 != null && !str2.isEmpty() && iC == 13) {
                P6(str2);
                return;
            }
            if (iC == -1 && !G7()) {
                z9(i2, i3);
            }
            int[] iArrV1 = this.p0.v1();
            final List<ImageSearchEngine> listAvailable = (iC == -1 && URLUtil.isNetworkUrl(str2)) ? ImageSearchEngine.available(iArrV1) : Collections.EMPTY_LIST;
            ArrayList arrayList3 = new ArrayList();
            if (!this.o1 && URLUtil.isNetworkUrl(strG)) {
                arrayList3.add(new ds1(0, U0(dc2.k9), mb2.j1));
                arrayList3.add(new ds1(1, U0(dc2.l9), mb2.k1));
            }
            if (iC != -1) {
                if (iC != 1) {
                    if (iC == 6 || iC == 10) {
                        int size3 = arrayList3.size();
                        if (iC == 6 && this.o0.X0(strG)) {
                            boolean zU0 = this.o0.u0(strG);
                            boolean zV0 = this.o0.v0(strG);
                            if (zU0 || zV0 || this.o0.Q1(strG)) {
                                arrayList3.add(new ds1(zU0 ? 25 : 24, U0(zU0 ? dc2.gf : dc2.z0), zU0 ? mb2.j2 : mb2.z));
                                arrayList3.add(new ds1(zV0 ? 27 : 26, U0(zV0 ? dc2.hf : dc2.A0), zV0 ? mb2.k2 : mb2.A));
                            }
                        }
                        if (iC == 10) {
                            arrayList3.add(new ds1(19, U0(dc2.Ca), mb2.s1));
                        }
                        arrayList3.add(new ds1(20, U0(dc2.J3), mb2.R));
                        arrayList3.add(new ds1(21, U0(dc2.k1), mb2.E, true));
                        size = arrayList3.size() - size3;
                    }
                } else if (xc1VarF7 != null) {
                    arrayList3.add(new ds1(32, U0(dc2.yd), mb2.D1));
                    arrayList3.add(new ds1(14, U0(dc2.c4), mb2.W));
                    arrayList3.add(new ds1(15, U0(dc2.d3), mb2.N, true));
                    size = 3;
                }
                if (!TextUtils.isEmpty(strG) && !g43.r(strG) && !g43.x(strG) && !sj3.a.m(strG)) {
                    arrayList3.add(new ds1(3, U0(dc2.z2), mb2.J));
                    arrayList3.add(new ds1(31, U0(dc2.Vc), mb2.U1));
                }
                if (iArrV1.length > 0) {
                    arrayList2 = new ArrayList();
                    for (size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                        if (y6.b(iArrV1, ((ds1) arrayList3.get(size2)).a)) {
                            arrayList2.add(0, (ds1) arrayList3.remove(size2));
                        }
                        if (arrayList2.size() == iArrV1.length) {
                            break;
                        }
                    }
                    if (z) {
                        if (!arrayList2.isEmpty()) {
                            arrayList2.add(new ds1(37, U0(dc2.T2), mb2.T1));
                        }
                        arrayList3 = arrayList2;
                    } else if (!arrayList2.isEmpty()) {
                        arrayList3.add(new ds1(36, U0(dc2.n8), mb2.m1));
                    } else if (arrayList3.size() > size) {
                        arrayList3.add(new ds1(37, U0(dc2.T2), mb2.T1));
                    }
                } else if (arrayList3.size() > size) {
                    arrayList3.add(new ds1(37, U0(dc2.T2), mb2.T1));
                }
                arrayList = arrayList3;
                if (arrayList.isEmpty()) {
                    return;
                }
                final String str4 = strG;
                com.tuyafeng.support.dialog.a.m(F()).I(arrayList, new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: fl
                    @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
                    public final void a(View view, int i4, long j2) {
                        d.T4(this.a, str4, str2, iC, i2, i3, listAvailable, xc1VarF7, strI7, str3, f5VarG, str, view, i4, j2);
                    }
                }).c0(new DialogInterface.OnDismissListener() { // from class: gl
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        d.w4(this.c, dialogInterface);
                    }
                }).o0(i2, i3);
            }
            if (TextUtils.isEmpty(str2)) {
                z2 = false;
            } else {
                sj3 sj3Var = sj3.a;
                if (sj3Var.u(str2) || sj3Var.l(str2) || sj3Var.m(str2)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            if (!TextUtils.isEmpty(str2)) {
                arrayList3.add(new ds1(2, U0(dc2.ag), mb2.h0));
                arrayList3.add(new ds1(38, U0(dc2.R3), mb2.R));
                arrayList3.add(new ds1(6, U0(dc2.Ub), mb2.J1));
                if (z2) {
                    arrayList3.add(new ds1(39, U0(dc2.x2), mb2.I));
                    arrayList3.add(new ds1(33, U0(dc2.Wc), mb2.V1));
                }
                if (!listAvailable.isEmpty()) {
                    arrayList3.add(new ds1(7, U0(dc2.oc), mb2.O1));
                }
                if (sj3.a.u(strI7) && this.o0.a1(strI7)) {
                    arrayList3.add(new ds1(8, U0(dc2.Aa), mb2.D0));
                }
            }
            arrayList3.add(new ds1(22, U0(dc2.S9), mb2.G0));
            if (sj3.a.u(strI7) && this.o0.X0(strI7) && this.o0.a1(strI7)) {
                arrayList3.add(new ds1(23, U0(dc2.P7), mb2.k));
            }
            if (!TextUtils.isEmpty(str3)) {
                arrayList3.add(new ds1(29, U0(dc2.A2), mb2.K));
            }
            if (!TextUtils.isEmpty(strG) && G().getSettings().getJavaScriptEnabled()) {
                arrayList3.add(new ds1(35, U0(dc2.Ic), mb2.P1));
            }
            if (z2) {
                arrayList3.add(new ds1(34, U0(dc2.ac), mb2.K1));
            }
            size = 0;
            if (!TextUtils.isEmpty(strG)) {
                arrayList3.add(new ds1(3, U0(dc2.z2), mb2.J));
                arrayList3.add(new ds1(31, U0(dc2.Vc), mb2.U1));
            }
            if (iArrV1.length > 0) {
                arrayList2 = new ArrayList();
                while (size2 >= 0) {
                    if (y6.b(iArrV1, ((ds1) arrayList3.get(size2)).a)) {
                        arrayList2.add(0, (ds1) arrayList3.remove(size2));
                    }
                    if (arrayList2.size() == iArrV1.length) {
                        break;
                        break;
                    }
                }
                if (z) {
                    if (!arrayList2.isEmpty()) {
                        arrayList2.add(new ds1(37, U0(dc2.T2), mb2.T1));
                    }
                    arrayList3 = arrayList2;
                } else if (!arrayList2.isEmpty()) {
                    arrayList3.add(new ds1(36, U0(dc2.n8), mb2.m1));
                } else if (arrayList3.size() > size) {
                    arrayList3.add(new ds1(37, U0(dc2.T2), mb2.T1));
                }
            } else if (arrayList3.size() > size) {
                arrayList3.add(new ds1(37, U0(dc2.T2), mb2.T1));
            }
            arrayList = arrayList3;
            if (arrayList.isEmpty()) {
                return;
            }
            final String str5 = strG;
            com.tuyafeng.support.dialog.a.m(F()).I(arrayList, new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: fl
                @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
                public final void a(View view, int i4, long j2) {
                    d.T4(this.a, str5, str2, iC, i2, i3, listAvailable, xc1VarF7, strI7, str3, f5VarG, str, view, i4, j2);
                }
            }).c0(new DialogInterface.OnDismissListener() { // from class: gl
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    d.w4(this.c, dialogInterface);
                }
            }).o0(i2, i3);
        }
    }

    public final void M8() {
        N8(false);
    }

    public final void M9(int i2) {
        if (i2 == 0 || i2 == 3) {
            this.x0.h();
        } else {
            this.x0.c(this.z0);
        }
    }

    public final void N6(boolean z) {
        if (!z) {
            int i2 = i();
            this.o0.d1(null, true, i2);
            for (int i3 = i2 - 1; i3 >= 0; i3--) {
                this.o0.z0(i3);
            }
            l7.b(new Runnable() { // from class: il
                @Override // java.lang.Runnable
                public final void run() {
                    this.c.o0.f2();
                }
            });
        }
        so3 so3VarF2 = this.p0.f2();
        so3VarF2.R(false);
        this.p0.T1(so3VarF2);
        ab2.p(F(), dc2.W6, mb2.c0);
        this.o0.h1();
        this.z0.setIncognitoModeEnabled(true ^ this.o0.T1());
    }

    public final void N7() {
        if (SystemClock.elapsedRealtime() - this.K1 < 300) {
            return;
        }
        this.K1 = SystemClock.elapsedRealtime();
        if (!d1() || r7()) {
            return;
        }
        d5 d5VarD = d();
        if (d5VarD != null) {
            sj3 sj3Var = sj3.a;
            String url = d5VarD.getUrl();
            if (sj3Var.u(url)) {
                if (!this.o0.a1(url)) {
                    ab2.p(F(), dc2.X0, mb2.r2);
                    return;
                }
                if (p13.a.a(url)) {
                    ab2.p(F(), dc2.Y0, mb2.r2);
                    return;
                }
                this.h1 = d5VarD.getId();
                q9();
                if (!lk0.u()) {
                    j2.a.j(j7(), this.f1);
                    return;
                }
                mark.via.browser.a aVarE = mark.via.browser.a.e(d5VarD.o());
                this.i1 = aVarE;
                aVarE.l(new j());
                return;
            }
        }
        ab2.p(F(), dc2.sb, mb2.r2);
    }

    public final void N8(boolean z) {
        ue3 ue3Var;
        if (!z && (ue3Var = this.w0) != null) {
            ue3Var.l();
        }
        GestureTouchEvent gestureTouchEvent = this.x1;
        if (gestureTouchEvent != null) {
            gestureTouchEvent.j();
        }
        D6();
        E6();
        Y6(this.q1);
    }

    public final void N9(nj3 nj3Var) {
        if (this.L0 == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (d5 d5Var : this.L0.c()) {
            xc1 xc1Var = new xc1(d5Var.getUrl(), d5Var.getTitle());
            xc1Var.m(d5Var.getId());
            arrayList.add(xc1Var);
        }
        nj3Var.I3(arrayList);
    }

    @Override // be.a
    public WebResourceResponse O(WebResourceRequest webResourceRequest, String str, String str2) {
        return this.o0.B0(webResourceRequest, str, str2);
    }

    @Override // androidx.fragment.app.Fragment
    public void O1() {
        super.O1();
        if (this.q0.getDescendantFocusability() != 393216) {
            this.r0.d();
        }
        F9();
        s61 s61Var = this.u0;
        if (s61Var == null || !s61Var.L()) {
            this.L0.a();
        }
        this.o0.k1(Y0());
        if (G7()) {
            return;
        }
        z7();
        if (xh3.e().i()) {
            this.o0.i1(true);
        }
        this.o0.t1();
        this.k1.w();
    }

    public boolean O6(KeyEvent keyEvent) {
        if (keyEvent == null) {
            return false;
        }
        boolean zI7 = I7();
        int keyCode = keyEvent.getKeyCode();
        int action = keyEvent.getAction();
        if (zI7) {
            if (action == 0) {
                return V7(keyCode, keyEvent);
            }
            if (action == 1) {
                return W7(keyCode, keyEvent);
            }
            return false;
        }
        if (action != 0 || keyCode != 111) {
            return false;
        }
        I0().e1();
        return true;
    }

    public final void O7() {
        F9();
        int i2 = this.L0.i();
        if (i2 == 0) {
            return;
        }
        this.x0.setTabSize(i2);
    }

    public final void O8() {
        if (this.v1 != this.U0) {
            return;
        }
        t93.n(F(), this.w1);
    }

    public final void O9(int i2) {
        if (i2 == 0) {
            this.z0.setBackgroundColor(0);
            return;
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{new yn0().g(this.p0.e() ? 587202559 : 268435456).c(xd3.e(F())).a()});
        int iF = sn3.f(F(), 4.0f);
        ku kuVar = this.z0;
        if (i2 == 3) {
            int i3 = iF * 4;
            kuVar.setPadding(i3, 0, i3, 0);
            layerDrawable.setLayerInset(0, i3, iF, i3, iF);
        } else {
            kuVar.setPadding(0, 0, 0, 0);
            layerDrawable.setLayerInset(0, iF, iF, iF, iF);
        }
        sn3.K(this.z0, layerDrawable);
    }

    @Override // defpackage.vu
    public void P(String str, int i2, View.OnClickListener onClickListener) {
        new q61.b(f0()).k(str).h(mb2.F).n(true).c(i2, onClickListener).a().q();
    }

    @Override // androidx.fragment.app.Fragment
    public void P1(Bundle bundle) {
        super.P1(bundle);
        if (this.o1) {
            return;
        }
        this.o0.K1();
    }

    public final void P6(String str) {
        if (f53.f(str)) {
            return;
        }
        this.O0.K(new fl0.b().j(str).k(this.p0.B1()).c("attachment").g(URLUtil.isNetworkUrl(str) ? "image/*" : null).i(i7()).d(-1L).b());
    }

    public final void P7(uq uqVar) {
        final WeakReference weakReference = new WeakReference(uqVar);
        ReadModeController readModeController = this.k1;
        if (readModeController != null) {
            readModeController.n(new a03() { // from class: un
                @Override // defpackage.a03
                public final void a(Object obj) {
                    d.Q2(weakReference, (Integer) obj);
                }
            });
        }
    }

    public final void P8() {
        this.w1 = t93.o(F());
        this.v1 = this.U0;
    }

    public final void P9() {
        String strC = sj3.a.c(i7());
        if (strC.isEmpty()) {
            xv.d().b("HISTORY_CACHE");
        } else {
            xv.a().e("HISTORY_CACHE").f(180).d("query", strC).a();
        }
        r8(false);
    }

    @Override // defpackage.u51
    public void Q(FragmentManager fragmentManager, final Fragment fragment) {
        if (fragment instanceof nj3) {
            J7();
            fragment.e0().a(new androidx.lifecycle.d() { // from class: gm
                @Override // androidx.lifecycle.d
                public final void b(ql1 ql1Var, Lifecycle.Event event) {
                    d.y4(this.c, fragment, ql1Var, event);
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void Q1() {
        super.Q1();
        this.o0.W1();
    }

    public final void Q6(d5 d5Var) {
        int iE;
        if (d5Var != null && (iE = e(d5Var.getId())) >= 0) {
            this.o0.c1(new lv(d5Var.b()), true, iE + 1);
        }
    }

    public final void Q7(ActivityResult activityResult) {
        a03 a03Var = this.H0;
        this.H0 = null;
        if (a03Var != null) {
            a03Var.a(activityResult);
        }
    }

    public final void Q8(String str, String str2, String str3, boolean z) {
        String strI = pi3.a.i(str2, str);
        wg2.a().g(str3);
        this.o0.k0(str);
        t8(strI, z);
    }

    @Override // defpackage.oz1
    public void R(int i2, int i3) {
        this.g1.p();
        ue3 ue3Var = this.w0;
        N8(ue3Var != null && ue3Var.i());
        if (H7()) {
            mark.via.browser.a aVar = this.i1;
            if (aVar != null) {
                aVar.m();
            }
            r7();
        }
        this.E0.E();
        zt ztVar = this.C0;
        if (ztVar == null) {
            return;
        }
        ztVar.w(i3);
    }

    public final void R6(final String str, final String str2) {
        if (str == null || to3.k(F(), str)) {
            g9(ap0.o3("https://", ""));
            return;
        }
        if (str2 == null) {
            str2 = U0(dc2.rf);
        }
        ((as1) pr1.i(new Callable() { // from class: an
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return d.C3(str, str2);
            }
        }).o(tk2.c()).l(j4.b()).q(ji2.a(Y0()))).a(new l20() { // from class: bn
            @Override // defpackage.l20
            public final void accept(Object obj) {
                d.Z3(this.c, (wi) obj);
            }
        }, new c73());
    }

    public final void R7(u21 u21Var) {
        u21Var.d3(new h());
    }

    public final void R8(String str) {
        T8(str, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        he3.a("BrowserFragment::onViewCreated", new Object[0]);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.p0.X0();
        String strL1 = this.p0.L1();
        if (strL1 != null && !strL1.isEmpty()) {
            i33.e(t11.F(F(), strL1));
        }
        x7();
        y7();
        F7();
        E7();
        w7();
        final boolean z = bundle != null;
        this.q0.post(new Runnable() { // from class: zl
            @Override // java.lang.Runnable
            public final void run() {
                d.g4(this.c, z);
            }
        });
        this.r0 = new kq(this.q0, sg1.o().b(), new m20() { // from class: am
            @Override // defpackage.m20
            public final void accept(Object obj) {
                this.a.X7(((Boolean) obj).booleanValue());
            }
        });
        Z6();
        he3.a("BrowserFragment::onViewCreated, cost time: %d", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
    }

    public final void S6(String str, String str2) {
        l9(wt0.J3(str, str2));
    }

    public void S7() {
        if (!I7()) {
            I0().e1();
            return;
        }
        if (r7()) {
            return;
        }
        if (G7()) {
            this.u0.i();
            return;
        }
        if (this.l1) {
            if (SystemClock.elapsedRealtime() - this.T0 > 1500) {
                ab2.p(F(), dc2.S5, mb2.x0);
                this.T0 = SystemClock.elapsedRealtime();
                return;
            } else {
                this.T0 = 0L;
                a9(false);
                return;
            }
        }
        if (this.o1) {
            d5 d5VarD = this.L0.d();
            if (d5VarD != null && d5VarD.i()) {
                d5VarD.e();
                return;
            } else if (i() > 1) {
                this.o0.y0();
                return;
            } else {
                f0().finish();
                return;
            }
        }
        if (!to3.m(F(), i7())) {
            k7();
            return;
        }
        if (this.L0.i() > 1) {
            this.o0.y0();
        } else if (SystemClock.elapsedRealtime() - this.T0 <= 1500) {
            V6();
        } else {
            ab2.s(F(), O0().getString(dc2.Ia), mb2.a0);
            this.T0 = SystemClock.elapsedRealtime();
        }
    }

    public final void S8(String str, int i2) {
        rw2 rw2Var;
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.isEmpty()) {
                return;
            }
            Iterator it = hs2.e(F()).iterator();
            do {
                if (!it.hasNext()) {
                    rw2Var = null;
                    break;
                }
                rw2Var = (rw2) it.next();
            } while (rw2Var.d() != i2);
            if (rw2Var == null) {
                R8(strTrim);
            } else {
                vr2 vr2VarC = hs2.c(rw2Var.d(), rw2Var.a());
                Q8(strTrim, vr2VarC.e(false), vr2VarC.c(), false);
            }
        }
    }

    @Override // defpackage.jz1
    public boolean T(Intent intent) {
        if (intent == null) {
            return false;
        }
        boolean zH = uu.H(intent);
        if (zH) {
            I0().g1(null, 1);
        }
        this.o0.n1(intent);
        return zH;
    }

    public final void T6() {
        f5 f5VarG = G();
        if (f5VarG == null) {
            return;
        }
        f5VarG.evaluateJavascript(x52.a.a(U0(dc2.Aa), U0(dc2.H8)), null);
    }

    public final boolean T7() {
        if (!this.p0.q2()) {
            return false;
        }
        B8(18);
        return true;
    }

    public final void T8(String str, boolean z) {
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.isEmpty()) {
                return;
            }
            String strU0 = this.p0.U0();
            sj3 sj3Var = sj3.a;
            if (!sj3Var.v(strTrim) || (z && sj3Var.q(strTrim))) {
                Q8(strTrim, strU0, this.p0.J2(), false);
                return;
            }
            String strX = sj3Var.x(strTrim, strU0);
            if (r(strX)) {
                return;
            }
            t8(strX, false);
        }
    }

    @Override // defpackage.vu
    public void U(int i2, int i3) {
        ab2.p(F(), i2, i3);
    }

    public final void U6() {
        so3 so3VarF2 = this.p0.f2();
        so3VarF2.R(true);
        this.p0.T1(so3VarF2);
        this.x0.g();
        ab2.p(F(), dc2.X6, mb2.F0);
        this.o0.h1();
        this.z0.setIncognitoModeEnabled(true ^ this.o0.T1());
    }

    public final boolean U7() {
        if (!this.p0.q2()) {
            return false;
        }
        B8(17);
        return true;
    }

    public final void U8(PendingIntent pendingIntent) {
        Intent data;
        if (pendingIntent == null) {
            return;
        }
        String strI7 = i7();
        if (strI7 != null) {
            try {
                data = strI7.isEmpty() ? null : new Intent().setData(Uri.parse(strI7));
            } catch (Exception e2) {
                he3.j(e2);
                return;
            }
        }
        Intent intent = data;
        if (Build.VERSION.SDK_INT < 34) {
            pendingIntent.send(f0(), 0, intent);
            return;
        }
        ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
        u4.b(activityOptionsMakeBasic);
        pendingIntent.send(f0(), 0, intent, null, null, null, activityOptionsMakeBasic.toBundle());
    }

    @Override // defpackage.cz1
    public void V(boolean z) {
        D9();
    }

    public final void V6() {
        this.o0.K1();
        if (this.p0.u().k() && this.p0.f2().s() && (!to3.m(F(), i7()) || i() > 1)) {
            com.tuyafeng.support.dialog.a.m(F()).k0(dc2.E4).O(dc2.H4).z(dc2.B3, false).d0(dc2.E4, new com.tuyafeng.support.dialog.a.c() { // from class: kn
                @Override // com.tuyafeng.support.dialog.a.c
                public final void a(View view, a.d dVar) {
                    d.k4(this.a, view, dVar);
                }
            }).V(dc2.U0, null).m0();
        } else {
            f0().finish();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:119:0x011c  */
    public boolean V7(int i2, KeyEvent keyEvent) {
        if (i2 != 3) {
            if (i2 != 30) {
                if (i2 != 40) {
                    if (i2 != 46) {
                        if (i2 != 51) {
                            if (i2 != 61) {
                                if (i2 == 82) {
                                    if (i2 != 82 || keyEvent.isAltPressed()) {
                                        r9();
                                        return true;
                                    }
                                } else {
                                    if (i2 == 84) {
                                        B8(4);
                                        return true;
                                    }
                                    if (i2 == 111) {
                                        r7();
                                        return true;
                                    }
                                    if (i2 == 135) {
                                        B8(1);
                                        return true;
                                    }
                                    if (i2 == 21 || i2 == 22) {
                                        if (keyEvent.isAltPressed()) {
                                            B8(i2 == 21 ? 12 : 13);
                                            return true;
                                        }
                                    } else {
                                        if (i2 == 24) {
                                            return (G7() || this.l1 || o7() || !U7()) ? false : true;
                                        }
                                        if (i2 == 25) {
                                            return (G7() || this.l1 || o7() || !T7()) ? false : true;
                                        }
                                        if (i2 != 48) {
                                            if (i2 != 49) {
                                                if (i2 != 92 && i2 != 93) {
                                                    switch (i2) {
                                                        case 8:
                                                        case 9:
                                                        case 10:
                                                        case 11:
                                                        case 12:
                                                        case 13:
                                                        case 14:
                                                        case 15:
                                                        case 16:
                                                            if (keyEvent.isCtrlPressed()) {
                                                                this.o0.V1(i2 == 16 ? this.L0.i() - 1 : i2 - 8);
                                                                return true;
                                                            }
                                                            break;
                                                        default:
                                                            switch (i2) {
                                                                case 32:
                                                                    if (keyEvent.isCtrlPressed()) {
                                                                        B8(6);
                                                                        return true;
                                                                    }
                                                                    break;
                                                                case 33:
                                                                    if (i2 != 82) {
                                                                        break;
                                                                    }
                                                                    r9();
                                                                    return true;
                                                                case 34:
                                                                    if (keyEvent.isCtrlPressed()) {
                                                                        B8(14);
                                                                        return true;
                                                                    }
                                                                    if (keyEvent.isAltPressed()) {
                                                                        r9();
                                                                        return true;
                                                                    }
                                                                    break;
                                                                case 35:
                                                                    if (keyEvent.isCtrlPressed()) {
                                                                        B8(keyEvent.isShiftPressed() ? 22 : 21);
                                                                        return true;
                                                                    }
                                                                    break;
                                                                case 36:
                                                                    if (keyEvent.isCtrlPressed()) {
                                                                        B8(8);
                                                                        return true;
                                                                    }
                                                                    break;
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    uu.U(G(), i2 == 92 ? 2 : 3);
                                                    return true;
                                                }
                                            } else if (keyEvent.isCtrlPressed()) {
                                                B8(20);
                                                return true;
                                            }
                                        } else if (keyEvent.isCtrlPressed()) {
                                            B8(5);
                                            x8();
                                            return true;
                                        }
                                    }
                                }
                            } else if (keyEvent.isCtrlPressed()) {
                                B8(keyEvent.isShiftPressed() ? 10 : 11);
                                return true;
                            }
                        } else if (keyEvent.isCtrlPressed()) {
                            B8(9);
                            return true;
                        }
                    } else if (keyEvent.isCtrlPressed()) {
                        B8(1);
                        return true;
                    }
                } else if (keyEvent.isCtrlPressed()) {
                    B8(4);
                    return true;
                }
            } else if (keyEvent.isCtrlPressed() && keyEvent.isShiftPressed()) {
                B8(7);
                return true;
            }
        } else if (keyEvent.isAltPressed()) {
            this.o0.R0();
            return true;
        }
        return false;
    }

    public final void V8() {
        String strI7 = i7();
        String strH7 = h7(strI7);
        if (strI7 == null || to3.k(F(), strI7)) {
            strI7 = "";
            strH7 = "";
        }
        if (strH7 == null || strH7.isEmpty()) {
            strH7 = U0(dc2.Z);
        }
        W8(strI7, strH7);
    }

    @Override // defpackage.vu
    public String W() {
        return this.f1;
    }

    public final void W6(boolean z) {
        f5 f5VarG = G();
        if (f5VarG == null) {
            return;
        }
        f5VarG.findNext(z);
    }

    public boolean W7(int i2, KeyEvent keyEvent) {
        if (i2 == 24 || i2 == 25) {
            return !G7();
        }
        return false;
    }

    public final void W8(final String str, final String str2) {
        if (!sy2.e(F())) {
            ab2.p(F(), dc2.x9, mb2.r2);
        } else if (Build.VERSION.SDK_INT >= 26) {
            ou0.v3(str, str2).f3(u0(), null);
        } else {
            ((ax1) iw1.x(new Callable() { // from class: tk
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return Integer.valueOf(wy2.e(this.c.F()));
                }
            }).I(tk2.c()).E(j4.b()).N(ji2.a(Y0()))).a(new l20() { // from class: uk
                @Override // defpackage.l20
                public final void accept(Object obj) {
                    d.t3(this.c, str, str2, (Integer) obj);
                }
            }, new c73());
        }
    }

    @Override // ac.a
    public void X(final f5 f5Var, final String str) {
        if (j1() && f5Var == G()) {
            this.G1.e(new Runnable() { // from class: dl
                @Override // java.lang.Runnable
                public final void run() {
                    d.g3(this.c, f5Var, str);
                }
            });
        }
    }

    public final void X6(String str) {
        f5 f5VarG = G();
        if (f5VarG == null) {
            return;
        }
        if (str == null) {
            str = "";
        }
        if (str.isEmpty()) {
            f5VarG.setFindListener(null);
            Y8(-1, 0, true);
        } else {
            f5VarG.setFindListener(new WebView.FindListener() { // from class: ho
                @Override // android.webkit.WebView.FindListener
                public final void onFindResultReceived(int i2, int i3, boolean z) {
                    this.a.Y8(i2, i3, z);
                }
            });
        }
        f5VarG.findAllAsync(str);
    }

    public final void X7(boolean z) {
        if (this.A1 == z) {
            return;
        }
        this.A1 = z;
        if (Build.VERSION.SDK_INT <= 30 && t93.a) {
            nm3.V(this.B0);
        }
        M8();
        if (!z) {
            if (this.B1) {
                this.y0.setVisibility(0);
            }
            if (this.C1) {
                o9();
                return;
            }
            return;
        }
        boolean z2 = this.y0.getVisibility() == 0;
        this.B1 = z2;
        this.C1 = this.u1;
        if (z2) {
            this.y0.setVisibility(this.r0.h() ? 4 : 8);
        }
        if (this.C1) {
            t7(false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [androidx.fragment.app.Fragment, mark.via.browser.d] */
    /* JADX WARN: Type inference failed for: r11v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8, types: [int] */
    /* JADX WARN: Type inference failed for: r6v23, types: [r82] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void X8(int i2, boolean z) {
        boolean z2;
        M8();
        he3.a("try to set ui mode: %d, tab bar enabled: %s, orientation: %d", Integer.valueOf(i2), Boolean.valueOf(z), Integer.valueOf(this.z1));
        int i3 = i2;
        if (i2 < 0 || i2 > 4) {
            i3 = -1;
        }
        ?? r11 = i3;
        if (this.o1) {
            r11 = 4;
            z = false;
        }
        if (r11 == -1) {
            r11 = this.Z0;
            this.p0.j(r11);
        }
        if (r11 == 0 || r11 == 3) {
            r11 = r11;
            if (this.z1 == 2) {
                r11 = r11 == 3 ? 2 : 1;
            }
            z = false;
        }
        if (this.W0 == r11 && z == this.b1) {
            M9(r11);
            return;
        }
        r7();
        int i4 = this.W0;
        if (i4 == -1) {
            z2 = true;
        } else {
            if ((i4 == 0) != (r11 == 0)) {
                z2 = true;
            } else {
                if ((i4 == 3) != (r11 == 3)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
        }
        this.A0.removeAllViews();
        this.y0.removeAllViews();
        I6(z);
        if (z2) {
            M9(r11);
        }
        if (r11 == 0) {
            this.A0.addView(this.z0);
            zt ztVar = this.C0;
            if (ztVar != null) {
                this.A0.addView(ztVar);
            }
            this.y0.addView(this.w0);
        } else if (r11 == 1 || r11 == 2) {
            if (r11 == 1) {
                this.A0.addView(this.w0);
                zt ztVar2 = this.C0;
                if (ztVar2 != null) {
                    this.A0.addView(ztVar2);
                }
            } else {
                zt ztVar3 = this.C0;
                if (ztVar3 != null) {
                    this.y0.addView(ztVar3);
                }
                this.y0.addView(this.w0);
            }
        } else if (r11 == 3) {
            this.y0.addView(this.z0);
            this.y0.addView(this.w0);
        } else if (r11 == 4) {
            this.A0.addView(e7());
        }
        int iD = s20.d(F(), kb2.F);
        int iD2 = s20.d(F(), kb2.O) + (z ? iD : 0);
        int iD3 = s20.d(F(), kb2.b);
        ViewGroup.LayoutParams layoutParams = this.A0.getLayoutParams();
        layoutParams.height = (r11 == 2 || r11 == 3) ? 0 : iD2;
        this.A0.setLayoutParams(layoutParams);
        ViewGroup.LayoutParams layoutParams2 = this.y0.getLayoutParams();
        if (r11 == 3) {
            layoutParams2.height = iD3 + iD2;
        } else if (r11 == 1 || r11 == 4) {
            layoutParams2.height = 0;
        } else {
            if (r11 == 0 || !z) {
                iD = 0;
            }
            layoutParams2.height = iD3 + iD;
        }
        this.y0.setLayoutParams(layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.t0.getLayoutParams();
        boolean z3 = this.A0.getChildCount() > 0;
        layoutParams3.addRule(3, z3 ? this.A0.getId() : 0);
        layoutParams3.addRule(2, z3 ? 0 : this.y0.getId());
        this.t0.setLayoutParams(layoutParams3);
        O9(r11);
        if (this.q1 && this.X0 == 1) {
            this.s0.setTranslationY((r11 == 2 || r11 == 3) ? 0.0f : iD2);
        }
        this.W0 = r11;
        this.b1 = z;
        nm3.V(this.B0);
    }

    @Override // defpackage.vu
    public void Y(final String[] strArr, String str) {
        if (strArr == null || strArr.length == 0) {
            z(false);
        } else if (strArr.length == 1) {
            A6(strArr[0], str);
        } else {
            com.tuyafeng.support.dialog.a.m(F()).l0(g7()).M(strArr, new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: xn
                @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
                public final void a(View view, int i2, long j2) {
                    d.N4(this.a, strArr, view, i2, j2);
                }
            }, new com.tuyafeng.support.dialog.a.b() { // from class: yn
                @Override // com.tuyafeng.support.dialog.a.b
                public final boolean a(View view, int i2, long j2) {
                    return d.A3(this.a, strArr, view, i2, j2);
                }
            }).m0();
        }
    }

    public final void Y6(boolean z) {
        c9(z ? 0.0f : 1.0f);
        LinearLayout linearLayout = this.A0;
        if (z) {
            linearLayout.setVisibility(0);
            this.y0.setVisibility(0);
        } else {
            linearLayout.setVisibility(8);
            this.y0.setVisibility(8);
            this.t0.setTranslationY(0.0f);
            this.q0.o.setTranslationY(0.0f);
            ut utVar = this.D0;
            if (utVar != null) {
                utVar.setTranslationY(0.0f);
            }
            this.E0.N(0.0f);
        }
        this.q1 = z;
        if (z) {
            s7();
        } else {
            o9();
        }
    }

    public final void Y7(pq1 pq1Var) {
        pq1Var.a3(new g());
    }

    @Override // wk3.a
    public void Z(String str, String str2) {
        if (!to3.i(F(), str2)) {
            this.o0.r0();
        }
        if (this.o0.T1()) {
            wc1.b(str2, uu.G(str, str2));
        }
    }

    public final void Z7(int i2, int i3) {
        if (i2 != 21) {
            wg2.a().f(i2);
        }
        boolean z = false;
        switch (i2) {
            case 1:
                boolean zE = this.p0.e();
                boolean z2 = !zE;
                boolean zA = q73.a(F());
                if (z2 == zA && Build.VERSION.SDK_INT >= 29) {
                    ab2.p(F(), dc2.H5, !zE ? mb2.g1 : mb2.M);
                }
                this.p0.O0(z2, zA);
                D9();
                break;
            case 2:
            case 3:
            case 13:
                if (i2 == 13) {
                    s8();
                } else {
                    r8(i2 == 2);
                }
                break;
            case 4:
                this.O0.I();
                break;
            case 5:
                b9();
                break;
            case 6:
                this.o0.P1();
                break;
            case 7:
                x6();
                break;
            case 8:
                so3 so3VarF2 = this.p0.f2();
                boolean zL = so3VarF2.l();
                boolean z3 = !zL;
                ab2.s(F(), V0(!zL ? dc2.i7 : dc2.h7, U0(dc2.n3)), !zL ? mb2.p1 : mb2.q1);
                so3VarF2.K(z3);
                this.p0.T1(so3VarF2);
                this.o0.i1(true);
                if (!to3.k(F(), i7())) {
                    H8(z3);
                }
                break;
            case 10:
                B8(26);
                break;
            case 11:
                B8(14);
                break;
            case 12:
                B8(19);
                break;
            case 14:
                B8(15);
                break;
            case 15:
                B8(20);
                break;
            case 16:
                this.q0.postDelayed(new Runnable() { // from class: io
                    @Override // java.lang.Runnable
                    public final void run() {
                        d.K4(this.c);
                    }
                }, 100L);
                break;
            case 17:
                final String[] strArr = {U0(dc2.C6), U0(dc2.B6), U0(dc2.A6)};
                so3 so3VarF3 = this.p0.f2();
                final int i4 = so3VarF3.r() ? 2 : so3VarF3.q() ? 0 : 1;
                com.tuyafeng.support.dialog.a.m(F()).k0(dc2.E6).j0(strArr, i4, new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: jo
                    @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
                    public final void a(View view, int i5, long j2) {
                        d.m3(this.a, i4, strArr, view, i5, j2);
                    }
                }).m0();
                break;
            case 18:
                this.o0.q1();
                break;
            case 19:
                d9(false);
                break;
            case 20:
                this.o0.o1();
                break;
            case 21:
                V6();
                break;
            case 23:
                N7();
                break;
            case 24:
                G8();
                break;
            case 25:
                q8();
                break;
            case 26:
                u8();
                break;
            case 27:
                boolean zA2 = this.p0.f2().A();
                String strI7 = i7();
                if (sj3.a.u(strI7) && !p13.a.b(strI7) && kb3.c().b().B(strI7)) {
                    z = true;
                }
                if (!zA2) {
                    so3 so3VarF4 = this.p0.f2();
                    so3VarF4.b0(true);
                    this.p0.T1(so3VarF4);
                    if (z) {
                        G8();
                    }
                    ab2.p(F(), dc2.gc, mb2.L1);
                } else if (!z) {
                    FragmentUtils.i(this, qq2.class);
                } else {
                    r7();
                    u9(i7());
                }
                break;
            case 28:
                so3 so3VarF5 = this.p0.f2();
                boolean zG = so3VarF5.g();
                so3VarF5.E(!zG);
                this.p0.T1(so3VarF5);
                this.o0.h1();
                ab2.s(F(), V0(!zG ? dc2.i7 : dc2.h7, U0(dc2.y0)), !zG ? mb2.k : mb2.P);
                break;
            case 29:
                p9(false, 0);
                break;
            case 30:
                final int iE0 = this.p0.e0() - 1;
                com.tuyafeng.support.dialog.a.m(F()).k0(dc2.N9).h0(db2.f, iE0, new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: ko
                    @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
                    public final void a(View view, int i5, long j2) {
                        d.B4(this.a, iE0, view, i5, j2);
                    }
                }).m0();
                break;
            case 31:
                wb0.f(F(), this.p0, sg1.m().b(), sg1.f());
                break;
            case 32:
                E8();
                break;
            case 33:
                F8();
                break;
            case 34:
                V8();
                break;
            case 35:
                FragmentUtils.i(this, kr0.class);
                break;
            case 36:
                int i5 = i3 & 8;
                ReadModeController readModeController = this.k1;
                if (i5 == 0) {
                    readModeController.s();
                } else {
                    readModeController.p();
                }
                break;
            case 37:
                z8(i7());
                break;
            case 38:
                a9(!this.p0.a());
                break;
            case 39:
                m8();
                break;
            case 40:
                y6();
                break;
            case 41:
                I8();
                break;
        }
    }

    public final void Z8(boolean z) {
        he3.a("set fullscreen: %s", Boolean.valueOf(z));
        t93.q(f0().getWindow(), z);
        if (z) {
            return;
        }
        this.B0.setPadding(0, 0, 0, 0);
        this.A0.setPadding(0, 0, 0, 0);
        this.y0.setPadding(0, 0, 0, 0);
        this.w0.setPadding(0, 0, 0, 0);
    }

    @Override // s61.a
    public boolean a() {
        return this.l1;
    }

    @Override // ac.a
    public void a0(i1 i1Var, String str) {
        int iN7;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        int iA = i1Var.a();
        if (iA != ac.f) {
            if (iA == ac.g) {
                G().k();
                n9(str);
                return;
            }
            return;
        }
        String strTrim = str.trim();
        if (strTrim.isEmpty() || (iN7 = n7(G(), strTrim)) == 1) {
            return;
        }
        String strU0 = this.p0.U0();
        if (iN7 == 0) {
            sj3 sj3Var = sj3.a;
            if (sj3Var.v(strTrim)) {
                t8(sj3Var.x(strTrim, strU0), true);
                return;
            }
        }
        Q8(strTrim, strU0, this.p0.J2(), true);
    }

    public final void a7(View view, eq3 eq3Var, boolean z) {
        if (!t93.a || eq3Var == null || view == null) {
            return;
        }
        if (!z) {
            view.setPadding(0, 0, 0, 0);
        } else {
            fh1 fh1VarG = eq3Var.g(eq3.m.g() | eq3.m.b() | eq3.m.a());
            view.setPadding(fh1VarG.a, fh1VarG.b, fh1VarG.c, (!this.A1 || this.r0.h()) ? fh1VarG.d : 0);
        }
    }

    public final void a8(int i2, int i3) {
        if (i2 == 1) {
            FragmentUtils.i(this, ou1.class);
            return;
        }
        if (i2 == 2) {
            g8();
            return;
        }
        if (i2 == 3) {
            p8();
            return;
        }
        if (i2 == 4) {
            this.O0.N(new Runnable() { // from class: eo
                @Override // java.lang.Runnable
                public final void run() {
                    this.c.r7();
                }
            });
            return;
        }
        if (i2 == 16) {
            FragmentUtils.i(this, df3.class);
            return;
        }
        if (i2 == 17) {
            FragmentUtils.i(this, gg1.class);
            return;
        }
        if (i2 == 19) {
            FragmentUtils.i(this, qk3.class);
            return;
        }
        if (i2 == 20 || i2 == 23) {
            FragmentUtils.i(this, ja0.class);
            return;
        }
        if (i2 == 33) {
            this.j1.u();
            return;
        }
        if (i2 == 36) {
            if ((i3 & 8) != 0) {
                x9();
                return;
            } else {
                FragmentUtils.i(this, pe2.class);
                return;
            }
        }
        if (i2 == 39) {
            FragmentUtils.i(this, p60.class);
            return;
        }
        switch (i2) {
            case 6:
                z8(i7());
                break;
            case 7:
                V8();
                break;
            case 8:
                d9(this.p0.f2().l());
                break;
            case 9:
                this.o0.q1();
                break;
            case 10:
                FragmentUtils.i(this, kr0.class);
                break;
            default:
                switch (i2) {
                    case 26:
                        FragmentUtils.i(this, p23.class);
                        break;
                    case 27:
                        FragmentUtils.i(this, qq2.class);
                        break;
                    case 28:
                        FragmentUtils.i(this, e2.class);
                        break;
                    case 29:
                        FragmentUtils.i(this, xc3.class);
                        break;
                }
                break;
        }
    }

    public final void a9(boolean z) {
        if (this.l1 == z) {
            return;
        }
        this.l1 = z;
        this.p0.P(z);
        K9(i7());
        if (z) {
            Z8(true);
            L9();
            u7();
        } else {
            s9();
            Z8(this.p0.E1());
            this.s0.postDelayed(new Runnable() { // from class: zn
                @Override // java.lang.Runnable
                public final void run() {
                    this.c.L9();
                }
            }, 200L);
        }
        ab2.s(F(), z ? U0(dc2.T5) : V0(dc2.h7, U0(dc2.R5)), mb2.x0);
        F9();
    }

    @Override // defpackage.vu
    public void b(int i2) {
        this.o0.H1(this.L0.k(i2));
        this.L0.b(i2);
    }

    @Override // ud3.a
    public void b0(int i2) {
        H9(i2, true);
    }

    public SslCertificate b7() {
        d5 d5VarD = this.L0.d();
        if (d5VarD == null) {
            return null;
        }
        return d5VarD.v();
    }

    public final void b8(final xo2 xo2Var) {
        final f5 f5VarG = G();
        if (f5VarG == null) {
            return;
        }
        f5VarG.evaluateJavascript(dl3.a.m(this.Q0.n()), new ValueCallback() { // from class: sn
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                d.H3(xo2Var, (String) obj);
            }
        });
        xo2Var.m3(new xo2.a() { // from class: tn
            @Override // xo2.a
            public final void a(String str, String str2) {
                d.E3(this.a, f5VarG, str, str2);
            }
        });
    }

    public final void b9() {
        boolean zS = this.p0.f2().s();
        boolean z = zS && (i() > 1 || B6() || C6());
        if (!zS) {
            U6();
        } else if (z) {
            com.tuyafeng.support.dialog.a.m(F()).k0(dc2.B1).O(dc2.T1).d0(dc2.A1, new com.tuyafeng.support.dialog.a.c() { // from class: uo
                @Override // com.tuyafeng.support.dialog.a.c
                public final void a(View view, a.d dVar) {
                    this.a.N6(false);
                }
            }).V(dc2.u7, new View.OnClickListener() { // from class: vo
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.N6(true);
                }
            }).m0();
        } else {
            N6(true);
        }
    }

    @Override // defpackage.vu
    public List c() {
        return this.L0.c();
    }

    @Override // wk3.a
    public void c0(f5 f5Var) {
        if (f5Var == null && this.s0.getChildCount() == 0) {
            return;
        }
        if (this.s0.getChildCount() == 1 && this.s0.getChildAt(0) == f5Var) {
            return;
        }
        this.E0.E();
        this.s0.removeAllViews();
        if (f5Var == null) {
            return;
        }
        f5Var.setFocusable(true);
        this.s0.addView(f5Var);
    }

    public final float c7() {
        FrameLayout frameLayout = this.q0.o;
        if (frameLayout.getChildCount() == 1 && (frameLayout.getChildAt(0) instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) frameLayout.getChildAt(0);
            if (viewGroup.getChildCount() != 0 && (viewGroup.getChildAt(0).getLayoutParams() instanceof FrameLayout.LayoutParams)) {
                return (((FrameLayout.LayoutParams) viewGroup.getChildAt(0).getLayoutParams()).gravity & 80) == 80 ? this.y0.getHeight() : -this.A0.getHeight();
            }
        }
        return 0.0f;
    }

    public final void c8(w03 w03Var) {
        final WeakReference weakReference = new WeakReference(w03Var);
        ReadModeController readModeController = this.k1;
        if (readModeController != null) {
            readModeController.n(new a03() { // from class: vn
                @Override // defpackage.a03
                public final void a(Object obj) {
                    d.v4(weakReference, (Integer) obj);
                }
            });
        }
        w03Var.g3(new f());
    }

    public final void c9(float f2) {
        float f3 = 0.0f;
        this.r1 = this.X0 == 1 ? Math.max(0.0f, Math.min(1.0f, f2)) : 0.0f;
        int height = this.A0.getHeight();
        int height2 = this.y0.getHeight();
        FrameLayout frameLayout = this.s0;
        if (this.X0 == 1) {
            f3 = height * (1.0f - this.r1);
        }
        frameLayout.setTranslationY(f3);
        L8();
        this.A0.setTranslationY((-this.r1) * height);
        float f4 = height2;
        this.y0.setTranslationY(this.r1 * f4);
        ProgressBar progressBar = this.t0;
        float f5 = this.r1;
        if (this.A0.getChildCount() > 0) {
            height2 = -height;
        }
        progressBar.setTranslationY(f5 * height2);
        ut utVar = this.D0;
        if (utVar != null) {
            utVar.setTranslationY(this.r1 * f4);
        }
        this.E0.N(this.r1 * f4);
        this.q0.o.setTranslationY(this.r1 * c7());
    }

    @Override // defpackage.vu
    public d5 d() {
        c5 c5Var = this.L0;
        if (c5Var == null) {
            return null;
        }
        return c5Var.d();
    }

    @Override // defpackage.vu
    public void d0(int i2, int i3, int i4, View.OnClickListener onClickListener) {
        ab2.q(F(), i2, i3, i4, onClickListener);
    }

    public final int d7() {
        ViewGroup viewGroup = this.B0;
        int iMin = viewGroup == null ? 0 : Math.min(viewGroup.getMeasuredWidth(), this.B0.getMeasuredHeight());
        if (iMin == 0) {
            iMin = sn3.l(F());
        }
        return (!this.Z0 || this.W0 == 0) ? iMin : Math.min(iMin - sn3.f(F(), 96.0f), sn3.f(F(), 384.0f));
    }

    public final void d8(fb3 fb3Var) {
        c5 c5Var = this.L0;
        if (c5Var == null) {
            return;
        }
        fb3Var.l3(c5Var.c(), this.L0.l());
        fb3Var.k3(new i());
    }

    public final void d9(final boolean z) {
        int iQ;
        final String strI7 = i7();
        sj3 sj3Var = sj3.a;
        final String strF = sj3Var.f(strI7);
        final o03 o03VarK = sg1.k();
        g03 g03VarF = (z || !sj3Var.u(strI7) || to3.k(F(), strI7)) ? null : o03VarK.f(strF, true);
        final xt1 xt1VarC = (g03VarF == null || !g03VarF.s()) ? null : q03.c(g03VarF);
        final List listE = tk3.e(F());
        if (z) {
            for (int size = listE.size() - 1; size >= 0; size--) {
                int iD = ((rw2) listE.get(size)).d();
                if (iD < 0 && !tk3.f(iD)) {
                    listE.remove(size);
                }
            }
        }
        if (xt1VarC != null) {
            listE.add(0, rw2.l(-1000, V0(dc2.a3, tk3.d(F(), this.p0.h0())), null));
            String strC = xt1VarC.c(null);
            if (!TextUtils.isEmpty(strC)) {
                listE.add(rw2.l(-999, U0(dc2.A), strC));
            }
        }
        if (xt1VarC != null) {
            iQ = xt1VarC.j();
        } else {
            r82 r82Var = this.p0;
            iQ = z ? r82Var.Q() : r82Var.h0();
        }
        int size2 = listE.size();
        final String[] strArr = new String[size2];
        int size3 = -1;
        for (int i2 = 0; i2 < size2; i2++) {
            strArr[i2] = ((rw2) listE.get(i2)).g();
            if (iQ == ((rw2) listE.get(i2)).d()) {
                size3 = i2;
            }
        }
        if (size3 < 0 && xt1VarC != null && iQ > 0 && !TextUtils.isEmpty(xt1VarC.c(null))) {
            size3 = listE.size() - 1;
        }
        final int i3 = iQ;
        com.tuyafeng.support.dialog.a.m(F()).l0(xt1VarC != null ? V0(dc2.Ff, strF) : U0(z ? dc2.Gf : dc2.w)).j0(strArr, size3, new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: bp
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i4, long j2) {
                d.U4(this.a, listE, i3, xt1VarC, o03VarK, strF, z, strI7, strArr, view, i4, j2);
            }
        }).m0();
    }

    @Override // defpackage.vu
    public int e(int i2) {
        return this.L0.e(i2);
    }

    public final pe3 e7() {
        pe3 pe3Var = this.L1;
        if (pe3Var == null) {
            pe3Var = new pe3(F());
            pe3Var.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            pe3Var.setTitle(U0(dc2.rf));
            Bundle bundleT0 = t0();
            if (bundleT0 != null) {
                Bitmap bitmap = (Bitmap) pv.a(bundleT0, "android.support.customtabs.extra.CLOSE_BUTTON_ICON", Bitmap.class);
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: mm
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.a.f0().finish();
                    }
                };
                if (bitmap == null) {
                    pe3Var.r(mb2.F, dc2.W5, onClickListener);
                } else {
                    pe3Var.s(new BitmapDrawable(O0(), bitmap), U0(dc2.W5), onClickListener);
                }
                Bundle bundle = bundleT0.getBundle("android.support.customtabs.extra.ACTION_BUTTON_BUNDLE");
                if (bundle != null) {
                    Bitmap bitmap2 = (Bitmap) pv.a(bundle, "android.support.customtabs.customaction.ICON", Bitmap.class);
                    String string = bundle.getString("android.support.customtabs.customaction.DESCRIPTION");
                    final PendingIntent pendingIntent = (PendingIntent) pv.a(bundle, "android.support.customtabs.customaction.PENDING_INTENT", PendingIntent.class);
                    pe3Var.f(new ds1(2, string), bitmap2 == null ? null : new BitmapDrawable(O0(), bitmap2), new View.OnClickListener() { // from class: nm
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.a.U8(pendingIntent);
                        }
                    });
                } else {
                    pe3Var.g(new ds1(990, U0(dc2.Vc), mb2.U1), new View.OnClickListener() { // from class: om
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            d.F4(this.a, view);
                        }
                    });
                }
                pe3Var.g(new ds1(991, U0(dc2.m8), mb2.l1), new View.OnClickListener() { // from class: pm
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.a.i9(view);
                    }
                });
            }
            this.L1 = pe3Var;
        }
        return pe3Var;
    }

    public void e8(boolean z) {
        if (this.p0.E1()) {
            Z8(true);
        }
    }

    public final void e9(boolean z) {
        if (X0() == null) {
            return;
        }
        if (!this.l1 && z) {
            ((c03) nz2.k(new Callable() { // from class: km
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return d.S2(this.c);
                }
            }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: lm
                @Override // defpackage.l20
                public final void accept(Object obj) {
                    d.Y4(this.c, (List) obj);
                }
            }, new qx2());
        } else if (this.D0 != null) {
            K9(null);
            this.D0 = null;
        }
    }

    @Override // defpackage.vu
    public int f() {
        return this.L0.l();
    }

    public final xc1 f7(String str) {
        try {
            return sg1.f().e(Integer.parseInt(str));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public final int f8(f5 f5Var, final String str) {
        final Intent intentG;
        String strA;
        Uri uri = Uri.parse(str);
        String scheme = uri.getScheme();
        if (scheme == null) {
            return 0;
        }
        String lowerCase = scheme.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        switch (lowerCase) {
            case "view-source":
            case "ftp":
            case "data":
            case "file":
            case "http":
            case "about":
            case "https":
            case "javascript":
                return 0;
            case "mailto":
                MailTo mailTo = MailTo.parse("mailto:".concat(str.substring(scheme.length() + 1)));
                intentG = rh1.g(mailTo.getTo(), mailTo.getSubject(), mailTo.getBody(), mailTo.getCc());
                break;
            case "tg":
                intentG = rh1.c(F(), str.startsWith("//", scheme.length() + 1) ? str : "tg://".concat(str.substring(scheme.length() + 1)));
                break;
            case "sms":
            case "tel":
                intentG = new Intent("android.intent.action.VIEW", uri);
                break;
            default:
                intentG = rh1.c(F(), str);
                break;
        }
        if (intentG == null) {
            return 2;
        }
        int iL0 = this.o0.L0(f5Var == null ? i7() : f5Var.getUrl());
        if (iL0 == 2 || !I7() || (strA = rh1.a(F(), intentG)) == null) {
            return 2;
        }
        if (iL0 == 1) {
            return A9(intentG) ? 1 : 2;
        }
        new q61.b(f0()).h(mb2.f0).k(strA.isEmpty() ? U0(dc2.r8) : V0(dc2.Q1, strA)).b(dc2.U8).e(new View.OnClickListener() { // from class: ep
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.A9(intentG);
            }
        }).f(new View.OnLongClickListener() { // from class: fp
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return d.F3(this.a, str, intentG, view);
            }
        }).a().q();
        return 1;
    }

    public final boolean f9(String str) {
        return d1() && I7() && !o7() && !G7() && !this.l1 && !this.o1 && i() <= 1 && to3.m(F(), str);
    }

    @Override // defpackage.vu
    public void g0(String str) {
        com.tuyafeng.support.dialog.a aVarV = com.tuyafeng.support.dialog.a.m(F()).k0(dc2.Xb).h(0, str, dc2.Be, 1).d0(dc2.U8, new com.tuyafeng.support.dialog.a.c() { // from class: rn
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                d.B3(this.a, view, dVar);
            }
        }).V(dc2.U0, null);
        aVarV.z(dc2.Tb, this.p0.u().p());
        aVarV.m0();
    }

    public final String g7() {
        d5 d5VarD = this.L0.d();
        if (d5VarD == null) {
            return null;
        }
        return d5VarD.getTitle();
    }

    public final void g8() {
        K7();
        bj.p3().f3(u0(), bj.class.getSimpleName());
    }

    public final void g9(ap0 ap0Var) {
        I0().z1("bookmarkDialogResult2", this, new v51() { // from class: wn
            @Override // defpackage.v51
            public final void a(String str, Bundle bundle) {
                d.d3(this.a, str, bundle);
            }
        });
        ap0Var.f3(u0(), ap0.class.getSimpleName());
    }

    @Override // defpackage.vu
    public void h(fa3 fa3Var, int i2, boolean z) {
        d5 d5VarD = this.L0.d();
        d5 d5VarH = this.L0.h(fa3Var, i2, z);
        if (this.o1) {
            d5VarH.w();
        }
        if (fa3Var instanceof ba3) {
            this.o0.n0(((ba3) fa3Var).c(), d5VarH == null ? -1 : d5VarH.getId(), z);
        }
        if (d5VarH == null || !z || d5VarD == null || d5VarD.p()) {
            return;
        }
        this.o0.J1(d5VarD);
    }

    @Override // s61.a
    public void h0(boolean z) {
        this.s0.setVisibility(z ? 4 : 0);
        Z8(z || this.l1 || this.p0.E1());
        if (!z && d1() && !k1()) {
            X8(this.p0.t0(), this.p0.u().t());
        }
        if (z) {
            t7(false);
        } else if (!this.l1 && !p62.d(v0())) {
            s9();
        }
        F9();
    }

    public final String h7(String str) {
        return uu.G(g7(), str);
    }

    public final void h8(final String str, final String str2) {
        ((c03) nz2.k(new Callable() { // from class: ip
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return d.a4(str, str2);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(this))).a(new l20() { // from class: sk
            @Override // defpackage.l20
            public final void accept(Object obj) {
                d.b3(this.c, (f12) obj);
            }
        }, new qx2());
    }

    public final void h9(final String str) {
        final String strG = sj3.a.g(str);
        if (strG == null || strG.isEmpty()) {
            return;
        }
        final String strV = uu.v(str);
        if (strV == null || strV.isEmpty()) {
            com.tuyafeng.support.dialog.a.m(F()).l0(V0(dc2.s2, strG)).O(dc2.G8).d0(dc2.U8, null).m0();
        } else {
            com.tuyafeng.support.dialog.a.m(F()).l0(V0(dc2.s2, strG)).P(strV).d0(dc2.u2, new com.tuyafeng.support.dialog.a.c() { // from class: gp
                @Override // com.tuyafeng.support.dialog.a.c
                public final void a(View view, a.d dVar) {
                    ab2.b(this.a.F(), strV, dc2.D2);
                }
            }).V(dc2.U0, null).Z(dc2.d3, new View.OnClickListener() { // from class: hp
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    d.w3(this.a, str, strG, view);
                }
            }).m0();
        }
    }

    @Override // defpackage.vu
    public int i() {
        c5 c5Var = this.L0;
        if (c5Var == null) {
            return 0;
        }
        return c5Var.i();
    }

    public final String i7() {
        d5 d5VarD = this.L0.d();
        if (d5VarD == null) {
            return null;
        }
        return d5VarD.getUrl();
    }

    public final void i8(String str) {
        K7();
        bj.q3(str).f3(u0(), bj.class.getSimpleName());
    }

    public final void i9(View view) {
        ArrayList arrayList = new ArrayList();
        final HashMap map = new HashMap();
        Bundle bundleT0 = t0();
        ArrayList arrayListB = bundleT0 == null ? null : pv.b(bundleT0, "android.support.customtabs.extra.MENU_ITEMS", Bundle.class);
        if (arrayListB != null) {
            int size = arrayListB.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayListB.get(i3);
                i3++;
                Bundle bundle = (Bundle) obj;
                String string = bundle.getString("android.support.customtabs.customaction.MENU_ITEM_TITLE");
                PendingIntent pendingIntent = (PendingIntent) pv.a(bundle, "android.support.customtabs.customaction.PENDING_INTENT", PendingIntent.class);
                if (string != null && pendingIntent != null) {
                    i2++;
                    map.put(Integer.valueOf(i2), pendingIntent);
                    arrayList.add(new ds1(i2, string, mb2.q));
                }
            }
        }
        arrayList.add(new ds1(999, U0(dc2.K9), mb2.C1));
        pe3 pe3Var = this.L1;
        if (pe3Var != null && pe3Var.findViewById(990) == null) {
            arrayList.add(new ds1(990, U0(dc2.Vc), mb2.U1));
        }
        arrayList.add(new ds1(994, U0(dc2.g), mb2.m));
        arrayList.add(new ds1(993, U0(dc2.B5), mb2.p0));
        arrayList.add(new ds1(996, U0(dc2.Je), mb2.i2));
        boolean zA = this.p0.f2().A();
        String strI7 = i7();
        if (zA && sj3.a.u(strI7) && !p13.a.b(strI7) && kb3.c().b().B(strI7)) {
            arrayList.add(new ds1(997, U0(dc2.dg), mb2.L1));
        }
        arrayList.add(new ds1(992, U0(dc2.z2), mb2.J));
        arrayList.add(new ds1(998, U0(dc2.s9), mb2.f0));
        arrayList.add(new ds1(995, U0(dc2.m9), mb2.N0));
        com.tuyafeng.support.dialog.a.m(F()).I(arrayList, new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: lo
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view2, int i4, long j2) {
                d.o4(this.a, map, view2, i4, j2);
            }
        }).r0(view);
    }

    @Override // defpackage.vu
    public void j(int i2) {
        d5 d5VarD = d();
        if (!this.L0.j(i2) || d5VarD == null || d5VarD.p()) {
            return;
        }
        this.o0.J1(d5VarD);
    }

    public final n4 j7() {
        f5 f5VarG = G();
        if (f5VarG == null) {
            return null;
        }
        return new n4(f5VarG);
    }

    public final void j8(final String str) {
        ((c03) nz2.k(new Callable() { // from class: yk
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return f12.f(sg1.d().h(str));
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(this))).a(new l20() { // from class: zk
            @Override // defpackage.l20
            public final void accept(Object obj) {
                d.n4(this.c, (f12) obj);
            }
        }, new qx2());
    }

    public final void j9() {
        u0().q().c(ub2.W, wa3.class, G6((this.W0 == 1 ? 48 : 80) | 8388613).h(-1).a(), null).g(null).i();
        v9();
        s7();
    }

    @Override // ac.a
    public boolean k(f5 f5Var, String str) {
        return n7(f5Var, str) != 0;
    }

    public final void k7() {
        d5 d5VarD = this.L0.d();
        if (r7() || d5VarD == null) {
            return;
        }
        if (d5VarD.i()) {
            if (d5VarD.p()) {
                d5VarD.r();
            }
            d5VarD.e();
        } else {
            if (to3.m(F(), d5VarD.getUrl())) {
                return;
            }
            this.o0.y0();
        }
    }

    public final void k8(String str) {
        K7();
        if (str != null) {
            String strTrim = str.trim();
            if (!strTrim.isEmpty()) {
                yg.O3(strTrim);
            }
        }
        FragmentUtils.k(this, hf2.class, hf2.h3(true, 1), "RecordContainerFragment");
    }

    public final void k9() {
        final String strI7 = i7();
        if (!URLUtil.isNetworkUrl(strI7)) {
            ab2.p(F(), dc2.sb, mb2.r2);
            return;
        }
        final String strG = ro1.g();
        boolean z = (gx.d() || m6.f()) && this.p0.C1() != -1;
        ArrayList arrayList = new ArrayList();
        if (z) {
            arrayList.add(new ds1(1, U0(dc2.l0)));
        }
        arrayList.add(new ds1(3, U0(dc2.X5)));
        com.tuyafeng.support.dialog.a.m(F()).k0(dc2.Je).I(arrayList, new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: hn
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i2, long j2) {
                d.V4(this.a, strI7, strG, view, i2, j2);
            }
        }).m0();
    }

    public final void l7() {
        d5 d5VarD = this.L0.d();
        if (r7() || d5VarD == null) {
            return;
        }
        if (!d5VarD.m()) {
            this.o0.Q0();
            return;
        }
        if (d5VarD.p()) {
            d5VarD.r();
        }
        d5VarD.k();
        this.o0.r0();
    }

    public final void l8() {
        r7();
        Context contextF = F();
        int iMin = Math.min((sn3.l(contextF) * 4) / 5, sn3.f(contextF, 600.0f));
        final com.tuyafeng.support.dialog.a aVarG = com.tuyafeng.support.dialog.a.m(contextF).k0(dc2.J1).Q(iMin).G(iMin);
        m mVar = new m(true, e00.f(i33.b(contextF, mb2.s2), e00.a(contextF, fb2.j)), contextF);
        mVar.q(new gz1() { // from class: vk
            @Override // defpackage.gz1
            public final void a(View view, int i2, Object obj) {
                d.i3(this.a, aVarG, view, i2, (aa3) obj);
            }
        });
        aVarG.u(aa3.class, mVar).m0();
        ((c03) nz2.k(new Callable() { // from class: wk
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return sg1.l().h();
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.b(Y0(), Lifecycle.Event.ON_DESTROY))).a(new l20() { // from class: xk
            @Override // defpackage.l20
            public final void accept(Object obj) {
                d.u4(aVarG, (List) obj);
            }
        }, new qx2());
    }

    public final void l9(wt0 wt0Var) {
        if (FragmentUtils.e(this)) {
            return;
        }
        u0().z1("fav_result", this, new v51() { // from class: al
            @Override // defpackage.v51
            public final void a(String str, Bundle bundle) {
                d.R4(this.a, str, bundle);
            }
        });
        wt0Var.f3(u0(), wt0.class.getSimpleName());
    }

    @Override // ac.a
    public lu1 m(WebView webView) {
        return new t(webView);
    }

    public final boolean m7(ClipData clipData) {
        int itemCount = clipData == null ? 0 : clipData.getItemCount();
        if (itemCount == 0) {
            return false;
        }
        CharSequence string = null;
        for (int i2 = 0; i2 < itemCount; i2++) {
            ClipData.Item itemAt = clipData.getItemAt(i2);
            if (itemAt.getUri() != null) {
                string = itemAt.getUri().toString();
            } else if (itemAt.getText() != null) {
                string = itemAt.getText();
            } else if (itemAt.getHtmlText() != null) {
                string = Build.VERSION.SDK_INT >= 24 ? Html.fromHtml(itemAt.getHtmlText(), 0).toString() : Html.fromHtml(itemAt.getHtmlText()).toString();
            }
            if (string != null && string.length() > 0) {
                break;
            }
        }
        if (string != null && string.length() != 0) {
            String string2 = string.toString();
            List listF = pi3.a.f(string2);
            if (listF.size() == 1) {
                y8((String) listF.get(0));
            } else {
                y8(string2);
            }
        }
        return true;
    }

    public final void m8() {
        String strJ0;
        if (gx.g() && ((strJ0 = this.p0.j0()) == null || strJ0.isEmpty())) {
            FragmentUtils.i(this, p60.class);
            return;
        }
        u0().z1("result", Y0(), new v51() { // from class: hm
            @Override // defpackage.v51
            public final void a(String str, Bundle bundle) {
                d.c4(this.a, str, bundle);
            }
        });
        final int i2 = (this.W0 == 1 ? 48 : 80) | 8388613;
        f5 f5VarG = G();
        final String strI7 = i7();
        final String strA = sg1.e().A(strI7);
        if (f5VarG == null || !f5VarG.getSettings().getJavaScriptEnabled() || !sj3.a.u(strI7)) {
            z30.q3(strA, i2).f3(u0(), null);
        } else {
            final String strG7 = g7();
            je2.a.i(new n4(f5VarG), new y61() { // from class: im
                @Override // defpackage.y61
                public final Object invoke(Object obj) {
                    return d.v3(this.c, strA, strI7, strG7, i2, (String) obj);
                }
            });
        }
    }

    public final void m9() {
        n9(null);
    }

    @Override // defpackage.vu
    public void n(final String str, final List list) {
        if (list == null || list.isEmpty()) {
            if (str == null || str.isEmpty()) {
                return;
            }
            com.tuyafeng.support.dialog.a.m(F()).k0(dc2.P8).P(str).d0(dc2.rc, new com.tuyafeng.support.dialog.a.c() { // from class: tl
                @Override // com.tuyafeng.support.dialog.a.c
                public final void a(View view, a.d dVar) {
                    this.a.R8(str);
                }
            }).V(dc2.U0, null).m0();
            return;
        }
        if (list.size() == 1) {
            this.o0.e1((String) list.get(0), true);
            return;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new ds1(arrayList.size(), (String) it.next(), mb2.J));
        }
        com.tuyafeng.support.dialog.a.m(F()).k0(dc2.P8).P(str).I(arrayList, new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: ul
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i2, long j2) {
                this.a.o0.e1((String) list.get(i2), true);
            }
        }).d0(dc2.b9, new com.tuyafeng.support.dialog.a.c() { // from class: vl
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                d.C4(this.a, list, view, dVar);
            }
        }).V(dc2.U0, null).m0();
    }

    public final int n7(final f5 f5Var, String str) {
        Object obj;
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        if (str.length() >= 6 && "via://".equalsIgnoreCase(str.substring(0, 6))) {
            str = "v://".concat(str.substring(6));
        }
        if (g43.r(str)) {
            j8(Uri.decode(str.substring(9)));
            return 1;
        }
        if (g43.s(str)) {
            p8();
            return 1;
        }
        if (!g43.x(str)) {
            if (str.startsWith("thunder://") || str.startsWith("qqdl://") || str.startsWith("flashget://")) {
                String strD = uu.D(str);
                if (!TextUtils.isEmpty(strD)) {
                    this.O0.K(new fl0.b().j(strD).k(this.p0.B1()).c("attachment").d(-1L).b());
                }
                return 1;
            }
            if (str.startsWith("baidubox://") || str.startsWith("baiduboxapp://") || str.startsWith("baiduboxlite://")) {
                return 2;
            }
            if (!str.startsWith("file://") || !"pdf".equals(sj3.a.d(str))) {
                return f8(f5Var, str);
            }
            FragmentUtils.j(this, k52.class, kv.b().e("pdfPath", str).a());
            return 1;
        }
        gl1 gl1Var = gl1.a;
        final String strD2 = gl1Var.d(str);
        final String strA = gl1Var.a(str);
        if (strD2 != null || strA != null) {
            if (f5Var != null && f5Var == G()) {
                final String url = f5Var.getUrl();
                if (!to3.i(F(), url)) {
                    return 1;
                }
                ((as1) pr1.i(new Callable() { // from class: nn
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return d.M4(this.c, strD2, strA);
                    }
                }).o(tk2.c()).l(j4.b()).q(ji2.a(Y0()))).a(new l20() { // from class: on
                    @Override // defpackage.l20
                    public final void accept(Object obj2) {
                        d.l4(this.c, f5Var, url, strD2, (String) obj2);
                    }
                }, new qx2());
            }
            return 1;
        }
        if (g43.j(str)) {
            final String strB = g43.b(str);
            sj3 sj3Var = sj3.a;
            if (sj3Var.u(strB)) {
                this.o0.l0(sj3Var.g(strB));
                this.B0.post(new Runnable() { // from class: pn
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.c.L7(strB);
                    }
                });
            }
            return 1;
        }
        if (g43.m(str)) {
            final String strF = g43.f(str);
            if (!TextUtils.isEmpty(strF) && !sj3.a.q(strF)) {
                this.B0.post(new Runnable() { // from class: qn
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.c.L7(strF);
                    }
                });
            }
            return 1;
        }
        if (g43.u(str)) {
            q8();
            return 1;
        }
        if (g43.w(str)) {
            FragmentUtils.i(this, s33.class);
            return 1;
        }
        if (g43.v(str)) {
            String strI = g43.i(str);
            if (strI == null || strI.isEmpty()) {
                x8();
            } else {
                T8(strI, true);
            }
            return 1;
        }
        if (g43.n(str)) {
            p8();
            return 1;
        }
        if (g43.l(str)) {
            this.O0.I();
            return 1;
        }
        if (g43.t(str)) {
            this.j1.u();
            return 1;
        }
        if (!g43.k(str)) {
            if (g43.q(str)) {
                s8();
            } else if (g43.p(str)) {
                this.o0.p1(6, null);
            } else if (g43.o(str)) {
                this.o0.R0();
            }
            return 1;
        }
        m22 m22VarG = g43.g(str);
        if (to3.c(F(), i7()) != 1 || (obj = m22VarG.a) == null) {
            k8((String) m22VarG.a);
        } else if (((String) obj).isEmpty()) {
            i8("");
        } else {
            h8((String) m22VarG.a, (String) m22VarG.b);
        }
        return 1;
    }

    public final void n8() {
        K7();
        if (this.Z0) {
            j9();
        } else {
            FragmentUtils.i(this, mark.via.download.a.class);
        }
    }

    public final void n9(String str) {
        EditText editText = (EditText) this.q0.o.findViewById(w21.m);
        if (editText != null) {
            editText.setText(str);
            return;
        }
        int i2 = this.W0;
        u0().q().c(ub2.W, u21.class, G6(((i2 == 1 || i2 == 4) ? 48 : 80) | 8388613).e("TEXT", str).a(), u21.v0).g(null).i();
        s7();
    }

    @Override // ku1.a
    public void o(f5 f5Var) {
        c5 c5Var;
        if (f5Var == null || (c5Var = this.L0) == null) {
            return;
        }
        int i2 = c5Var.i();
        for (int i3 = 0; i3 < i2; i3++) {
            d5 d5VarK = this.L0.k(i3);
            if (d5VarK != null && d5VarK.o() == f5Var) {
                this.o0.z0(i3);
                return;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void o1(int i2, int i3, Intent intent) {
        if (i2 != 911) {
            if (i2 == 111) {
                Q7(new ActivityResult(i3, intent));
            }
        } else {
            if (intent == null || !intent.hasExtra("data")) {
                return;
            }
            final String stringExtra = intent.getStringExtra("data");
            com.tuyafeng.support.dialog.a.m(F()).k0(dc2.P8).P(stringExtra).w(false).d0(dc2.U8, new com.tuyafeng.support.dialog.a.c() { // from class: ln
                @Override // com.tuyafeng.support.dialog.a.c
                public final void a(View view, a.d dVar) {
                    this.a.R8(stringExtra);
                }
            }).V(dc2.U0, null).Z(dc2.u2, new View.OnClickListener() { // from class: mn
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    d dVar = this.a;
                    ab2.c(dVar.F(), stringExtra, dVar.O0().getString(dc2.D2));
                }
            }).m0();
        }
    }

    public final boolean o7() {
        return u0().u0() > 0;
    }

    public final void o8() {
        final FragmentManager fragmentManagerU0 = u0();
        fragmentManagerU0.z1("favoriteChanged", Y0(), new v51() { // from class: sl
            @Override // defpackage.v51
            public final void a(String str, Bundle bundle) {
                d.q4(this.a, fragmentManagerU0, str, bundle);
            }
        });
        new yz0().f3(fragmentManagerU0, yz0.class.getSimpleName());
    }

    public final void o9() {
        if (this.l1 || this.u1 || !this.Y0 || this.q1 || o7()) {
            return;
        }
        if (this.v0 == null) {
            ny0 ny0Var = new ny0(F(), this.p0, new View.OnClickListener() { // from class: cn
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.s9();
                }
            }, new ny0.a() { // from class: dn
                @Override // ny0.a
                public final void a(int i2, int i3) {
                    this.a.B8(i3);
                }
            });
            this.v0 = ny0Var;
            ny0Var.setElevation(sn3.f(F(), 4.0f));
            this.B0.addView(this.v0, -1, -1);
        }
        nm3.c(this.v0).j(new Runnable() { // from class: en
            @Override // java.lang.Runnable
            public final void run() {
                d.O3(this.c);
            }
        }).h(0.0f).a(1.0f).d(160L).f();
        this.u1 = true;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.g1.p();
        super.onConfigurationChanged(configuration);
        int i2 = configuration.orientation;
        if (i2 != this.z1) {
            this.z1 = i2;
            he3.a("on configuration changed, orientation: %d", Integer.valueOf(i2));
            M6();
        }
        J9();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0015  */
    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i2) {
        int i3;
        if (this.L0 == null) {
            return;
        }
        if (i2 > 15) {
            if (i2 <= 80) {
                if (i2 < 60) {
                    return;
                }
                if (i2 <= 60) {
                    i3 = 2;
                }
            }
            i3 = 3;
        } else {
            if (i2 < 10) {
                return;
            }
            if (i2 > 10) {
                i3 = 2;
            } else {
                i3 = 1;
            }
        }
        he3.a("on trim memory, tab level: %d", Integer.valueOf(i3));
        for (d5 d5Var : this.L0.c()) {
            if (d5Var != null) {
                if (i3 != 1) {
                    if (i3 == 2) {
                        d5Var.l(d5Var.d() ? 4 : 2);
                    } else if (i3 == 3) {
                        d5Var.l(d5Var.d() ? 2 : 1);
                    }
                } else if (!d5Var.d()) {
                    d5Var.l(4);
                }
            }
        }
    }

    @Override // ac.a
    public void p(f5 f5Var, String str, String str2, String str3, String str4, long j2) {
        if (G7() || !l1()) {
            return;
        }
        this.O0.F(f5Var, str, str2, str3, str4, j2);
    }

    public final boolean p7() {
        return this.q0.c();
    }

    public final void p8() {
        K7();
        FragmentUtils.k(this, hf2.class, hf2.h3(true, 2), "RecordContainerFragment");
    }

    public final void p9(final boolean z, final int i2) {
        String strI7 = i7();
        int iP0 = this.o0.P0(strI7);
        int iB0 = this.p0.B0();
        boolean z2 = iP0 > 0 || z;
        if (z2 && iP0 == 0) {
            iP0 = iB0;
        }
        if (!z2) {
            iP0 = iB0;
        }
        LinearLayout linearLayout = new LinearLayout(F());
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(F());
        int iF = sn3.f(F(), 16.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, iF, 0, iF);
        textView.setLayoutParams(layoutParams);
        textView.setText(String.format(Locale.ROOT, "%d%%", Integer.valueOf(iP0)));
        textView.setGravity(17);
        textView.setTextSize(0, xd3.x(F()));
        textView.setTextColor(e00.a(F(), fb2.m));
        cc1 cc1Var = new cc1(new ContextThemeWrapper(f0(), fc2.j));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.bottomMargin = iF;
        cc1Var.setLayoutParams(layoutParams2);
        sn3.P(cc1Var, iF, 0);
        cc1Var.setMax(30);
        cc1Var.setProgress((iP0 - 50) / 5);
        if (!z2) {
            iB0 = 100;
        }
        cc1Var.setHighlightProgress((iB0 - 50) / 5);
        ce3.h(cc1Var);
        cc1Var.setMinimumHeight(sn3.f(F(), 2.0f));
        cc1Var.setOnSeekBarChangeListener(new C0042d(textView, z2, strI7));
        linearLayout.addView(textView);
        linearLayout.addView(cc1Var);
        if (z2) {
            TextView textView2 = new TextView(F());
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams3.setMargins(0, sn3.f(F(), 2.0f), 0, sn3.f(F(), 8.0f));
            textView2.setLayoutParams(layoutParams3);
            textView2.setText(dc2.X8);
            textView2.setGravity(17);
            textView2.setTextSize(0, xd3.z(F()));
            textView2.setTextColor(xd3.v(F()));
            linearLayout.addView(textView2);
        }
        com.tuyafeng.support.dialog.a.m(F()).B(linearLayout).b0(new DialogInterface.OnCancelListener() { // from class: ap
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                d.S4(this.c, z, i2, dialogInterface);
            }
        }).m0();
    }

    @Override // wk3.a
    public void q(String str, String str2, SslCertificate sslCertificate) {
        if (str2 != null) {
            int length = str2.length();
            str2 = g43.f(str2);
            if (length != str2.length()) {
                str = uu.E(str2);
            }
        }
        if (to3.k(F(), str2)) {
            this.z0.setTitle(str);
        } else {
            if (this.p0.b1() != 0 || this.b1) {
                return;
            }
            if (TextUtils.isEmpty(str)) {
                str = U0(dc2.rf);
            }
            this.z0.setTitle(uu.G(str, str2));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void q1(Context context) {
        super.q1(context);
        I0().l(this);
        f0().g().h(this, this.p1);
        u0().l(new u51() { // from class: xm
            @Override // defpackage.u51
            public final void Q(FragmentManager fragmentManager, Fragment fragment) {
                d.c3(this.c, fragmentManager, fragment);
            }
        });
        F().registerComponentCallbacks(this);
    }

    public final boolean q7() {
        d5 d5VarD = d();
        return d5VarD != null && fu1.c().g(d5VarD.getId());
    }

    public final void q8() {
        I0().z1("qrcode", this, new v51() { // from class: in
            @Override // defpackage.v51
            public final void a(String str, Bundle bundle) {
                d.t4(this.a, str, bundle);
            }
        });
        FragmentUtils.i(this, pk2.class);
    }

    public final void q9() {
        int i2 = this.W0;
        u0().q().c(ub2.W, pq1.class, G6(((i2 == 1 || i2 == 4) ? 48 : 80) | 8388613).a(), pq1.u0).g(null).i();
        s7();
    }

    @Override // defpackage.vu
    public boolean r(String str) {
        return k(G(), str);
    }

    public final boolean r7() {
        if (!o7()) {
            return false;
        }
        v7();
        u0().e1();
        o9();
        return true;
    }

    public final void r8(boolean z) {
        if (z) {
            k8(null);
        } else {
            p8();
        }
    }

    public final void r9() {
        if (r7()) {
            return;
        }
        final FragmentManager fragmentManagerU0 = u0();
        String simpleName = uq.class.getSimpleName();
        if (fragmentManagerU0.V0() || fragmentManagerU0.N0() || fragmentManagerU0.n0(simpleName) != null) {
            return;
        }
        fragmentManagerU0.z1("menu_result", Y0(), new v51() { // from class: zm
            @Override // defpackage.v51
            public final void a(String str, Bundle bundle) {
                d.M3(this.a, fragmentManagerU0, str, bundle);
            }
        });
        int i2 = this.W0 == 1 ? 48 : 80;
        uq.s3(i7(), g7(), d7(), i2 | 8388613).g3(fragmentManagerU0, simpleName);
    }

    public final void s7() {
        t7(true);
    }

    public final void s8() {
        K7();
        FragmentUtils.k(this, hf2.class, hf2.h3(true, 3), "RecordContainerFragment");
    }

    public final void s9() {
        if (this.X0 == 0 || this.A1) {
            return;
        }
        if (!this.q1 || this.r1 > 0.0f) {
            z6(true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        sg1.b(F()).f().a(this).a(this);
        this.j1 = new ReadAloudController(this, this.p0);
        this.k1 = new ReadModeController(this, this.p0, new co(this), new l());
        this.O0 = new DownloadController(this, this.G1, this.p0, new co(this), new l73() { // from class: qm
            @Override // defpackage.l73
            public final Object get() {
                return this.a.f1;
            }
        }, new w71() { // from class: rm
            @Override // defpackage.w71
            public final Object apply(Object obj) {
                return d.I3(this.a, (String) obj);
            }
        }, new Runnable() { // from class: sm
            @Override // java.lang.Runnable
            public final void run() {
                this.c.n8();
            }
        });
        for (Fragment fragment : u0().A0()) {
            if (fragment instanceof nl0) {
                ((nl0) fragment).q3(this.O0);
            }
        }
        this.S0 = new PageImageActions(this, this.o0, this.p0, new l73() { // from class: tm
            @Override // defpackage.l73
            public final Object get() {
                return this.a.d();
            }
        }, new l73() { // from class: um
            @Override // defpackage.l73
            public final Object get() {
                return this.a.f1;
            }
        });
        boolean z = false;
        if (t0() != null && t0().getBoolean("CUSTOM_TAB", false)) {
            z = true;
        }
        this.o1 = z;
        u0().m(new FragmentManager.m() { // from class: vm
            @Override // androidx.fragment.app.FragmentManager.m
            public /* synthetic */ void a(Fragment fragment2, boolean z2) {
                r51.b(this, fragment2, z2);
            }

            @Override // androidx.fragment.app.FragmentManager.m
            public /* synthetic */ void e(Fragment fragment2, boolean z2) {
                r51.d(this, fragment2, z2);
            }

            @Override // androidx.fragment.app.FragmentManager.m
            public /* synthetic */ void g() {
                r51.a(this);
            }

            @Override // androidx.fragment.app.FragmentManager.m
            public /* synthetic */ void h(v9 v9Var) {
                r51.c(this, v9Var);
            }

            @Override // androidx.fragment.app.FragmentManager.m
            public final void onBackStackChanged() {
                this.c.F9();
            }
        });
    }

    public final void t7(boolean z) {
        ny0 ny0Var;
        if (!this.u1 || (ny0Var = this.v0) == null) {
            return;
        }
        ny0Var.E(z);
        ny0 ny0Var2 = this.v0;
        if (z) {
            nm3.c(ny0Var2).i(new Runnable() { // from class: bm
                @Override // java.lang.Runnable
                public final void run() {
                    this.c.v0.setVisibility(8);
                }
            }).h(sn3.f(F(), 32.0f)).a(0.0f).d(160L).f();
        } else {
            ny0Var2.setVisibility(8);
        }
        this.u1 = false;
    }

    public final void t8(String str, boolean z) {
        d5 d5VarD = this.L0.d();
        if (d5VarD == null || z) {
            this.o0.e1(str, true);
        } else {
            d5VarD.u(str);
            d5VarD.n();
        }
        r7();
    }

    public final void t9(final String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        if (str.length() > 1024) {
            ab2.q(F(), dc2.C7, mb2.r2, dc2.z2, new View.OnClickListener() { // from class: zo
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ab2.a(this.a.F(), str);
                }
            });
        } else {
            ta2.o3(str).f3(u0(), null);
        }
    }

    @Override // defpackage.vu
    public void u(String str, int i2) {
        ab2.s(F(), str, i2);
    }

    public final void u7() {
        if (this.X0 == 0 || this.A1) {
            return;
        }
        if (this.q1 || this.r1 < 1.0f) {
            z6(false);
        }
    }

    public final void u8() {
        v8(2);
    }

    public final void u9(String str) {
        if (FragmentUtils.e(this)) {
            return;
        }
        if (to3.k(F(), str)) {
            str = null;
        }
        xo2.l3(str).f3(u0(), xo2.class.getSimpleName());
    }

    public final void v7() {
        if (this.q0.d()) {
            this.s0.setImportantForAccessibility(0);
        }
    }

    public final void v8(int i2) {
        String strI7 = i7();
        if (strI7 != null && !strI7.isEmpty()) {
            sj3 sj3Var = sj3.a;
            if (!sj3Var.m(strI7)) {
                final String strF = sj3Var.f(strI7);
                if (TextUtils.isEmpty(strF)) {
                    return;
                }
                I0().z1("result", this, new v51() { // from class: cp
                    @Override // defpackage.v51
                    public final void a(String str, Bundle bundle) {
                        d.A4(this.a, strF, str, bundle);
                    }
                });
                FragmentUtils.j(this, l23.class, l23.N3(strF, i2));
                return;
            }
        }
        FragmentUtils.i(this, p23.class);
    }

    public final void v9() {
        if (this.q0.g()) {
            this.s0.setImportantForAccessibility(4);
        }
    }

    @Override // wk3.a
    public void w(int i2) {
        int i3 = i2 + 20;
        this.q0.setProgress(i3);
        ku kuVar = this.z0;
        if (i3 >= 100) {
            kuVar.q(false, to3.m(F(), i7()));
        } else {
            kuVar.q(true, false);
        }
    }

    public final void w7() {
        H9(0, false);
        this.s0.setBackgroundColor(0);
        this.s0.setForeground(this.c1);
        this.o0.q0();
        this.o0.p0();
        this.o0.o0();
        if (this.p0.u().l()) {
            return;
        }
        t93.q(t93.h(v0()), false);
    }

    public final void w8(JSONObject jSONObject) {
        if (X0() == null) {
            return;
        }
        final FragmentManager fragmentManagerU0 = u0();
        f5 f5VarG = G();
        if (f5VarG == null || fragmentManagerU0.V0() || fragmentManagerU0.n0("translationSettingsResult") != null) {
            return;
        }
        try {
            final int id = f5VarG.getId();
            gg3 gg3VarD3 = gg3.D3(jSONObject);
            fragmentManagerU0.w("translationSettingsResult");
            fragmentManagerU0.z1("translationSettingsResult", Y0(), new v51() { // from class: rl
                @Override // defpackage.v51
                public final void a(String str, Bundle bundle) {
                    d.e3(this.a, fragmentManagerU0, id, str, bundle);
                }
            });
            gg3VarD3.g3(fragmentManagerU0, "translationSettingsResult");
        } catch (JSONException e2) {
            he3.j(e2);
        }
    }

    public final void w9() {
        com.tuyafeng.support.dialog.a.m(F()).k0(dc2.e1).P(uu.t(F(), b7())).d0(dc2.U8, null).m0();
    }

    @Override // defpackage.oz1
    public void x(d5 d5Var, int i2) {
        zt ztVar = this.C0;
        if (ztVar == null) {
            return;
        }
        ztVar.s(i2);
    }

    @Override // androidx.fragment.app.Fragment
    public View x1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        he3.a("BrowserFragment::onCreateView", new Object[0]);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        nq nqVar = new nq(F());
        nqVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.q0 = nqVar;
        he3.a("BrowserFragment::onCreateView, cost time: %d", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        return nqVar;
    }

    public final void x6() {
        String strI7 = i7();
        String strH7 = h7(strI7);
        if (strH7 == null || strH7.isEmpty()) {
            strH7 = U0(dc2.rf);
        }
        R6(strI7, strH7);
    }

    public final void x7() {
        f20 f20Var = new f20(new Runnable() { // from class: bo
            @Override // java.lang.Runnable
            public final void run() {
                d.f3(this.c);
            }
        });
        this.M0 = f20Var;
        f20Var.b(F());
    }

    public final void x8() {
        y8("");
    }

    public final void x9() {
        String strI7 = i7();
        if (to3.k(F(), strI7)) {
            return;
        }
        String strH7 = h7(strI7);
        sj3 sj3Var = sj3.a;
        boolean zU = sj3Var.u(strI7);
        if (!zU && strI7 != null && strI7.length() > 0) {
            int length = strI7.length();
            strI7 = g43.f(strI7);
            if (length != strI7.length()) {
                strH7 = sj3Var.g(strI7);
            }
        }
        int i2 = ((!zU || b7() == null) ? 0 : 1) | (zU && this.o0.T0(strI7) ? 2 : 0);
        int i3 = this.W0;
        u0().q().c(ub2.W, w03.class, G6(((i3 == 2 || i3 == 3) ? 80 : 48) | 8388611).e("title", strH7).e("url", strI7).d("flag", i2).a(), null).g(null).i();
        v9();
        s7();
    }

    @Override // defpackage.oz1
    public void y(d5 d5Var, int i2) {
        r7();
        if (this.L0.i() > 1) {
            this.x0.g();
        }
        O7();
        zt ztVar = this.C0;
        if (ztVar == null) {
            return;
        }
        ztVar.t(i2);
    }

    @Override // androidx.fragment.app.Fragment
    public void y1() {
        this.M0.a(F());
        F().unregisterReceiver(this.F0);
        this.J1.c();
        super.y1();
    }

    public final void y6() {
        String strI7 = i7();
        if (to3.k(F(), strI7)) {
            S6("https://", null);
        } else {
            S6(strI7, g7());
        }
    }

    public final void y7() {
        this.F0 = new n();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("mark.via.MEDIA_PLAY");
        intentFilter.addAction("mark.via.MEDIA_FASTFORWARD");
        intentFilter.addAction("mark.via.MEDIA_REWIND");
        if (Build.VERSION.SDK_INT >= 33) {
            F().registerReceiver(this.F0, intentFilter, 4);
        } else {
            F().registerReceiver(this.F0, intentFilter);
        }
    }

    public final void y8(String str) {
        if (I7()) {
            int i2 = this.W0;
            boolean z = (i2 == 2 || i2 == 3) ? false : true;
            String strI7 = i7();
            ut utVar = this.D0;
            m22 m22VarH = utVar == null ? null : utVar.h(strI7);
            String str2 = m22VarH == null ? null : (String) m22VarH.b;
            rw2 rw2Var = m22VarH == null ? null : (rw2) m22VarH.a;
            int iD = (rw2Var == null || !TextUtils.isEmpty(str)) ? 0 : rw2Var.d();
            boolean z2 = !this.o0.T1();
            androidx.fragment.app.h hVarX = I0().q().x(true);
            int i3 = bb2.a;
            int i4 = bb2.g;
            hVarX.v(i3, i4, i4, bb2.b).c(FragmentUtils.a, nj3.class, nj3.t3(str, strI7, str2, iD, z, z2), "UrlInputFragment").g(null).i();
        }
    }

    public final void y9() {
        u0().q().c(ub2.W, fb3.class, G6((this.W0 == 1 ? 48 : 80) | 8388613).d("max_height", this.q0.o.getHeight() - sn3.f(F(), 16.0f)).a(), null).g(null).i();
        v9();
        s7();
    }

    @Override // be.a
    public void z(final boolean z) {
        if (!this.a1 || z == this.E1) {
            return;
        }
        this.E1 = z;
        this.z0.post(new Runnable() { // from class: so
            @Override // java.lang.Runnable
            public final void run() {
                this.c.z0.r(!z, true);
            }
        });
    }

    public final void z6(boolean z) {
        D8();
        this.q1 = z;
        float f2 = z ? 0.0f : 1.0f;
        if (Math.abs(this.r1 - f2) < 0.001f) {
            Y6(z);
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.r1, f2);
        this.s1 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(Math.max(1L, (long) (Math.abs(f2 - this.r1) * 180.0f)));
        valueAnimatorOfFloat.setInterpolator(xd3.c());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: gn
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                d.y3(this.a, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new o(valueAnimatorOfFloat, z));
        valueAnimatorOfFloat.start();
    }

    public final void z7() {
        int i2;
        int iE0 = this.p0.e0();
        if (iE0 == 2) {
            i2 = 10;
        } else if (iE0 != 3) {
            i2 = iE0 != 4 ? 2 : 0;
        } else {
            i2 = 1;
        }
        x93.i(F(), i2);
        this.O0.P();
        boolean zA = this.p0.A();
        this.a1 = zA;
        this.z0.r((zA && q7()) ? false : true, false);
        this.y1 = this.p0.o2();
        L9();
        X8(this.p0.t0(), this.p0.u().t());
        this.Y0 = this.p0.k2() == 2;
        this.q0.h();
        J9();
        this.c1.setColor(Color.argb((!this.p0.e() || this.V0) ? 0 : this.p0.g2(), 0, 0, 0));
        int i3 = sn3.y(this.p0.Y()) ? 128 : 64;
        if (!this.p0.e()) {
            i3 = 0;
        }
        this.q0.setWindowFilterColor(Color.argb(Math.max(i3, (int) ((this.p0.E2().b() / 100.0f) * 255.0f)), 0, 0, 0));
        this.o0.U0();
        e9(this.p0.u().r());
        od3.f(this.z0);
        this.o0.e2();
        PassController passController = this.E0;
        ViewGroup viewGroup = this.B0;
        View view = this.D0;
        if (view == null) {
            view = this.q0;
        }
        passController.I(viewGroup, view);
    }

    public final void z8(String str) {
        Intent intentF = rh1.f(F(), str);
        if (intentF == null) {
            ab2.p(F(), dc2.i9, mb2.r2);
            return;
        }
        try {
            L2(intentF);
        } catch (ActivityNotFoundException unused) {
            ab2.p(F(), dc2.i9, mb2.r2);
        }
    }

    public final void z9(int i2, int i3) {
        f5 f5VarG = G();
        if (f5VarG == null || f5VarG.getWidth() <= 0 || f5VarG.getHeight() <= 0) {
            return;
        }
        int[] iArr = new int[2];
        f5VarG.getLocationOnScreen(iArr);
        vp3.g(f5VarG, a00.a(v0(), (i2 - iArr[0]) / f5VarG.getWidth(), (i3 - iArr[1]) / f5VarG.getHeight()));
    }
}
