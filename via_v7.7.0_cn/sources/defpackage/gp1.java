package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class gp1 {
    public static final b c = new b();
    public final e11 a;
    public t01 b;

    public gp1(e11 e11Var) {
        this.a = e11Var;
        this.b = c;
    }

    public void a() {
        this.b.d();
    }

    public byte[] b() {
        return this.b.c();
    }

    public String c() {
        return this.b.b();
    }

    public final File d(String str) {
        return this.a.o(str, "userlog");
    }

    public final void e(String str) {
        this.b.a();
        this.b = c;
        if (str == null) {
            return;
        }
        f(d(str), 65536);
    }

    public void f(File file, int i) {
        this.b = new xa2(file, i);
    }

    public void g(long j, String str) {
        this.b.e(j, str);
    }

    public gp1(e11 e11Var, String str) {
        this(e11Var);
        e(str);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b implements t01 {
        public b() {
        }

        @Override // defpackage.t01
        public String b() {
            return null;
        }

        @Override // defpackage.t01
        public byte[] c() {
            return null;
        }

        @Override // defpackage.t01
        public void a() {
        }

        @Override // defpackage.t01
        public void d() {
        }

        @Override // defpackage.t01
        public void e(long j, String str) {
        }
    }
}
