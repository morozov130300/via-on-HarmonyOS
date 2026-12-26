package defpackage;

import java.util.List;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class le1 {
    public static final ByteString a = ByteString.encodeUtf8("\"\\");
    public static final ByteString b = ByteString.encodeUtf8("\t ,=");

    public static long a(hb1 hb1Var) {
        return h(hb1Var.c("Content-Length"));
    }

    public static long b(oh2 oh2Var) {
        return a(oh2Var.h());
    }

    public static boolean c(oh2 oh2Var) {
        if (oh2Var.o().f().equals("HEAD")) {
            return false;
        }
        int iD = oh2Var.d();
        return (((iD >= 100 && iD < 200) || iD == 204 || iD == 304) && b(oh2Var) == -1 && !"chunked".equalsIgnoreCase(oh2Var.f("Transfer-Encoding"))) ? false : true;
    }

    public static int d(String str, int i) {
        try {
            long j = Long.parseLong(str);
            if (j > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (j < 0) {
                return 0;
            }
            return (int) j;
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public static void e(y20 y20Var, te1 te1Var, hb1 hb1Var) {
        if (y20Var == y20.a) {
            return;
        }
        List listF = x20.f(te1Var, hb1Var);
        if (listF.isEmpty()) {
            return;
        }
        y20Var.a(te1Var, listF);
    }

    public static int f(String str, int i, String str2) {
        while (i < str.length() && str2.indexOf(str.charAt(i)) == -1) {
            i++;
        }
        return i;
    }

    public static int g(String str, int i) {
        char cCharAt;
        while (i < str.length() && ((cCharAt = str.charAt(i)) == ' ' || cCharAt == '\t')) {
            i++;
        }
        return i;
    }

    public static long h(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }
}
