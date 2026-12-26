package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class dg0 implements ld2 {
    public static volatile dg0 e;
    public final cd3 a;
    public final List b = new ArrayList();
    public List c = null;
    public final Handler d = new Handler(Looper.getMainLooper());

    public dg0(Context context) {
        this.a = new cd3(context);
    }

    public static /* synthetic */ void k(dg0 dg0Var, td2 td2Var) {
        dg0Var.getClass();
        td2Var.i(td2Var.a() + 1);
        dg0Var.p(td2Var);
    }

    public static /* synthetic */ void l(dg0 dg0Var, td2 td2Var) {
        Iterator it = dg0Var.c.iterator();
        while (it.hasNext()) {
            ((lz1) it.next()).a(td2Var);
        }
    }

    public static dg0 n(Context context) {
        if (e == null) {
            synchronized (dg0.class) {
                try {
                    if (e == null) {
                        e = new dg0(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return e;
    }

    @Override // defpackage.ld2
    public List a() {
        return new ArrayList(this.b);
    }

    @Override // defpackage.ld2
    public boolean b() {
        if (this.b.isEmpty()) {
            return true;
        }
        this.a.i();
        this.b.clear();
        return true;
    }

    @Override // defpackage.ld2
    public td2 c() {
        if (this.b.isEmpty()) {
            return null;
        }
        return (td2) this.b.get(0);
    }

    @Override // defpackage.ld2
    public void d(lz1 lz1Var) {
        List list = this.c;
        if (list == null) {
            return;
        }
        if (lz1Var == null || (list.remove(lz1Var) && this.c.isEmpty())) {
            this.c.clear();
            this.c = null;
        }
    }

    @Override // defpackage.ld2
    public td2 e(String str) {
        int iO = o(str);
        if (iO >= 0) {
            return (td2) this.b.get(iO);
        }
        return null;
    }

    @Override // defpackage.ld2
    public String f(td2 td2Var) {
        if (td2Var == null || td2Var.b() == null || td2Var.b().isEmpty()) {
            return null;
        }
        int iO = o(td2Var.b());
        List list = this.b;
        if (iO > 0) {
            list.set(iO, td2Var);
        } else {
            list.clear();
            this.b.add(td2Var);
        }
        return td2Var.b();
    }

    @Override // defpackage.ld2
    public cd3 g() {
        return this.a;
    }

    @Override // defpackage.ld2
    public void h(lz1 lz1Var) {
        if (lz1Var == null) {
            return;
        }
        List arrayList = this.c;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.c = arrayList;
        }
        arrayList.add(lz1Var);
    }

    @Override // defpackage.ld2
    public boolean i(String str) {
        td2 td2VarE;
        if (str != null && (td2VarE = e(str)) != null && !td2VarE.h()) {
            return false;
        }
        this.a.i();
        boolean z = false;
        for (td2 td2Var : this.b) {
            if (td2Var.h()) {
                td2Var.j(false);
                if (!z) {
                    m(td2Var);
                    z = true;
                }
            }
        }
        return z;
    }

    @Override // defpackage.ld2
    public boolean j(String str) {
        td2 td2VarE = e(str);
        if (td2VarE == null || td2VarE.g()) {
            i(null);
            return false;
        }
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((td2) it.next()).j(false);
        }
        p(td2VarE);
        return true;
    }

    public final void m(final td2 td2Var) {
        if (this.c == null) {
            return;
        }
        this.d.post(new Runnable() { // from class: bg0
            @Override // java.lang.Runnable
            public final void run() {
                dg0.l(this.c, td2Var);
            }
        });
    }

    public final int o(String str) {
        if (str != null && !str.isEmpty()) {
            int size = this.b.size();
            for (int i = 0; i < size; i++) {
                if (str.equals(((td2) this.b.get(i)).b())) {
                    return i;
                }
            }
        }
        return -1;
    }

    public final void p(final td2 td2Var) {
        String strC = td2Var.c(td2Var.a());
        td2Var.j(strC != null && this.a.h(strC, new Runnable() { // from class: cg0
            @Override // java.lang.Runnable
            public final void run() {
                dg0.k(this.c, td2Var);
            }
        }));
        m(td2Var);
    }
}
