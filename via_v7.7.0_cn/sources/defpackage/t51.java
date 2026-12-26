package defpackage;

import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.k;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class t51 extends wm3 {
    public static final k.b k = new a();
    public final boolean g;
    public final HashMap d = new HashMap();
    public final HashMap e = new HashMap();
    public final HashMap f = new HashMap();
    public boolean h = false;
    public boolean i = false;
    public boolean j = false;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements k.b {
        @Override // androidx.lifecycle.k.b
        public wm3 a(Class cls) {
            return new t51(true);
        }

        @Override // androidx.lifecycle.k.b
        public /* synthetic */ wm3 b(Class cls, o90 o90Var) {
            return ym3.b(this, cls, o90Var);
        }
    }

    public t51(boolean z) {
        this.g = z;
    }

    public static t51 p(cn3 cn3Var) {
        return (t51) new k(cn3Var, k).a(t51.class);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && t51.class == obj.getClass()) {
            t51 t51Var = (t51) obj;
            if (this.d.equals(t51Var.d) && this.e.equals(t51Var.e) && this.f.equals(t51Var.f)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.wm3
    public void h() {
        if (FragmentManager.O0(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.h = true;
    }

    public int hashCode() {
        return (((this.d.hashCode() * 31) + this.e.hashCode()) * 31) + this.f.hashCode();
    }

    public void j(Fragment fragment) {
        if (this.j) {
            if (FragmentManager.O0(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
            }
        } else {
            if (this.d.containsKey(fragment.p)) {
                return;
            }
            this.d.put(fragment.p, fragment);
            if (FragmentManager.O0(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Added " + fragment);
            }
        }
    }

    public void k(Fragment fragment, boolean z) {
        if (FragmentManager.O0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + fragment);
        }
        m(fragment.p, z);
    }

    public void l(String str, boolean z) {
        if (FragmentManager.O0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        m(str, z);
    }

    public final void m(String str, boolean z) {
        t51 t51Var = (t51) this.e.get(str);
        if (t51Var != null) {
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(t51Var.e.keySet());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    t51Var.l((String) obj, true);
                }
            }
            t51Var.h();
            this.e.remove(str);
        }
        cn3 cn3Var = (cn3) this.f.get(str);
        if (cn3Var != null) {
            cn3Var.a();
            this.f.remove(str);
        }
    }

    public Fragment n(String str) {
        return (Fragment) this.d.get(str);
    }

    public t51 o(Fragment fragment) {
        t51 t51Var = (t51) this.e.get(fragment.p);
        if (t51Var != null) {
            return t51Var;
        }
        t51 t51Var2 = new t51(this.g);
        this.e.put(fragment.p, t51Var2);
        return t51Var2;
    }

    public Collection q() {
        return new ArrayList(this.d.values());
    }

    public cn3 r(Fragment fragment) {
        cn3 cn3Var = (cn3) this.f.get(fragment.p);
        if (cn3Var != null) {
            return cn3Var;
        }
        cn3 cn3Var2 = new cn3();
        this.f.put(fragment.p, cn3Var2);
        return cn3Var2;
    }

    public boolean s() {
        return this.h;
    }

    public void t(Fragment fragment) {
        if (this.j) {
            if (FragmentManager.O0(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.d.remove(fragment.p) == null || !FragmentManager.O0(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.d.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.e.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.f.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public void u(boolean z) {
        this.j = z;
    }

    public boolean v(Fragment fragment) {
        if (this.d.containsKey(fragment.p)) {
            return this.g ? this.h : !this.i;
        }
        return true;
    }
}
