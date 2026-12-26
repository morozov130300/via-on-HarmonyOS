package defpackage;

import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class hw0 {
    public static final a a = new a();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a implements Comparator {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(jv0 jv0Var, jv0 jv0Var2) {
            if (jv0Var.b() == jv0Var2.b()) {
                if (jv0Var.size() < jv0Var2.size()) {
                    return 1;
                }
                return jv0Var.size() == jv0Var2.size() ? 0 : -1;
            }
            if (jv0Var.b() < jv0Var2.b()) {
                return -1;
            }
            return jv0Var.b() == jv0Var2.b() ? 0 : 1;
        }
    }

    public static String[] a(String str, List list) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                d62 d62Var = (d62) it.next();
                if (d62Var != null && d62Var.a() != null && d62Var.a().contains(str)) {
                    return d62Var.b(str);
                }
            }
        }
        gh3.a("No pinyin dict contains word: ", str);
        return null;
    }

    public static String b(String str, ug3 ug3Var, List list, String str2, ut2 ut2Var) {
        if (str == null || str.length() == 0) {
            return str;
        }
        if (ug3Var == null || ut2Var == null) {
            StringBuffer stringBuffer = new StringBuffer();
            for (int i = 0; i < str.length(); i++) {
                stringBuffer.append(y52.f(str.charAt(i)));
                if (i != str.length() - 1) {
                    stringBuffer.append(str2);
                }
            }
            return stringBuffer.toString();
        }
        List listA = ut2Var.a(ug3Var.h(str));
        Collections.sort(listA, a);
        StringBuffer stringBuffer2 = new StringBuffer();
        int size = 0;
        int i2 = 0;
        while (size < str.length()) {
            if (i2 >= listA.size() || size != ((jv0) listA.get(i2)).b()) {
                stringBuffer2.append(y52.f(str.charAt(size)));
                size++;
            } else {
                String[] strArrA = a(((jv0) listA.get(i2)).a(), list);
                for (int i3 = 0; i3 < strArrA.length; i3++) {
                    stringBuffer2.append(strArrA[i3].toUpperCase());
                    if (i3 != strArrA.length - 1) {
                        stringBuffer2.append(str2);
                    }
                }
                size += ((jv0) listA.get(i2)).size();
                i2++;
            }
            if (size != str.length()) {
                stringBuffer2.append(str2);
            }
        }
        return stringBuffer2.toString();
    }
}
