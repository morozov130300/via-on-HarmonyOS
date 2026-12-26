package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class lg2 implements vs2 {
    public int a = 0;

    @Override // defpackage.vs2
    public List a(String str, int i, int i2) {
        return b(str, i, i2, this.a);
    }

    public List b(String str, int i, int i2, int i3) {
        if (i3 == 0 || (i2 & 16) == 0) {
            return null;
        }
        List listC = zs2.a.c(i3, str, ro1.g(), i);
        if (listC.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(listC.size());
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            arrayList.add(os2.g((String) it.next()));
        }
        return arrayList;
    }

    public void c(int i) {
        this.a = i;
    }
}
