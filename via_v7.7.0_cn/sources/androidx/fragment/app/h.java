package androidx.fragment.app;

import android.os.Bundle;
import android.view.ViewGroup;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.lifecycle.Lifecycle;
import defpackage.a51;
import defpackage.py1;
import defpackage.xu;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    public final e a;
    public final ClassLoader b;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public String k;
    public int l;
    public CharSequence m;
    public int n;
    public CharSequence o;
    public ArrayList p;
    public ArrayList q;
    public ArrayList s;
    public ArrayList c = new ArrayList();
    public boolean j = true;
    public boolean r = false;

    public h(e eVar, ClassLoader classLoader) {
        this.a = eVar;
        this.b = classLoader;
    }

    public h b(int i, Fragment fragment, String str) {
        p(i, fragment, str, 1);
        return this;
    }

    public final h c(int i, Class cls, Bundle bundle, String str) {
        return b(i, m(cls, bundle), str);
    }

    public h d(ViewGroup viewGroup, Fragment fragment, String str) {
        fragment.S = viewGroup;
        return b(viewGroup.getId(), fragment, str);
    }

    public h e(Fragment fragment, String str) {
        p(0, fragment, str, 1);
        return this;
    }

    public void f(a aVar) {
        this.c.add(aVar);
        aVar.d = this.d;
        aVar.e = this.e;
        aVar.f = this.f;
        aVar.g = this.g;
    }

    public h g(String str) {
        if (!this.j) {
            xu.a("This FragmentTransaction is not allowed to be added to the back stack.");
            return null;
        }
        this.i = true;
        this.k = str;
        return this;
    }

    public h h(Fragment fragment) {
        f(new a(7, fragment));
        return this;
    }

    public abstract int i();

    public abstract int j();

    public abstract void k();

    public abstract void l();

    public final Fragment m(Class cls, Bundle bundle) {
        e eVar = this.a;
        if (eVar == null) {
            xu.a("Creating a Fragment requires that this FragmentTransaction was built with FragmentManager.beginTransaction()");
            return null;
        }
        ClassLoader classLoader = this.b;
        if (classLoader == null) {
            xu.a("The FragmentManager must be attached to itshost to create a Fragment");
            return null;
        }
        Fragment fragmentA = eVar.a(classLoader, cls.getName());
        if (bundle != null) {
            fragmentA.D2(bundle);
        }
        return fragmentA;
    }

    public h n(Fragment fragment) {
        f(new a(6, fragment));
        return this;
    }

    public h o() {
        if (this.i) {
            xu.a("This transaction is already being added to the back stack");
            return null;
        }
        this.j = false;
        return this;
    }

    public void p(int i, Fragment fragment, String str, int i2) {
        String str2 = fragment.c0;
        if (str2 != null) {
            FragmentStrictMode.e(fragment, str2);
        }
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            a51.a("Fragment ", cls.getCanonicalName(), " must be a public static class to be  properly recreated from instance state.");
            return;
        }
        if (str != null) {
            String str3 = fragment.K;
            if (str3 != null && !str.equals(str3)) {
                StringBuilder sb = new StringBuilder("Can't change tag of fragment ");
                sb.append(fragment);
                String str4 = fragment.K;
                sb.append(": was ");
                sb.append(str4);
                sb.append(" now ");
                sb.append(str);
                throw new IllegalStateException(sb.toString());
            }
            fragment.K = str;
        }
        if (i != 0) {
            if (i == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i3 = fragment.I;
            if (i3 != 0 && i3 != i) {
                StringBuilder sb2 = new StringBuilder("Can't change container ID of fragment ");
                sb2.append(fragment);
                int i4 = fragment.I;
                sb2.append(": was ");
                sb2.append(i4);
                sb2.append(" now ");
                sb2.append(i);
                throw new IllegalStateException(sb2.toString());
            }
            fragment.I = i;
            fragment.J = i;
        }
        f(new a(i2, fragment));
    }

    public h q(Fragment fragment) {
        f(new a(4, fragment));
        return this;
    }

    public abstract boolean r();

    public h s(Fragment fragment) {
        f(new a(3, fragment));
        return this;
    }

    public h t(int i, Fragment fragment, String str) {
        if (i != 0) {
            p(i, fragment, str, 2);
            return this;
        }
        py1.a("Must use non-zero containerViewId");
        return null;
    }

    public final h u(int i, Class cls, Bundle bundle, String str) {
        return t(i, m(cls, bundle), str);
    }

    public h v(int i, int i2, int i3, int i4) {
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.g = i4;
        return this;
    }

    public h w(Fragment fragment, Lifecycle.State state) {
        f(new a(10, fragment, state));
        return this;
    }

    public h x(boolean z) {
        this.r = z;
        return this;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public int a;
        public Fragment b;
        public boolean c;
        public int d;
        public int e;
        public int f;
        public int g;
        public Lifecycle.State h;
        public Lifecycle.State i;

        public a(int i, Fragment fragment) {
            this.a = i;
            this.b = fragment;
            this.c = false;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            this.h = state;
            this.i = state;
        }

        public a() {
        }

        public a(int i, Fragment fragment, boolean z) {
            this.a = i;
            this.b = fragment;
            this.c = z;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            this.h = state;
            this.i = state;
        }

        public a(int i, Fragment fragment, Lifecycle.State state) {
            this.a = i;
            this.b = fragment;
            this.c = false;
            this.h = fragment.d0;
            this.i = state;
        }
    }
}
