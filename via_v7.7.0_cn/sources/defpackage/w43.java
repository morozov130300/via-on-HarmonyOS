package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class w43 {
    public final SparseArray a = new SparseArray();

    public boolean a(String str, int i) {
        SparseArray sparseArray;
        List list;
        String strC = c(str);
        int i2 = 0;
        if (strC == null || strC.isEmpty()) {
            return false;
        }
        int size = this.a.size();
        while (true) {
            sparseArray = this.a;
            if (i2 >= size) {
                break;
            }
            int iKeyAt = sparseArray.keyAt(i2);
            if (iKeyAt != i && (list = (List) this.a.get(iKeyAt)) != null) {
                list.remove(strC);
            }
            i2++;
        }
        List arrayList = (List) sparseArray.get(i);
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.a.put(i, arrayList);
        }
        arrayList.add(strC);
        g(arrayList);
        return true;
    }

    public boolean b(List list, int i) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            list.set(i2, c((String) list.get(i2)));
        }
        List list2 = (List) this.a.get(i);
        if (list2 == null || list2.isEmpty()) {
            g(list);
            this.a.put(i, list);
            return true;
        }
        HashSet hashSet = new HashSet(list2);
        hashSet.addAll(list);
        if (hashSet.size() == list2.size()) {
            return false;
        }
        ArrayList arrayList = new ArrayList(hashSet);
        g(arrayList);
        this.a.put(i, arrayList);
        return true;
    }

    public final String c(String str) {
        return t23.a(str);
    }

    public int d(String str, int i) {
        String strC = c(str);
        if (strC != null && !strC.isEmpty()) {
            int size = this.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                int iKeyAt = this.a.keyAt(i2);
                List list = (List) this.a.get(iKeyAt);
                if (list != null && list.contains(strC)) {
                    return iKeyAt;
                }
            }
        }
        return i;
    }

    public List e(int i) {
        List list = (List) this.a.get(i);
        return list == null ? Collections.EMPTY_LIST : list;
    }

    public boolean f(String str) {
        String strC;
        String strC2 = c(str);
        if (strC2 != null && !strC2.isEmpty() && (strC = c(strC2)) != null && !strC.isEmpty()) {
            int size = this.a.size();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                List list = (List) this.a.get(this.a.keyAt(i2));
                if (list != null && list.remove(strC)) {
                    i++;
                }
            }
            if (i > 0) {
                return true;
            }
        }
        return false;
    }

    public final void g(List list) {
        Collections.sort(list, new f03());
    }
}
