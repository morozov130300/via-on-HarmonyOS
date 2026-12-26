package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class dx2 {
    public static boolean a(bx2 bx2Var, String[] strArr) {
        for (String str : strArr) {
            if (!bx2Var.g(str)) {
                return false;
            }
        }
        return true;
    }

    public static List b(List list, String str) {
        ArrayList arrayList = new ArrayList();
        String strH = bx2.h(str);
        if (!strH.isEmpty()) {
            String[] strArrSplit = strH.split("\\s+");
            Iterator it = list.iterator();
            while (it.hasNext()) {
                bx2 bx2Var = (bx2) it.next();
                if (a(bx2Var, strArrSplit)) {
                    arrayList.add(bx2Var);
                }
            }
        }
        return arrayList;
    }
}
