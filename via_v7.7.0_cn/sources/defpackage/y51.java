package defpackage;

import android.view.View;
import androidx.fragment.app.Fragment;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class y51 {
    public static final y51 a;
    public static final a61 b;
    public static final a61 c;

    static {
        y51 y51Var = new y51();
        a = y51Var;
        b = new z51();
        c = y51Var.b();
    }

    public static final void a(Fragment fragment, Fragment fragment2, boolean z, w6 w6Var, boolean z2) {
        fragment.getClass();
        fragment2.getClass();
        w6Var.getClass();
        if (z) {
            fragment2.y0();
        } else {
            fragment.y0();
        }
    }

    public static final void c(w6 w6Var, w6 w6Var2) {
        w6Var.getClass();
        w6Var2.getClass();
        int size = w6Var.size();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            }
            if (!w6Var2.containsKey((String) w6Var.m(size))) {
                w6Var.k(size);
            }
        }
    }

    public static final void d(List list, int i) {
        list.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(i);
        }
    }

    public final a61 b() {
        try {
            return (a61) Class.forName("androidx.transition.FragmentTransitionSupport").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
