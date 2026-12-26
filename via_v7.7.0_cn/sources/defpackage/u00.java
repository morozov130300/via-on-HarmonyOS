package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class u00 {
    public final String a;
    public final Set b;
    public final Set c;
    public final int d;
    public final int e;
    public final i10 f;
    public final Set g;

    public u00(String str, Set set, Set set2, int i, int i2, i10 i10Var, Set set3) {
        this.a = str;
        this.b = Collections.unmodifiableSet(set);
        this.c = Collections.unmodifiableSet(set2);
        this.d = i;
        this.e = i2;
        this.f = i10Var;
        this.g = Collections.unmodifiableSet(set3);
    }

    public static b c(ua2 ua2Var) {
        return new b(ua2Var, new ua2[0]);
    }

    public static b d(ua2 ua2Var, ua2... ua2VarArr) {
        return new b(ua2Var, ua2VarArr);
    }

    public static b e(Class cls) {
        return new b(cls, new Class[0]);
    }

    public static b f(Class cls, Class... clsArr) {
        return new b(cls, clsArr);
    }

    public static u00 l(final Object obj, Class cls) {
        return m(cls).e(new i10() { // from class: s00
            @Override // defpackage.i10
            public final Object a(c10 c10Var) {
                return u00.b(obj, c10Var);
            }
        }).c();
    }

    public static b m(Class cls) {
        return e(cls).f();
    }

    public static u00 q(final Object obj, Class cls, Class... clsArr) {
        return f(cls, clsArr).e(new i10() { // from class: t00
            @Override // defpackage.i10
            public final Object a(c10 c10Var) {
                return u00.a(obj, c10Var);
            }
        }).c();
    }

    public Set g() {
        return this.c;
    }

    public i10 h() {
        return this.f;
    }

    public String i() {
        return this.a;
    }

    public Set j() {
        return this.b;
    }

    public Set k() {
        return this.g;
    }

    public boolean n() {
        return this.d == 1;
    }

    public boolean o() {
        return this.d == 2;
    }

    public boolean p() {
        return this.e == 0;
    }

    public u00 r(i10 i10Var) {
        return new u00(this.a, this.b, this.c, this.d, this.e, i10Var, this.g);
    }

    public String toString() {
        return "Component<" + Arrays.toString(this.b.toArray()) + ">{" + this.d + ", type=" + this.e + ", deps=" + Arrays.toString(this.c.toArray()) + "}";
    }

    public static /* synthetic */ Object a(Object obj, c10 c10Var) {
        return obj;
    }

    public static /* synthetic */ Object b(Object obj, c10 c10Var) {
        return obj;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class b {
        public String a;
        public final Set b;
        public final Set c;
        public int d;
        public int e;
        public i10 f;
        public final Set g;

        public b(Class cls, Class... clsArr) {
            this.a = null;
            HashSet hashSet = new HashSet();
            this.b = hashSet;
            this.c = new HashSet();
            this.d = 0;
            this.e = 0;
            this.g = new HashSet();
            d82.c(cls, "Null interface");
            hashSet.add(ua2.b(cls));
            for (Class cls2 : clsArr) {
                d82.c(cls2, "Null interface");
                this.b.add(ua2.b(cls2));
            }
        }

        public b b(ki0 ki0Var) {
            d82.c(ki0Var, "Null dependency");
            i(ki0Var.c());
            this.c.add(ki0Var);
            return this;
        }

        public u00 c() {
            d82.d(this.f != null, "Missing required property: factory.");
            return new u00(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e, this.f, this.g);
        }

        public b d() {
            return h(2);
        }

        public b e(i10 i10Var) {
            this.f = (i10) d82.c(i10Var, "Null factory");
            return this;
        }

        public final b f() {
            this.e = 1;
            return this;
        }

        public b g(String str) {
            this.a = str;
            return this;
        }

        public final b h(int i) {
            d82.d(this.d == 0, "Instantiation type has already been set.");
            this.d = i;
            return this;
        }

        public final void i(ua2 ua2Var) {
            d82.a(!this.b.contains(ua2Var), "Components are not allowed to depend on interfaces they themselves provide.");
        }

        public b(ua2 ua2Var, ua2... ua2VarArr) {
            this.a = null;
            HashSet hashSet = new HashSet();
            this.b = hashSet;
            this.c = new HashSet();
            this.d = 0;
            this.e = 0;
            this.g = new HashSet();
            d82.c(ua2Var, "Null interface");
            hashSet.add(ua2Var);
            for (ua2 ua2Var2 : ua2VarArr) {
                d82.c(ua2Var2, "Null interface");
            }
            Collections.addAll(this.b, ua2VarArr);
        }
    }
}
