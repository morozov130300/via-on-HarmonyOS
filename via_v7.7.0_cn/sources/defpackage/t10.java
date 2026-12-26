package defpackage;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.InvalidRegistrarException;
import com.google.firebase.components.MissingDependencyException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class t10 implements c10, k10 {
    public static final q92 h = new q92() { // from class: p10
        @Override // defpackage.q92
        public final Object get() {
            return Collections.EMPTY_SET;
        }
    };
    public final Map a;
    public final Map b;
    public final Map c;
    public final List d;
    public final ow0 e;
    public final AtomicReference f;
    public final o10 g;

    public t10(Executor executor, Iterable iterable, Collection collection, o10 o10Var) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.f = new AtomicReference();
        ow0 ow0Var = new ow0(executor);
        this.e = ow0Var;
        this.g = o10Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(u00.q(ow0Var, ow0.class, g73.class, ga2.class));
        arrayList.add(u00.q(this, k10.class, new Class[0]));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            u00 u00Var = (u00) it.next();
            if (u00Var != null) {
                arrayList.add(u00Var);
            }
        }
        this.d = q(iterable);
        n(arrayList);
    }

    public static /* synthetic */ Object j(t10 t10Var, u00 u00Var) {
        t10Var.getClass();
        return u00Var.h().a(new rh2(u00Var, t10Var));
    }

    public static b m(Executor executor) {
        return new b(executor);
    }

    public static List q(Iterable iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    @Override // defpackage.c10
    public /* synthetic */ Object a(Class cls) {
        return b10.b(this, cls);
    }

    @Override // defpackage.c10
    public /* synthetic */ Set b(ua2 ua2Var) {
        return b10.e(this, ua2Var);
    }

    @Override // defpackage.c10
    public /* synthetic */ q92 c(Class cls) {
        return b10.d(this, cls);
    }

    @Override // defpackage.c10
    public synchronized q92 d(ua2 ua2Var) {
        uk1 uk1Var = (uk1) this.c.get(ua2Var);
        if (uk1Var != null) {
            return uk1Var;
        }
        return h;
    }

    @Override // defpackage.c10
    public /* synthetic */ Set e(Class cls) {
        return b10.f(this, cls);
    }

    @Override // defpackage.c10
    public rh0 f(ua2 ua2Var) {
        q92 q92VarG = g(ua2Var);
        if (q92VarG == null) {
            return k12.e();
        }
        return q92VarG instanceof k12 ? (k12) q92VarG : k12.f(q92VarG);
    }

    @Override // defpackage.c10
    public synchronized q92 g(ua2 ua2Var) {
        d82.c(ua2Var, "Null interface requested.");
        return (q92) this.b.get(ua2Var);
    }

    @Override // defpackage.c10
    public /* synthetic */ Object h(ua2 ua2Var) {
        return b10.a(this, ua2Var);
    }

    @Override // defpackage.c10
    public /* synthetic */ rh0 i(Class cls) {
        return b10.c(this, cls);
    }

    public final void n(List list) {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((q92) it.next()).get();
                    if (componentRegistrar != null) {
                        list.addAll(this.g.a(componentRegistrar));
                        it.remove();
                    }
                } catch (InvalidRegistrarException e) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            if (this.a.isEmpty()) {
                nb0.a(list);
            } else {
                ArrayList arrayList2 = new ArrayList(this.a.keySet());
                arrayList2.addAll(list);
                nb0.a(arrayList2);
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                final u00 u00Var = (u00) it2.next();
                this.a.put(u00Var, new tk1(new q92() { // from class: q10
                    @Override // defpackage.q92
                    public final Object get() {
                        return t10.j(this.a, u00Var);
                    }
                }));
            }
            arrayList.addAll(t(list));
            arrayList.addAll(u());
            s();
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        r();
    }

    public final void o(Map map, boolean z) {
        for (Map.Entry entry : map.entrySet()) {
            u00 u00Var = (u00) entry.getKey();
            q92 q92Var = (q92) entry.getValue();
            if (u00Var.n() || (u00Var.o() && z)) {
                q92Var.get();
            }
        }
        this.e.c();
    }

    public void p(boolean z) {
        HashMap map;
        if (v7.a(this.f, null, Boolean.valueOf(z))) {
            synchronized (this) {
                map = new HashMap(this.a);
            }
            o(map, z);
        }
    }

    public final void r() {
        Boolean bool = (Boolean) this.f.get();
        if (bool != null) {
            o(this.a, bool.booleanValue());
        }
    }

    public final void s() {
        for (u00 u00Var : this.a.keySet()) {
            for (ki0 ki0Var : u00Var.g()) {
                if (ki0Var.g() && !this.c.containsKey(ki0Var.c())) {
                    this.c.put(ki0Var.c(), uk1.b(Collections.EMPTY_SET));
                } else if (this.b.containsKey(ki0Var.c())) {
                    continue;
                } else {
                    if (ki0Var.f()) {
                        throw new MissingDependencyException(String.format("Unsatisfied dependency for component %s: %s", u00Var, ki0Var.c()));
                    }
                    if (!ki0Var.g()) {
                        this.b.put(ki0Var.c(), k12.e());
                    }
                }
            }
        }
    }

    public final List t(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            u00 u00Var = (u00) it.next();
            if (u00Var.p()) {
                final q92 q92Var = (q92) this.a.get(u00Var);
                for (ua2 ua2Var : u00Var.j()) {
                    boolean zContainsKey = this.b.containsKey(ua2Var);
                    Map map = this.b;
                    if (zContainsKey) {
                        final k12 k12Var = (k12) ((q92) map.get(ua2Var));
                        arrayList.add(new Runnable() { // from class: r10
                            @Override // java.lang.Runnable
                            public final void run() {
                                k12Var.g(q92Var);
                            }
                        });
                    } else {
                        map.put(ua2Var, q92Var);
                    }
                }
            }
        }
        return arrayList;
    }

    public final List u() {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (Map.Entry entry : this.a.entrySet()) {
            u00 u00Var = (u00) entry.getKey();
            if (!u00Var.p()) {
                q92 q92Var = (q92) entry.getValue();
                for (ua2 ua2Var : u00Var.j()) {
                    if (!map.containsKey(ua2Var)) {
                        map.put(ua2Var, new HashSet());
                    }
                    ((Set) map.get(ua2Var)).add(q92Var);
                }
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            boolean zContainsKey = this.c.containsKey(entry2.getKey());
            Map map2 = this.c;
            if (zContainsKey) {
                final uk1 uk1Var = (uk1) map2.get(entry2.getKey());
                for (final q92 q92Var2 : (Set) entry2.getValue()) {
                    arrayList.add(new Runnable() { // from class: s10
                        @Override // java.lang.Runnable
                        public final void run() {
                            uk1Var.a(q92Var2);
                        }
                    });
                }
            } else {
                map2.put((ua2) entry2.getKey(), uk1.b((Collection) entry2.getValue()));
            }
        }
        return arrayList;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b {
        public final Executor a;
        public final List b = new ArrayList();
        public final List c = new ArrayList();
        public o10 d = o10.a;

        public b(Executor executor) {
            this.a = executor;
        }

        public b b(u00 u00Var) {
            this.c.add(u00Var);
            return this;
        }

        public b c(final ComponentRegistrar componentRegistrar) {
            this.b.add(new q92() { // from class: u10
                @Override // defpackage.q92
                public final Object get() {
                    return t10.b.a(componentRegistrar);
                }
            });
            return this;
        }

        public b d(Collection collection) {
            this.b.addAll(collection);
            return this;
        }

        public t10 e() {
            return new t10(this.a, this.b, this.c, this.d);
        }

        public b f(o10 o10Var) {
            this.d = o10Var;
            return this;
        }

        public static /* synthetic */ ComponentRegistrar a(ComponentRegistrar componentRegistrar) {
            return componentRegistrar;
        }
    }
}
