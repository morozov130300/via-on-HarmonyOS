package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class lf implements xa {
    public final cj a;

    public lf(cj cjVar) {
        this.a = cjVar;
    }

    @Override // defpackage.xa
    public List a(ya yaVar) {
        File fileA = yaVar.a("bookmarks.html");
        if (fileA == null) {
            return Collections.EMPTY_LIST;
        }
        m22 m22VarA = m22.a(this.a.j(), this.a.w());
        if (((List) m22VarA.a).isEmpty() && ((List) m22VarA.b).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(fileA);
            try {
                if (mi.g(fileOutputStream, m22VarA) > 0) {
                    arrayList.add(new ra(fileA));
                }
                fileOutputStream.close();
                return arrayList;
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            he3.j(e);
            return arrayList;
        }
    }

    @Override // defpackage.xa
    public void b(ya yaVar, int i) {
        File fileA = yaVar.a("bookmarks.html");
        if (fileA == null || !fileA.isFile()) {
            return;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(fileA);
            try {
                c(fileInputStream, i, yaVar.b("bookmarks.html"));
                fileInputStream.close();
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            he3.j(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00af  */
    public void c(InputStream inputStream, int i, long j) throws IOException {
        m22 m22Var;
        m22 m22VarE = mi.e(inputStream);
        if (((List) m22VarE.a).isEmpty() && ((List) m22VarE.b).isEmpty()) {
            return;
        }
        boolean z = i == 1;
        if (!z && i == 2) {
            int size = this.a.w().size();
            int size2 = ((List) m22VarE.b).size();
            z = size2 > size || size - size2 < size / 2;
        }
        long j2 = j / 1000;
        if (i == 2 && z && j2 != 0) {
            List listW = this.a.w();
            for (int size3 = listW.size() - 1; size3 >= 0; size3--) {
                if (((wi) listW.get(size3)).f() < j2) {
                    listW.remove(size3);
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = listW.iterator();
            while (it.hasNext()) {
                String strB = ((wi) it.next()).b();
                while (strB != null && !"".equals(strB)) {
                    ni niVarD = this.a.d(strB);
                    if (niVarD == null) {
                        break;
                    }
                    arrayList.add(niVarD);
                    strB = niVarD.d();
                }
            }
            if (listW.isEmpty()) {
                m22Var = null;
            } else {
                m22Var = new m22(arrayList, listW);
            }
        } else {
            m22Var = null;
        }
        if (z) {
            this.a.x();
            this.a.l();
        }
        if (this.a.B(m22VarE) <= 0) {
            qy1.a("Could not import bookmarks");
        } else {
            if (m22Var == null || this.a.B(m22Var) > 0) {
                return;
            }
            qy1.a("Could not restore retained bookmarks");
        }
    }
}
