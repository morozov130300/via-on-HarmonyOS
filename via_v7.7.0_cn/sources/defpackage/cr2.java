package defpackage;

import java.util.LinkedHashMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class cr2 {
    public int b;
    public final LinkedHashMap a = new LinkedHashMap();
    public final int c = 4194304;

    public final void a() {
        this.a.clear();
        this.b = 0;
    }

    public final String b(String str) {
        str.getClass();
        String str2 = (String) this.a.remove(str);
        if (str2 == null) {
            return null;
        }
        this.a.put(str, str2);
        return str2;
    }

    public final void c(String str, String str2) {
        str.getClass();
        str2.getClass();
        d(str);
        if (str2.length() == 0 || str2.length() > this.c) {
            return;
        }
        while (true) {
            int length = this.b + str2.length();
            int i = this.c;
            LinkedHashMap linkedHashMap = this.a;
            if (length <= i) {
                linkedHashMap.put(str, str2);
                this.b += str2.length();
                return;
            } else {
                Set setKeySet = linkedHashMap.keySet();
                setKeySet.getClass();
                Object objH = tz.H(setKeySet);
                objH.getClass();
                d((String) objH);
            }
        }
    }

    public final void d(String str) {
        str.getClass();
        int i = this.b;
        String str2 = (String) this.a.remove(str);
        this.b = i - (str2 != null ? str2.length() : 0);
    }
}
