package defpackage;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class he3 {
    public static final b[] a;
    public static volatile b[] c;
    public static final List b = new ArrayList();
    public static final b d = new a();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class a extends b {
        @Override // he3.b
        public void a(String str, Object... objArr) {
            for (b bVar : he3.c) {
                bVar.a(str, objArr);
            }
        }

        @Override // he3.b
        public void b(Throwable th) {
            for (b bVar : he3.c) {
                bVar.b(th);
            }
        }

        @Override // he3.b
        public void c(Throwable th, String str, Object... objArr) {
            for (b bVar : he3.c) {
                bVar.c(th, str, objArr);
            }
        }

        @Override // he3.b
        public void d(String str, Object... objArr) {
            for (b bVar : he3.c) {
                bVar.d(str, objArr);
            }
        }

        @Override // he3.b
        public void e(Throwable th) {
            for (b bVar : he3.c) {
                bVar.e(th);
            }
        }

        @Override // he3.b
        public void f(Throwable th, String str, Object... objArr) {
            for (b bVar : he3.c) {
                bVar.f(th, str, objArr);
            }
        }

        @Override // he3.b
        public void l(int i, String str, String str2, Throwable th) {
            throw new AssertionError("Missing override for log method.");
        }

        @Override // he3.b
        public void n(String str, Object... objArr) {
            for (b bVar : he3.c) {
                bVar.n(str, objArr);
            }
        }

        @Override // he3.b
        public void o(Throwable th) {
            for (b bVar : he3.c) {
                bVar.o(th);
            }
        }

        @Override // he3.b
        public void p(Throwable th, String str, Object... objArr) {
            for (b bVar : he3.c) {
                bVar.p(th, str, objArr);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static abstract class b {
        public final ThreadLocal a = new ThreadLocal();

        public void a(String str, Object... objArr) {
            m(3, null, str, objArr);
        }

        public void b(Throwable th) {
            m(3, th, null, new Object[0]);
        }

        public void c(Throwable th, String str, Object... objArr) {
            m(3, th, str, objArr);
        }

        public void d(String str, Object... objArr) {
            m(6, null, str, objArr);
        }

        public void e(Throwable th) {
            m(6, th, null, new Object[0]);
        }

        public void f(Throwable th, String str, Object... objArr) {
            m(6, th, str, objArr);
        }

        public String g(String str, Object[] objArr) {
            return String.format(str, objArr);
        }

        public final String h(Throwable th) {
            StringWriter stringWriter = new StringWriter(256);
            PrintWriter printWriter = new PrintWriter((Writer) stringWriter, false);
            th.printStackTrace(printWriter);
            printWriter.flush();
            return stringWriter.toString();
        }

        public String i() {
            String str = (String) this.a.get();
            if (str != null) {
                this.a.remove();
            }
            return str;
        }

        public boolean j(int i) {
            return true;
        }

        public boolean k(String str, int i) {
            return j(i);
        }

        public abstract void l(int i, String str, String str2, Throwable th);

        public final void m(int i, Throwable th, String str, Object... objArr) {
            String strI = i();
            if (k(strI, i)) {
                if (str != null && str.length() == 0) {
                    str = null;
                }
                if (str != null) {
                    if (objArr != null && objArr.length > 0) {
                        str = g(str, objArr);
                    }
                    if (th != null) {
                        str = str + "\n" + h(th);
                    }
                } else if (th == null) {
                    return;
                } else {
                    str = h(th);
                }
                l(i, strI, str, th);
            }
        }

        public void n(String str, Object... objArr) {
            m(5, null, str, objArr);
        }

        public void o(Throwable th) {
            m(5, th, null, new Object[0]);
        }

        public void p(Throwable th, String str, Object... objArr) {
            m(5, th, str, objArr);
        }
    }

    static {
        b[] bVarArr = new b[0];
        a = bVarArr;
        c = bVarArr;
    }

    public static void a(String str, Object... objArr) {
        d.a(str, objArr);
    }

    public static void b(Throwable th) {
        d.b(th);
    }

    public static void c(Throwable th, String str, Object... objArr) {
        d.c(th, str, objArr);
    }

    public static void d(String str, Object... objArr) {
        d.d(str, objArr);
    }

    public static void e(Throwable th) {
        d.e(th);
    }

    public static void f(Throwable th, String str, Object... objArr) {
        d.f(th, str, objArr);
    }

    public static List g() {
        List listUnmodifiableList;
        List list = b;
        synchronized (list) {
            listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        }
        return listUnmodifiableList;
    }

    public static void h(b bVar) {
        if (bVar == null) {
            di2.a("tree == null");
            return;
        }
        if (bVar == d) {
            py1.a("Cannot plant Timber into itself.");
            return;
        }
        List list = b;
        synchronized (list) {
            list.add(bVar);
            c = (b[]) list.toArray(new b[list.size()]);
        }
    }

    public static void i(String str, Object... objArr) {
        d.n(str, objArr);
    }

    public static void j(Throwable th) {
        d.o(th);
    }

    public static void k(Throwable th, String str, Object... objArr) {
        d.p(th, str, objArr);
    }
}
