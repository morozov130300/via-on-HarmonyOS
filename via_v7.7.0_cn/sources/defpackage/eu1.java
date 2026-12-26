package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class eu1 {
    public int a = -1;
    public int b = -1;
    public final List c = Collections.synchronizedList(new ArrayList());
    public boolean d = false;
    public boolean e = false;

    public void a(int i, String str, boolean z, boolean z2) {
        if (i != this.a) {
            return;
        }
        hp1 hp1Var = new hp1(str, z, z2);
        if (hp1Var.e() && this.e) {
            return;
        }
        if (!this.e && !this.d && hp1Var.e()) {
            this.d = true;
        }
        this.c.add(hp1Var);
    }

    public void b() {
        this.c.clear();
        this.d = false;
    }

    public List c(boolean z, int i) {
        ArrayList arrayList = new ArrayList();
        if (this.b != this.a) {
            return arrayList;
        }
        HashSet hashSet = z ? new HashSet() : null;
        synchronized (this.c) {
            try {
                for (int size = this.c.size() - 1; size >= 0 && arrayList.size() < i; size--) {
                    hp1 hp1Var = (hp1) this.c.get(size);
                    if (!z || (hp1Var.e() && hashSet.add(hp1Var.c()))) {
                        arrayList.add(hp1Var);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public boolean d() {
        return this.b != this.a || this.c.isEmpty();
    }

    public boolean e() {
        return d() || this.e || !this.d;
    }

    public void f(int i) {
        this.b = i;
    }

    public void g(boolean z) {
        this.e = z;
    }

    public void h(int i) {
        this.a = i;
    }
}
