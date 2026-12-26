package defpackage;

import java.io.File;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class yl2 {
    public String a;
    public String b;
    public boolean c;

    public yl2(String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = z;
    }

    public static yl2 a(String str, String str2) {
        return new yl2(str, str2, str2 == null || str2.isEmpty() || new File(str2).isFile());
    }

    public static long c(List list) {
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        long length = 0;
        while (it.hasNext()) {
            String strB = ((yl2) it.next()).b();
            if (strB != null && !strB.isEmpty() && hashSet.add(strB)) {
                File file = new File(strB);
                if (file.isFile()) {
                    length += file.length();
                }
            }
        }
        return length;
    }

    public String b() {
        return this.b;
    }

    public String d() {
        return this.a;
    }

    public boolean e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            yl2 yl2Var = (yl2) obj;
            if (this.c == yl2Var.c && dw1.a(this.a, yl2Var.a) && dw1.a(this.b, yl2Var.b)) {
                return true;
            }
        }
        return false;
    }

    public void f(boolean z) {
        this.c = z;
    }

    public int hashCode() {
        return dw1.b(this.a, this.b, Boolean.valueOf(this.c));
    }
}
