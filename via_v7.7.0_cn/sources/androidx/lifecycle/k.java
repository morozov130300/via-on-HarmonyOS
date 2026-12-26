package androidx.lifecycle;

import android.app.Application;
import defpackage.bn3;
import defpackage.cn3;
import defpackage.dn3;
import defpackage.l4;
import defpackage.o90;
import defpackage.py1;
import defpackage.ut1;
import defpackage.wm3;
import defpackage.xe0;
import defpackage.yf2;
import defpackage.ym3;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class k {
    public final cn3 a;
    public final b b;
    public final o90 c;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface b {
        wm3 a(Class cls);

        wm3 b(Class cls, o90 o90Var);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class d {
        public abstract void c(wm3 wm3Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k(dn3 dn3Var) {
        this(dn3Var.A(), a.e.a(dn3Var), bn3.a(dn3Var));
        dn3Var.getClass();
    }

    public wm3 a(Class cls) {
        cls.getClass();
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return b("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName), cls);
        }
        py1.a("Local and anonymous classes can not be ViewModels");
        return null;
    }

    public wm3 b(String str, Class cls) {
        wm3 wm3VarA;
        str.getClass();
        cls.getClass();
        wm3 wm3VarB = this.a.b(str);
        if (!cls.isInstance(wm3VarB)) {
            ut1 ut1Var = new ut1(this.c);
            ut1Var.c(c.c, str);
            try {
                wm3VarA = this.b.b(cls, ut1Var);
            } catch (AbstractMethodError unused) {
                wm3VarA = this.b.a(cls);
            }
            this.a.d(str, wm3VarA);
            return wm3VarA;
        }
        Object obj = this.b;
        d dVar = obj instanceof d ? (d) obj : null;
        if (dVar != null) {
            wm3VarB.getClass();
            dVar.c(wm3VarB);
        }
        wm3VarB.getClass();
        return wm3VarB;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class a extends c {
        public static a f;
        public final Application d;
        public static final C0009a e = new C0009a(null);
        public static final o90.b g = C0009a.C0010a.a;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(Application application) {
            this(application, 0);
            application.getClass();
        }

        @Override // androidx.lifecycle.k.c, androidx.lifecycle.k.b
        public wm3 a(Class cls) {
            cls.getClass();
            Application application = this.d;
            if (application != null) {
                return g(cls, application);
            }
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }

        @Override // androidx.lifecycle.k.c, androidx.lifecycle.k.b
        public wm3 b(Class cls, o90 o90Var) {
            cls.getClass();
            o90Var.getClass();
            if (this.d != null) {
                return a(cls);
            }
            Application application = (Application) o90Var.a(g);
            if (application != null) {
                return g(cls, application);
            }
            if (!l4.class.isAssignableFrom(cls)) {
                return super.a(cls);
            }
            py1.a("CreationExtras must have an application by `APPLICATION_KEY`");
            return null;
        }

        public final wm3 g(Class cls, Application application) {
            if (!l4.class.isAssignableFrom(cls)) {
                return super.a(cls);
            }
            try {
                wm3 wm3Var = (wm3) cls.getConstructor(Application.class).newInstance(application);
                wm3Var.getClass();
                return wm3Var;
            } catch (IllegalAccessException e2) {
                yf2.a("Cannot create an instance of ", cls, e2);
                return null;
            } catch (InstantiationException e3) {
                yf2.a("Cannot create an instance of ", cls, e3);
                return null;
            } catch (NoSuchMethodException e4) {
                yf2.a("Cannot create an instance of ", cls, e4);
                return null;
            } catch (InvocationTargetException e5) {
                yf2.a("Cannot create an instance of ", cls, e5);
                return null;
            }
        }

        /* JADX INFO: renamed from: androidx.lifecycle.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public static final class C0009a {

            /* JADX INFO: renamed from: androidx.lifecycle.k$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
            public static final class C0010a implements o90.b {
                public static final C0010a a = new C0010a();
            }

            public /* synthetic */ C0009a(xe0 xe0Var) {
                this();
            }

            public final b a(dn3 dn3Var) {
                dn3Var.getClass();
                return dn3Var instanceof androidx.lifecycle.c ? ((androidx.lifecycle.c) dn3Var).s() : c.a.a();
            }

            public final a b(Application application) {
                application.getClass();
                if (a.f == null) {
                    a.f = new a(application);
                }
                a aVar = a.f;
                aVar.getClass();
                return aVar;
            }

            public C0009a() {
            }
        }

        public a() {
            this(null, 0);
        }

        public a(Application application, int i) {
            this.d = application;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class c implements b {
        public static c b;
        public static final a a = new a(null);
        public static final o90.b c = a.C0011a.a;

        @Override // androidx.lifecycle.k.b
        public wm3 a(Class cls) throws InvocationTargetException {
            cls.getClass();
            try {
                Object objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
                objNewInstance.getClass();
                return (wm3) objNewInstance;
            } catch (IllegalAccessException e) {
                yf2.a("Cannot create an instance of ", cls, e);
                return null;
            } catch (InstantiationException e2) {
                yf2.a("Cannot create an instance of ", cls, e2);
                return null;
            } catch (NoSuchMethodException e3) {
                yf2.a("Cannot create an instance of ", cls, e3);
                return null;
            }
        }

        @Override // androidx.lifecycle.k.b
        public /* synthetic */ wm3 b(Class cls, o90 o90Var) {
            return ym3.b(this, cls, o90Var);
        }

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public static final class a {

            /* JADX INFO: renamed from: androidx.lifecycle.k$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
            public static final class C0011a implements o90.b {
                public static final C0011a a = new C0011a();
            }

            public /* synthetic */ a(xe0 xe0Var) {
                this();
            }

            public final c a() {
                if (c.b == null) {
                    c.b = new c();
                }
                c cVar = c.b;
                cVar.getClass();
                return cVar;
            }

            public a() {
            }
        }
    }

    public k(cn3 cn3Var, b bVar, o90 o90Var) {
        cn3Var.getClass();
        bVar.getClass();
        o90Var.getClass();
        this.a = cn3Var;
        this.b = bVar;
        this.c = o90Var;
    }

    public /* synthetic */ k(cn3 cn3Var, b bVar, o90 o90Var, int i, xe0 xe0Var) {
        this(cn3Var, bVar, (i & 4) != 0 ? o90.a.b : o90Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k(cn3 cn3Var, b bVar) {
        this(cn3Var, bVar, null, 4, null);
        cn3Var.getClass();
        bVar.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k(dn3 dn3Var, b bVar) {
        this(dn3Var.A(), bVar, bn3.a(dn3Var));
        dn3Var.getClass();
        bVar.getClass();
    }
}
