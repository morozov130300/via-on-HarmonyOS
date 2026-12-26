package defpackage;

import android.content.Context;
import android.view.View;
import com.tuyafeng.support.dialog.a;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class wb0 {
    public static /* synthetic */ void b(int[] iArr, r82 r82Var, View view, a.d dVar) {
        int[] iArr2 = dVar.a;
        int i = 0;
        if (iArr2 != null) {
            int length = iArr2.length;
            int i2 = 0;
            while (i < length) {
                i2 += iArr[iArr2[i]];
                i++;
            }
            i = i2;
        }
        r82Var.F2(i);
    }

    public static /* synthetic */ void c(int[] iArr, Context context, r82 r82Var, tl2 tl2Var, lk lkVar, View view, a.d dVar) {
        int[] iArr2 = dVar.a;
        int i = 0;
        if (iArr2 != null && iArr2.length > 0) {
            int i2 = 0;
            for (int i3 : iArr2) {
                i2 += iArr[i3];
            }
            if ((i2 & 1) != 0) {
                uu.k(context);
                uu.o(context);
                r82Var.U();
                if (tl2Var != null) {
                    tl2Var.u();
                }
                i = 1;
            }
            if ((i2 & 2) != 0) {
                uu.m(context);
                i++;
            }
            if ((i2 & 4) != 0) {
                uu.n(context);
                i++;
            }
            if ((i2 & 8) != 0) {
                uu.j();
                i++;
            }
            if ((i2 & 16) != 0) {
                uu.l(context);
                i++;
            }
            if ((i2 & 32) != 0) {
                uu.i(context);
                e(context, lkVar);
                i++;
            }
            if (i > 0) {
                ab2.p(context, dc2.U2, mb2.N);
            }
            i = i2;
        }
        r82Var.E0(i);
    }

    public static void d(Context context, r82 r82Var, tl2 tl2Var, final ca3 ca3Var, lk lkVar) {
        int iL = r82Var.l();
        if ((iL & 1) != 0 || System.currentTimeMillis() - r82Var.u1() >= 432000000) {
            uu.k(context);
            uu.o(context);
            r82Var.U();
            if (tl2Var != null) {
                tl2Var.u();
            }
        }
        if ((iL & 2) != 0) {
            uu.m(context);
        }
        if ((iL & 4) != 0) {
            uu.n(context);
        } else if ((iL & 64) != 0 && ca3Var != null) {
            l7.b(new Runnable() { // from class: tb0
                @Override // java.lang.Runnable
                public final void run() {
                    ca3Var.g(0L);
                }
            });
        }
        if ((iL & 8) != 0) {
            uu.j();
        }
        if ((iL & 16) != 0) {
            uu.l(context);
        }
        if ((iL & 32) != 0) {
            uu.i(context);
            e(context, lkVar);
        }
    }

    public static void e(Context context, lk lkVar) {
        List listH;
        if (lkVar == null || (listH = lkVar.h()) == null || listH.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator it = listH.iterator();
        while (it.hasNext()) {
            hashSet.add(((xc1) it.next()).g());
        }
        if3.f(if3.m(context), hashSet);
    }

    public static void f(final Context context, final r82 r82Var, final tl2 tl2Var, final lk lkVar) {
        final int[] iArr = {1, 2, 4, 8, 16, 32};
        int[] iArr2 = new int[6];
        int iR = r82Var.R();
        int i = 0;
        for (int i2 = 0; i2 < 6; i2++) {
            if ((iArr[i2] & iR) != 0) {
                iArr2[i] = i2;
                i++;
            }
        }
        a.m(context).k0(dc2.l1).R(db2.a, Arrays.copyOf(iArr2, i)).d0(dc2.U8, new a.c() { // from class: vb0
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                wb0.c(iArr, context, r82Var, tl2Var, lkVar, view, dVar);
            }
        }).V(dc2.U0, null).m0();
    }

    public static void g(Context context, final r82 r82Var) {
        final int[] iArr = {1, 2, 4, 8, 16, 32};
        int[] iArr2 = new int[6];
        int iL = r82Var.l();
        int i = 0;
        for (int i2 = 0; i2 < 6; i2++) {
            if ((iArr[i2] & iL) != 0) {
                iArr2[i] = i2;
                i++;
            }
        }
        a.m(context).k0(dc2.m1).R(db2.a, Arrays.copyOf(iArr2, i)).d0(dc2.U8, new a.c() { // from class: ub0
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                wb0.b(iArr, r82Var, view, dVar);
            }
        }).V(dc2.U0, null).m0();
    }
}
