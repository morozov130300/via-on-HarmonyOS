package defpackage;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class hh0 implements ca3 {
    public final String c;
    public final da3 d;
    public final List b = new ArrayList();
    public boolean a = false;

    public hh0(o5 o5Var, da3 da3Var) {
        this.c = o5Var.a();
        this.d = da3Var;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0041 A[Catch: all -> 0x001c, TryCatch #0 {all -> 0x001c, blocks: (B:7:0x0006, B:9:0x0016, B:12:0x001e, B:15:0x0027, B:17:0x0031, B:19:0x0041, B:20:0x0044, B:22:0x0058, B:24:0x0067, B:26:0x006f), top: B:34:0x0006 }] */
    @Override // defpackage.ca3
    public synchronized boolean a(aa3 aa3Var) {
        int iP;
        if (aa3Var == null) {
            return false;
        }
        try {
            q();
            m(aa3Var);
            int iN = n(aa3Var.d());
            if (iN >= 0) {
                this.b.remove(iN);
            }
            if ((aa3Var.c() & 2) == 0) {
                int i = 0;
                do {
                    iP = p(aa3Var.g(), i);
                    if (iP >= 0) {
                        if ((((aa3) this.b.get(iP)).c() & 2) != 0) {
                            i = iP + 1;
                        } else {
                            aa3 aa3Var2 = (aa3) this.b.get(iP);
                            if (this.d.b(aa3Var2.d())) {
                                t11.g(aa3Var2.b());
                                this.b.remove(iP);
                                i = iP;
                            } else {
                                i = iP + 1;
                            }
                        }
                    }
                } while (iP >= 0);
            }
            if (!this.d.a(aa3Var)) {
                return false;
            }
            this.b.add(aa3Var);
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.ca3
    public synchronized boolean b(String str) {
        if (str != null) {
            if (!str.isEmpty()) {
                q();
                int iN = n(str);
                if (iN < 0 || !this.d.b(str)) {
                    return false;
                }
                t11.g(((aa3) this.b.remove(iN)).b());
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ca3
    public synchronized boolean c(List list) {
        if (list != null) {
            if (!list.isEmpty()) {
                if (list.size() == 1) {
                    return a((aa3) list.get(0));
                }
                q();
                t11.h(this.c);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    aa3 aa3Var = (aa3) it.next();
                    m(aa3Var);
                    int iN = n(aa3Var.d());
                    if (iN >= 0) {
                        this.b.remove(iN);
                    }
                    if ((aa3Var.c() & 2) == 0) {
                        int iP = p(aa3Var.g(), 0);
                        while (iP >= 0) {
                            if ((((aa3) this.b.get(iP)).c() & 2) != 0) {
                                iP++;
                            } else {
                                aa3 aa3Var2 = (aa3) this.b.remove(iP);
                                arrayList.add(aa3Var2.d());
                                t11.g(aa3Var2.b());
                            }
                            iP = p(aa3Var.g(), iP);
                        }
                    }
                    arrayList2.add(aa3Var);
                    this.b.add(aa3Var);
                }
                if (arrayList2.isEmpty()) {
                    return false;
                }
                if (!arrayList.isEmpty()) {
                    this.d.e((String[]) arrayList.toArray(new String[0]));
                }
                this.d.c(arrayList2);
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ca3
    public synchronized List d(boolean z) {
        ArrayList arrayList;
        try {
            q();
            arrayList = new ArrayList();
            for (aa3 aa3Var : this.b) {
                if ((aa3Var.c() & 2) != 0 && (z || (aa3Var.c() & 1) == 0)) {
                    arrayList.add(aa3Var);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    @Override // defpackage.ca3
    public synchronized boolean e(List list) {
        if (list != null) {
            if (!list.isEmpty()) {
                if (list.size() == 1) {
                    return b((String) list.get(0));
                }
                q();
                return k(new HashSet(list));
            }
        }
        return false;
    }

    @Override // defpackage.ca3
    public synchronized aa3 f(String str) {
        if (str != null) {
            if (!str.isEmpty()) {
                q();
                int iN = n(str);
                return iN >= 0 ? (aa3) this.b.get(iN) : null;
            }
        }
        return null;
    }

    @Override // defpackage.ca3
    public synchronized boolean g(long j) {
        try {
            q();
            HashSet hashSet = new HashSet();
            for (aa3 aa3Var : this.b) {
                if ((aa3Var.c() & 2) == 0 && (j == 0 || aa3Var.e() >= j)) {
                    hashSet.add(aa3Var.d());
                }
            }
            if (hashSet.isEmpty()) {
                return true;
            }
            if (!k(hashSet)) {
                return false;
            }
            if (j == 0) {
                l();
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.ca3
    public synchronized List h() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (int size = this.b.size() - 1; size >= 0; size--) {
                aa3 aa3Var = (aa3) this.b.get(size);
                if (aa3Var.a() != 0) {
                    arrayList.add(aa3Var);
                }
            }
            Collections.sort(arrayList, new Comparator() { // from class: gh0
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return Long.compare(((aa3) obj2).a(), ((aa3) obj).a());
                }
            });
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    @Override // defpackage.ca3
    public synchronized void i() {
        q();
    }

    public final boolean k(Set set) {
        if (!this.d.e((String[]) set.toArray(new String[0]))) {
            return false;
        }
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            aa3 aa3Var = (aa3) it.next();
            if (set.contains(aa3Var.d())) {
                it.remove();
                t11.g(aa3Var.b());
            }
        }
        return true;
    }

    public final void l() {
        File[] fileArrListFiles = this.c == null ? null : new File(this.c).listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            hashSet.add(t11.v(((aa3) it.next()).b()));
        }
        for (File file : fileArrListFiles) {
            if (!hashSet.contains(file.getName())) {
                file.delete();
            }
        }
    }

    public final void m(aa3 aa3Var) {
        String strB = aa3Var.b();
        if (strB == null || strB.isEmpty() || strB.startsWith(this.c)) {
            return;
        }
        File file = new File(strB);
        if (file.exists()) {
            File file2 = new File(this.c, file.getName());
            if (t11.a(file, file2)) {
                aa3Var.i(file2.getAbsolutePath());
            } else {
                he3.i("cannot copy file from %s to %s", strB, file2.getAbsolutePath());
            }
        }
    }

    public final int n(String str) {
        return o(str, 0);
    }

    public final int o(String str, int i) {
        if (str != null && !str.isEmpty()) {
            int size = this.b.size();
            while (i < size) {
                if (this.b.get(i) != null && str.equals(((aa3) this.b.get(i)).d())) {
                    return i;
                }
                i++;
            }
        }
        return -1;
    }

    public final int p(String str, int i) {
        if (str != null && !str.isEmpty()) {
            int size = this.b.size();
            while (i < size) {
                if (str.equals(((aa3) this.b.get(i)).g())) {
                    return i;
                }
                i++;
            }
        }
        return -1;
    }

    public final void q() {
        if (this.a) {
            return;
        }
        this.a = true;
        r();
        this.b.clear();
        this.b.addAll(this.d.d());
    }

    public final void r() {
        File file = new File(this.c, "00-index.json");
        if (!file.isFile()) {
            File file2 = new File(this.c, "00-index-a.json");
            File file3 = new File(this.c, "00-index-b.json");
            long jLastModified = file2.isFile() ? file2.lastModified() : 0L;
            long jLastModified2 = file3.isFile() ? file3.lastModified() : 0L;
            if (jLastModified != 0 || jLastModified2 != 0) {
                if (t11.a(jLastModified >= jLastModified2 ? file2 : file3, file)) {
                    t11.f(file2);
                    t11.f(file3);
                }
            }
        }
        if (file.isFile()) {
            ArrayList arrayList = new ArrayList();
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        aa3 aa3VarA = ea3.a(line.trim());
                        if (aa3VarA != null) {
                            arrayList.add(aa3VarA);
                        }
                        if (arrayList.isEmpty() && this.d.c(arrayList)) {
                            t11.f(file);
                        }
                        return;
                    } catch (Throwable th) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                    he3.j(e);
                }
                bufferedReader.close();
            } catch (IOException e) {
                he3.j(e);
            }
            if (arrayList.isEmpty()) {
                return;
            }
            t11.f(file);
        }
    }
}
