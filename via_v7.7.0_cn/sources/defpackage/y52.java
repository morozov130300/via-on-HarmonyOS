package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class y52 {
    public static ug3 a;
    public static ut2 b;
    public static List c;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b {
        public ut2 a;
        public List b;

        public b(List list) {
            if (list != null) {
                this.b = new ArrayList(list);
            }
            this.a = new u41();
        }

        public List a() {
            return this.b;
        }

        public ut2 b() {
            return this.a;
        }

        public boolean c() {
            return (a() == null || b() == null) ? false : true;
        }

        public b d(d62 d62Var) {
            if (d62Var != null) {
                List list = this.b;
                if (list == null) {
                    ArrayList arrayList = new ArrayList();
                    this.b = arrayList;
                    arrayList.add(d62Var);
                    return this;
                }
                if (!list.contains(d62Var)) {
                    this.b.add(d62Var);
                }
            }
            return this;
        }
    }

    public static void a(d62 d62Var) {
        if (d62Var == null || d62Var.a() == null || d62Var.a().size() == 0) {
            return;
        }
        d(new b(c).d(d62Var));
    }

    public static short b(byte[] bArr, byte[] bArr2, int i) {
        int i2 = i % 8;
        short s = (short) (bArr2[i] & 255);
        return (bArr[i / 8] & c62.a[i2]) != 0 ? (short) (s | 256) : s;
    }

    public static int c(char c2) {
        int i = c2 - 19968;
        if (i < 0 || i >= 7000) {
            return (7000 > i || i >= 14000) ? b(b62.a, b62.b, c2 - 33968) : b(a62.a, a62.b, c2 - 26968);
        }
        return b(z52.a, z52.b, i);
    }

    public static void d(b bVar) {
        if (bVar == null) {
            c = null;
            a = null;
            b = null;
        } else if (bVar.c()) {
            c = Collections.unmodifiableList(bVar.a());
            a = ql3.a(bVar.a());
            b = bVar.b();
        }
    }

    public static boolean e(char c2) {
        return (19968 <= c2 && c2 <= 40869 && c(c2) > 0) || 12295 == c2;
    }

    public static String f(char c2) {
        if (e(c2)) {
            return c2 == 12295 ? "LING" : c62.b[c(c2)];
        }
        return String.valueOf(c2);
    }

    public static String g(String str, String str2) {
        return hw0.b(str, a, c, str2, b);
    }
}
