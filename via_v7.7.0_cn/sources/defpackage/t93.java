package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.view.RoundedCorner;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class t93 {
    public static boolean a;
    public static final int b;
    public static final int[] c;

    static {
        a = Build.VERSION.SDK_INT >= 29;
        b = ub2.k1;
        c = new int[]{0, 0, 0, 0};
    }

    public static /* synthetic */ eq3 a(View view, View view2, View view3, eq3 eq3Var) {
        c(view3, view, view2, eq3Var);
        d(view3, eq3Var);
        return eq3Var;
    }

    public static void c(View view, View view2, View view3, eq3 eq3Var) {
        if (!i(eq3Var, view)) {
            g(eq3Var, true, view, view2, view3);
            return;
        }
        fh1 fh1VarF = eq3Var.f(eq3.m.b() | eq3.m.g());
        if (fh1.e.equals(fh1VarF)) {
            g(eq3Var, false, view, view2, view3);
            return;
        }
        if (Resources.getSystem().getConfiguration().orientation == 2) {
            view.setPadding(fh1VarF.a, 0, fh1VarF.c, 0);
            m(view2, view3);
            return;
        }
        if (view2 == null && view3 == null) {
            view.setPadding(0, fh1VarF.b, 0, eq3Var.f(eq3.m.c()).d > 0 ? 0 : fh1VarF.d);
            return;
        }
        vj0 vj0VarE = eq3Var.e();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (vj0VarE == null || measuredWidth <= 0 || measuredHeight <= 0) {
            view.setPadding(0, 0, 0, 0);
            return;
        }
        fh1 fh1VarF2 = eq3Var.f(eq3.m.c());
        List<Rect> listA = vj0VarE.a();
        int[] iArr = {0, 0};
        int[] iArr2 = {0, 0};
        int iF = sn3.f(view.getContext(), 16.0f);
        for (Rect rect : listA) {
            if (rect.top <= iF) {
                int i = rect.left;
                int i2 = iF * 2;
                int i3 = rect.right;
                if (i < i2) {
                    iArr[0] = Math.max(iArr[0], i3);
                } else if (i3 >= measuredWidth - i2) {
                    iArr[1] = Math.max(iArr[1], measuredWidth - i);
                }
            } else if (fh1VarF2.d <= 0 && rect.bottom >= measuredHeight - iF) {
                int i4 = rect.left;
                int i5 = iF * 2;
                int i6 = rect.right;
                if (i4 < i5) {
                    iArr2[0] = Math.max(iArr2[0], i6);
                } else if (i6 >= measuredWidth - i5) {
                    iArr2[1] = Math.max(iArr2[1], measuredWidth - i4);
                }
            }
        }
        if (view2 != null) {
            view2.setPadding(iArr[0], 0, iArr[1], 0);
        }
        if (view3 != null) {
            view3.setPadding(iArr2[0], 0, iArr2[1], 0);
        }
        view.setPadding(0, 0, 0, 0);
    }

    public static void d(final View view, eq3 eq3Var) {
        Window windowH;
        if (a && (windowH = h(view.getContext())) != null) {
            int i = windowH.getAttributes().softInputMode & 240;
            if (i == 16 || i == 0) {
                int i2 = eq3Var.f(eq3.m.c()).d;
                if (i2 > 0 && !nm3.G(view)) {
                    xz1.a(view, new Runnable() { // from class: s93
                        @Override // java.lang.Runnable
                        public final void run() {
                            nm3.V(view);
                        }
                    });
                } else if (i2 > 0) {
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), Math.max(view.getPaddingBottom(), Math.max(0, (iArr[1] + view.getHeight()) - (view.getRootView().getHeight() - i2))));
                }
            }
        }
    }

    public static void e(View view) {
        if (view == null) {
            return;
        }
        f(view, (View) sn3.i(view, pe3.class), (View) sn3.i(view, se3.class));
    }

    public static void f(View view, final View view2, final View view3) {
        if (view == null) {
            return;
        }
        nm3.e0(view, new ty1() { // from class: r93
            @Override // defpackage.ty1
            public final eq3 a(View view4, eq3 eq3Var) {
                return t93.a(view2, view3, view4, eq3Var);
            }
        });
    }

    public static void g(eq3 eq3Var, boolean z, View view, View view2, View view3) {
        if (!a || eq3Var == null || view == null) {
            return;
        }
        int i = 0;
        if (!z) {
            m(view2, view3, view);
            return;
        }
        fh1 fh1VarG = eq3Var.g(eq3.m.g() | eq3.m.b());
        int i2 = fh1VarG.b;
        if (view2 != null) {
            view2.setPadding(0, i2, 0, 0);
            i2 = 0;
        }
        int i3 = fh1VarG.d;
        if (view3 != null) {
            view3.setPadding(0, 0, 0, eq3Var.j(eq3.m.c()) ? 0 : fh1VarG.d);
        } else {
            i = i3;
        }
        view.setPadding(fh1VarG.a, i2, fh1VarG.c, i);
    }

    public static Window h(Context context) {
        Activity activityA;
        if (context == null || (activityA = s20.a(context)) == null) {
            return null;
        }
        return activityA.getWindow();
    }

    public static boolean i(eq3 eq3Var, View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            if (view != null) {
                Object tag = view.getRootView().getTag(b);
                if (tag instanceof Integer) {
                    return ((Integer) tag).intValue() == 1;
                }
            }
            if (eq3Var != null) {
                return !eq3Var.j(eq3.m.f());
            }
        }
        return k(view);
    }

    public static boolean j(Context context) {
        return l(h(context));
    }

    public static boolean k(View view) {
        if (view == null) {
            return false;
        }
        View rootView = view.getRootView();
        if (Build.VERSION.SDK_INT < 30) {
            return (rootView.getSystemUiVisibility() & 4) == 4;
        }
        Object tag = rootView.getTag(b);
        if (tag instanceof Integer) {
            return ((Integer) tag).intValue() == 1;
        }
        return j(view.getContext());
    }

    public static boolean l(Window window) {
        if (window == null) {
            return false;
        }
        View decorView = window.getDecorView();
        if (Build.VERSION.SDK_INT >= 30) {
            Object tag = decorView.getTag(b);
            if (tag instanceof Integer) {
                return ((Integer) tag).intValue() == 1;
            }
            WindowInsets rootWindowInsets = window.getDecorView().getRootWindowInsets();
            if (rootWindowInsets != null) {
                return !rootWindowInsets.isVisible(WindowInsets.Type.statusBars());
            }
        }
        return (decorView.getSystemUiVisibility() & 4) == 4;
    }

    public static void m(View... viewArr) {
        for (View view : viewArr) {
            if (view != null) {
                view.setPadding(0, 0, 0, 0);
            }
        }
    }

    public static void n(Context context, int[] iArr) {
        Window windowH;
        if (iArr == null || iArr.length == 0 || (windowH = h(context)) == null) {
            return;
        }
        int length = iArr.length;
        if (length >= 1) {
            windowH.setStatusBarColor(iArr[0]);
        }
        if (length >= 2) {
            windowH.setNavigationBarColor(iArr[1]);
            if (Build.VERSION.SDK_INT >= 28) {
                windowH.setNavigationBarDividerColor(iArr[1]);
            }
        }
        if (length >= 3) {
            if (Build.VERSION.SDK_INT < 30) {
                windowH.getDecorView().setSystemUiVisibility(iArr[2]);
                return;
            }
            WindowInsetsController insetsController = windowH.getInsetsController();
            if (insetsController != null) {
                insetsController.setSystemBarsAppearance(iArr[2], 24);
            }
        }
    }

    public static int[] o(Context context) {
        Window windowH = h(context);
        if (windowH == null) {
            return new int[0];
        }
        int[] iArr = new int[3];
        iArr[0] = windowH.getStatusBarColor();
        iArr[1] = windowH.getNavigationBarColor();
        if (Build.VERSION.SDK_INT < 30) {
            iArr[2] = windowH.getDecorView().getSystemUiVisibility();
            return iArr;
        }
        WindowInsetsController insetsController = windowH.getInsetsController();
        if (insetsController != null) {
            iArr[2] = insetsController.getSystemBarsAppearance();
        }
        return iArr;
    }

    public static void p(Context context) {
        int i;
        Window windowH;
        if (a && (i = Build.VERSION.SDK_INT) < 35 && (windowH = h(context)) != null) {
            if (i >= 30) {
                windowH.setDecorFitsSystemWindows(false);
                return;
            }
            windowH.getDecorView().setSystemUiVisibility(1792);
            windowH.setStatusBarColor(0);
            windowH.setNavigationBarColor(0);
        }
    }

    public static void q(Window window, boolean z) {
        int systemUiVisibility;
        if (window == null) {
            return;
        }
        View decorView = window.getDecorView();
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            decorView.setTag(b, Integer.valueOf(z ? 1 : 0));
            if (i < 35) {
                window.setDecorFitsSystemWindows((a || z) ? false : true);
            }
            WindowInsetsController insetsController = window.getInsetsController();
            if (insetsController != null) {
                if (z) {
                    insetsController.setSystemBarsBehavior(2);
                    insetsController.hide(WindowInsets.Type.systemBars());
                    return;
                } else {
                    if (i >= 31) {
                        insetsController.setSystemBarsBehavior(1);
                    }
                    insetsController.show(WindowInsets.Type.systemBars());
                    return;
                }
            }
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.flags = z ? attributes.flags | 1024 : attributes.flags & (-1025);
        window.setAttributes(attributes);
        int i2 = (z || !a) ? 5638 : 4102;
        if (z) {
            systemUiVisibility = i2 | decorView.getSystemUiVisibility();
        } else {
            systemUiVisibility = (~i2) & decorView.getSystemUiVisibility();
        }
        decorView.setSystemUiVisibility(systemUiVisibility);
    }

    public static boolean r(Context context, boolean z) {
        Window windowH;
        WindowInsetsController insetsController;
        boolean z2 = !z;
        int i = Build.VERSION.SDK_INT;
        if (i < 26 || (windowH = h(context)) == null) {
            return z2;
        }
        if (i >= 30 && (insetsController = h(context).getInsetsController()) != null) {
            insetsController.setSystemBarsAppearance(z ? 16 : 0, 16);
            return true;
        }
        View decorView = windowH.getDecorView();
        decorView.setSystemUiVisibility(z ? decorView.getSystemUiVisibility() | 16 : decorView.getSystemUiVisibility() & (-17));
        return true;
    }

    public static boolean s(Context context, boolean z) {
        Window windowH;
        WindowInsetsController insetsController;
        boolean z2 = !z;
        int i = Build.VERSION.SDK_INT;
        if (i < 23 || (windowH = h(context)) == null) {
            return z2;
        }
        if (i >= 30 && (insetsController = h(context).getInsetsController()) != null) {
            insetsController.setSystemBarsAppearance(z ? 8 : 0, 8);
            return true;
        }
        View decorView = windowH.getDecorView();
        decorView.setSystemUiVisibility(z ? decorView.getSystemUiVisibility() | 8192 : decorView.getSystemUiVisibility() & (-8193));
        return true;
    }

    public static void t(Context context, int i) {
        Window windowH;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 > 21 && (windowH = h(context)) != null) {
            boolean zY = sn3.y(i);
            r(context, zY);
            if (a) {
                return;
            }
            if (zY && i2 < 26) {
                i = sn3.C(i, -16777216, 0.2f);
            }
            windowH.setNavigationBarColor(i);
            if (i2 >= 28) {
                windowH.setNavigationBarDividerColor(i);
            }
        }
    }

    public static void u(Context context, int i) {
        Window windowH;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 > 21 && (windowH = h(context)) != null) {
            boolean zY = sn3.y(i);
            s(context, zY);
            if (a) {
                return;
            }
            if (zY && i2 < 23) {
                i = sn3.C(i, -16777216, 0.2f);
            }
            windowH.setStatusBarColor(i);
        }
    }

    public static void v(eq3 eq3Var) {
        WindowInsets windowInsetsO = eq3Var == null ? null : eq3Var.o();
        if (Build.VERSION.SDK_INT < 31 || windowInsetsO == null) {
            return;
        }
        RoundedCorner roundedCorner = windowInsetsO.getRoundedCorner(0);
        if (roundedCorner != null) {
            c[0] = roundedCorner.getRadius();
        }
        RoundedCorner roundedCorner2 = windowInsetsO.getRoundedCorner(1);
        if (roundedCorner2 != null) {
            c[1] = roundedCorner2.getRadius();
        }
        RoundedCorner roundedCorner3 = windowInsetsO.getRoundedCorner(2);
        if (roundedCorner3 != null) {
            c[2] = roundedCorner3.getRadius();
        }
        RoundedCorner roundedCorner4 = windowInsetsO.getRoundedCorner(3);
        if (roundedCorner4 != null) {
            c[3] = roundedCorner4.getRadius();
        }
    }
}
