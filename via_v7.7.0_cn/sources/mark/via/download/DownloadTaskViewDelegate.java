package mark.via.download;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import defpackage.bc2;
import defpackage.ci2;
import defpackage.dc2;
import defpackage.dw1;
import defpackage.e00;
import defpackage.f53;
import defpackage.fb2;
import defpackage.ge3;
import defpackage.hi1;
import defpackage.i33;
import defpackage.ib2;
import defpackage.j4;
import defpackage.ln0;
import defpackage.m22;
import defpackage.mb2;
import defpackage.mz2;
import defpackage.nm3;
import defpackage.nz2;
import defpackage.od3;
import defpackage.qk2;
import defpackage.ql0;
import defpackage.rl0;
import defpackage.s20;
import defpackage.sn3;
import defpackage.tk2;
import defpackage.ub2;
import defpackage.uu;
import defpackage.v10;
import defpackage.wj0;
import defpackage.xc0;
import defpackage.xd3;
import defpackage.yb2;
import defpackage.yz2;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import mark.via.download.DownloadTaskViewDelegate;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class DownloadTaskViewDelegate extends hi1 {
    public final Map c = new LinkedHashMap<j, ln0>(64, 0.75f, true) { // from class: mark.via.download.DownloadTaskViewDelegate.1
        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<j, ln0> entry) {
            return size() > 64;
        }
    };
    public final Set e = Collections.synchronizedSet(new HashSet());
    public final v10 m = new v10();
    public final ExecutorService n;
    public final qk2 o;
    public h p;
    public i q;
    public f r;
    public g s;
    public e t;
    public boolean u;
    public boolean v;
    public boolean w;
    public static final int x = mb2.n0;
    public static final int y = mb2.Q;
    public static final int z = mb2.s;
    public static final int A = mb2.o2;
    public static final int B = mb2.r;
    public static final int C = mb2.q;
    public static final int D = mb2.D0;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends xc0 {
        public final /* synthetic */ d c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j, d dVar) {
            super(j);
            this.c = dVar;
        }

        @Override // defpackage.xc0
        public void a(View view) {
            int iM;
            if (DownloadTaskViewDelegate.this.p == null || (iM = this.c.m()) == -1) {
                return;
            }
            DownloadTaskViewDelegate.this.p.a(view, iM);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b extends xc0 {
        public final /* synthetic */ d c;
        public final /* synthetic */ rl0 d;

        public b(d dVar, rl0 rl0Var) {
            this.c = dVar;
            this.d = rl0Var;
        }

        @Override // defpackage.xc0
        public void a(View view) {
            int iM = this.c.m();
            if (iM == -1 || DownloadTaskViewDelegate.this.r == null) {
                return;
            }
            DownloadTaskViewDelegate.this.r.a(view, iM, this.d);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c implements yz2 {
        public wj0 c;
        public final /* synthetic */ j e;
        public final /* synthetic */ int m;

        public c(j jVar, int i) {
            this.e = jVar;
            this.m = i;
        }

        @Override // defpackage.yz2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(m22 m22Var) {
            DownloadTaskViewDelegate.this.m.c(this.c);
            DownloadTaskViewDelegate.this.e.remove(m22Var.a);
            if (DownloadTaskViewDelegate.this.w) {
                return;
            }
            DownloadTaskViewDelegate.this.c.put((j) m22Var.a, (ln0) m22Var.b);
            if (DownloadTaskViewDelegate.this.q != null) {
                DownloadTaskViewDelegate.this.q.a(((j) m22Var.a).a, 2);
            }
        }

        @Override // defpackage.yz2
        public void onError(Throwable th) {
            DownloadTaskViewDelegate.this.m.c(this.c);
            DownloadTaskViewDelegate.this.e.remove(this.e);
            if (DownloadTaskViewDelegate.this.w) {
                return;
            }
            DownloadTaskViewDelegate.this.c.put(this.e, new ln0(this.m));
        }

        @Override // defpackage.yz2
        public void onSubscribe(wj0 wj0Var) {
            this.c = wj0Var;
            DownloadTaskViewDelegate.this.m.a(wj0Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class d extends mz2 {
        public CheckBox A;
        public ImageView v;
        public TextView w;
        public ProgressBar x;
        public TextView y;
        public ImageView z;

        public d(View view) {
            super(view);
            this.v = (ImageView) view.findViewById(ub2.l0);
            this.w = (TextView) view.findViewById(ub2.d2);
            this.x = (ProgressBar) view.findViewById(ub2.M0);
            this.y = (TextView) view.findViewById(ub2.q2);
            this.z = (ImageView) view.findViewById(ub2.v0);
            this.A = (CheckBox) view.findViewById(ub2.n);
            od3.d(this.w);
            od3.d(this.y);
            this.x.setProgressDrawable(a0(view.getContext()));
        }

        public static Drawable a0(Context context) {
            int iB = s20.b(context, ib2.e);
            int iN = xd3.n(context);
            int iM = xd3.m(context);
            int iF = sn3.f(context, 2.0f);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(iB);
            float f = iF;
            gradientDrawable.setCornerRadius(f);
            GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{iN, iM});
            gradientDrawable2.setCornerRadius(f);
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, new ClipDrawable(gradientDrawable2, 3, 1)});
            layerDrawable.setId(0, R.id.background);
            layerDrawable.setId(1, R.id.progress);
            return layerDrawable;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface e {
        boolean a(int i, rl0 rl0Var);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface f {
        void a(View view, int i, rl0 rl0Var);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface g {
        boolean a(View view, int i, rl0 rl0Var);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface h {
        void a(View view, int i);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface i {
        void a(long j, Object obj);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class j {
        public final long a;
        public final String b;
        public final long c;

        public j(long j, String str, long j2) {
            this.a = j;
            this.b = str;
            this.c = j2;
        }

        public static j c(rl0 rl0Var) {
            return new j(rl0Var.j(), rl0Var.g(), rl0Var.s());
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return this.a == jVar.a && this.c == jVar.c && dw1.a(this.b, jVar.b);
        }

        public int hashCode() {
            return dw1.b(Long.valueOf(this.a), this.b, Long.valueOf(this.c));
        }
    }

    public DownloadTaskViewDelegate() {
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(2);
        this.n = executorServiceNewFixedThreadPool;
        this.o = tk2.b(executorServiceNewFixedThreadPool);
    }

    public static /* synthetic */ m22 p(DownloadTaskViewDelegate downloadTaskViewDelegate, int i2, Context context, rl0 rl0Var, j jVar) {
        Drawable drawableE;
        downloadTaskViewDelegate.getClass();
        int i3 = D;
        if (i2 == i3 || i2 == A) {
            drawableE = downloadTaskViewDelegate.E(context, rl0Var.f(), i2 == i3);
        } else {
            drawableE = i2 == C ? downloadTaskViewDelegate.B(context, rl0Var.f()) : null;
        }
        return new m22(jVar, new ln0(i2, drawableE));
    }

    public static /* synthetic */ boolean q(DownloadTaskViewDelegate downloadTaskViewDelegate, d dVar, rl0 rl0Var, View view) {
        g gVar;
        downloadTaskViewDelegate.getClass();
        int iM = dVar.m();
        return (iM == -1 || (gVar = downloadTaskViewDelegate.s) == null || !gVar.a(view, iM, rl0Var)) ? false : true;
    }

    public String A(Context context, String str) {
        return (str == null || str.isEmpty()) ? context.getString(dc2.H3) : context.getString(dc2.I3, str);
    }

    public final Drawable B(Context context, Uri uri) throws Throwable {
        Drawable drawableB = ge3.b(context, uri);
        if (drawableB != null) {
            int iF = sn3.f(context, 24.0f);
            drawableB.setBounds(0, 0, iF, iF);
        }
        return drawableB;
    }

    public final Drawable C(Context context, int i2) {
        Drawable drawableA = i33.a(context, i2);
        int iA = e00.a(context, fb2.j);
        if (drawableA != null) {
            drawableA.setColorFilter(iA, PorterDuff.Mode.SRC_IN);
        }
        return drawableA;
    }

    public final int D(String str) {
        if (str == null || str.isEmpty()) {
            return x;
        }
        if (str.startsWith("audio/")) {
            return z;
        }
        if (str.startsWith("video/")) {
            return A;
        }
        if (str.startsWith("image/")) {
            return D;
        }
        if ("application/vnd.android.package-archive".equals(str)) {
            return C;
        }
        if (str.startsWith("text/") || str.contains("document") || "application/pdf".equals(str)) {
            return y;
        }
        return (str.contains("zip") || str.contains("compress")) ? B : x;
    }

    public final Drawable E(Context context, Uri uri, boolean z2) {
        int iF = sn3.f(context, 24.0f);
        Bitmap bitmapD = ge3.d(context, uri, iF, iF, z2);
        if (bitmapD != null) {
            return new ci2(bitmapD, sn3.f(context, 2.0f));
        }
        return null;
    }

    public final Drawable F(Context context, rl0 rl0Var) {
        int iD = D(rl0Var.k());
        if (!ql0.e(rl0Var.q()) || (iD != C && iD != D && iD != A)) {
            return C(context, iD);
        }
        j jVarC = j.c(rl0Var);
        ln0 ln0Var = (ln0) this.c.get(jVarC);
        if (ln0Var != null) {
            return ln0Var.c() ? ln0Var.b() : C(context, ln0Var.a());
        }
        if (this.v && !this.w) {
            N(context, rl0Var, jVarC, iD);
        }
        return C(context, iD);
    }

    public final int G(Context context, rl0 rl0Var) {
        if (!ql0.d(rl0Var.q())) {
            return -1;
        }
        if (rl0Var.r() > 0) {
            return (int) ((rl0Var.c() * 1000) / rl0Var.r());
        }
        return 1000;
    }

    public final String H(Context context, rl0 rl0Var) {
        String string;
        int iQ = rl0Var.q();
        if (!ql0.d(iQ) && !ql0.c(iQ)) {
            if (ql0.e(iQ)) {
                return uu.w(context, Math.max(rl0Var.c(), rl0Var.r()));
            }
            if (ql0.b(iQ)) {
                return A(context, rl0Var.d());
            }
            return null;
        }
        String string2 = context.getString(dc2.g8);
        String string3 = rl0Var.r() <= 0 ? context.getString(dc2.U3, z(context, rl0Var.c())) : context.getString(dc2.T3, z(context, rl0Var.c()), z(context, rl0Var.r()));
        if (ql0.c(iQ)) {
            return string3 + string2 + context.getString(dc2.W3);
        }
        if (ql0.f(iQ)) {
            return string3 + string2 + context.getString(dc2.X3);
        }
        if (rl0Var.p() < 0) {
            string = context.getString(dc2.V3);
        } else {
            string = z(context, rl0Var.p()) + "/s";
        }
        if (rl0Var.r() <= 0) {
            return string3 + string2 + string;
        }
        return string3 + string2 + string + string2 + y(context, rl0Var);
    }

    public final String I(Context context, rl0 rl0Var) {
        return f53.f(rl0Var.l()) ? rl0Var.t() : rl0Var.l();
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public void e(final d dVar, final rl0 rl0Var) {
        Context context = dVar.a.getContext();
        ImageView imageView = dVar.v;
        imageView.setImageDrawable(F(imageView.getContext(), rl0Var));
        dVar.w.setText(I(context, rl0Var));
        dVar.y.setText(H(context, rl0Var));
        int iQ = rl0Var.q();
        boolean zD = ql0.d(iQ);
        boolean zE = ql0.e(iQ);
        ImageView imageView2 = dVar.z;
        if (zE) {
            imageView2.setVisibility(8);
        } else {
            imageView2.setImageDrawable(i33.a(context, zD ? mb2.S : mb2.T));
            dVar.z.setEnabled(!this.u);
            dVar.z.setContentDescription(context.getString(zD ? dc2.D3 : dc2.E3));
            dVar.z.setOnClickListener(new a(500L, dVar));
            dVar.z.setVisibility(this.u ? 8 : 0);
        }
        int iG = G(context, rl0Var);
        ProgressBar progressBar = dVar.x;
        if (iG >= 0) {
            progressBar.setVisibility(0);
            dVar.x.setProgress(iG);
        } else {
            progressBar.setVisibility(8);
        }
        if (this.u) {
            int iM = dVar.m();
            e eVar = this.t;
            boolean z2 = eVar != null && eVar.a(iM, rl0Var);
            dVar.A.setChecked(z2);
            dVar.A.setVisibility(0);
            dVar.a.setSelected(z2);
            nm3.g0(dVar.a, context.getString(z2 ? dc2.b : dc2.a));
        } else {
            dVar.A.setVisibility(8);
            dVar.a.setSelected(false);
            nm3.g0(dVar.a, null);
        }
        dVar.a.setOnClickListener(new b(dVar, rl0Var));
        dVar.a.setOnLongClickListener(new View.OnLongClickListener() { // from class: nn0
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return DownloadTaskViewDelegate.q(this.a, dVar, rl0Var, view);
            }
        });
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public void g(d dVar, rl0 rl0Var, List list) {
        if (list.isEmpty()) {
            e(dVar, rl0Var);
            return;
        }
        int iIntValue = 0;
        for (Object obj : list) {
            if (obj instanceof Integer) {
                iIntValue |= ((Integer) obj).intValue();
            }
        }
        if (iIntValue == 0) {
            return;
        }
        Context context = dVar.a.getContext();
        if ((iIntValue | 1) == 1 && ql0.d(rl0Var.q())) {
            dVar.y.setText(H(context, rl0Var));
            dVar.x.setProgress(G(context, rl0Var));
        }
        if ((iIntValue | 2) == 2) {
            ImageView imageView = dVar.v;
            imageView.setImageDrawable(F(imageView.getContext(), rl0Var));
        }
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public d h(Context context, ViewGroup viewGroup) {
        return new d(LayoutInflater.from(context).inflate(yb2.n, viewGroup, false));
    }

    public void M() {
        this.w = true;
        this.v = false;
        this.m.dispose();
        this.e.clear();
        this.c.clear();
        this.n.shutdownNow();
        this.q = null;
    }

    public final void N(Context context, final rl0 rl0Var, final j jVar, final int i2) {
        if (this.e.add(jVar)) {
            final Context applicationContext = context.getApplicationContext();
            nz2.k(new Callable() { // from class: mn0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return DownloadTaskViewDelegate.p(this.c, i2, applicationContext, rl0Var, jVar);
                }
            }).r(this.o).n(j4.b()).c(new c(jVar, i2));
        }
    }

    public void O(e eVar) {
        this.t = eVar;
    }

    public void P(boolean z2) {
        this.u = z2;
    }

    public void Q(f fVar) {
        this.r = fVar;
    }

    public void R(g gVar) {
        this.s = gVar;
    }

    public void S(i iVar) {
        this.q = iVar;
    }

    public void T(h hVar) {
        this.p = hVar;
    }

    public void U(boolean z2) {
        this.v = z2 && !this.w;
    }

    public final String y(Context context, rl0 rl0Var) {
        if (rl0Var.r() <= 0 || rl0Var.p() <= 0) {
            return context.getString(dc2.G3);
        }
        int iR = (int) ((rl0Var.r() - rl0Var.c()) / rl0Var.p());
        if (iR <= 60) {
            return context.getResources().getQuantityString(bc2.g, iR, Integer.valueOf(iR));
        }
        int i2 = iR / 60;
        if (i2 <= 120) {
            return context.getResources().getQuantityString(bc2.e, i2, Integer.valueOf(i2));
        }
        int i3 = i2 / 60;
        return i3 <= 12 ? context.getResources().getQuantityString(bc2.c, i3, Integer.valueOf(i3)) : context.getString(dc2.G3);
    }

    public final String z(Context context, long j2) {
        return uu.w(context, j2);
    }
}
