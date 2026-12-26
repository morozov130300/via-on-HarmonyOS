package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class dc {
    public static final dc a = new dc();

    public void a(StringBuilder sb, String str, boolean z) {
        if (!z) {
            for (int i = 0; i < str.length() && !z; i++) {
                z = c(str.charAt(i));
            }
        }
        if (z) {
            sb.append('\"');
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (d(cCharAt)) {
                sb.append('\\');
            }
            sb.append(cCharAt);
        }
        if (z) {
            sb.append('\"');
        }
    }

    public StringBuilder b(StringBuilder sb, yt1 yt1Var, boolean z) {
        sb.append(yt1Var.getName());
        String value = yt1Var.getValue();
        if (value != null) {
            sb.append('=');
            a(sb, value, z);
        }
        return sb;
    }

    public boolean c(char c) {
        return " ;,:@()<>\\\"/[]?={}\t".indexOf(c) >= 0;
    }

    public boolean d(char c) {
        return "\"\\".indexOf(c) >= 0;
    }
}
