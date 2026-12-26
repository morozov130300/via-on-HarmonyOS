package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.tuyafeng.support.dialog.a;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class mj0 {
    public static /* synthetic */ void a(int[] iArr, nt1 nt1Var, m20 m20Var) {
        if (Arrays.equals(iArr, nt1Var.b(true))) {
            m20Var.accept(iArr);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003a A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x003c  */
    public static /* synthetic */ boolean b(gj0 gj0Var, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        ViewGroup viewGroup;
        if (keyEvent.getAction() != 0) {
            return false;
        }
        switch (i) {
            case 19:
            case 20:
            case 21:
            case 22:
                List<Fragment> listA0 = gj0Var.u0().A0();
                if (listA0.isEmpty()) {
                    return false;
                }
                for (Fragment fragment : listA0) {
                    if (fragment.l1()) {
                        viewGroup = (ViewGroup) fragment.X0();
                        if (viewGroup == null) {
                            return false;
                        }
                        return sn3.w(viewGroup, i);
                    }
                }
                viewGroup = null;
                if (viewGroup == null) {
                    return false;
                }
                return sn3.w(viewGroup, i);
            default:
                return false;
        }
    }

    public static void d(Context context, int i, int i2, String str, Runnable runnable) {
        g(context, context.getString(dc2.h3, str), dc2.d3, runnable).o0(i, i2);
    }

    public static void e(View view, String str, Runnable runnable) {
        g(view.getContext(), view.getResources().getString(dc2.h3, str), dc2.d3, runnable).p0(view);
    }

    public static void f(View view, final nt1 nt1Var, final m20 m20Var) {
        if (!nt1Var.c() || nt1Var.a() == 0) {
            return;
        }
        final int[] iArrB = nt1Var.b(true);
        int length = iArrB.length;
        g(view.getContext(), view.getResources().getQuantityString(bc2.a, length, Integer.valueOf(length)), dc2.d3, new Runnable() { // from class: kj0
            @Override // java.lang.Runnable
            public final void run() {
                mj0.a(iArrB, nt1Var, m20Var);
            }
        }).r0(view);
    }

    public static a g(Context context, String str, int i, final Runnable runnable) {
        return a.m(context).P(str).K(Collections.singletonList(new ds1(0, context.getString(i), true)), true, new a.InterfaceC0033a() { // from class: lj0
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i2, long j) {
                runnable.run();
            }
        }, null);
    }

    public static void h(final gj0 gj0Var) {
        if (gj0Var == null || gj0Var.W2() == null) {
            return;
        }
        gj0Var.W2().setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: jj0
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return mj0.b(gj0Var, dialogInterface, i, keyEvent);
            }
        });
    }

    public static boolean i(Context context) {
        if (!t93.j(context)) {
            return false;
        }
        if (ej0.k()) {
            return !ej0.j();
        }
        return true;
    }
}
