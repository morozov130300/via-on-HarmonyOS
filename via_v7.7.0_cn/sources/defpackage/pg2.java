package defpackage;

import java.util.Map;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class pg2 {
    public static final pg2 a = new pg2();

    public final fe1 a(String str, String str2, int i, String str3, String str4) {
        str.getClass();
        str4.getClass();
        if (str.length() == 0) {
            return null;
        }
        if (i == 0 && (str3 == null || str3.length() == 0)) {
            return null;
        }
        Map mapL = a.l(zg3.a("url", str), zg3.a("reason", Integer.valueOf(i)), zg3.a("locale", str4));
        if (str2 != null && str2.length() != 0) {
            mapL.put("title", str2);
        }
        if (str3 != null && str3.length() != 0) {
            mapL.put("note", str3);
        }
        return ue1.a(new oe1("https://ra.viayoo.com/report_abuse", "POST", null, 0, a.j(zg3.a("Content-Type", "application/json; charset=UTF-8"), zg3.a("Authorization", "Bearer tk_o4s4ghe1tqu60mj0ljy5im762ebrr")), ua.a(mapL), null, 76, null));
    }

    public final int b(int i) {
        if (i == 0) {
            return 1;
        }
        if (i != 1) {
            return i != 2 ? 0 : 4;
        }
        return 2;
    }
}
