package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class oi3 {
    public static List a(Bundle bundle) {
        if (bundle == null || !bundle.containsKey("urls")) {
            return null;
        }
        String[] stringArray = bundle.getStringArray("urls");
        int[] intArray = bundle.getIntArray("wheres");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < stringArray.length) {
            if (!stringArray[i].isEmpty()) {
                arrayList.add(new ni3(stringArray[i], i >= intArray.length ? 2 : intArray[i]));
            }
            i++;
        }
        return arrayList;
    }

    public static Bundle b(List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        Bundle bundle = new Bundle();
        int size = list.size();
        String[] strArr = new String[size];
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            ni3 ni3Var = (ni3) list.get(i);
            strArr[i] = ni3Var.a();
            iArr[i] = ni3Var.b();
        }
        bundle.putStringArray("urls", strArr);
        bundle.putIntArray("wheres", iArr);
        return bundle;
    }
}
