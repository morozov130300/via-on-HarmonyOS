package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.SpecialEffectsController;
import defpackage.ai1;
import defpackage.f43;
import defpackage.ob2;
import defpackage.qz;
import defpackage.tz;
import defpackage.uh3;
import defpackage.v9;
import defpackage.vy1;
import defpackage.wu;
import defpackage.xe0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class SpecialEffectsController {
    public static final a f = new a(null);
    public final ViewGroup a;
    public final List b;
    public final List c;
    public boolean d;
    public boolean e;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class b {
        public final boolean a;
        public boolean b;
        public boolean c;

        public final void a(ViewGroup viewGroup) {
            viewGroup.getClass();
            if (!this.c) {
                c(viewGroup);
            }
            this.c = true;
        }

        public boolean b() {
            return this.a;
        }

        public abstract void c(ViewGroup viewGroup);

        public abstract void d(ViewGroup viewGroup);

        public void e(v9 v9Var, ViewGroup viewGroup) {
            v9Var.getClass();
            viewGroup.getClass();
        }

        public void f(ViewGroup viewGroup) {
            viewGroup.getClass();
        }

        public final void g(ViewGroup viewGroup) {
            viewGroup.getClass();
            if (!this.b) {
                f(viewGroup);
            }
            this.b = true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class c extends Operation {
        public final g l;

        /* JADX WARN: Illegal instructions before constructor call */
        public c(Operation.State state, Operation.LifecycleImpact lifecycleImpact, g gVar) {
            state.getClass();
            lifecycleImpact.getClass();
            gVar.getClass();
            Fragment fragmentK = gVar.k();
            fragmentK.getClass();
            super(state, lifecycleImpact, fragmentK);
            this.l = gVar;
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Operation
        public void e() {
            super.e();
            i().x = false;
            this.l.m();
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Operation
        public void q() {
            if (o()) {
                return;
            }
            super.q();
            if (j() != Operation.LifecycleImpact.ADDING) {
                if (j() == Operation.LifecycleImpact.REMOVING) {
                    Fragment fragmentK = this.l.k();
                    fragmentK.getClass();
                    View viewY2 = fragmentK.y2();
                    viewY2.getClass();
                    if (FragmentManager.O0(2)) {
                        Log.v("FragmentManager", "Clearing focus " + viewY2.findFocus() + " on view " + viewY2 + " for Fragment " + fragmentK);
                    }
                    viewY2.clearFocus();
                    return;
                }
                return;
            }
            Fragment fragmentK2 = this.l.k();
            fragmentK2.getClass();
            View viewFindFocus = fragmentK2.T.findFocus();
            if (viewFindFocus != null) {
                fragmentK2.E2(viewFindFocus);
                if (FragmentManager.O0(2)) {
                    Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + fragmentK2);
                }
            }
            View viewY3 = i().y2();
            viewY3.getClass();
            if (viewY3.getParent() == null) {
                this.l.b();
                viewY3.setAlpha(0.0f);
            }
            if (viewY3.getAlpha() == 0.0f && viewY3.getVisibility() == 0) {
                viewY3.setVisibility(4);
            }
            viewY3.setAlpha(fragmentK2.M0());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Operation.LifecycleImpact.values().length];
            try {
                iArr[Operation.LifecycleImpact.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    public SpecialEffectsController(ViewGroup viewGroup) {
        viewGroup.getClass();
        this.a = viewGroup;
        this.b = new ArrayList();
        this.c = new ArrayList();
    }

    public static void a(SpecialEffectsController specialEffectsController, c cVar) {
        specialEffectsController.getClass();
        cVar.getClass();
        if (specialEffectsController.b.contains(cVar)) {
            Operation.State stateH = cVar.h();
            View view = cVar.i().T;
            view.getClass();
            stateH.applyState(view, specialEffectsController.a);
        }
    }

    public static void b(SpecialEffectsController specialEffectsController, c cVar) {
        specialEffectsController.getClass();
        cVar.getClass();
        specialEffectsController.b.remove(cVar);
        specialEffectsController.c.remove(cVar);
    }

    public static final SpecialEffectsController s(ViewGroup viewGroup, f43 f43Var) {
        return f.a(viewGroup, f43Var);
    }

    public static final SpecialEffectsController t(ViewGroup viewGroup, FragmentManager fragmentManager) {
        return f.b(viewGroup, fragmentManager);
    }

    public final void c(Operation operation) {
        operation.getClass();
        if (operation.k()) {
            Operation.State stateH = operation.h();
            View viewY2 = operation.i().y2();
            viewY2.getClass();
            stateH.applyState(viewY2, this.a);
            operation.r(false);
        }
    }

    public abstract void d(List list, boolean z);

    public void e(List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            qz.s(arrayList, ((Operation) it.next()).g());
        }
        List listB0 = tz.b0(tz.e0(arrayList));
        int size = listB0.size();
        for (int i = 0; i < size; i++) {
            ((b) listB0.get(i)).d(this.a);
        }
        int size2 = list.size();
        for (int i2 = 0; i2 < size2; i2++) {
            c((Operation) list.get(i2));
        }
        List listB1 = tz.b0(list);
        int size3 = listB1.size();
        for (int i3 = 0; i3 < size3; i3++) {
            Operation operation = (Operation) listB1.get(i3);
            if (operation.g().isEmpty()) {
                operation.e();
            }
        }
    }

    public final void f() {
        if (FragmentManager.O0(3)) {
            Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
        }
        x(this.c);
        e(this.c);
    }

    public final void g(Operation.State state, Operation.LifecycleImpact lifecycleImpact, g gVar) {
        synchronized (this.b) {
            try {
                Fragment fragmentK = gVar.k();
                fragmentK.getClass();
                Operation operationM = m(fragmentK);
                if (operationM == null) {
                    if (gVar.k().x) {
                        Fragment fragmentK2 = gVar.k();
                        fragmentK2.getClass();
                        operationM = n(fragmentK2);
                    } else {
                        operationM = null;
                    }
                }
                if (operationM != null) {
                    operationM.p(state, lifecycleImpact);
                    return;
                }
                final c cVar = new c(state, lifecycleImpact, gVar);
                this.b.add(cVar);
                cVar.a(new Runnable() { // from class: d43
                    @Override // java.lang.Runnable
                    public final void run() {
                        SpecialEffectsController.a(this.c, cVar);
                    }
                });
                cVar.a(new Runnable() { // from class: e43
                    @Override // java.lang.Runnable
                    public final void run() {
                        SpecialEffectsController.b(this.c, cVar);
                    }
                });
                uh3 uh3Var = uh3.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(Operation.State state, g gVar) {
        state.getClass();
        gVar.getClass();
        if (FragmentManager.O0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + gVar.k());
        }
        g(state, Operation.LifecycleImpact.ADDING, gVar);
    }

    public final void i(g gVar) {
        gVar.getClass();
        if (FragmentManager.O0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + gVar.k());
        }
        g(Operation.State.GONE, Operation.LifecycleImpact.NONE, gVar);
    }

    public final void j(g gVar) {
        gVar.getClass();
        if (FragmentManager.O0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + gVar.k());
        }
        g(Operation.State.REMOVED, Operation.LifecycleImpact.REMOVING, gVar);
    }

    public final void k(g gVar) {
        gVar.getClass();
        if (FragmentManager.O0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + gVar.k());
        }
        g(Operation.State.VISIBLE, Operation.LifecycleImpact.NONE, gVar);
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0160  */
    public final void l() {
        boolean z;
        if (this.e) {
            return;
        }
        if (!this.a.isAttachedToWindow()) {
            o();
            this.d = false;
            return;
        }
        synchronized (this.b) {
            try {
                boolean zIsEmpty = this.b.isEmpty();
                List list = this.c;
                if (zIsEmpty) {
                    List<Operation> listD0 = tz.d0(list);
                    this.c.clear();
                    for (Operation operation : listD0) {
                        if (FragmentManager.O0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + operation + " with no incoming pendingOperations");
                        }
                        operation.d(this.a, false);
                        if (!operation.m()) {
                            this.c.add(operation);
                        }
                    }
                } else {
                    List<Operation> listD1 = tz.d0(list);
                    this.c.clear();
                    for (Operation operation2 : listD1) {
                        if (FragmentManager.O0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + operation2);
                        }
                        operation2.d(this.a, operation2.i().x);
                        if (!operation2.m()) {
                            this.c.add(operation2);
                        }
                    }
                    y();
                    List<Operation> listD2 = tz.d0(this.b);
                    if (listD2.isEmpty()) {
                        return;
                    }
                    this.b.clear();
                    this.c.addAll(listD2);
                    if (FragmentManager.O0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    d(listD2, this.d);
                    Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                    boolean z2 = true;
                    ref$BooleanRef.element = true;
                    boolean z3 = true;
                    for (Operation operation3 : listD2) {
                        List listG = operation3.g();
                        if (!vy1.a(listG) || !listG.isEmpty()) {
                            Iterator it = listG.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (!((b) it.next()).b()) {
                                        z = false;
                                        break;
                                    }
                                } else {
                                    z = true;
                                    break;
                                }
                            }
                        } else {
                            z = true;
                            break;
                        }
                        ref$BooleanRef.element = z;
                        if (!operation3.i().x) {
                            z3 = false;
                        }
                    }
                    if (ref$BooleanRef.element) {
                        ArrayList arrayList = new ArrayList();
                        Iterator it2 = listD2.iterator();
                        while (it2.hasNext()) {
                            qz.s(arrayList, ((Operation) it2.next()).g());
                        }
                        if (arrayList.isEmpty()) {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                    }
                    ref$BooleanRef.element = z2;
                    if (!z3) {
                        x(listD2);
                        e(listD2);
                    } else if (z2) {
                        x(listD2);
                        int size = listD2.size();
                        for (int i = 0; i < size; i++) {
                            c((Operation) listD2.get(i));
                        }
                    }
                    this.d = false;
                    if (FragmentManager.O0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                    }
                }
                uh3 uh3Var = uh3.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Operation m(Fragment fragment) {
        Object next;
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            next = it.next();
            Operation operation = (Operation) next;
            if (ai1.a(operation.i(), fragment) && !operation.l()) {
                return (Operation) next;
            }
        }
        next = null;
        return (Operation) next;
    }

    public final Operation n(Fragment fragment) {
        Object next;
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            next = it.next();
            Operation operation = (Operation) next;
            if (ai1.a(operation.i(), fragment) && !operation.l()) {
                return (Operation) next;
            }
        }
        next = null;
        return (Operation) next;
    }

    public final void o() {
        if (FragmentManager.O0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean zIsAttachedToWindow = this.a.isAttachedToWindow();
        synchronized (this.b) {
            try {
                y();
                x(this.b);
                for (Operation operation : tz.d0(this.c)) {
                    if (FragmentManager.O0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (zIsAttachedToWindow ? "" : "Container " + this.a + " is not attached to window. ") + "Cancelling running operation " + operation);
                    }
                    operation.c(this.a);
                }
                for (Operation operation2 : tz.d0(this.b)) {
                    if (FragmentManager.O0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (zIsAttachedToWindow ? "" : "Container " + this.a + " is not attached to window. ") + "Cancelling pending operation " + operation2);
                    }
                    operation2.c(this.a);
                }
                uh3 uh3Var = uh3.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void p() {
        if (this.e) {
            if (FragmentManager.O0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
            }
            this.e = false;
            l();
        }
    }

    public final Operation.LifecycleImpact q(g gVar) {
        gVar.getClass();
        Fragment fragmentK = gVar.k();
        fragmentK.getClass();
        Operation operationM = m(fragmentK);
        Operation.LifecycleImpact lifecycleImpactJ = operationM != null ? operationM.j() : null;
        Operation operationN = n(fragmentK);
        Operation.LifecycleImpact lifecycleImpactJ2 = operationN != null ? operationN.j() : null;
        int i = lifecycleImpactJ == null ? -1 : d.a[lifecycleImpactJ.ordinal()];
        return (i == -1 || i == 1) ? lifecycleImpactJ2 : lifecycleImpactJ;
    }

    public final ViewGroup r() {
        return this.a;
    }

    public final boolean u() {
        return !this.b.isEmpty();
    }

    public final void v() {
        Object objPrevious;
        synchronized (this.b) {
            try {
                y();
                List list = this.b;
                ListIterator listIterator = list.listIterator(list.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                    Operation operation = (Operation) objPrevious;
                    Operation.State.a aVar = Operation.State.Companion;
                    View view = operation.i().T;
                    view.getClass();
                    Operation.State stateA = aVar.a(view);
                    Operation.State stateH = operation.h();
                    Operation.State state = Operation.State.VISIBLE;
                    if (stateH == state && stateA != state) {
                        break;
                    }
                }
                Operation operation2 = (Operation) objPrevious;
                Fragment fragmentI = operation2 != null ? operation2.i() : null;
                this.e = fragmentI != null ? fragmentI.i1() : false;
                uh3 uh3Var = uh3.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void w(v9 v9Var) {
        v9Var.getClass();
        if (FragmentManager.O0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + v9Var.a());
        }
        List list = this.c;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            qz.s(arrayList, ((Operation) it.next()).g());
        }
        List listB0 = tz.b0(tz.e0(arrayList));
        int size = listB0.size();
        for (int i = 0; i < size; i++) {
            ((b) listB0.get(i)).e(v9Var, this.a);
        }
    }

    public final void x(List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((Operation) list.get(i)).q();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            qz.s(arrayList, ((Operation) it.next()).g());
        }
        List listB0 = tz.b0(tz.e0(arrayList));
        int size2 = listB0.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((b) listB0.get(i2)).g(this.a);
        }
    }

    public final void y() {
        for (Operation operation : this.b) {
            if (operation.j() == Operation.LifecycleImpact.ADDING) {
                View viewY2 = operation.i().y2();
                viewY2.getClass();
                operation.p(Operation.State.Companion.b(viewY2.getVisibility()), Operation.LifecycleImpact.NONE);
            }
        }
    }

    public final void z(boolean z) {
        this.d = z;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class Operation {
        public State a;
        public LifecycleImpact b;
        public final Fragment c;
        public final List d;
        public boolean e;
        public boolean f;
        public boolean g;
        public boolean h;
        public boolean i;
        public final List j;
        public final List k;

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public enum LifecycleImpact {
            NONE,
            ADDING,
            REMOVING
        }

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[LifecycleImpact.values().length];
                try {
                    iArr[LifecycleImpact.ADDING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[LifecycleImpact.REMOVING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[LifecycleImpact.NONE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                a = iArr;
            }
        }

        public Operation(State state, LifecycleImpact lifecycleImpact, Fragment fragment) {
            state.getClass();
            lifecycleImpact.getClass();
            fragment.getClass();
            this.a = state;
            this.b = lifecycleImpact;
            this.c = fragment;
            this.d = new ArrayList();
            this.i = true;
            ArrayList arrayList = new ArrayList();
            this.j = arrayList;
            this.k = arrayList;
        }

        public final void a(Runnable runnable) {
            runnable.getClass();
            this.d.add(runnable);
        }

        public final void b(b bVar) {
            bVar.getClass();
            this.j.add(bVar);
        }

        public final void c(ViewGroup viewGroup) {
            viewGroup.getClass();
            this.h = false;
            if (this.e) {
                return;
            }
            this.e = true;
            if (this.j.isEmpty()) {
                e();
                return;
            }
            Iterator it = tz.b0(this.k).iterator();
            while (it.hasNext()) {
                ((b) it.next()).a(viewGroup);
            }
        }

        public final void d(ViewGroup viewGroup, boolean z) {
            viewGroup.getClass();
            if (this.e) {
                return;
            }
            if (z) {
                this.g = true;
            }
            c(viewGroup);
        }

        public void e() {
            this.h = false;
            if (this.f) {
                return;
            }
            if (FragmentManager.O0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f = true;
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }

        public final void f(b bVar) {
            bVar.getClass();
            if (this.j.remove(bVar) && this.j.isEmpty()) {
                e();
            }
        }

        public final List g() {
            return this.k;
        }

        public final State h() {
            return this.a;
        }

        public final Fragment i() {
            return this.c;
        }

        public final LifecycleImpact j() {
            return this.b;
        }

        public final boolean k() {
            return this.i;
        }

        public final boolean l() {
            return this.e;
        }

        public final boolean m() {
            return this.f;
        }

        public final boolean n() {
            return this.g;
        }

        public final boolean o() {
            return this.h;
        }

        public final void p(State state, LifecycleImpact lifecycleImpact) {
            state.getClass();
            lifecycleImpact.getClass();
            int i = a.a[lifecycleImpact.ordinal()];
            if (i == 1) {
                if (this.a == State.REMOVED) {
                    if (FragmentManager.O0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.c + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.b + " to ADDING.");
                    }
                    this.a = State.VISIBLE;
                    this.b = LifecycleImpact.ADDING;
                    this.i = true;
                    return;
                }
                return;
            }
            if (i == 2) {
                if (FragmentManager.O0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.c + " mFinalState = " + this.a + " -> REMOVED. mLifecycleImpact  = " + this.b + " to REMOVING.");
                }
                this.a = State.REMOVED;
                this.b = LifecycleImpact.REMOVING;
                this.i = true;
                return;
            }
            if (i == 3 && this.a != State.REMOVED) {
                if (FragmentManager.O0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.c + " mFinalState = " + this.a + " -> " + state + '.');
                }
                this.a = state;
            }
        }

        public void q() {
            this.h = true;
        }

        public final void r(boolean z) {
            this.i = z;
        }

        public String toString() {
            return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {finalState = " + this.a + " lifecycleImpact = " + this.b + " fragment = " + this.c + '}';
        }

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public enum State {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;

            public static final a Companion = new a(null);

            /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
            public /* synthetic */ class b {
                public static final /* synthetic */ int[] a;

                static {
                    int[] iArr = new int[State.values().length];
                    try {
                        iArr[State.REMOVED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[State.VISIBLE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[State.GONE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[State.INVISIBLE.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    a = iArr;
                }
            }

            public static final State from(int i) {
                return Companion.b(i);
            }

            public final void applyState(View view, ViewGroup viewGroup) {
                view.getClass();
                viewGroup.getClass();
                int i = b.a[ordinal()];
                if (i == 1) {
                    ViewParent parent = view.getParent();
                    ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup2 != null) {
                        if (FragmentManager.O0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup2);
                        }
                        viewGroup2.removeView(view);
                        return;
                    }
                    return;
                }
                if (i == 2) {
                    if (FragmentManager.O0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
                    }
                    ViewParent parent2 = view.getParent();
                    if ((parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null) == null) {
                        if (FragmentManager.O0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Adding view " + view + " to Container " + viewGroup);
                        }
                        viewGroup.addView(view);
                    }
                    view.setVisibility(0);
                    return;
                }
                if (i == 3) {
                    if (FragmentManager.O0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
                    }
                    view.setVisibility(8);
                    return;
                }
                if (i != 4) {
                    return;
                }
                if (FragmentManager.O0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
                }
                view.setVisibility(4);
            }

            /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
            public static final class a {
                public /* synthetic */ a(xe0 xe0Var) {
                    this();
                }

                public final State a(View view) {
                    view.getClass();
                    return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? State.INVISIBLE : b(view.getVisibility());
                }

                public final State b(int i) {
                    if (i == 0) {
                        return State.VISIBLE;
                    }
                    if (i == 4) {
                        return State.INVISIBLE;
                    }
                    if (i == 8) {
                        return State.GONE;
                    }
                    wu.a("Unknown visibility ", i);
                    return null;
                }

                public a() {
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public /* synthetic */ a(xe0 xe0Var) {
            this();
        }

        public final SpecialEffectsController a(ViewGroup viewGroup, f43 f43Var) {
            viewGroup.getClass();
            f43Var.getClass();
            Object tag = viewGroup.getTag(ob2.b);
            if (tag instanceof SpecialEffectsController) {
                return (SpecialEffectsController) tag;
            }
            SpecialEffectsController specialEffectsControllerA = f43Var.a(viewGroup);
            specialEffectsControllerA.getClass();
            viewGroup.setTag(ob2.b, specialEffectsControllerA);
            return specialEffectsControllerA;
        }

        public final SpecialEffectsController b(ViewGroup viewGroup, FragmentManager fragmentManager) {
            viewGroup.getClass();
            fragmentManager.getClass();
            f43 f43VarG0 = fragmentManager.G0();
            f43VarG0.getClass();
            return a(viewGroup, f43VarG0);
        }

        public a() {
        }
    }
}
