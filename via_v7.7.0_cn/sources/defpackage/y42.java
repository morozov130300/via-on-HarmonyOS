package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class y42 {
    public static final y42 a = new y42();

    public final String a(String str, String str2, long j) {
        str.getClass();
        str2.getClass();
        return b(str, str2, j, null);
    }

    public final String b(String str, String str2, long j, String str3) {
        String str4;
        str.getClass();
        str2.getClass();
        if (str3 != null) {
            str4 = "," + dl3.a.o(str3);
        } else {
            str4 = null;
        }
        if (str4 == null) {
            str4 = "";
        }
        m42 m42Var = m42.a;
        StringBuilder sb = new StringBuilder("[");
        dl3 dl3Var = dl3.a;
        sb.append(dl3Var.o(str));
        sb.append(',');
        sb.append(dl3Var.o(str2));
        sb.append(',');
        sb.append(j);
        sb.append(str4);
        sb.append(']');
        return m42Var.a(sb.toString());
    }
}
