package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class wn1 implements z23 {
    public final String a;

    public wn1(String str) {
        this.a = str;
    }

    public static /* synthetic */ int c(x23 x23Var, x23 x23Var2) {
        if (x23Var.b() == x23Var2.b()) {
            return 0;
        }
        return x23Var.b() > x23Var2.b() ? -1 : 1;
    }

    @Override // defpackage.z23
    public List a() {
        return g();
    }

    @Override // defpackage.z23
    public boolean b(String str) {
        return e(str);
    }

    public final boolean d(File file) {
        String[] list;
        if (file == null || !file.exists()) {
            return true;
        }
        if (file.isDirectory() && (list = file.list()) != null && list.length > 0) {
            for (String str : list) {
                if (!d(new File(file, str))) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    public final boolean e(String str) {
        String strF = f(str);
        if (strF == null) {
            return false;
        }
        return d(new File(strF));
    }

    public final String f(String str) {
        String str2 = this.a;
        if (str2 == null || str2.isEmpty() || str == null || str.isEmpty()) {
            return null;
        }
        return new File(this.a, str).getAbsolutePath();
    }

    public final List g() {
        File[] fileArrListFiles;
        ArrayList arrayList = new ArrayList();
        String str = this.a;
        if (str != null && !str.isEmpty()) {
            File file = new File(this.a);
            if (file.exists() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
                for (File file2 : fileArrListFiles) {
                    if (file2.isDirectory()) {
                        arrayList.add(new x23(file2.getName(), file2.getName(), file2.lastModified()));
                    }
                }
                Collections.sort(arrayList, new Comparator() { // from class: vn1
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return wn1.c((x23) obj, (x23) obj2);
                    }
                });
            }
        }
        return arrayList;
    }
}
