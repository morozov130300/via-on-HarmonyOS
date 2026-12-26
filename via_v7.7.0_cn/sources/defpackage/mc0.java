package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class mc0 {
    public HashMap a;

    public void a(long j, String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        HashMap map = this.a;
        if (map == null) {
            map = new HashMap();
            this.a = map;
        }
        map.put(Long.valueOf(j), str);
    }

    public String b(long j) {
        HashMap map = this.a;
        if (map == null) {
            return null;
        }
        return (String) map.get(Long.valueOf(j));
    }

    public void c(long j) {
        HashMap map = this.a;
        if (map == null) {
            return;
        }
        map.remove(Long.valueOf(j));
    }
}
