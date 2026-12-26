package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class cs1 implements vs2 {
    public final List a = new ArrayList();

    @Override // defpackage.vs2
    public List a(String str, int i, int i2) {
        if ((i2 & 32) != 32 || (!(str == null || str.isEmpty()) || i <= 0)) {
            return Collections.EMPTY_LIST;
        }
        int iMin = Math.min(i, this.a.size());
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < iMin; i3++) {
            arrayList.add(os2.f(null, (String) this.a.get(i3), 32));
        }
        return arrayList;
    }

    public void b(String str) {
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.isEmpty()) {
                return;
            }
            this.a.remove(strTrim);
            this.a.add(0, strTrim);
        }
    }

    public void c(String str) {
        if (str == null || str.isEmpty()) {
            this.a.clear();
        } else {
            this.a.remove(str);
        }
    }
}
