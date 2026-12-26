package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class me1 {
    public static final String a(String str) {
        str.getClass();
        return b(str, "-_.*");
    }

    public static final String b(String str, String str2) {
        str.getClass();
        str2.getClass();
        StringBuilder sb = new StringBuilder();
        for (byte b : s53.s(str)) {
            int i = b & 255;
            char c = (char) i;
            if (('a' > c || c >= '{') && (('A' > c || c >= '[') && (('0' > c || c >= ':') && !w53.K(str2, c, false, 2, null)))) {
                sb.append('%');
                sb.append("0123456789ABCDEF".charAt(i >> 4));
                sb.append("0123456789ABCDEF".charAt(b & 15));
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}
