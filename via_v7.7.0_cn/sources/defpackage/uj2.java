package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class uj2 {
    public final String b;
    public wj0 d;
    public long e;
    public final HashSet a = new HashSet();
    public final Object c = new Object();

    public uj2(String str) {
        if (str == null || str.isEmpty()) {
            py1.a("filePath == null || filePath.isEmpty()");
            throw null;
        }
        this.b = str;
    }

    public void b() {
        synchronized (this.c) {
            try {
                wj0 wj0Var = this.d;
                if (wj0Var != null) {
                    wj0Var.dispose();
                }
                final long j = this.e + 1;
                this.e = j;
                this.d = tk2.c().e(new Runnable() { // from class: tj2
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        this.c.c(j);
                    }
                }, 200L, TimeUnit.MILLISECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(long j) throws Throwable {
        synchronized (this.c) {
            try {
                if (j != this.e) {
                    return;
                }
                this.d = null;
                ArrayList arrayList = new ArrayList(this.a);
                File file = new File(this.b);
                File parentFile = file.getParentFile();
                if (parentFile == null) {
                    return;
                }
                if (!parentFile.exists()) {
                    parentFile.mkdirs();
                }
                t11.P(file, arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public List d() {
        ArrayList arrayList;
        synchronized (this.c) {
            arrayList = new ArrayList(this.a);
        }
        return arrayList;
    }

    public boolean e(String str) {
        boolean z;
        String strF = sj3.a.f(str);
        synchronized (this.c) {
            z = !this.a.contains(strF);
        }
        return z;
    }

    public void f() throws Throwable {
        String str = this.b;
        if (str == null || str.isEmpty()) {
            return;
        }
        List listN = t11.N(new File(this.b));
        synchronized (this.c) {
            try {
                this.a.clear();
                if (listN != null) {
                    this.a.addAll(listN);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean g(List list) {
        boolean zRemove;
        synchronized (this.c) {
            try {
                Iterator it = list.iterator();
                zRemove = false;
                while (it.hasNext()) {
                    zRemove |= this.a.remove((String) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zRemove;
    }

    public boolean h(String str, boolean z) {
        String strF = sj3.a.f(str);
        synchronized (this.c) {
            if (z != this.a.contains(strF)) {
                return false;
            }
            HashSet hashSet = this.a;
            if (z) {
                hashSet.remove(strF);
            } else {
                hashSet.add(strF);
            }
            return true;
        }
    }
}
