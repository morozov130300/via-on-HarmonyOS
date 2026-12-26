package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class u41 implements ut2 {
    public static final hw0.a a = new hw0.a();

    @Override // defpackage.ut2
    public List a(Collection collection) {
        if (collection == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(collection);
        Collections.sort(arrayList, a);
        TreeSet treeSet = new TreeSet();
        int size = arrayList.size();
        int iC = -1;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            jv0 jv0Var = (jv0) obj;
            if (jv0Var.b() <= iC || jv0Var.c() <= iC) {
                treeSet.add(jv0Var);
            } else {
                iC = jv0Var.c();
            }
        }
        arrayList.removeAll(treeSet);
        return arrayList;
    }
}
