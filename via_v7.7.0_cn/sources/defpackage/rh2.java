package defpackage;

import com.google.firebase.components.DependencyException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class rh2 implements c10 {
    public final Set a;
    public final Set b;
    public final Set c;
    public final Set d;
    public final Set e;
    public final Set f;
    public final c10 g;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class a implements ga2 {
        public final Set a;
        public final ga2 b;

        public a(Set set, ga2 ga2Var) {
            this.a = set;
            this.b = ga2Var;
        }
    }

    public rh2(u00 u00Var, c10 c10Var) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (ki0 ki0Var : u00Var.g()) {
            if (ki0Var.e()) {
                if (ki0Var.g()) {
                    hashSet4.add(ki0Var.c());
                } else {
                    hashSet.add(ki0Var.c());
                }
            } else if (ki0Var.d()) {
                hashSet3.add(ki0Var.c());
            } else if (ki0Var.g()) {
                hashSet5.add(ki0Var.c());
            } else {
                hashSet2.add(ki0Var.c());
            }
        }
        if (!u00Var.k().isEmpty()) {
            hashSet.add(ua2.b(ga2.class));
        }
        this.a = Collections.unmodifiableSet(hashSet);
        this.b = Collections.unmodifiableSet(hashSet2);
        this.c = Collections.unmodifiableSet(hashSet3);
        this.d = Collections.unmodifiableSet(hashSet4);
        this.e = Collections.unmodifiableSet(hashSet5);
        this.f = u00Var.k();
        this.g = c10Var;
    }

    @Override // defpackage.c10
    public Object a(Class cls) {
        if (!this.a.contains(ua2.b(cls))) {
            throw new DependencyException(String.format("Attempting to request an undeclared dependency %s.", cls));
        }
        Object objA = this.g.a(cls);
        return !cls.equals(ga2.class) ? objA : new a(this.f, (ga2) objA);
    }

    @Override // defpackage.c10
    public Set b(ua2 ua2Var) {
        if (this.d.contains(ua2Var)) {
            return this.g.b(ua2Var);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Set<%s>.", ua2Var));
    }

    @Override // defpackage.c10
    public q92 c(Class cls) {
        return g(ua2.b(cls));
    }

    @Override // defpackage.c10
    public q92 d(ua2 ua2Var) {
        if (this.e.contains(ua2Var)) {
            return this.g.d(ua2Var);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", ua2Var));
    }

    @Override // defpackage.c10
    public /* synthetic */ Set e(Class cls) {
        return b10.f(this, cls);
    }

    @Override // defpackage.c10
    public rh0 f(ua2 ua2Var) {
        if (this.c.contains(ua2Var)) {
            return this.g.f(ua2Var);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Deferred<%s>.", ua2Var));
    }

    @Override // defpackage.c10
    public q92 g(ua2 ua2Var) {
        if (this.b.contains(ua2Var)) {
            return this.g.g(ua2Var);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<%s>.", ua2Var));
    }

    @Override // defpackage.c10
    public Object h(ua2 ua2Var) {
        if (this.a.contains(ua2Var)) {
            return this.g.h(ua2Var);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency %s.", ua2Var));
    }

    @Override // defpackage.c10
    public rh0 i(Class cls) {
        return f(ua2.b(cls));
    }
}
