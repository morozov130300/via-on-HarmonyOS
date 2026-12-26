package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class cb {
    public sh2 a;
    public x33 b;
    public final int c = 2;

    public cb(sh2 sh2Var, x33 x33Var) {
        this.a = sh2Var;
        this.b = x33Var;
    }

    public static List b(List list, x33 x33Var) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(x33Var.d((th2) it.next()));
        }
        return arrayList;
    }

    public String a() {
        return this.a.f();
    }

    public String toString() {
        return this.a.f();
    }
}
