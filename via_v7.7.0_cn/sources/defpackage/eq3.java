package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class eq3 {
    public static final eq3 b;
    public final l a;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class a {
        public static Field a;
        public static Field b;
        public static Field c;
        public static boolean d;

        static {
            try {
                Field declaredField = View.class.getDeclaredField("mAttachInfo");
                a = declaredField;
                declaredField.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                Field declaredField2 = cls.getDeclaredField("mStableInsets");
                b = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mContentInsets");
                c = declaredField3;
                declaredField3.setAccessible(true);
                d = true;
            } catch (ReflectiveOperationException e) {
                Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e.getMessage(), e);
            }
        }

        public static eq3 a(View view) {
            if (d && view.isAttachedToWindow()) {
                try {
                    Object obj = a.get(view.getRootView());
                    if (obj != null) {
                        Rect rect = (Rect) b.get(obj);
                        Rect rect2 = (Rect) c.get(obj);
                        if (rect != null && rect2 != null) {
                            eq3 eq3VarA = new b().c(fh1.c(rect)).d(fh1.c(rect2)).a();
                            eq3VarA.m(eq3VarA);
                            eq3VarA.d(view.getRootView());
                            return eq3VarA;
                        }
                    }
                } catch (IllegalAccessException e) {
                    Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + e.getMessage(), e);
                }
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class m {
        public static int a() {
            return 4;
        }

        public static int b() {
            return 128;
        }

        public static int c() {
            return 8;
        }

        public static int d(int i) {
            if (i == 1) {
                return 0;
            }
            if (i == 2) {
                return 1;
            }
            if (i == 4) {
                return 2;
            }
            if (i == 8) {
                return 3;
            }
            if (i == 16) {
                return 4;
            }
            if (i == 32) {
                return 5;
            }
            if (i == 64) {
                return 6;
            }
            if (i == 128) {
                return 7;
            }
            if (i == 256) {
                return 8;
            }
            wu.a("type needs to be >= FIRST and <= LAST, type=", i);
            return 0;
        }

        public static int e() {
            return 32;
        }

        public static int f() {
            return 1;
        }

        public static int g() {
            return 7;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class n {
        public static int a(int i) {
            int iStatusBars;
            int i2 = 0;
            for (int i3 = 1; i3 <= 256; i3 <<= 1) {
                if ((i & i3) != 0) {
                    if (i3 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i3 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i3 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i3 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i3 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i3 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i3 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i3 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    }
                    i2 |= iStatusBars;
                }
            }
            return i2;
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            b = k.q;
        } else {
            b = l.b;
        }
    }

    public eq3(eq3 eq3Var) {
        if (eq3Var == null) {
            this.a = new l(this);
            return;
        }
        l lVar = eq3Var.a;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30 && (lVar instanceof k)) {
            this.a = new k(this, (k) lVar);
        } else if (i2 >= 29 && (lVar instanceof j)) {
            this.a = new j(this, (j) lVar);
        } else if (i2 >= 28 && (lVar instanceof i)) {
            this.a = new i(this, (i) lVar);
        } else if (lVar instanceof h) {
            this.a = new h(this, (h) lVar);
        } else if (lVar instanceof g) {
            this.a = new g(this, (g) lVar);
        } else {
            this.a = new l(this);
        }
        lVar.e(this);
    }

    public static eq3 p(WindowInsets windowInsets) {
        return q(windowInsets, null);
    }

    public static eq3 q(WindowInsets windowInsets, View view) {
        eq3 eq3Var = new eq3((WindowInsets) f82.b(windowInsets));
        if (view != null && nm3.F(view)) {
            eq3Var.m(nm3.y(view));
            eq3Var.d(view.getRootView());
        }
        return eq3Var;
    }

    public eq3 a() {
        return this.a.a();
    }

    public eq3 b() {
        return this.a.b();
    }

    public eq3 c() {
        return this.a.c();
    }

    public void d(View view) {
        this.a.d(view);
    }

    public vj0 e() {
        return this.a.f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof eq3) {
            return gw1.a(this.a, ((eq3) obj).a);
        }
        return false;
    }

    public fh1 f(int i2) {
        return this.a.g(i2);
    }

    public fh1 g(int i2) {
        return this.a.h(i2);
    }

    public fh1 h() {
        return this.a.j();
    }

    public int hashCode() {
        l lVar = this.a;
        if (lVar == null) {
            return 0;
        }
        return lVar.hashCode();
    }

    public boolean i() {
        return this.a.n();
    }

    public boolean j(int i2) {
        return this.a.p(i2);
    }

    public void k(fh1[] fh1VarArr) {
        this.a.q(fh1VarArr);
    }

    public void l(fh1 fh1Var) {
        this.a.r(fh1Var);
    }

    public void m(eq3 eq3Var) {
        this.a.s(eq3Var);
    }

    public void n(fh1 fh1Var) {
        this.a.t(fh1Var);
    }

    public WindowInsets o() {
        l lVar = this.a;
        if (lVar instanceof g) {
            return ((g) lVar).c;
        }
        return null;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class e extends d {
        public e() {
        }

        @Override // eq3.f
        public void c(int i, fh1 fh1Var) {
            this.c.setInsets(n.a(i), fh1Var.e());
        }

        @Override // eq3.f
        public void i(int i, boolean z) {
            this.c.setVisible(n.a(i), z);
        }

        public e(eq3 eq3Var) {
            super(eq3Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class i extends h {
        public i(eq3 eq3Var, WindowInsets windowInsets) {
            super(eq3Var, windowInsets);
        }

        @Override // eq3.l
        public eq3 a() {
            return eq3.p(this.c.consumeDisplayCutout());
        }

        @Override // eq3.g, eq3.l
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return Objects.equals(this.c, iVar.c) && Objects.equals(this.g, iVar.g);
        }

        @Override // eq3.l
        public vj0 f() {
            return vj0.f(this.c.getDisplayCutout());
        }

        @Override // eq3.l
        public int hashCode() {
            return this.c.hashCode();
        }

        public i(eq3 eq3Var, i iVar) {
            super(eq3Var, iVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class k extends j {
        public static final eq3 q = eq3.p(WindowInsets.CONSUMED);

        public k(eq3 eq3Var, WindowInsets windowInsets) {
            super(eq3Var, windowInsets);
        }

        @Override // eq3.g, eq3.l
        public fh1 g(int i) {
            return fh1.d(this.c.getInsets(n.a(i)));
        }

        @Override // eq3.g, eq3.l
        public fh1 h(int i) {
            return fh1.d(this.c.getInsetsIgnoringVisibility(n.a(i)));
        }

        @Override // eq3.g, eq3.l
        public boolean p(int i) {
            return this.c.isVisible(n.a(i));
        }

        public k(eq3 eq3Var, k kVar) {
            super(eq3Var, kVar);
        }

        @Override // eq3.g, eq3.l
        public final void d(View view) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class c extends f {
        public static Field e = null;
        public static boolean f = false;
        public static Constructor g = null;
        public static boolean h = false;
        public WindowInsets c;
        public fh1 d;

        public c() {
            this.c = j();
        }

        private static WindowInsets j() {
            if (!f) {
                try {
                    e = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e2) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e2);
                }
                f = true;
            }
            Field field = e;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException e3) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e3);
                }
            }
            if (!h) {
                try {
                    g = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e4) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e4);
                }
                h = true;
            }
            Constructor constructor = g;
            if (constructor != null) {
                try {
                    return (WindowInsets) constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e5) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e5);
                }
            }
            return null;
        }

        @Override // eq3.f
        public eq3 b() {
            a();
            eq3 eq3VarP = eq3.p(this.c);
            eq3VarP.k(this.b);
            eq3VarP.n(this.d);
            return eq3VarP;
        }

        @Override // eq3.f
        public void e(fh1 fh1Var) {
            this.d = fh1Var;
        }

        @Override // eq3.f
        public void g(fh1 fh1Var) {
            WindowInsets windowInsets = this.c;
            if (windowInsets != null) {
                this.c = windowInsets.replaceSystemWindowInsets(fh1Var.a, fh1Var.b, fh1Var.c, fh1Var.d);
            }
        }

        public c(eq3 eq3Var) {
            super(eq3Var);
            this.c = eq3Var.o();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class f {
        public final eq3 a;
        public fh1[] b;

        public f() {
            this(new eq3((eq3) null));
        }

        public final void a() {
            fh1[] fh1VarArr = this.b;
            if (fh1VarArr != null) {
                fh1 fh1VarF = fh1VarArr[m.d(1)];
                fh1 fh1VarF2 = this.b[m.d(2)];
                if (fh1VarF2 == null) {
                    fh1VarF2 = this.a.f(2);
                }
                if (fh1VarF == null) {
                    fh1VarF = this.a.f(1);
                }
                g(fh1.a(fh1VarF, fh1VarF2));
                fh1 fh1Var = this.b[m.d(16)];
                if (fh1Var != null) {
                    f(fh1Var);
                }
                fh1 fh1Var2 = this.b[m.d(32)];
                if (fh1Var2 != null) {
                    d(fh1Var2);
                }
                fh1 fh1Var3 = this.b[m.d(64)];
                if (fh1Var3 != null) {
                    h(fh1Var3);
                }
            }
        }

        public abstract eq3 b();

        public void c(int i, fh1 fh1Var) {
            if (this.b == null) {
                this.b = new fh1[9];
            }
            for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                if ((i & i2) != 0) {
                    this.b[m.d(i2)] = fh1Var;
                }
            }
        }

        public abstract void e(fh1 fh1Var);

        public abstract void g(fh1 fh1Var);

        public f(eq3 eq3Var) {
            this.a = eq3Var;
        }

        public void d(fh1 fh1Var) {
        }

        public void f(fh1 fh1Var) {
        }

        public void h(fh1 fh1Var) {
        }

        public void i(int i, boolean z) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class g extends l {
        public static boolean h = false;
        public static Method i;
        public static Class j;
        public static Field k;
        public static Field l;
        public final WindowInsets c;
        public fh1[] d;
        public fh1 e;
        public eq3 f;
        public fh1 g;

        public g(eq3 eq3Var, g gVar) {
            this(eq3Var, new WindowInsets(gVar.c));
        }

        private fh1 u(int i2, boolean z) {
            fh1 fh1VarA = fh1.e;
            for (int i3 = 1; i3 <= 256; i3 <<= 1) {
                if ((i2 & i3) != 0) {
                    fh1VarA = fh1.a(fh1VarA, v(i3, z));
                }
            }
            return fh1VarA;
        }

        private fh1 w() {
            eq3 eq3Var = this.f;
            return eq3Var != null ? eq3Var.h() : fh1.e;
        }

        private fh1 x(View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!h) {
                z();
            }
            Method method = i;
            if (method != null && j != null && k != null) {
                try {
                    Object objInvoke = method.invoke(view, null);
                    if (objInvoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) k.get(l.get(objInvoke));
                    if (rect != null) {
                        return fh1.c(rect);
                    }
                    return null;
                } catch (ReflectiveOperationException e) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
                }
            }
            return null;
        }

        private static void z() {
            try {
                i = View.class.getDeclaredMethod("getViewRootImpl", null);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                j = cls;
                k = cls.getDeclaredField("mVisibleInsets");
                l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                k.setAccessible(true);
                l.setAccessible(true);
            } catch (ReflectiveOperationException e) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            }
            h = true;
        }

        @Override // eq3.l
        public void d(View view) {
            fh1 fh1VarX = x(view);
            if (fh1VarX == null) {
                fh1VarX = fh1.e;
            }
            r(fh1VarX);
        }

        @Override // eq3.l
        public void e(eq3 eq3Var) {
            eq3Var.m(this.f);
            eq3Var.l(this.g);
        }

        @Override // eq3.l
        public boolean equals(Object obj) {
            if (super.equals(obj)) {
                return Objects.equals(this.g, ((g) obj).g);
            }
            return false;
        }

        @Override // eq3.l
        public fh1 g(int i2) {
            return u(i2, false);
        }

        @Override // eq3.l
        public fh1 h(int i2) {
            return u(i2, true);
        }

        @Override // eq3.l
        public final fh1 l() {
            fh1 fh1Var = this.e;
            if (fh1Var != null) {
                return fh1Var;
            }
            fh1 fh1VarB = fh1.b(this.c.getSystemWindowInsetLeft(), this.c.getSystemWindowInsetTop(), this.c.getSystemWindowInsetRight(), this.c.getSystemWindowInsetBottom());
            this.e = fh1VarB;
            return fh1VarB;
        }

        @Override // eq3.l
        public boolean o() {
            return this.c.isRound();
        }

        @Override // eq3.l
        public boolean p(int i2) {
            for (int i3 = 1; i3 <= 256; i3 <<= 1) {
                if ((i2 & i3) != 0 && !y(i3)) {
                    return false;
                }
            }
            return true;
        }

        @Override // eq3.l
        public void q(fh1[] fh1VarArr) {
            this.d = fh1VarArr;
        }

        @Override // eq3.l
        public void r(fh1 fh1Var) {
            this.g = fh1Var;
        }

        @Override // eq3.l
        public void s(eq3 eq3Var) {
            this.f = eq3Var;
        }

        public fh1 v(int i2, boolean z) {
            fh1 fh1VarH;
            int i3;
            if (i2 == 1) {
                return z ? fh1.b(0, Math.max(w().b, l().b), 0, 0) : fh1.b(0, l().b, 0, 0);
            }
            if (i2 == 2) {
                if (z) {
                    fh1 fh1VarW = w();
                    fh1 fh1VarJ = j();
                    return fh1.b(Math.max(fh1VarW.a, fh1VarJ.a), 0, Math.max(fh1VarW.c, fh1VarJ.c), Math.max(fh1VarW.d, fh1VarJ.d));
                }
                fh1 fh1VarL = l();
                eq3 eq3Var = this.f;
                fh1VarH = eq3Var != null ? eq3Var.h() : null;
                int iMin = fh1VarL.d;
                if (fh1VarH != null) {
                    iMin = Math.min(iMin, fh1VarH.d);
                }
                return fh1.b(fh1VarL.a, 0, fh1VarL.c, iMin);
            }
            if (i2 != 8) {
                if (i2 == 16) {
                    return k();
                }
                if (i2 == 32) {
                    return i();
                }
                if (i2 == 64) {
                    return m();
                }
                if (i2 != 128) {
                    return fh1.e;
                }
                eq3 eq3Var2 = this.f;
                vj0 vj0VarE = eq3Var2 != null ? eq3Var2.e() : f();
                return vj0VarE != null ? fh1.b(vj0VarE.c(), vj0VarE.e(), vj0VarE.d(), vj0VarE.b()) : fh1.e;
            }
            fh1[] fh1VarArr = this.d;
            fh1VarH = fh1VarArr != null ? fh1VarArr[m.d(8)] : null;
            if (fh1VarH != null) {
                return fh1VarH;
            }
            fh1 fh1VarL2 = l();
            fh1 fh1VarW2 = w();
            int i4 = fh1VarL2.d;
            if (i4 > fh1VarW2.d) {
                return fh1.b(0, 0, 0, i4);
            }
            fh1 fh1Var = this.g;
            return (fh1Var == null || fh1Var.equals(fh1.e) || (i3 = this.g.d) <= fh1VarW2.d) ? fh1.e : fh1.b(0, 0, 0, i3);
        }

        public boolean y(int i2) {
            if (i2 != 1 && i2 != 2) {
                if (i2 == 4) {
                    return false;
                }
                if (i2 != 8 && i2 != 128) {
                    return true;
                }
            }
            return !v(i2, false).equals(fh1.e);
        }

        public g(eq3 eq3Var, WindowInsets windowInsets) {
            super(eq3Var);
            this.e = null;
            this.c = windowInsets;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class h extends g {
        public fh1 m;

        public h(eq3 eq3Var, h hVar) {
            super(eq3Var, hVar);
            this.m = null;
            this.m = hVar.m;
        }

        @Override // eq3.l
        public eq3 b() {
            return eq3.p(this.c.consumeStableInsets());
        }

        @Override // eq3.l
        public eq3 c() {
            return eq3.p(this.c.consumeSystemWindowInsets());
        }

        @Override // eq3.l
        public final fh1 j() {
            fh1 fh1Var = this.m;
            if (fh1Var != null) {
                return fh1Var;
            }
            fh1 fh1VarB = fh1.b(this.c.getStableInsetLeft(), this.c.getStableInsetTop(), this.c.getStableInsetRight(), this.c.getStableInsetBottom());
            this.m = fh1VarB;
            return fh1VarB;
        }

        @Override // eq3.l
        public boolean n() {
            return this.c.isConsumed();
        }

        @Override // eq3.l
        public void t(fh1 fh1Var) {
            this.m = fh1Var;
        }

        public h(eq3 eq3Var, WindowInsets windowInsets) {
            super(eq3Var, windowInsets);
            this.m = null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class j extends i {
        public fh1 n;
        public fh1 o;
        public fh1 p;

        public j(eq3 eq3Var, WindowInsets windowInsets) {
            super(eq3Var, windowInsets);
            this.n = null;
            this.o = null;
            this.p = null;
        }

        @Override // eq3.l
        public fh1 i() {
            fh1 fh1Var = this.o;
            if (fh1Var != null) {
                return fh1Var;
            }
            fh1 fh1VarD = fh1.d(this.c.getMandatorySystemGestureInsets());
            this.o = fh1VarD;
            return fh1VarD;
        }

        @Override // eq3.l
        public fh1 k() {
            fh1 fh1Var = this.n;
            if (fh1Var != null) {
                return fh1Var;
            }
            fh1 fh1VarD = fh1.d(this.c.getSystemGestureInsets());
            this.n = fh1VarD;
            return fh1VarD;
        }

        @Override // eq3.l
        public fh1 m() {
            fh1 fh1Var = this.p;
            if (fh1Var != null) {
                return fh1Var;
            }
            fh1 fh1VarD = fh1.d(this.c.getTappableElementInsets());
            this.p = fh1VarD;
            return fh1VarD;
        }

        public j(eq3 eq3Var, j jVar) {
            super(eq3Var, jVar);
            this.n = null;
            this.o = null;
            this.p = null;
        }

        @Override // eq3.h, eq3.l
        public void t(fh1 fh1Var) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class d extends f {
        public final WindowInsets.Builder c;

        public d(eq3 eq3Var) {
            super(eq3Var);
            WindowInsets windowInsetsO = eq3Var.o();
            this.c = windowInsetsO != null ? lq3.a(windowInsetsO) : mq3.a();
        }

        @Override // eq3.f
        public eq3 b() {
            a();
            eq3 eq3VarP = eq3.p(this.c.build());
            eq3VarP.k(this.b);
            return eq3VarP;
        }

        @Override // eq3.f
        public void d(fh1 fh1Var) {
            this.c.setMandatorySystemGestureInsets(fh1Var.e());
        }

        @Override // eq3.f
        public void e(fh1 fh1Var) {
            this.c.setStableInsets(fh1Var.e());
        }

        @Override // eq3.f
        public void f(fh1 fh1Var) {
            this.c.setSystemGestureInsets(fh1Var.e());
        }

        @Override // eq3.f
        public void g(fh1 fh1Var) {
            this.c.setSystemWindowInsets(fh1Var.e());
        }

        @Override // eq3.f
        public void h(fh1 fh1Var) {
            this.c.setTappableElementInsets(fh1Var.e());
        }

        public d() {
            this.c = mq3.a();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class l {
        public static final eq3 b = new b().a().a().b().c();
        public final eq3 a;

        public l(eq3 eq3Var) {
            this.a = eq3Var;
        }

        public eq3 a() {
            return this.a;
        }

        public eq3 b() {
            return this.a;
        }

        public eq3 c() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof l)) {
                return false;
            }
            l lVar = (l) obj;
            return o() == lVar.o() && n() == lVar.n() && gw1.a(l(), lVar.l()) && gw1.a(j(), lVar.j()) && gw1.a(f(), lVar.f());
        }

        public vj0 f() {
            return null;
        }

        public fh1 g(int i) {
            return fh1.e;
        }

        public fh1 h(int i) {
            if ((i & 8) == 0) {
                return fh1.e;
            }
            py1.a("Unable to query the maximum insets for IME");
            return null;
        }

        public int hashCode() {
            return gw1.b(Boolean.valueOf(o()), Boolean.valueOf(n()), l(), j(), f());
        }

        public fh1 i() {
            return l();
        }

        public fh1 j() {
            return fh1.e;
        }

        public fh1 k() {
            return l();
        }

        public fh1 l() {
            return fh1.e;
        }

        public fh1 m() {
            return l();
        }

        public boolean n() {
            return false;
        }

        public boolean o() {
            return false;
        }

        public boolean p(int i) {
            return true;
        }

        public void d(View view) {
        }

        public void e(eq3 eq3Var) {
        }

        public void q(fh1[] fh1VarArr) {
        }

        public void r(fh1 fh1Var) {
        }

        public void s(eq3 eq3Var) {
        }

        public void t(fh1 fh1Var) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b {
        public final f a;

        public b() {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                this.a = new e();
            } else if (i >= 29) {
                this.a = new d();
            } else {
                this.a = new c();
            }
        }

        public eq3 a() {
            return this.a.b();
        }

        public b b(int i, fh1 fh1Var) {
            this.a.c(i, fh1Var);
            return this;
        }

        public b c(fh1 fh1Var) {
            this.a.e(fh1Var);
            return this;
        }

        public b d(fh1 fh1Var) {
            this.a.g(fh1Var);
            return this;
        }

        public b e(int i, boolean z) {
            this.a.i(i, z);
            return this;
        }

        public b(eq3 eq3Var) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                this.a = new e(eq3Var);
            } else if (i >= 29) {
                this.a = new d(eq3Var);
            } else {
                this.a = new c(eq3Var);
            }
        }
    }

    public eq3(WindowInsets windowInsets) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            this.a = new k(this, windowInsets);
            return;
        }
        if (i2 >= 29) {
            this.a = new j(this, windowInsets);
        } else if (i2 >= 28) {
            this.a = new i(this, windowInsets);
        } else {
            this.a = new h(this, windowInsets);
        }
    }
}
