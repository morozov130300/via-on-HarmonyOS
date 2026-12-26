package defpackage;

import kotlin.text.a;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class vh3 {
    public static final String a(long j, int i) {
        if (j >= 0) {
            String string = Long.toString(j, a.a(i));
            string.getClass();
            return string;
        }
        long j2 = i;
        long j3 = ((j >>> 1) / j2) << 1;
        long j4 = j - (j3 * j2);
        if (j4 >= j2) {
            j4 -= j2;
            j3++;
        }
        StringBuilder sb = new StringBuilder();
        String string2 = Long.toString(j3, a.a(i));
        string2.getClass();
        sb.append(string2);
        String string3 = Long.toString(j4, a.a(i));
        string3.getClass();
        sb.append(string3);
        return sb.toString();
    }
}
