package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ri {
    public static /* synthetic */ int a(ni niVar, ni niVar2) {
        int iR0 = sg1.j().R0();
        if (iR0 == 1) {
            return Integer.compare(niVar2.c(), niVar.c());
        }
        return (iR0 != 2 || niVar.e() == null || niVar2.e() == null) ? Integer.compare(niVar.c(), niVar2.c()) : f62.a(niVar.e(), niVar2.e());
    }

    public static List b(List list, String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        arrayList.add(new oi(ni.r(), 0, ni.g(str)));
        if (list != null && !list.isEmpty()) {
            Collections.sort(list, new Comparator() { // from class: qi
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return ri.a((ni) obj, (ni) obj2);
                }
            });
            for (int size = arrayList.size(); i < size; size = arrayList.size()) {
                oi oiVar = (oi) arrayList.get(i);
                i++;
                for (int size2 = list.size() - 1; size2 >= 0; size2--) {
                    ni niVar = (ni) list.get(size2);
                    if (oiVar.a().b().equals(niVar.d())) {
                        arrayList.add(i, new oi(niVar, oiVar.b() + 1, niVar.b().equals(str)));
                        list.remove(size2);
                    }
                }
            }
        }
        return arrayList;
    }
}
