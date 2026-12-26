package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import mark.via.common.widget.LinearLayoutPagerManager;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ja extends nb {
    public ka u0;
    public st1 v0;
    public oa w0;
    public List x0;
    public final x1 y0 = t2(new p73(), new o1() { // from class: ca
        @Override // defpackage.o1
        public final void a(Object obj) {
            ja jaVar = this.a;
            ((as1) a2.c(jaVar.F(), (Uri) obj, "bg", ".png").l(j4.b()).q(ji2.a(jaVar.Y0()))).a(new l20() { // from class: fa
                @Override // defpackage.l20
                public final void accept(Object obj2) {
                    ja.a3(jaVar, (String) obj2);
                }
            }, new c73());
        }
    });

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends RecyclerView.y {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public boolean c(RecyclerView recyclerView, MotionEvent motionEvent) {
            if (motionEvent.getActionMasked() != 0 || recyclerView.getAdapter() != ja.this.v0) {
                return false;
            }
            recyclerView.getParent().requestDisallowInterceptTouchEvent(true);
            return false;
        }
    }

    public static /* synthetic */ void X2(ja jaVar, String str) {
        ma.a(jaVar.F());
        ma.c(jaVar.F(), str);
        lb0 lb0Var = jaVar.o0;
        Objects.requireNonNull(lb0Var);
        l7.d(jaVar, new ia(lb0Var));
    }

    public static /* synthetic */ void a3(final ja jaVar, final String str) {
        jaVar.getClass();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = 8;
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str, options);
        int i = 0;
        if (bitmapDecodeFile == null || bitmapDecodeFile.getWidth() == 0 || bitmapDecodeFile.getHeight() == 0) {
            jaVar.p0.X(-1);
            jaVar.p0.x1(null);
            jaVar.u0.e(false);
            jaVar.u0.h(0);
            jaVar.o0.r(jaVar.u0, false);
            l7.b(new Runnable() { // from class: ga
                @Override // java.lang.Runnable
                public final void run() {
                    ja.c3(this.c);
                }
            });
        } else {
            int pixel = bitmapDecodeFile.getPixel(0, 0);
            r82 r82Var = jaVar.p0;
            if (pixel == 0) {
                pixel = -16777216;
            }
            r82Var.X(pixel);
            jaVar.p0.x1(str);
            jaVar.u0.e(false);
            jaVar.o0.r(jaVar.u0, false);
            l7.b(new Runnable() { // from class: ha
                @Override // java.lang.Runnable
                public final void run() {
                    ja.X2(this.c, str);
                }
            });
            i = 1;
        }
        xh3.e().m(true).l(true);
        jaVar.o0.p();
        jaVar.w0.A(jaVar.v0, i);
        jaVar.j3();
        jaVar.i3();
    }

    public static /* synthetic */ void c3(ja jaVar) {
        ma.a(jaVar.F());
        lb0 lb0Var = jaVar.o0;
        Objects.requireNonNull(lb0Var);
        l7.d(jaVar, new ia(lb0Var));
    }

    public static List f3(Context context) {
        Bundle bundle = new Bundle();
        bundle.putInt("settings_search_section", ub2.Q0);
        ex2 ex2Var = new ex2(context, za0.class, bundle, dc2.Uc, dc2.qd);
        ex2Var.c("custom.background.1", 1, dc2.qd, new String[0]);
        if (!f53.f(sg1.j().d())) {
            ex2Var.c("custom.background.3", 3, dc2.we, new String[0]);
            ex2Var.c("custom.background.2", 2, dc2.Z8, new String[0]);
        }
        return ex2Var.f();
    }

    @Override // defpackage.nb
    public List R2() {
        na naVarV;
        boolean zY;
        boolean z;
        int iA;
        ArrayList arrayList = new ArrayList();
        oa oaVar = this.w0;
        if (oaVar != null && (naVarV = oaVar.v()) != null) {
            String strU0 = U0(dc2.c3);
            if (naVarV instanceof u52) {
                strU0 = U0(dc2.z6);
                zY = sn3.y(this.p0.Y());
                z = true;
            } else {
                if (!(naVarV instanceof uz) || (iA = ((uz) naVarV).a()) == 0) {
                    zY = true;
                } else {
                    strU0 = U0(dc2.k0);
                    zY = sn3.y(iA);
                }
                z = false;
            }
            if (this.u0.c()) {
                zY = this.u0.d();
            }
            arrayList.add(cb0.f(1).d(U0(dc2.qd)).c(strU0).b(s20.e(F(), mb2.v)).a());
            if (z) {
                arrayList.add(cb0.g(3).e(U0(dc2.we), U0(dc2.xe)).c(U0(dc2.we), U0(dc2.ye)).d(zY).b(s20.e(F(), mb2.O0)).a());
                arrayList.add(cb0.e(2).g(U0(dc2.Z8)).b(s20.e(F(), mb2.w)).d(0, 80).c(this.u0.b()).f("%d%%").a());
                return arrayList;
            }
        }
        return arrayList;
    }

    @Override // defpackage.nb, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        na uzVar;
        super.S1(view, bundle);
        String strD = this.p0.d();
        if (strD == null || strD.isEmpty()) {
            int iY = this.p0.Y();
            if (iY == -1) {
                iY = 0;
            }
            uzVar = new uz(iY, "Selected");
        } else {
            uzVar = new u52();
        }
        this.x0 = e3();
        this.v0 = new st1(this.x0);
        oa oaVar = new oa(this.x0);
        this.w0 = oaVar;
        oaVar.B(uzVar);
        this.w0.q(new gz1() { // from class: da
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                this.a.g3((na) obj, i);
            }
        });
        this.v0.L(na.class, this.w0);
        this.q0.n(new a());
        if ((t0() == null || !t0().containsKey("settings_search_target")) && !(uzVar instanceof u52)) {
            this.q0.post(new Runnable() { // from class: ea
                @Override // java.lang.Runnable
                public final void run() {
                    this.c.h3();
                }
            });
        } else {
            j3();
        }
    }

    @Override // defpackage.nb
    public void S2(cb0 cb0Var, int i) {
        super.S2(cb0Var, i);
        int iB = cb0Var.b();
        if (iB == 1) {
            h3();
            return;
        }
        if (iB == 2) {
            this.u0.h(((zv1) cb0Var).j());
            this.o0.r(this.u0, true);
        } else {
            if (iB != 3) {
                return;
            }
            this.u0.e(true);
            this.u0.g(((t73) cb0Var).h());
            this.o0.r(this.u0, true);
        }
    }

    public final List e3() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new uz(0, U0(dc2.c3)));
        arrayList.add(new u52());
        arrayList.add(new uz(-13928247, "Classic blue"));
        arrayList.add(new uz(-13287859, "Indigo"));
        arrayList.add(new uz(-7707309, "Leather"));
        arrayList.add(new uz(-4162752, "Walnut"));
        arrayList.add(new uz(-1919870, "Birch"));
        arrayList.add(new uz(-11776948, "Limestone"));
        arrayList.add(new uz(-3848376, "Red"));
        arrayList.add(new uz(-482746, "Orange"));
        arrayList.add(new uz(-79799, "Yellow"));
        arrayList.add(new uz(-4931980, "Green"));
        arrayList.add(new uz(-9780028, "Cyan"));
        arrayList.add(new uz(-10391622, "Blue"));
        arrayList.add(new uz(-6592854, "Purple"));
        arrayList.add(new uz(-3432857, "Brown"));
        arrayList.add(new uz(-6578261, "Light grey"));
        arrayList.add(new uz(-9876171, "Maroon"));
        arrayList.add(new uz(-6801101, "Light Pink"));
        arrayList.add(new uz(-2519416, "Carnation"));
        arrayList.add(new uz(-2121393, "Hay"));
        arrayList.add(new uz(-10790341, "Tawny"));
        arrayList.add(new uz(-4480632, "Light brown"));
        arrayList.add(new uz(-10727322, "Deep purple"));
        return arrayList;
    }

    public final void g3(na naVar, int i) {
        if (naVar instanceof u52) {
            try {
                this.y0.a(null);
                return;
            } catch (ActivityNotFoundException e) {
                he3.e(e);
                return;
            }
        }
        if (i == this.w0.w() || !(naVar instanceof uz)) {
            return;
        }
        int iA = ((uz) naVar).a();
        ma.a(F());
        this.p0.x1("");
        r82 r82Var = this.p0;
        if (iA == 0) {
            iA = -1;
        }
        r82Var.X(iA);
        this.u0.e(false);
        this.u0.h(0);
        xh3.e().m(true).l(true);
        this.o0.r(this.u0, false);
        this.o0.w();
        this.o0.p();
        this.w0.A(this.v0, i);
        j3();
    }

    public final void h3() {
        RecyclerView recyclerView;
        if (this.v0 == null || (recyclerView = this.q0) == null || recyclerView.getLayoutManager() == null) {
            return;
        }
        int iCeil = (int) Math.ceil(this.q0.getWidth() / sn3.f(F(), 56.0f));
        ((LinearLayoutPagerManager) this.q0.getLayoutManager()).O2(Math.max(1, iCeil));
        this.q0.setAdapter(this.v0);
        this.q0.q1(Math.max(0, this.w0.w() - (iCeil / 2)));
    }

    public final void i3() {
        RecyclerView recyclerView;
        if (this.r0 == null || (recyclerView = this.q0) == null || recyclerView.getLayoutManager() == null) {
            return;
        }
        ((LinearLayoutPagerManager) this.q0.getLayoutManager()).O2(5);
        this.q0.setAdapter(this.r0);
    }

    public final void j3() {
        W2();
    }

    @Override // defpackage.nb, androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        this.u0 = this.o0.k();
    }
}
