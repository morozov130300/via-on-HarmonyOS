package defpackage;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.g;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class w51 {
    public final ArrayList a = new ArrayList();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public t51 d;

    public void A(t51 t51Var) {
        this.d = t51Var;
    }

    public Bundle B(String str, Bundle bundle) {
        HashMap map = this.c;
        return bundle != null ? (Bundle) map.put(str, bundle) : (Bundle) map.remove(str);
    }

    public void a(Fragment fragment) {
        if (this.a.contains(fragment)) {
            ig2.a("Fragment already added: ", fragment);
            return;
        }
        synchronized (this.a) {
            this.a.add(fragment);
        }
        fragment.v = true;
    }

    public void b() {
        this.b.values().removeAll(Collections.singleton(null));
    }

    public boolean c(String str) {
        return this.b.get(str) != null;
    }

    public void d(int i) {
        for (g gVar : this.b.values()) {
            if (gVar != null) {
                gVar.t(i);
            }
        }
    }

    public void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2 = str + "    ";
        if (!this.b.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (g gVar : this.b.values()) {
                printWriter.print(str);
                if (gVar != null) {
                    Fragment fragmentK = gVar.k();
                    printWriter.println(fragmentK);
                    fragmentK.l0(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.a.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size; i++) {
                Fragment fragment = (Fragment) this.a.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
    }

    public Fragment f(String str) {
        g gVar = (g) this.b.get(str);
        if (gVar != null) {
            return gVar.k();
        }
        return null;
    }

    public Fragment g(int i) {
        for (int size = this.a.size() - 1; size >= 0; size--) {
            Fragment fragment = (Fragment) this.a.get(size);
            if (fragment != null && fragment.I == i) {
                return fragment;
            }
        }
        for (g gVar : this.b.values()) {
            if (gVar != null) {
                Fragment fragmentK = gVar.k();
                if (fragmentK.I == i) {
                    return fragmentK;
                }
            }
        }
        return null;
    }

    public Fragment h(String str) {
        if (str != null) {
            for (int size = this.a.size() - 1; size >= 0; size--) {
                Fragment fragment = (Fragment) this.a.get(size);
                if (fragment != null && str.equals(fragment.K)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (g gVar : this.b.values()) {
            if (gVar != null) {
                Fragment fragmentK = gVar.k();
                if (str.equals(fragmentK.K)) {
                    return fragmentK;
                }
            }
        }
        return null;
    }

    public Fragment i(String str) {
        Fragment fragmentN0;
        for (g gVar : this.b.values()) {
            if (gVar != null && (fragmentN0 = gVar.k().n0(str)) != null) {
                return fragmentN0;
            }
        }
        return null;
    }

    public int j(Fragment fragment) {
        View view;
        View view2;
        ViewGroup viewGroup = fragment.S;
        if (viewGroup == null) {
            return -1;
        }
        int iIndexOf = this.a.indexOf(fragment);
        for (int i = iIndexOf - 1; i >= 0; i--) {
            Fragment fragment2 = (Fragment) this.a.get(i);
            if (fragment2.S == viewGroup && (view2 = fragment2.T) != null) {
                return viewGroup.indexOfChild(view2) + 1;
            }
        }
        while (true) {
            iIndexOf++;
            if (iIndexOf >= this.a.size()) {
                return -1;
            }
            Fragment fragment3 = (Fragment) this.a.get(iIndexOf);
            if (fragment3.S == viewGroup && (view = fragment3.T) != null) {
                return viewGroup.indexOfChild(view);
            }
        }
    }

    public List k() {
        ArrayList arrayList = new ArrayList();
        for (g gVar : this.b.values()) {
            if (gVar != null) {
                arrayList.add(gVar);
            }
        }
        return arrayList;
    }

    public List l() {
        ArrayList arrayList = new ArrayList();
        for (g gVar : this.b.values()) {
            if (gVar != null) {
                arrayList.add(gVar.k());
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public HashMap m() {
        return this.c;
    }

    public g n(String str) {
        return (g) this.b.get(str);
    }

    public List o() {
        ArrayList arrayList;
        if (this.a.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.a) {
            arrayList = new ArrayList(this.a);
        }
        return arrayList;
    }

    public t51 p() {
        return this.d;
    }

    public Bundle q(String str) {
        return (Bundle) this.c.get(str);
    }

    public void r(g gVar) {
        Fragment fragmentK = gVar.k();
        if (c(fragmentK.p)) {
            return;
        }
        this.b.put(fragmentK.p, gVar);
        if (fragmentK.O) {
            boolean z = fragmentK.N;
            t51 t51Var = this.d;
            if (z) {
                t51Var.j(fragmentK);
            } else {
                t51Var.t(fragmentK);
            }
            fragmentK.O = false;
        }
        if (FragmentManager.O0(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + fragmentK);
        }
    }

    public void s(g gVar) {
        Fragment fragmentK = gVar.k();
        if (fragmentK.N) {
            this.d.t(fragmentK);
        }
        if (this.b.get(fragmentK.p) == gVar && ((g) this.b.put(fragmentK.p, null)) != null && FragmentManager.O0(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + fragmentK);
        }
    }

    public void t() {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            g gVar = (g) this.b.get(((Fragment) obj).p);
            if (gVar != null) {
                gVar.m();
            }
        }
        for (g gVar2 : this.b.values()) {
            if (gVar2 != null) {
                gVar2.m();
                Fragment fragmentK = gVar2.k();
                if (fragmentK.w && !fragmentK.g1()) {
                    if (fragmentK.y && !this.c.containsKey(fragmentK.p)) {
                        B(fragmentK.p, gVar2.r());
                    }
                    s(gVar2);
                }
            }
        }
    }

    public void u(Fragment fragment) {
        synchronized (this.a) {
            this.a.remove(fragment);
        }
        fragment.v = false;
    }

    public void v() {
        this.b.clear();
    }

    public void w(List list) {
        this.a.clear();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                Fragment fragmentF = f(str);
                if (fragmentF == null) {
                    qm1.a("No instantiated fragment for (", str, ")");
                    return;
                }
                if (FragmentManager.O0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + fragmentF);
                }
                a(fragmentF);
            }
        }
    }

    public void x(HashMap map) {
        this.c.clear();
        this.c.putAll(map);
    }

    public ArrayList y() {
        ArrayList arrayList = new ArrayList(this.b.size());
        for (g gVar : this.b.values()) {
            if (gVar != null) {
                Fragment fragmentK = gVar.k();
                B(fragmentK.p, gVar.r());
                arrayList.add(fragmentK.p);
                if (FragmentManager.O0(2)) {
                    Log.v("FragmentManager", "Saved state of " + fragmentK + ": " + fragmentK.e);
                }
            }
        }
        return arrayList;
    }

    public ArrayList z() {
        synchronized (this.a) {
            try {
                if (this.a.isEmpty()) {
                    return null;
                }
                ArrayList arrayList = new ArrayList(this.a.size());
                ArrayList arrayList2 = this.a;
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Fragment fragment = (Fragment) obj;
                    arrayList.add(fragment.p);
                    if (FragmentManager.O0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding fragment (" + fragment.p + "): " + fragment);
                    }
                }
                return arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
