package androidx.fragment.app;

import android.util.Log;
import androidx.lifecycle.Lifecycle;
import defpackage.av;
import defpackage.lp1;
import defpackage.w9;
import defpackage.x9;
import defpackage.xg2;
import defpackage.xu;
import java.io.PrintWriter;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class a extends h implements FragmentManager.n {
    public final FragmentManager t;
    public boolean u;
    public int v;
    public boolean w;

    public a(FragmentManager fragmentManager) {
        super(fragmentManager.z0(), fragmentManager.B0() != null ? fragmentManager.B0().q().getClassLoader() : null);
        this.v = -1;
        this.w = false;
        this.t = fragmentManager;
    }

    public void A(String str, PrintWriter printWriter) {
        B(str, printWriter, true);
    }

    public void B(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.k);
            printWriter.print(" mIndex=");
            printWriter.print(this.v);
            printWriter.print(" mCommitted=");
            printWriter.println(this.u);
            if (this.h != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.h));
            }
            if (this.d != 0 || this.e != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.d));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.e));
            }
            if (this.f != 0 || this.g != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.g));
            }
            if (this.l != 0 || this.m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.l));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.m);
            }
            if (this.n != 0 || this.o != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.n));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.o);
            }
        }
        if (this.c.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.c.size();
        for (int i = 0; i < size; i++) {
            h.a aVar = (h.a) this.c.get(i);
            switch (aVar.a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + aVar.a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(aVar.b);
            if (z) {
                if (aVar.d != 0 || aVar.e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.e));
                }
                if (aVar.f != 0 || aVar.g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.g));
                }
            }
        }
    }

    public void C() {
        int size = this.c.size();
        for (int i = 0; i < size; i++) {
            h.a aVar = (h.a) this.c.get(i);
            Fragment fragment = aVar.b;
            if (fragment != null) {
                fragment.y = this.w;
                fragment.I2(false);
                fragment.H2(this.h);
                fragment.K2(this.p, this.q);
            }
            switch (aVar.a) {
                case 1:
                    fragment.C2(aVar.d, aVar.e, aVar.f, aVar.g);
                    this.t.x1(fragment, false);
                    this.t.k(fragment);
                    break;
                case 2:
                default:
                    w9.a("Unknown cmd: ", aVar.a);
                    return;
                case 3:
                    fragment.C2(aVar.d, aVar.e, aVar.f, aVar.g);
                    this.t.n1(fragment);
                    break;
                case 4:
                    fragment.C2(aVar.d, aVar.e, aVar.f, aVar.g);
                    this.t.L0(fragment);
                    break;
                case 5:
                    fragment.C2(aVar.d, aVar.e, aVar.f, aVar.g);
                    this.t.x1(fragment, false);
                    this.t.D1(fragment);
                    break;
                case 6:
                    fragment.C2(aVar.d, aVar.e, aVar.f, aVar.g);
                    this.t.B(fragment);
                    break;
                case 7:
                    fragment.C2(aVar.d, aVar.e, aVar.f, aVar.g);
                    this.t.x1(fragment, false);
                    this.t.p(fragment);
                    break;
                case 8:
                    this.t.B1(fragment);
                    break;
                case 9:
                    this.t.B1(null);
                    break;
                case 10:
                    this.t.A1(fragment, aVar.i);
                    break;
            }
        }
    }

    public void D() {
        for (int size = this.c.size() - 1; size >= 0; size--) {
            h.a aVar = (h.a) this.c.get(size);
            Fragment fragment = aVar.b;
            if (fragment != null) {
                fragment.y = this.w;
                fragment.I2(true);
                fragment.H2(FragmentManager.t1(this.h));
                fragment.K2(this.q, this.p);
            }
            switch (aVar.a) {
                case 1:
                    fragment.C2(aVar.d, aVar.e, aVar.f, aVar.g);
                    this.t.x1(fragment, true);
                    this.t.n1(fragment);
                    break;
                case 2:
                default:
                    w9.a("Unknown cmd: ", aVar.a);
                    return;
                case 3:
                    fragment.C2(aVar.d, aVar.e, aVar.f, aVar.g);
                    this.t.k(fragment);
                    break;
                case 4:
                    fragment.C2(aVar.d, aVar.e, aVar.f, aVar.g);
                    this.t.D1(fragment);
                    break;
                case 5:
                    fragment.C2(aVar.d, aVar.e, aVar.f, aVar.g);
                    this.t.x1(fragment, true);
                    this.t.L0(fragment);
                    break;
                case 6:
                    fragment.C2(aVar.d, aVar.e, aVar.f, aVar.g);
                    this.t.p(fragment);
                    break;
                case 7:
                    fragment.C2(aVar.d, aVar.e, aVar.f, aVar.g);
                    this.t.x1(fragment, true);
                    this.t.B(fragment);
                    break;
                case 8:
                    this.t.B1(null);
                    break;
                case 9:
                    this.t.B1(fragment);
                    break;
                case 10:
                    this.t.A1(fragment, aVar.h);
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b6  */
    public Fragment E(ArrayList arrayList, Fragment fragment) {
        Fragment fragment2 = fragment;
        int i = 0;
        while (i < this.c.size()) {
            h.a aVar = (h.a) this.c.get(i);
            int i2 = aVar.a;
            if (i2 == 1) {
                arrayList.add(aVar.b);
            } else if (i2 == 2) {
                Fragment fragment3 = aVar.b;
                int i3 = fragment3.J;
                boolean z = false;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    Fragment fragment4 = (Fragment) arrayList.get(size);
                    if (fragment4.J == i3) {
                        if (fragment4 == fragment3) {
                            z = true;
                        } else {
                            if (fragment4 == fragment2) {
                                this.c.add(i, new h.a(9, fragment4, true));
                                i++;
                                fragment2 = null;
                            }
                            h.a aVar2 = new h.a(3, fragment4, true);
                            aVar2.d = aVar.d;
                            aVar2.f = aVar.f;
                            aVar2.e = aVar.e;
                            aVar2.g = aVar.g;
                            this.c.add(i, aVar2);
                            arrayList.remove(fragment4);
                            i++;
                        }
                    }
                }
                if (z) {
                    this.c.remove(i);
                    i--;
                } else {
                    aVar.a = 1;
                    aVar.c = true;
                    arrayList.add(fragment3);
                }
            } else if (i2 == 3 || i2 == 6) {
                arrayList.remove(aVar.b);
                Fragment fragment5 = aVar.b;
                if (fragment5 == fragment2) {
                    this.c.add(i, new h.a(9, fragment5));
                    i++;
                    fragment2 = null;
                }
            } else if (i2 == 7) {
                arrayList.add(aVar.b);
            } else if (i2 == 8) {
                this.c.add(i, new h.a(9, fragment2, true));
                aVar.c = true;
                i++;
                fragment2 = aVar.b;
            }
            i++;
        }
        return fragment2;
    }

    public String F() {
        return this.k;
    }

    public void G() {
        if (this.s != null) {
            for (int i = 0; i < this.s.size(); i++) {
                ((Runnable) this.s.get(i)).run();
            }
            this.s = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    public Fragment H(ArrayList arrayList, Fragment fragment) {
        for (int size = this.c.size() - 1; size >= 0; size--) {
            h.a aVar = (h.a) this.c.get(size);
            int i = aVar.a;
            if (i == 1) {
                arrayList.remove(aVar.b);
            } else if (i != 3) {
                switch (i) {
                    case 6:
                        arrayList.add(aVar.b);
                        break;
                    case 7:
                        arrayList.remove(aVar.b);
                        break;
                    case 8:
                        fragment = null;
                        break;
                    case 9:
                        fragment = aVar.b;
                        break;
                    case 10:
                        aVar.i = aVar.h;
                        break;
                }
            } else {
                arrayList.add(aVar.b);
            }
        }
        return fragment;
    }

    @Override // androidx.fragment.app.FragmentManager.n
    public boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (FragmentManager.O0(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.i) {
            return true;
        }
        this.t.j(this);
        return true;
    }

    @Override // androidx.fragment.app.h
    public int i() {
        return z(false);
    }

    @Override // androidx.fragment.app.h
    public int j() {
        return z(true);
    }

    @Override // androidx.fragment.app.h
    public void k() {
        o();
        this.t.g0(this, false);
    }

    @Override // androidx.fragment.app.h
    public void l() {
        o();
        this.t.g0(this, true);
    }

    @Override // androidx.fragment.app.h
    public h n(Fragment fragment) {
        FragmentManager fragmentManager = fragment.E;
        if (fragmentManager == null || fragmentManager == this.t) {
            return super.n(fragment);
        }
        x9.a("Cannot detach Fragment attached to a different FragmentManager. Fragment ", fragment);
        return null;
    }

    @Override // androidx.fragment.app.h
    public void p(int i, Fragment fragment, String str, int i2) {
        super.p(i, fragment, str, i2);
        fragment.E = this.t;
    }

    @Override // androidx.fragment.app.h
    public h q(Fragment fragment) {
        FragmentManager fragmentManager = fragment.E;
        if (fragmentManager == null || fragmentManager == this.t) {
            return super.q(fragment);
        }
        x9.a("Cannot hide Fragment attached to a different FragmentManager. Fragment ", fragment);
        return null;
    }

    @Override // androidx.fragment.app.h
    public boolean r() {
        return this.c.isEmpty();
    }

    @Override // androidx.fragment.app.h
    public h s(Fragment fragment) {
        FragmentManager fragmentManager = fragment.E;
        if (fragmentManager == null || fragmentManager == this.t) {
            return super.s(fragment);
        }
        x9.a("Cannot remove Fragment attached to a different FragmentManager. Fragment ", fragment);
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.v >= 0) {
            sb.append(" #");
            sb.append(this.v);
        }
        if (this.k != null) {
            sb.append(" ");
            sb.append(this.k);
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // androidx.fragment.app.h
    public h w(Fragment fragment, Lifecycle.State state) {
        if (fragment.E != this.t) {
            av.a("Cannot setMaxLifecycle for Fragment not attached to FragmentManager ", this.t);
            return null;
        }
        if (state == Lifecycle.State.INITIALIZED && fragment.c > -1) {
            xg2.a("Cannot set maximum Lifecycle to ", state, " after the Fragment has been created");
            return null;
        }
        if (state != Lifecycle.State.DESTROYED) {
            return super.w(fragment, state);
        }
        xg2.a("Cannot set maximum Lifecycle to ", state, ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
        return null;
    }

    public void y(int i) {
        if (this.i) {
            if (FragmentManager.O0(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            int size = this.c.size();
            for (int i2 = 0; i2 < size; i2++) {
                h.a aVar = (h.a) this.c.get(i2);
                Fragment fragment = aVar.b;
                if (fragment != null) {
                    fragment.D += i;
                    if (FragmentManager.O0(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + aVar.b + " to " + aVar.b.D);
                    }
                }
            }
        }
    }

    public int z(boolean z) {
        if (this.u) {
            xu.a("commit already called");
            return 0;
        }
        if (FragmentManager.O0(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new lp1("FragmentManager"));
            A("  ", printWriter);
            printWriter.close();
        }
        this.u = true;
        if (this.i) {
            this.v = this.t.n();
        } else {
            this.v = -1;
        }
        this.t.d0(this, z);
        return this.v;
    }
}
