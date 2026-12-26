package androidx.lifecycle;

import defpackage.ny1;
import defpackage.pl1;
import defpackage.q6;
import defpackage.qj2;
import defpackage.ql1;
import defpackage.vy0;
import defpackage.xe0;
import defpackage.xu;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class e extends Lifecycle {
    public static final a j = new a(null);
    public final boolean b;
    public vy0 c;
    public Lifecycle.State d;
    public final WeakReference e;
    public int f;
    public boolean g;
    public boolean h;
    public ArrayList i;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b {
        public Lifecycle.State a;
        public d b;

        public b(pl1 pl1Var, Lifecycle.State state) {
            state.getClass();
            pl1Var.getClass();
            this.b = f.f(pl1Var);
            this.a = state;
        }

        public final void a(ql1 ql1Var, Lifecycle.Event event) {
            event.getClass();
            Lifecycle.State targetState = event.getTargetState();
            this.a = e.j.a(this.a, targetState);
            d dVar = this.b;
            ql1Var.getClass();
            dVar.b(ql1Var, event);
            this.a = targetState;
        }

        public final Lifecycle.State b() {
            return this.a;
        }
    }

    public e(ql1 ql1Var, boolean z) {
        this.b = z;
        this.c = new vy0();
        this.d = Lifecycle.State.INITIALIZED;
        this.i = new ArrayList();
        this.e = new WeakReference(ql1Var);
    }

    @Override // androidx.lifecycle.Lifecycle
    public void a(pl1 pl1Var) {
        ql1 ql1Var;
        pl1Var.getClass();
        f("addObserver");
        Lifecycle.State state = this.d;
        Lifecycle.State state2 = Lifecycle.State.DESTROYED;
        if (state != state2) {
            state2 = Lifecycle.State.INITIALIZED;
        }
        b bVar = new b(pl1Var, state2);
        if (((b) this.c.n(pl1Var, bVar)) == null && (ql1Var = (ql1) this.e.get()) != null) {
            boolean z = this.f != 0 || this.g;
            Lifecycle.State stateE = e(pl1Var);
            this.f++;
            while (bVar.b().compareTo(stateE) < 0 && this.c.contains(pl1Var)) {
                m(bVar.b());
                Lifecycle.Event eventC = Lifecycle.Event.Companion.c(bVar.b());
                if (eventC == null) {
                    ny1.a("no event up from ", bVar.b());
                    return;
                } else {
                    bVar.a(ql1Var, eventC);
                    l();
                    stateE = e(pl1Var);
                }
            }
            if (!z) {
                o();
            }
            this.f--;
        }
    }

    @Override // androidx.lifecycle.Lifecycle
    public Lifecycle.State b() {
        return this.d;
    }

    @Override // androidx.lifecycle.Lifecycle
    public void c(pl1 pl1Var) {
        pl1Var.getClass();
        f("removeObserver");
        this.c.o(pl1Var);
    }

    public final void d(ql1 ql1Var) {
        Iterator itDescendingIterator = this.c.descendingIterator();
        itDescendingIterator.getClass();
        while (itDescendingIterator.hasNext() && !this.h) {
            Map.Entry entry = (Map.Entry) itDescendingIterator.next();
            entry.getClass();
            pl1 pl1Var = (pl1) entry.getKey();
            b bVar = (b) entry.getValue();
            while (bVar.b().compareTo(this.d) > 0 && !this.h && this.c.contains(pl1Var)) {
                Lifecycle.Event eventA = Lifecycle.Event.Companion.a(bVar.b());
                if (eventA == null) {
                    ny1.a("no event down from ", bVar.b());
                    return;
                } else {
                    m(eventA.getTargetState());
                    bVar.a(ql1Var, eventA);
                    l();
                }
            }
        }
    }

    public final Lifecycle.State e(pl1 pl1Var) {
        b bVar;
        Map.Entry entryP = this.c.p(pl1Var);
        Lifecycle.State state = null;
        Lifecycle.State stateB = (entryP == null || (bVar = (b) entryP.getValue()) == null) ? null : bVar.b();
        if (!this.i.isEmpty()) {
            ArrayList arrayList = this.i;
            state = (Lifecycle.State) arrayList.get(arrayList.size() - 1);
        }
        a aVar = j;
        return aVar.a(aVar.a(this.d, stateB), state);
    }

    public final void f(String str) {
        if (!this.b || q6.f().b()) {
            return;
        }
        throw new IllegalStateException(("Method " + str + " must be called on the main thread").toString());
    }

    public final void g(ql1 ql1Var) {
        qj2.d dVarG = this.c.g();
        dVarG.getClass();
        while (dVarG.hasNext() && !this.h) {
            Map.Entry entry = (Map.Entry) dVarG.next();
            pl1 pl1Var = (pl1) entry.getKey();
            b bVar = (b) entry.getValue();
            while (bVar.b().compareTo(this.d) < 0 && !this.h && this.c.contains(pl1Var)) {
                m(bVar.b());
                Lifecycle.Event eventC = Lifecycle.Event.Companion.c(bVar.b());
                if (eventC == null) {
                    ny1.a("no event up from ", bVar.b());
                    return;
                } else {
                    bVar.a(ql1Var, eventC);
                    l();
                }
            }
        }
    }

    public void h(Lifecycle.Event event) {
        event.getClass();
        f("handleLifecycleEvent");
        k(event.getTargetState());
    }

    public final boolean i() {
        if (this.c.size() == 0) {
            return true;
        }
        Map.Entry entryC = this.c.c();
        entryC.getClass();
        Lifecycle.State stateB = ((b) entryC.getValue()).b();
        Map.Entry entryH = this.c.h();
        entryH.getClass();
        Lifecycle.State stateB2 = ((b) entryH.getValue()).b();
        return stateB == stateB2 && this.d == stateB2;
    }

    public void j(Lifecycle.State state) {
        state.getClass();
        f("markState");
        n(state);
    }

    public final void k(Lifecycle.State state) {
        Lifecycle.State state2 = this.d;
        if (state2 == state) {
            return;
        }
        if (state2 == Lifecycle.State.INITIALIZED && state == Lifecycle.State.DESTROYED) {
            StringBuilder sb = new StringBuilder("no event down from ");
            sb.append(this.d);
            Object obj = this.e.get();
            sb.append(" in component ");
            sb.append(obj);
            throw new IllegalStateException(sb.toString().toString());
        }
        this.d = state;
        if (this.g || this.f != 0) {
            this.h = true;
            return;
        }
        this.g = true;
        o();
        this.g = false;
        if (this.d == Lifecycle.State.DESTROYED) {
            this.c = new vy0();
        }
    }

    public final void l() {
        ArrayList arrayList = this.i;
        arrayList.remove(arrayList.size() - 1);
    }

    public final void m(Lifecycle.State state) {
        this.i.add(state);
    }

    public void n(Lifecycle.State state) {
        state.getClass();
        f("setCurrentState");
        k(state);
    }

    public final void o() {
        ql1 ql1Var = (ql1) this.e.get();
        if (ql1Var == null) {
            xu.a("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        while (!i()) {
            this.h = false;
            Lifecycle.State state = this.d;
            Map.Entry entryC = this.c.c();
            entryC.getClass();
            if (state.compareTo(((b) entryC.getValue()).b()) < 0) {
                d(ql1Var);
            }
            Map.Entry entryH = this.c.h();
            if (!this.h && entryH != null && this.d.compareTo(((b) entryH.getValue()).b()) > 0) {
                g(ql1Var);
            }
        }
        this.h = false;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public /* synthetic */ a(xe0 xe0Var) {
            this();
        }

        public final Lifecycle.State a(Lifecycle.State state, Lifecycle.State state2) {
            state.getClass();
            return (state2 == null || state2.compareTo(state) >= 0) ? state : state2;
        }

        public a() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(ql1 ql1Var) {
        this(ql1Var, true);
        ql1Var.getClass();
    }
}
